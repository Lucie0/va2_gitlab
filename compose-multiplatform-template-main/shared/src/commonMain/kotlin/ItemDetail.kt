import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen


class ItemDetailScreen(private val item: Int) : Screen {
    @Composable
    override fun Content() {
        ItemDetail(item = item)
    }

    @Composable
    fun ItemDetail(item: Int) {
        Text(
            style = MaterialTheme.typography.h1,
            text = "Detail of item $item"
        )
    }


}