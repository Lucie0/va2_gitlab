package cz.mendelu.pef.petstore

import androidx.activity.compose.setContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import cz.mendelu.pef.petstore.ui.activities.MainActivity
import cz.mendelu.pef.petstore.ui.navigation.MainNavHost
import cz.mendelu.pef.petstore.ui.screens.listofpets.RouteListOfPets
import cz.mendelu.pef.petstore.ui.screens.listofpets.TestTagListOfPetsScreenLazyList
import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginButton
import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputEmail
import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputEmailError
import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputPassword
import cz.mendelu.pef.petstore.ui.screens.login.TestTagLoginInputPasswordError
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class UITestsLogin {
    // MARK: setup
    private lateinit var navController: NavHostController

    // this -- instance testu
    // order -- poradi, ve kterem ma provadet testy
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    // mame jen jednu activitu v ramci appky
    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp(){
        // DI
        hiltRule.inject()
    }

    // END setup

    @Test
    fun test_is_displayed_and_perform_text_input(){
        // loginScreen zobrazena
        launchLoginScreen()

        // interakce se screenou
        with(composeRule) {
            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")
            Thread.sleep(1000) // NENI NUTNE, jen for better visibility -- v projektu NUTNOST, na konci testu
//            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginInputPassword).performTextInput("abcdefg1")
//            Thread.sleep(1000)
//            onNodeWithTag(TestTagLoginButton).assertIsDisplayed()
//            onNodeWithTag(TestTagLoginButton).performClick()
//            Thread.sleep(2000)

        }
    }

    @Test
    fun test_input_invalid_email_and_display_error_msg(){
        // loginScreen zobrazena
        launchLoginScreen()

        // interakce se screenou
        with(composeRule) {
            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputEmail).performTextInput("testemail.com")

            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputPassword).performTextInput("abcdefg1")

            onNodeWithTag(TestTagLoginButton).assertIsDisplayed()
            onNodeWithTag(TestTagLoginButton).performClick()

            onNodeWithTag(TestTagLoginInputEmailError).assertIsDisplayed()

            Thread.sleep(1000)
        }
    }

    @Test
    fun test_input_invalid_password_and_display_error_msg(){
        // loginScreen zobrazena
        launchLoginScreen()

        // interakce se screenou
        with(composeRule) {
            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")

            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputPassword).performTextInput("abcdefg")

            onNodeWithTag(TestTagLoginButton).assertIsDisplayed()
            onNodeWithTag(TestTagLoginButton).performClick()

            onNodeWithTag(TestTagLoginInputPasswordError).assertIsDisplayed()

            Thread.sleep(1000)
        }
    }

    @Test
    fun test_valid_credentials_will_navigate_next(){
        // loginScreen zobrazena
        launchLoginScreen()

        // interakce se screenou
        with(composeRule) {
            onNodeWithTag(TestTagLoginInputEmail).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputEmail).performTextInput("test@email.com")

            onNodeWithTag(TestTagLoginInputPassword).assertIsDisplayed()
            onNodeWithTag(TestTagLoginInputPassword).performTextInput("abcdefg1")

            Thread.sleep(1000)

            onNodeWithTag(TestTagLoginButton).assertIsDisplayed()
            onNodeWithTag(TestTagLoginButton).performClick()

            waitForIdle() // cekani, ze se ma neco stat -- kvuli navigaci
            val route = navController.currentBackStackEntry?.destination?.route // routeListofpetsScreen

            assertTrue(route == RouteListOfPets)
//            onNodeWithTag(TestTagListOfPetsScreenLazyList).assertIsDisplayed()

            Thread.sleep(1000)
        }
    }

    @OptIn(ExperimentalAnimationApi::class)
    private fun launchLoginScreen(){
        // pristup k MainActivity
        composeRule.activity.setContent {
            MaterialTheme {
                // inicializace NavControlleru
                navController = rememberNavController()
                // showLogin -- protoze se pohybujeme na loginScreen
                MainNavHost(showLogin = { true }, navController = navController)
            }
        }
    }

}