package cz.mendelu.pef.petstore.ui.screens.login

data class LoginErrors(
    val communicationError: Int? = null,
    val usernameError: Int? = null,
    val passwordError: Int? = null,
)
