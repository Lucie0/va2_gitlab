package cz.mendelu.pef.compose.arapp.activities

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.whenCreated
import com.google.ar.core.*
import com.google.ar.sceneform.AnchorNode
import com.google.ar.sceneform.FrameTime
import com.google.ar.sceneform.Node
import com.google.ar.sceneform.Scene
import com.google.ar.sceneform.math.Vector3
import com.google.ar.sceneform.rendering.ModelRenderable
import com.google.ar.sceneform.rendering.Renderable
import com.google.ar.sceneform.ux.BaseArFragment
import com.google.ar.sceneform.ux.TransformableNode
import com.gorisse.thomas.sceneform.scene.await
import cz.mendelu.pef.compose.arapp.R
import cz.mendelu.pef.compose.arapp.ar.ARMainFragment
import cz.mendelu.pef.compose.arapp.databinding.ActivityAractivityBinding
import cz.mendelu.pef.compose.arapp.utils.ARUtils
import kotlinx.coroutines.launch

class ARActivity : AppCompatActivity(), Scene.OnUpdateListener,
    BaseArFragment.OnTapArPlaneListener {

    // trida, ktera obsahuje vsechny odkazy na vsechan View
    private lateinit var binding: ActivityAractivityBinding

    private lateinit var arFragment: ARMainFragment
    private var model: Renderable? = null
    //hlavni kotva ve scene
    private var mainAnchor: Anchor? = null

    // metoda onCreate je prvni volana fce
    override fun onCreate(savedInstanceState: Bundle?) {
        // inicializce UI
        super.onCreate(savedInstanceState)
        binding = ActivityAractivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // rucne vytvoreny fragment
        arFragment = ARMainFragment()
        // poslani do layoutu, aby byl inicializovan
        supportFragmentManager.commit {
        // do obalky poslat arFragment
            add(R.id.containerFragment, arFragment)
        }

        // listenery
        arFragment.setOnTapPlaneListener(this)
        arFragment.setOnSceneChangeListener(this)

        lifecycleScope.launchWhenCreated {
            loadModel("models/halloween.glb") // soubor v assets/models/halloween.glb
        }

    }

    private suspend fun loadModel(path: String){
        model = ModelRenderable.builder()
            .setSource(this, Uri.parse(path)) // dava zdroj, posleme nazev souboru, modelu
            .setIsFilamentGltf(true) // GLTF soubory
            .await() // nacist na pozadi
    }

    override fun onUpdate(frameTime: FrameTime?) {
        // provola se, kdy se objevi nova scena (novy frame)
        val frame = arFragment.getFrame()
        frame?.let {
            // vzdalenost kamery a objektu
            val camera = frame.camera
            // omezili jsme objekt na jeden -- po znovutapnuti se objekt premisti?
            if (camera.trackingState == TrackingState.TRACKING && mainAnchor != null){
                val cameraPose = camera.displayOrientedPose
                val objectPose = mainAnchor!!.pose
                // zjisteni vzdalenosti objektu a kamery
                val distance = ARUtils.getDistanceToObject(objectPose, cameraPose)
                Toast.makeText(this, distance.toString(), Toast.LENGTH_SHORT).show()
            }
        }

    }

    override fun onTapPlane(hitResult: HitResult?, plane: Plane?, motionEvent: MotionEvent?) {
        // hitResult spocita promitnuti tapnuti na obrazovku do reality
        if (model == null) {
            return
        }

        val node = createNode(hitResult, true, model!!)
        node?.let {
            arFragment.addModel(node)
        }
    }

    private fun createNode(hitResult: HitResult?, animate: Boolean, modelRenderable: Renderable) : AnchorNode? {
        // animate -- animace modelu
        // potreba umisti na kotvu ve scene

        hitResult?.let {
            // vytvori anchor -- kotva
            mainAnchor = hitResult.createAnchor()
            // obalka pro modely
            val anchorNode = AnchorNode(mainAnchor)
            //  transformationSystem -- zjisteni, jak je scena natocena
            val transformableNode = TransformableNode(arFragment.getTransformationSystem())
            //skalovani objektu
            transformableNode.localScale = Vector3(5.0f,5.0f,5.0f)

            // nastaveni modelu
            transformableNode.renderable = modelRenderable
            // setCulling -- kdyz se hybe s telefonem a model je na kraji obrazovky, tak ho skryje, neni videt
            transformableNode.renderableInstance.setCulling(false)
            // animace
            transformableNode.renderableInstance.animate(animate)

            anchorNode.addChild(transformableNode)

            return anchorNode
        }
        return null
    }
}