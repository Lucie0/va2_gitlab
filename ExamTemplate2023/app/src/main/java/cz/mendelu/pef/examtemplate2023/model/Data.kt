package cz.mendelu.pef.examtemplate2023.model

import cz.mendelu.pef.examtemplate2023.model.randomuser.RandomUser
import cz.mendelu.pef.examtemplate2023.ui.screens.InfoScreenErrors

data class Data(
    var agify: Agify?,
    var randomUser: RandomUser?,
    var nationalize: Nationalize?,
    var errors: InfoScreenErrors?
)