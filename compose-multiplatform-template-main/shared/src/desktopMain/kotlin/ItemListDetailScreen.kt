import ItemListScreen.ItemList
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen

class ItemListDetailScreen() : Screen{
    @Composable
    override fun Content() {
        var selectedItem by remember { mutableStateOf<Int?>(null) }
        val detailModel = rememberScreenModel { ItemDetailModel() }

        Row {
            ItemList(
                onItemClicked = {
                    selectedItem = it
                }
            )
            selectedItem?.let {
                ItemDetail(
                    item = it,
                    description = "",
                    modifier = Modifier.padding(32.dp)
                )
            }
        }
    }
}