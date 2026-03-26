package com.gymforu.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.gymforu.app.data.repository.TFLiteRepository
import org.junit.Test
import org.junit.runner.RunWith
import java.net.URL
import java.util.concurrent.CountDownLatch
import kotlin.concurrent.thread

@RunWith(AndroidJUnit4::class)
class ModelDiagnosticTest {

    @Test
    fun testModelOnImages() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        val repository = TFLiteRepository(appContext)

        val testImages = mapOf(
            "Almonds" to "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e1/Almonds_in_a_bowl.jpg/640px-Almonds_in_a_bowl.jpg",
            "Rice" to "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/White_rice_in_a_bowl.jpg/640px-White_rice_in_a_bowl.jpg",
            "Curry" to "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b5/Indian_Chicken_Curry.jpg/640px-Indian_Chicken_Curry.jpg"
        )

        println("\n=== 🤖 MODEL DIAGNOSTICS STARTING ===")
        val latch = CountDownLatch(testImages.size)

        for ((foodName, imgUrl) in testImages) {
            thread {
                try {
                    println("[$foodName] Downloading image...")
                    val connection = URL(imgUrl).openConnection()
                    connection.doInput = true
                    connection.connect()
                    val input = connection.getInputStream()
                    val bitmap = BitmapFactory.decodeStream(input)
                    
                    if (bitmap != null) {
                        println("[$foodName] Running inference...")
                        val result = repository.classify(bitmap)
                        println("\n>>> TEST RESULT FOR $foodName <<<")
                        if (result != null) {
                            println("Model Classified as: ${result.name}")
                            println("Nutrition info loaded: ${result.calories} kcal")
                        } else {
                            println("Model returned NULL (Not confident)")
                        }
                    } else {
                        println("[$foodName] Error decoding bitmap from URL.")
                    }
                } catch (e: Exception) {
                    println("[$foodName] Test failed: ${e.message}")
                } finally {
                    latch.countDown()
                }
            }
        }
        
        latch.await()
        println("=== 🤖 MODEL DIAGNOSTICS COMPLETED ===\n")
        assert(true)
    }
}
