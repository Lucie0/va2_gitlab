package cz.mendelu.pef.thoughtsreader.ui.screens.objectIden

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import cz.mendelu.pef.thoughtsreader.MainActivity
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.UIState
import cz.mendelu.pef.thoughtsreader.ui.destinations.PlacesScreenDestination
import cz.mendelu.pef.thoughtsreader.ui.elements.BaseScreen
import cz.mendelu.pef.thoughtsreader.ui.elements.OrangeButton
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesErrors
import cz.mendelu.pef.thoughtsreader.ui.theme.basicMargin
import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor
import cz.mendelu.pef.thoughtsreader.ui.theme.halfMargin
import cz.mendelu.pef.thoughtsreader.vision.CameraXLivePreviewActivity

//const val TestTagTextOI = "testTagTextOI"
//const val TestTagTextOIBeforeCamera = "testTagTextOIBeforeCamera"

@OptIn(ExperimentalPermissionsApi::class)
@Destination
@Composable
fun ObjectIdentifiedScreen(
//    labels: ArrayList<Label>,
    navigator: DestinationsNavigator
) {

    val viewModel = hiltViewModel<ObjectIdentifiedScreenVM>()
    val uiState: MutableState<UIState<String, PlacesErrors>> = rememberSaveable { mutableStateOf(
        UIState()
    ) }

    viewModel.uiState.value.let {
        uiState.value = it
    }

//    // CAMERA
////    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)
//
//    val launcher = rememberLauncherForActivityResult(
//        ActivityResultContracts.RequestPermission()
//    ) { isGranted ->
//        if (isGranted) {
//            // Open camera
//        } else {
//            // Show dialog
//        }
//    }
//    // END CAMERA

    BaseScreen(
        topBarText = stringResource(R.string.OId_title),
        onBackClick = {
            navigator.popBackStack()
        }
    ) {
        ObjectIdentifiedScreenContent(
            paddingValues = PaddingValues(basicMargin()),
            labels = viewModel.parseLabelsFromCamera(uiState.value.data ?: ""),
            label = uiState.value.data,
            navigator = navigator,
            actions = viewModel
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ObjectIdentifiedScreenContent(
    paddingValues: PaddingValues,
    labels: ArrayList<String>,
    label: String?,
    navigator: DestinationsNavigator,
    actions: ObjectIdentifiedScreenVM
) {

    val contextA = LocalContext.current as MainActivity
//    Column(
//        modifier = Modifier.padding(paddingValues)
//    ) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // CAMERA
        val context = LocalContext.current

        val permission = android.Manifest.permission.CAMERA
        val launcher = rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) {
                // Open camera
            } else {
                // Show dialog
            }
        }
        // CAMERA

        if ((label == null) or (label == "")) {
            Text(
                stringResource(R.string.OId_to_identification_click_on_button),
                style = MaterialTheme.typography.titleMedium,
//                modifier = Modifier.testTag(TestTagTextOI)
            )

            Spacer(modifier = Modifier.padding(basicMargin()))

            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment =  Alignment.CenterHorizontally
            ) {
                // tlacitko Camera
                OrangeButton(text = stringResource(R.string.OId_capture_an_object)) {

                    if (checkAndRequestCameraPermission(context, permission, launcher)) {
                        // navigace do kamery
                        contextA.startActivityForResult(
                            Intent(
                                context,
                                CameraXLivePreviewActivity::class.java
                            ), 200
                        )
                    }

                }
            }
        } else {
//            Text(text = label ?: "CHYBA")

            //label "Objekt identifikován jako"
            Text(
                text = stringResource(
                    R.string.OId_object_identified_in_more_categories,
                    labels.size
                ),
                style = MaterialTheme.typography.titleMedium,
//                modifier = Modifier.testTag(TestTagTextOIBeforeCamera)
            )

            // dropdown
            var expanded by remember { mutableStateOf(false) }
            var selectedOptionText by remember { mutableStateOf("") }
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment =  Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.padding(halfMargin()))

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = {
                        expanded = !expanded
                    }
                ) {
                    TextField(
                        readOnly = true,
                        value = selectedOptionText,
                        placeholder = { Text(stringResource(R.string.OId_choose_category)) },
                        onValueChange = { },
                        label = { Text(stringResource(R.string.OId_category)) },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = expanded,
                            )
                        },
                        colors = ExposedDropdownMenuDefaults.textFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                            unfocusedIndicatorColor = getTintColor(),
                            focusedIndicatorColor = basicTextColor(),
                            focusedLabelColor = getTintColor(),
                            unfocusedLabelColor = basicTextColor(),
                            focusedTrailingIconColor = basicTextColor(),
                            unfocusedTrailingIconColor = basicTextColor(),
                        ),
                        modifier = Modifier.menuAnchor(),
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        },
                    ) {
                        labels?.forEach { opt ->
                            DropdownMenuItem(
                                text = {
                                    Text(text = opt ?: "no name")
                                },
                                onClick = {
                                    selectedOptionText = opt ?: "no name"
                                    expanded = false
                                },
                                colors = MenuDefaults.itemColors(getTintColor()) // barva options
                            )
                        }
                    }
                }

                // end DROPDOWN

                Spacer(modifier = Modifier.padding(basicMargin()))

                // tlacitko Pokracovat
                OrangeButton(
                    text = stringResource(id = R.string.BTN_continue),
                    enabled = selectedOptionText != ""
                ) {
                    // predavat //ne arraylist nebo\\ jen jednu polozku, kterou si uivate vybere?
                    navigator.navigate(PlacesScreenDestination(label = selectedOptionText))
                }

                // tlacitko Zkusit znovu
                OrangeButton(
                    text = stringResource(R.string.OId_capture_again),
                    icon = Icons.Rounded.RestartAlt
                ) {
                    // navigace do kamery
                    contextA.startActivityForResult(
                        Intent(
                            context,
                            CameraXLivePreviewActivity::class.java
                        ), 200
                    )
                }
            }
        }
    }
}

fun checkAndRequestCameraPermission(
    context: Context,
    permission: String,
    launcher: ManagedActivityResultLauncher<String, Boolean>,
) : Boolean {
    val permissionCheckResult = ContextCompat.checkSelfPermission(context, permission)
    return if (permissionCheckResult == PackageManager.PERMISSION_GRANTED) {
        // Open camera because permission is already granted
        true
    } else {
        // Request a permission
        launcher.launch(permission)
        false
    }
}