package cz.mendelu.pef.thoughtsreader

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.ramcosta.composedestinations.DestinationsNavHost
import cz.mendelu.pef.thoughtsreader.ui.screens.NavGraphs
import cz.mendelu.pef.thoughtsreader.ui.theme.ThoughtsReaderTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainActivityVM by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ThoughtsReaderTheme {
                DestinationsNavHost(navGraph = NavGraphs.root)
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
//        if (requestCode === request_Code) {
            if (resultCode == RESULT_OK) {
                val returnedResult = data?.getStringExtra("key")
                println(data)
                println()
                // OR
                // String returnedResult = data.getDataString();
                println("*** $returnedResult")
                if (returnedResult != null) {
                    viewModel.setLabels(returnedResult)
                }
            }
//        }
    }
}

