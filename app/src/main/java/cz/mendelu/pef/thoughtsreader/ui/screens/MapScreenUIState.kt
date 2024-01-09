package cz.mendelu.pef.thoughtsreader.ui.screens

sealed class MapScreenUIState {
    object Default: MapScreenUIState()
    object Success: MapScreenUIState()
}
