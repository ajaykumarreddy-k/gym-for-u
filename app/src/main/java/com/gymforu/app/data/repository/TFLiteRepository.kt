package com.gymforu.app.data.repository

import android.content.Context
import android.graphics.Bitmap
import com.gymforu.app.ui.scanner.FoodResult
import com.gymforu.app.ui.scanner.ScanSource
import dagger.hilt.android.qualifiers.ApplicationContext
import org.tensorflow.lite.DataType
import org.tensorflow.lite.Interpreter
import java.io.BufferedReader
import java.io.FileInputStream
import java.io.InputStreamReader
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import javax.inject.Inject
import javax.inject.Singleton

// Per-100g nutrition database for common food classes
private val NUTRITION_DB: Map<String, Triple<Double, Double, Double>> = mapOf(
    // name → (calories/100g, protein/100g, carbs/100g) — fat inferred
    "apple"       to Triple(52.0,  0.3, 14.0),
    "banana"      to Triple(89.0,  1.1, 23.0),
    "bread"       to Triple(265.0, 9.0, 49.0),
    "burger"      to Triple(295.0, 17.0, 24.0),
    "butter"      to Triple(717.0, 0.9, 0.1),
    "cake"        to Triple(347.0, 4.5, 57.0),
    "candy"       to Triple(380.0, 0.0, 95.0),
    "carrot"      to Triple(41.0,  0.9, 10.0),
    "cheese"      to Triple(402.0, 25.0, 1.3),
    "chicken"     to Triple(239.0, 27.0, 0.0),
    "chips"       to Triple(536.0, 7.0, 53.0),
    "chocolate"   to Triple(546.0, 5.0, 60.0),
    "coffee"      to Triple(2.0,   0.3, 0.0),
    "cola"        to Triple(41.0,  0.0, 10.6),
    "cookie"      to Triple(488.0, 6.0, 65.0),
    "corn"        to Triple(86.0,  3.3, 19.0),
    "curry"       to Triple(150.0, 10.0, 12.0),
    "dosa"        to Triple(168.0, 4.0, 28.0),
    "egg"         to Triple(155.0, 13.0, 1.1),
    "fish"        to Triple(206.0, 22.0, 0.0),
    "french_fries" to Triple(312.0, 3.4, 41.0),
    "fried_rice"  to Triple(163.0, 4.3, 28.0),
    "fruit_salad" to Triple(55.0,  0.7, 14.0),
    "grapes"      to Triple(69.0,  0.7, 18.0),
    "ice_cream"   to Triple(207.0, 3.5, 24.0),
    "idli"        to Triple(58.0,  2.0, 12.0),
    "juice"       to Triple(45.0,  0.5, 11.0),
    "milk"        to Triple(61.0,  3.2, 4.8),
    "mushroom"    to Triple(22.0,  3.1, 3.3),
    "noodles"     to Triple(138.0, 4.5, 25.0),
    "orange"      to Triple(47.0,  0.9, 12.0),
    "paneer"      to Triple(321.0, 21.0, 1.2),
    "pasta"       to Triple(158.0, 5.5, 31.0),
    "peanut"      to Triple(567.0, 26.0, 16.0),
    "pizza"       to Triple(266.0, 11.0, 33.0),
    "popcorn"     to Triple(375.0, 12.0, 74.0),
    "potato"      to Triple(77.0,  2.0, 17.0),
    "rice"        to Triple(130.0, 2.7, 28.0),
    "roti"        to Triple(297.0, 9.0, 52.0),
    "salad"       to Triple(15.0,  1.4, 2.9),
    "samosa"      to Triple(262.0, 5.0, 30.0),
    "sandwich"    to Triple(250.0, 11.0, 31.0),
    "soda"        to Triple(41.0,  0.0, 10.6),
    "soup"        to Triple(40.0,  2.0, 6.0),
    "steak"       to Triple(271.0, 26.0, 0.0),
    "sushi"       to Triple(143.0, 7.0, 26.0),
    "tea"         to Triple(1.0,   0.0, 0.3),
    "tomato"      to Triple(18.0,  0.9, 3.9),
    "waffle"      to Triple(291.0, 8.0, 37.0),
    "yogurt"      to Triple(59.0,  10.0, 3.6)
)

