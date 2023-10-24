package cz.mendelu.pef.petstore.ui.screens.addpet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.RoundButton
import cz.mendelu.pef.petstore.ui.elements.TextInputField

@Destination
@Composable
fun AddPetScreen(
    navigator: DestinationsNavigator
) {
    BaseScreen(
        topBarText = "Add New Pet",
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        AddPetScreenContent(
            paddingValues = it
        )
    }

}

@Composable
fun AddPetScreenContent(
    paddingValues: PaddingValues
) {

    var petName by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("") }
    var photoUrl by rememberSaveable { mutableStateOf("") } //todo photourlS ARRAY
    var tag by rememberSaveable { mutableStateOf("") } //todo tagS ARRAY
    var status by rememberSaveable { mutableStateOf("") } // todo enumerate?


    Column (
        modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 8.dp)
    ) {
        TextInputField(
            value = petName,
            hint = "Pet Name",
            onValueChange = {
                petName = it
            }
        )

        TextInputField(
            value = category,
            hint = "Category Name",
            onValueChange = {
                category = it
            }
        )

        TextInputField(
            value = photoUrl,
            hint = "PhotoUrl",
            onValueChange = {
                photoUrl = it
            }
        )

        TextInputField(
            value = tag,
            hint = "Tag",
            onValueChange = {
                tag = it
            }
        )

        TextInputField(
            value = status,
            hint = "Status",
            onValueChange = {
                status = it
            }
        )
        RoundButton(text = "Add Pet", onClick = {
//            todo actions.addPet(Pet(petName, category, photoUrl, tag, status))
        })
    }
}
