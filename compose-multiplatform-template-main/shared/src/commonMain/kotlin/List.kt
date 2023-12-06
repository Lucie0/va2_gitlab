import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow


object ItemListScreen: Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        ItemList(onItemClicked = {
            navigator.push(ItemDetailScreen(it))
        })
    }

    @Composable
    fun ItemList(onItemClicked: (Int) -> Unit) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            repeat(10) {
                Box(
                    modifier = Modifier.padding(4.dp).border(BorderStroke(2.dp, Color.Blue))
                        .padding(4.dp)
                ) {
                    Text(
                        modifier = Modifier.clickable { onItemClicked(it) },
                        fontSize = 30.sp,
                        text = "Item $it"
                    )
                }
            }
        }
    }


}