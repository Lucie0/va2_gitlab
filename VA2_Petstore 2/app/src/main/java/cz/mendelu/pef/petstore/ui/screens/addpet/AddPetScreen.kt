package cz.mendelu.pef.petstore.ui.screens.addpet

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.PlainTooltipBox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.petstore.R
import cz.mendelu.pef.petstore.model.Category
import cz.mendelu.pef.petstore.model.Pet
import cz.mendelu.pef.petstore.model.Tag
import cz.mendelu.pef.petstore.model.UIState
import cz.mendelu.pef.petstore.ui.elements.BaseScreen
import cz.mendelu.pef.petstore.ui.elements.PlaceholderScreenContent
import cz.mendelu.pef.petstore.ui.elements.RoundButton
import cz.mendelu.pef.petstore.ui.elements.TextInputField
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsErrors
import cz.mendelu.pef.petstore.ui.screens.listofpets.ListOfPetsVM

@Destination
@Composable
fun AddPetScreen(
    navigator: DestinationsNavigator
) {
    val viewModel = hiltViewModel<AddPetVM>()

    val uiState: MutableState<UIState<Nothing, ListOfPetsErrors>> = rememberSaveable {
        mutableStateOf(
            UIState()
        )
    }

    viewModel.addPetUIState.value.let {
        uiState.value = it
    }

    if (uiState.value.errors == null) {
        // zobrazuje se hned pri otevreni stranky
        Toast.makeText(LocalContext.current, "Pet was added", Toast.LENGTH_SHORT).show()
//        navigator.popBackStack() todo
    } else {

    }

    BaseScreen(
        topBarText = "Add New Pet",
        onBackClick = {
            navigator.popBackStack()
        },
        placeholderScreenContent = if (uiState.value.errors != null) {
            PlaceholderScreenContent(
                image = null,
                text = stringResource(uiState.value.errors!!.communicationError)
            )
        } else null,
        actions = {
            PlainTooltipBox(
                tooltip = { Text("Delete") },
            ) {
                IconButton(onClick = {
                    viewModel.deletePet()
                }) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_delete_24),
                        contentDescription = null,
                    )
                }

            }
    ) {
        AddPetScreenContent(
            paddingValues = it,
            uiState = uiState.value,
            actions = viewModel
        )
    }

}

@Composable
fun AddPetScreenContent(
    paddingValues: PaddingValues,
    uiState: UIState<Nothing, ListOfPetsErrors>,
    actions: AddPetVM // todo interface PetActions
) {

    var petName by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("") }
    var photoUrl by rememberSaveable { mutableStateOf("") } //todo photourlS ARRAY
    var tag by rememberSaveable { mutableStateOf("") } //todo tagS ARRAY
    var status by rememberSaveable { mutableStateOf("") } // todo enumerate?


    Column(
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
            hint = "PhotoUrls",
            onValueChange = {
                photoUrl = it
            }
        )

        TextInputField(
            value = tag,
            hint = "Tags",
            onValueChange = {
                tag = it
            }
        )

        TextInputField(
            value = status,
            hint = "Status",
            readOnly = true,
            onValueChange = {
                status = it
            }
        )

        Row {
            Button(
                shape = if (status == "available") ButtonDefaults.elevatedShape else ButtonDefaults.elevatedShape,
                onClick = {
                    status = "available"
                }
            ) {
                Text("Available")
            }

            Spacer(modifier = Modifier.padding(8.dp))

            Button(
                shape = if (status == "pending") ButtonDefaults.elevatedShape else ButtonDefaults.outlinedShape,
                onClick = {
                    status = "pending"
                }
            ) {
                Text("Pending")
            }

            Spacer(modifier = Modifier.padding(8.dp))

            Button(
                shape = if (status == "sold") ButtonDefaults.elevatedShape else ButtonDefaults.outlinedShape,
                onClick = {
                    status = "sold"
                }
            ) {
                Text("Sold")

            }
        }
        RoundButton(text = "Add Pet", onClick = {
//            todo actions.addPet(Pet(petName, category, photoUrl, tag, status))
            actions.addPet(
                Pet(
                    id = 0,
                    category = Category(0, category),
                    name = petName,
                    photoUrls = listOf(photoUrl),
                    tags = listOf(Tag(0, tag)),
                    status = status
                )
            )
        }
        )
    }
}
