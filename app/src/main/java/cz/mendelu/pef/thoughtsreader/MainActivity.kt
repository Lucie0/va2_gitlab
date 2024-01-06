package cz.mendelu.pef.thoughtsreader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ramcosta.composedestinations.DestinationsNavHost
import cz.mendelu.pef.thoughtsreader.ui.screens.NavGraphs
import cz.mendelu.pef.thoughtsreader.ui.theme.ThoughtsReaderTheme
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

