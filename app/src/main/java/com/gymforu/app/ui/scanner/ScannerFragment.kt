package com.gymforu.app.ui.scanner

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.snackbar.Snackbar
import com.gymforu.app.R
import com.gymforu.app.databinding.FragmentScannerBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@AndroidEntryPoint
class ScannerFragment : Fragment() {
    private var _b: FragmentScannerBinding? = null
    private val b get() = _b!!
    private val vm: ScannerViewModel by viewModels()
    private lateinit var cameraExecutor: ExecutorService
    private var imageCapture: ImageCapture? = null
    private var inPhotoMode = false

    private val camPerm = registerForActivityResult(
        ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) startCamera()
        else Snackbar.make(b.root,
            "Camera permission required", Snackbar.LENGTH_LONG)
            .setAction("Settings") {
                startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", requireContext().packageName, null)))
            }.show()
    }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentScannerBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cameraExecutor = Executors.newSingleThreadExecutor()

        if (ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        } else {
            camPerm.launch(Manifest.permission.CAMERA)
        }

        // Check if launched in AI Photo mode (from AI Food button)
        val startInPhotoMode = arguments?.getBoolean("photo_mode", false) ?: false
        if (startInPhotoMode) switchToPhotoMode()

        setupModeToggle()
        observeViewModel()
    }

    private fun startCamera() {
        val future = ProcessCameraProvider.getInstance(requireContext())
        future.addListener({
            val provider = future.get()
            val preview = Preview.Builder()
                .setTargetAspectRatio(AspectRatio.RATIO_16_9)
                .build().also {
                    it.setSurfaceProvider(b.previewView.surfaceProvider)
                }
            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()
            val analysis = ImageAnalysis.Builder()
                .setTargetAspectRatio(AspectRatio.RATIO_16_9)
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build().also {
                    it.setAnalyzer(cameraExecutor) { imageProxy ->
                        if (!inPhotoMode) {
                            analyzeBarcode(imageProxy)
                        } else {
                            imageProxy.close()
                        }
                    }
                }
            try {
                provider.unbindAll()
                provider.bindToLifecycle(
                    viewLifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview, imageCapture, analysis
                )
            } catch (e: Exception) {
                Log.e("Scanner", "Bind failed", e)
            }
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    @OptIn(ExperimentalGetImage::class)
    private fun analyzeBarcode(imageProxy: ImageProxy) {
        val image = imageProxy.image ?: run { imageProxy.close(); return }
        val inputImage = com.google.mlkit.vision.common.InputImage.fromMediaImage(
            image, imageProxy.imageInfo.rotationDegrees)
        
        com.google.mlkit.vision.barcode.BarcodeScanning.getClient().process(inputImage)
            .addOnSuccessListener { barcodes ->
                barcodes.firstOrNull()?.let { barcode ->
                    val rawValue = barcode.rawValue ?: barcode.displayValue ?: ""
                    if (rawValue.isNotEmpty()) {
                        vm.onBarcodeDetected(rawValue, barcode.format)
                    }
                }
            }
            .addOnCompleteListener { imageProxy.close() }
    }

    private fun setupModeToggle() {
        b.toggleMode.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            if (checkedId == R.id.btn_photo) switchToPhotoMode()
            else switchToBarcodeMode()
        }
        b.fabCapture.setOnClickListener { captureAndAnalyze() }
    }

    private fun switchToPhotoMode() {
        inPhotoMode = true
        b.fabCapture.visibility = View.VISIBLE
        b.scanFrame.visibility  = View.GONE
        b.tvHint.text = "Point at food and tap the button — AI will identify it"
        b.toggleMode.check(R.id.btn_photo)
    }

    private fun switchToBarcodeMode() {
        inPhotoMode = false
        b.fabCapture.visibility = View.GONE
        b.scanFrame.visibility  = View.VISIBLE
        b.tvHint.text = "Point your camera at a barcode or QR code"
        b.toggleMode.check(R.id.btn_barcode)
    }

    private fun captureAndAnalyze() {
        val capture = imageCapture ?: run {
            showSnack("Camera not ready yet, please wait", true)
            return
        }
        b.fabCapture.isEnabled = false
        b.progressIndicator.visibility = View.VISIBLE

        capture.takePicture(
            cameraExecutor,
            object : ImageCapture.OnImageCapturedCallback() {
                override fun onCaptureSuccess(imageProxy: ImageProxy) {
                    try {
                        val bitmap = imageProxy.toBitmap()
                        imageProxy.close()
                        requireActivity().runOnUiThread {
                            vm.analyzePhotoAndLog(bitmap)
                            b.fabCapture.isEnabled = true
                        }
                    } catch (e: Exception) {
                        imageProxy.close()
                        requireActivity().runOnUiThread {
                            b.progressIndicator.visibility = View.GONE
                            b.fabCapture.isEnabled = true
                            showSnack("Capture failed: ${e.message}", true)
                        }
                    }
                }

                override fun onError(e: ImageCaptureException) {
                    requireActivity().runOnUiThread {
                        b.progressIndicator.visibility = View.GONE
                        b.fabCapture.isEnabled = true
                        showSnack("Capture failed: ${e.message}", true)
                    }
                }
            })
    }

    private fun observeViewModel() {
        vm.isLoading.observe(viewLifecycleOwner) {
            b.progressIndicator.visibility = if (it) View.VISIBLE else View.GONE
            b.scanFrame.alpha = if (it) 0.4f else 1.0f
        }
        vm.logEvent.observe(viewLifecycleOwner) { event ->
            event ?: return@observe
            showSnack(event.message, event.isError)
            vm.clearEvent()

            // On successful food log navigate to History tab
            if (!event.isError) {
                requireActivity().findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                    com.gymforu.app.R.id.bottom_nav
                )?.selectedItemId = com.gymforu.app.R.id.historyFragment
            }
        }
    }

    private fun showSnack(msg: String, isError: Boolean = false) {
        val snack = Snackbar.make(b.root, msg,
            if (isError) Snackbar.LENGTH_LONG else Snackbar.LENGTH_SHORT)
        if (!isError) {
            snack.setBackgroundTint(android.graphics.Color.parseColor("#1B5E20"))
            snack.setTextColor(android.graphics.Color.WHITE)
        }
        snack.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        cameraExecutor.shutdown()
        _b = null
    }
}
