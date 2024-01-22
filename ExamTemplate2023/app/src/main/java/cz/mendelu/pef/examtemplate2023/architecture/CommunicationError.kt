package cz.mendelu.pef.examtemplate2023.architecture

data class CommunicationError(
    val code: Int,
    var message: String?,
    var secondaryMessage: String? = null)