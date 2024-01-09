package cz.mendelu.pef.thoughtsreader.ui.screens.places

sealed class PlacesScreenUIState {
    object Init: PlacesScreenUIState()
    object Default: PlacesScreenUIState()
    object Success: PlacesScreenUIState()
}
