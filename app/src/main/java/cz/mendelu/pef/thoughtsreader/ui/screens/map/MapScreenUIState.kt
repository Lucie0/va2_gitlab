package cz.mendelu.pef.thoughtsreader.ui.screens.map

sealed class MapScreenUIState {
    object Init: MapScreenUIState()
    object Default: MapScreenUIState()
    object Success: MapScreenUIState()
}
