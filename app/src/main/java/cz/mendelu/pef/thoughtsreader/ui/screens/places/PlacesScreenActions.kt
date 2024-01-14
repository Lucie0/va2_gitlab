package cz.mendelu.pef.thoughtsreader.ui.screens.places

interface PlacesScreenActions {

//    public fun removeDashesFromText(text: String): String

    public fun getListOfTypesIsNotEmpty(): Boolean

    public fun addTypeToList(text: String)
    public fun removeTypeFromList(text: String)

    public fun getTypesInArrayList(): ArrayList<String>
    public fun emptyList()

}