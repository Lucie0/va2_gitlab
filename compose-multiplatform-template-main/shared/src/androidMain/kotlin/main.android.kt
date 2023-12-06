import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen

actual fun getPlatformName(): String = "Android"

@Composable fun MainView() = App()
actual fun getHomeScreen(): Screen = ItemListScreen