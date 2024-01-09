package cz.mendelu.pef.thoughtsreader.ui.screens

import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesScreenUIState

sealed class MapScreenUIState {
    object Init: MapScreenUIState()
    object Default: MapScreenUIState()
    object Success: MapScreenUIState()
}
