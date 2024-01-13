package cz.mendelu.pef.thoughtsreader

//import cz.mendelu.pef.petstore.ui.activities.MainActivity
//import cz.mendelu.pef.petstore.ui.navigation.MainNavHost
//import cz.mendelu.pef.petstore.ui.screens.listofpets.RouteListOfPets
//import cz.mendelu.pef.petstore.ui.screens.login.RouteLogin
//import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginButton
//import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputEmail
//import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputEmailError
//import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputPassword
//import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputPasswordError
import androidx.activity.compose.setContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ramcosta.composedestinations.DestinationsNavHost
import cz.mendelu.pef.thoughtsreader.ui.screens.NavGraphs
import cz.mendelu.pef.thoughtsreader.ui.screens.TestTagImage
import cz.mendelu.pef.thoughtsreader.ui.theme.ThoughtsReaderTheme
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Rule
import org.junit.Test
import org.junit.runners.MethodSorters

@ExperimentalCoroutinesApi
@HiltAndroidTest
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class MainScreenTests {

    private lateinit var navController: NavHostController

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun test_is_displayed_buttons(){
        launchLoginScreenWithNavigation()

        with(composeRule) {
            onNodeWithTag(TestTagImage).assertIsDisplayed()

            waitForIdle()
        }
    }

    //  2 - HIGH
//    @Test
//    fun test_is_displayed_perform_text_input() {
//        launchLoginScreenWithNavigation()
//        with(composeRule) {
//            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")
//
//            waitForIdle()
//            Thread.sleep(1000)   // Just for better visibility
//        }
//    }

    //  3 - HIGH
//    @Test
//    fun test_input_valid_credentials_and_navigate_next() {
//        launchLoginScreenWithNavigation()
//        with(composeRule) {
//            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
//
//            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")
//            onNodeWithTag(TestTagLoginInputPassword).performTextInput("heslo123")
//
//            onNodeWithTag(TestTagLoginButton).performClick()
//            waitForIdle()
//
//            val route = navController.currentBackStackEntry?.destination?.route
//            Thread.sleep(1000)   // Just for better visibility
//            assertTrue(route == RouteListOfPets)
//        }
//    }

    //  4 - MEDIUM
//    @Test
//    fun test_input_invalid_credentials_and_stay_on_login() {
//        launchLoginScreenWithNavigation()
//        with(composeRule) {
//            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
//
//            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")
//            onNodeWithTag(TestTagLoginInputPassword).performTextInput("h")
//
//            onNodeWithTag(TestTagLoginButton).performClick()
//            waitForIdle()
//
//            val route = navController.currentBackStackEntry?.destination?.route
//            Thread.sleep(1000)   // Just for better visibility
//            assertTrue(route == RouteLogin)
//        }
//    }

    //  5 - HIGH
//    @Test
//    fun test_input_invalid_email_and_display_error() {
//        launchLoginScreenWithNavigation()
//        with(composeRule) {
//            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
//
//            onNodeWithTag(TestTagLoginInputEmail).performTextInput("invalidmail")
//            onNodeWithTag(TestTagLoginInputPassword).performTextInput("heslo123")
//
//            onNodeWithTag(TestTagLoginButton).performClick()
//            onNodeWithTag(TestTagLoginInputEmailError).assertIsDisplayed()
//        }
//    }

    //  6 - LOW
//    @Test
//    fun test_input_invalid_password_and_display_error() {
//        launchLoginScreenWithNavigation()
//        with(composeRule) {
//            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
//
//            onNodeWithTag(TestTagLoginInputEmail).performTextInput("valid@email.com")
//            onNodeWithTag(TestTagLoginInputPassword).performTextInput("a")
//
//            onNodeWithTag(TestTagLoginButton).performClick()
//            onNodeWithTag(TestTagLoginInputPasswordError).assertIsDisplayed()
//        }
//    }

    //  1 - HIGH
    @OptIn(ExperimentalAnimationApi::class)
    private fun launchLoginScreenWithNavigation() {
        composeRule.activity.setContent {
            ThoughtsReaderTheme {
                navController = rememberNavController()
                DestinationsNavHost(navGraph = NavGraphs.root)
//                MainNavHost(
//                    navController = navController,
//                    showLogin = { true },
//                )
            }
        }
    }
}