package cz.mendelu.pef.examtemplate2023

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ramcosta.composedestinations.DestinationsNavHost
import cz.mendelu.pef.examtemplate2023.ui.screens.NavGraphs
import cz.mendelu.pef.examtemplate2023.ui.theme.ExamTemplate2023Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExamTemplate2023Theme {
                // TODO Navigation
                DestinationsNavHost(navGraph = NavGraphs.root)
            }
        }
    }
}

//ThoughtsReaderTheme {
//    DestinationsNavHost(navGraph = NavGraphs.root)
//}

//@RootNavGraph(start = true)
//@Destination(start = true)
//@Composable

