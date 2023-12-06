
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import kotlin.random.Random

class ItemDetailModel
    // @constructor pro DI
    : ScreenModel{
    // viewModel

        fun getDescription(item: Int): String {
            return Random(420).nextInt().toString()
        }
}

class ItemDetailScreen(private val item: Int) : Screen {
    @Composable
    override fun Content() {

        val screenModel = rememberScreenModel { ItemDetailModel() }

        val navigator = LocalNavigator.currentOrThrow
        Scaffold(
            topBar = {
                Image(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.clickable {
                        navigator.pop()
                    })
            }
        ) {
            ItemDetail(
                item = item,
                description = screenModel.getDescription(item),
                modifier = Modifier.padding(2.dp))
        }

    }


    @OptIn(ExperimentalResourceApi::class)
    @Composable
    fun ItemDetail(
        item: Int,
        description: String,
        modifier: Modifier) {

        Column(
            modifier = modifier
        ) {
            Text(
                style = MaterialTheme.typography.h3,
                text = "Detail of item $item"
            )
            Spacer(Modifier.height(16.dp))
            Text(
                style = MaterialTheme.typography.subtitle1,
                text = description
            )
            Spacer(Modifier.height(16.dp))
            Image(
                painterResource("compose-multiplatform.xml"),
                contentDescription = "Compose Multiplatform icon"
            )
        }
    }

}