@Singleton
class TFLiteRepository @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private var classNames: List<String> = emptyList()
    private val interpreter: Interpreter by lazy { loadModel() }

    private val SERVING_GRAMS = 100.0

    private fun loadModel(): Interpreter {
        val assetFd = context.assets.openFd("Trained_heavy.tflite")
        val inputStream = FileInputStream(assetFd.fileDescriptor)
        val fileChannel = inputStream.channel
        val model: MappedByteBuffer = fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            assetFd.startOffset,
            assetFd.declaredLength
        )

        // Try extracting embedded labels from metadata
        try {
            val extractor = org.tensorflow.lite.support.metadata.MetadataExtractor(model)
            if (extractor.hasMetadata()) {
                val fileNames: Set<String>? = extractor.associatedFileNames
                val labelFile = fileNames?.find { it.endsWith(".txt") }
                if (labelFile != null) {
                    val labelStream = extractor.getAssociatedFile(labelFile)
                    val reader = BufferedReader(InputStreamReader(labelStream))
                    val labels = mutableListOf<String>()
                    reader.forEachLine { line ->
                        if (line.isNotBlank()) labels.add(line.trim())
                    }
                    classNames = labels
                    reader.close()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Fallback to assets/food_labels.txt if no embedded labels were found
        if (classNames.isEmpty()) {
            try {
                val labels = mutableListOf<String>()
                val reader = BufferedReader(InputStreamReader(context.assets.open("food_labels.txt")))
                reader.forEachLine { line ->
                    if (line.isNotBlank()) labels.add(line.trim())
                }
                classNames = labels
                reader.close()
            } catch (e: Exception) {
                e.printStackTrace()
                classNames = (0 until 50).map { "Unknown_$it" }
            }
        }

        val options = Interpreter.Options().apply {
            numThreads = 4
        }
        return Interpreter(model, options)
    }

    fun classify(bitmap: Bitmap): FoodResult? {
        try {
            val inputTensor = interpreter.getInputTensor(0)
            val inputShape = inputTensor.shape() 
            
            val isNCHW = inputShape.size == 4 && (inputShape[1] == 3 || inputShape[1] == 1)
            
            val inH: Int
            val inW: Int
            if (isNCHW) {
                inH = inputShape[2]
                inW = inputShape[3]
            } else if (inputShape.size >= 3) {
                inH = inputShape[1]
                inW = inputShape[2]
            } else {
                inH = 224
                inW = 224
            }

            val resized = Bitmap.createScaledBitmap(bitmap, inW, inH, true)

            // Auto-detect quantization
            val isQuantized = inputTensor.dataType() == DataType.UINT8 || inputTensor.dataType() == DataType.INT8
            val bytesPerChannel = if (isQuantized) 1 else 4
            val inputBuffer = ByteBuffer.allocateDirect(1 * 3 * inH * inW * bytesPerChannel)
            inputBuffer.order(ByteOrder.nativeOrder())

            val pixels = IntArray(inW * inH)
            resized.getPixels(pixels, 0, inW, 0, 0, inW, inH)
            
            if (isNCHW) {
                // Channels-first (NCHW): RRR GGG BBB
                for (channel in 0 until 3) {
                    for (px in pixels) {
                        val v = if (channel == 0) (px shr 16) and 0xFF else if (channel == 1) (px shr 8) and 0xFF else px and 0xFF
                        if (isQuantized) {
                            inputBuffer.put(v.toByte())
                        } else {
                            inputBuffer.putFloat(v / 255.0f)
                        }
                    }
                }
            } else {
                // Interleaved (NHWC): RGB RGB RGB
                for (px in pixels) {
                    val r = (px shr 16) and 0xFF
                    val g = (px shr 8) and 0xFF
                    val b = px and 0xFF

                    if (isQuantized) {
                        inputBuffer.put(r.toByte())
                        inputBuffer.put(g.toByte())
                        inputBuffer.put(b.toByte())
                    } else {
                        inputBuffer.putFloat(r / 255.0f)
                        inputBuffer.putFloat(g / 255.0f)
                        inputBuffer.putFloat(b / 255.0f)
                    }
                }
            }
            inputBuffer.rewind()

            val outputTensor = interpreter.getOutputTensor(0)
            val outShape = outputTensor.shape()
            val outType = outputTensor.dataType()

            if (outShape.size == 2) {
                return runClassification(inputBuffer, outShape, outType)
            } else if (outShape.size == 3) {
                return runYoloDetection(inputBuffer, outShape)
            } else if (outShape.size == 4) {
                // E.g., [1, 1, 1, numClasses] -> flatten to [1, numClasses]
                return runClassification(inputBuffer, intArrayOf(1, outShape[3]), outType)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    private fun runClassification(inputBuffer: ByteBuffer, outShape: IntArray, outType: DataType): FoodResult? {
        val numClasses = outShape[1]
        var bestConf = 0f
        var bestClassIdx = -1

        if (outType == DataType.UINT8 || outType == DataType.INT8) {
            val outputBuffer = Array(1) { ByteArray(numClasses) }
            interpreter.run(inputBuffer, outputBuffer)
            for (i in 0 until numClasses) {
                val score = (outputBuffer[0][i].toInt() and 0xFF) / 255f
                if (score > bestConf) {
                    bestConf = score
                    bestClassIdx = i
                }
            }
        } else {
            val outputBuffer = Array(1) { FloatArray(numClasses) }
            interpreter.run(inputBuffer, outputBuffer)
            for (i in 0 until numClasses) {
                val score = outputBuffer[0][i]
                if (score > bestConf) {
                    bestConf = score
                    bestClassIdx = i
                }
            }
        }

        return createFoodResult(bestClassIdx, bestConf)
    }

    private fun runYoloDetection(inputBuffer: ByteBuffer, outShape: IntArray): FoodResult? {
        var bestConf = 0f
        var bestClassIdx = -1

        // Determine YOLO format e.g. [1, 54, 8400] or [1, 8400, 54]
        if (outShape[1] < outShape[2]) {
            val outputBuffer = Array(1) { Array(outShape[1]) { FloatArray(outShape[2]) } }
            interpreter.run(inputBuffer, outputBuffer)

            val numClasses = outShape[1] - 4
            val numDetections = outShape[2]

            for (det in 0 until numDetections) {
                for (cls in 0 until numClasses) {
                    val score = outputBuffer[0][4 + cls][det]
                    if (score > bestConf) {
                        bestConf = score
                        bestClassIdx = cls
                    }
                }
            }
        } else {
            val outputBuffer = Array(1) { Array(outShape[1]) { FloatArray(outShape[2]) } }
            interpreter.run(inputBuffer, outputBuffer)

            val numClasses = outShape[2] - 4
            val numDetections = outShape[1]

            for (det in 0 until numDetections) {
                for (cls in 0 until numClasses) {
                    val score = outputBuffer[0][det][4 + cls]
                    if (score > bestConf) {
                        bestConf = score
                        bestClassIdx = cls
                    }
                }
            }
        }

        return createFoodResult(bestClassIdx, bestConf)
    }

    private fun createFoodResult(bestClassIdx: Int, bestConf: Float): FoodResult? {
        if (bestConf < 0.20f || bestClassIdx < 0 || bestClassIdx >= classNames.size) return null

        val rawLabel = classNames[bestClassIdx]
        val label = rawLabel.lowercase().replace(" ", "_").trim()
        
        val nutrition = NUTRITION_DB[label] ?: run {
            NUTRITION_DB.entries.find { it.key.contains(label) || label.contains(it.key) }?.value ?: Triple(150.0, 5.0, 20.0)
        }

        val fat = ((nutrition.first - nutrition.second * 4 - nutrition.third * 4) / 9.0).coerceAtLeast(0.0)
        val displayName = label.replace("_", " ").split(" ").joinToString(" ") { 
            it.replaceFirstChar { c -> if (c.isLowerCase()) c.titlecase() else c.toString() }
        }

        return FoodResult(
            name = "$displayName (${(bestConf * 100).toInt()}%)",
            calories = nutrition.first,
            protein = nutrition.second,
            carbs = nutrition.third,
            fat = fat,
            servingGrams = SERVING_GRAMS,
            source = ScanSource.GEMINI_PHOTO
        )
    }
}
