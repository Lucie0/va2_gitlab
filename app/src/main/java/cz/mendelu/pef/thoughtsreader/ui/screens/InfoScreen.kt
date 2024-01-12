package cz.mendelu.pef.thoughtsreader.ui.screens

import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.BuildConfig
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.theme.getBackgroundColor

@Destination
@Composable
fun InfoScreen(
    navigator: DestinationsNavigator
) {

    BaseScreen(
        topBarText = "Info",
        onBackClick = {
            navigator.popBackStack()
        }
    )  {
        InfoScreenContent(
            navigator = navigator
        )
    }

}

@Composable
fun InfoScreenContent(
    navigator: DestinationsNavigator
) {
    ListItem(
        headlineContent = { Text(stringResource(R.string.I_version)) },
        supportingContent = { Text(BuildConfig.VERSION_NAME) },
        colors = ListItemDefaults.colors(getBackgroundColor())
    )
//    Divider()

}
