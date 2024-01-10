package cz.mendelu.pef.thoughtsreader.vision

// smazano 29 importy

import android.content.Intent
import android.os.Build.VERSION_CODES
import android.os.Bundle
import android.util.Log
import android.widget.CompoundButton
import android.widget.LinearLayout
import android.widget.Toast
import android.widget.ToggleButton
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.Camera
import androidx.camera.core.CameraInfoUnavailableException
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.common.annotation.KeepName
import com.google.mlkit.common.MlKitException
import com.google.mlkit.vision.label.ImageLabel
import com.google.mlkit.vision.label.defaults.ImageLabelerOptions
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.MainActivity
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.Label
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.CannotRecognizeObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.InputObjectScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.MainScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.screens.destinations.ObjectIdentifiedScreenDestination

/** Live preview demo app for ML Kit APIs using CameraX. */
@KeepName
@RequiresApi(VERSION_CODES.LOLLIPOP)
class CameraXLivePreviewActivity(
//    val navigator: DestinationsNavigator
) :
// interface step 32
    AppCompatActivity(), OnImageFoundListener, CompoundButton.OnCheckedChangeListener {
    // smazano dedeni 17
//    val navigator: DestinationsNavigator
//        get() {
//           return navigator
//        }

    private var previewView: PreviewView? = null
    private var graphicOverlay: GraphicOverlay? = null

//    private var button: ToggleButton

    private var cameraProvider: ProcessCameraProvider? = null
    private var camera: Camera? = null
    private var previewUseCase: Preview? = null
    private var analysisUseCase: ImageAnalysis? = null
    private var imageProcessor: VisionImageProcessor? = null
    private var needUpdateGraphicOverlayImageSourceInfo = false
    // smazano 38
    private var lensFacing = CameraSelector.LENS_FACING_BACK
    private var cameraSelector: CameraSelector? = null


//    fun checkCameraPermissions(context: Context?) {
//        if (ContextCompat.checkSelfPermission(context!!, Manifest.permission.C)
//            != PackageManager.PERMISSION_GRANTED
//        ) {
//            // Permission is not granted
//            Log.d("checkCameraPermissions", "No Camera Permissions")
//            ActivityCompat.requestPermissions(
//                context as Activity?, arrayOf<String>(Manifest.permission.),
//                100
//            )
//        }
//    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        // smazano 37

        cameraSelector = CameraSelector.Builder().requireLensFacing(lensFacing).build()
        setContentView(R.layout.activity_vision_camerax_live_preview)
        //screen z camery
        previewView = findViewById(R.id.preview_view)
        //button
        var lin = (findViewById<LinearLayout>(R.id.control))//.findViewWithTag(R.id.facing_switch)
        var btn = lin.findViewWithTag<ToggleButton>("toggle")//R.id.facing_switch)
        println("*** $btn")

        btn.setOnClickListener {
            var intent = Intent(applicationContext, MainActivity::class.java)
//                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                .putExtra("key", "value")

//                applicationContext
//                .startActivity(Intent(baseContext, MainActivity::class.java)
//                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
//                    .putExtra("key", "value")
//                )
            setResult(RESULT_OK, intent)
            finish()
//            navigator.navigate(InputObjectScreenDestination)
        }

//        button = findViewById(android.R.id.switch_widget)
//        button.setOnClickListener {
//            navigator.navigate(MainScreenDestination)
//        }

        if (previewView == null) {
            Log.d(TAG, "previewView is null")
        }
        graphicOverlay = findViewById(R.id.graphic_overlay)
        if (graphicOverlay == null) {
            Log.d(TAG, "graphicOverlay is null")
        }

        //smazano spinner options 10

        // smazano switch 10


        // VM
        ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(application))
            .get(CameraXViewModel::class.java)
            .processCameraProvider
            .observe(
                this,
                Observer { provider: ProcessCameraProvider? ->
                    cameraProvider = provider
                    bindAllCameraUseCases()
                }
            )
        //smazano settings 10
    }

    // smazano 16

    public override fun onResume() {
        super.onResume()
        bindAllCameraUseCases()
    }

    override fun onPause() {
        super.onPause()

        imageProcessor?.run { this.stop() }
    }

    public override fun onDestroy() {
        super.onDestroy()
        imageProcessor?.run { this.stop() }
    }

    private fun bindAllCameraUseCases() {
        if (cameraProvider != null) {
            // As required by CameraX API, unbinds all use cases before trying to re-bind any of them.
            cameraProvider!!.unbindAll()
            bindPreviewUseCase()
            bindAnalysisUseCase()
        }
    }

    // Preview Camery
    private fun bindPreviewUseCase() {
        // smazano 18

        if (cameraProvider == null) {
            return
        }
        if (previewUseCase != null) {
            cameraProvider!!.unbind(previewUseCase)
        }

        val builder = Preview.Builder()
        // smazano 19
        previewUseCase = builder.build()
        previewUseCase!!.setSurfaceProvider(previewView!!.getSurfaceProvider())
        camera =
            cameraProvider!!.bindToLifecycle(/* lifecycleOwner= */ this, cameraSelector!!, previewUseCase)
    }


    private fun bindAnalysisUseCase() {
        if (cameraProvider == null) {
            return
        }
        if (analysisUseCase != null) {
            cameraProvider!!.unbind(analysisUseCase)
        }
        if (imageProcessor != null) {
            imageProcessor!!.stop()
        }
//        imageProcessor =
            imageProcessor = LabelDetectorProcessor(this, this, ImageLabelerOptions.DEFAULT_OPTIONS)
                    // smazano okolni cases, protoze potrebuju jen text recognition
            // step 34 this
//                        TextRecognitionProcessor(this, this, TextRecognizerOptions.Builder().build())


        val builder = ImageAnalysis.Builder()

        // smazano 28

        analysisUseCase = builder.build()

        needUpdateGraphicOverlayImageSourceInfo = true

        analysisUseCase?.setAnalyzer(
            // imageProcessor.processImageProxy will use another thread to run the detection underneath,
            // thus we can just runs the analyzer itself on main thread.
            ContextCompat.getMainExecutor(this),
            ImageAnalysis.Analyzer { imageProxy: ImageProxy ->
                if (needUpdateGraphicOverlayImageSourceInfo) {
                    val isImageFlipped = lensFacing == CameraSelector.LENS_FACING_FRONT
                    val rotationDegrees = imageProxy.imageInfo.rotationDegrees
                    if (rotationDegrees == 0 || rotationDegrees == 180) {
                        graphicOverlay!!.setImageSourceInfo(imageProxy.width, imageProxy.height, isImageFlipped)
                    } else {
                        graphicOverlay!!.setImageSourceInfo(imageProxy.height, imageProxy.width, isImageFlipped)
                    }
                    needUpdateGraphicOverlayImageSourceInfo = false
                }
                try {
                    imageProcessor!!.processImageProxy(imageProxy, graphicOverlay)
                } catch (e: MlKitException) {
                    Log.e(TAG, "Failed to process image. Error: " + e.localizedMessage)
                    Toast.makeText(applicationContext, e.localizedMessage, Toast.LENGTH_SHORT).show()
                }
            }
        )
        cameraProvider!!.bindToLifecycle(/* lifecycleOwner= */ this, cameraSelector!!, analysisUseCase)
    }

    override fun onCheckedChanged(buttonView: CompoundButton, isChecked: Boolean) {
        if (cameraProvider == null) {
            return
        }
        val newLensFacing =
            if (lensFacing == CameraSelector.LENS_FACING_FRONT) {
                CameraSelector.LENS_FACING_BACK
            } else {
                CameraSelector.LENS_FACING_FRONT
            }
        val newCameraSelector = CameraSelector.Builder().requireLensFacing(newLensFacing).build()
        try {
            if (cameraProvider!!.hasCamera(newCameraSelector)) {
                Log.d(TAG, "Set facing to " + newLensFacing)
                lensFacing = newLensFacing
                cameraSelector = newCameraSelector
                bindAllCameraUseCases()
                return
            }
        } catch (e: CameraInfoUnavailableException) {
            // Falls through
        }
        Toast.makeText(
            applicationContext,
            "This device does not have lens with facing: $newLensFacing",
            Toast.LENGTH_SHORT
        )
            .show()
    }

    companion object {
        private const val TAG = "CameraXLivePreview"
        //smazat 36
    }

//    override fun imageFound(text: Text) {
//        //step 35
//        text.textBlocks.forEach {
//            if (it.text.contains("kotlin")) {
//                // stopnuti framovani
//                onPause()
//                Toast.makeText(this, "Vyhodit studenta", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }

    override fun imageFound(labels: List<ImageLabel>) {
        graphicOverlay?.add(LabelGraphic(graphicOverlay!!, labels))
        println("SUCCESS!!!")
        for (l in labels) {
            println(l.text)
        }

        // todo add navigation to objectIdentified

        // toto funguje, ale hned se prebikne a zobrazi se mainScreen
//        applicationContext.startActivity(Intent(applicationContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))


//        navigator.navigate(
//            ObjectIdentifiedScreenDestination(
//                arrayListOf(
////                    Label(labels[0].index, labels[0].text)
//                    Label(0, "text")
//                )
//            )
//        )
    }

    override fun onFailure(exception: Exception) {
//        navigator.navigate(CannotRecognizeObjectScreenDestination(exception))
    }


}