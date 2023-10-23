package cz.mendelu.pef.petstore.ui.screens.listofpets

interface ListOfPetsActions {
    fun validPhotoUrl(photoUrls: List<String>): List<String>

    fun checkRefresh()

    fun clickOnDetailOfPet()
}