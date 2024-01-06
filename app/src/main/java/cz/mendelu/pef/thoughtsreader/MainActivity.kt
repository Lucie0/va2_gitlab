package cz.mendelu.pef.thoughtsreader

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.ramcosta.composedestinations.DestinationsNavHost
import cz.mendelu.pef.thoughtsreader.ui.screens.NavGraphs
import cz.mendelu.pef.thoughtsreader.ui.theme.ThoughtsReaderTheme
import cz.mendelu.pef.thoughtsreader.vision.CameraXLivePreviewActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ThoughtsReaderTheme {
                DestinationsNavHost(navGraph = NavGraphs.root)
            }
        }
    }
}

