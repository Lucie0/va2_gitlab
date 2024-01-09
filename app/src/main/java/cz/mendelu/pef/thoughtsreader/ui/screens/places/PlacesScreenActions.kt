package cz.mendelu.pef.thoughtsreader.ui.screens.places

import cz.mendelu.pef.thoughtsreader.model.MyResponse

interface PlacesScreenActions {

    fun removeDashesFromText(text: String): String

    fun getListOfTypesIsNotEmpty(): Boolean

    fun addTypeToList(text: String)
    fun removeTypeFromList(text: String)

    fun getTypesInArrayList(): ArrayList<String>
    fun emptyList()

}