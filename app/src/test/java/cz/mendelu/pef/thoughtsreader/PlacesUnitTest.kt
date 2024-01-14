package cz.mendelu.pef.thoughtsreader

import cz.mendelu.pef.thoughtsreader.communication.RemoteRepositoryImpl
import cz.mendelu.pef.thoughtsreader.mock.ServerMock
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesScreenVM
import org.junit.Assert
import org.junit.Test


class PlacesUnitTest {
    lateinit var api: ServerMock
    lateinit var remoteRepository: RemoteRepositoryImpl
    lateinit var viewModel: PlacesScreenVM

    @Test
    fun adding_to_list(){
        api = ServerMock
        remoteRepository = RemoteRepositoryImpl(api)
        viewModel = PlacesScreenVM(remoteRepository)

        val initSize = viewModel.types.value.size
        viewModel.addTypeToList("Test")
        Assert.assertEquals(initSize+1, viewModel.types.value.size)
    }

    @Test
    fun removing_to_list() {
        api = ServerMock
        remoteRepository = RemoteRepositoryImpl(api)
        viewModel = PlacesScreenVM(remoteRepository)

        viewModel.addTypeToList("Test")
        viewModel.addTypeToList("Test1")
        val initSize = viewModel.types.value.size
        viewModel.removeTypeFromList("Test")
        Assert.assertEquals(initSize-1, viewModel.types.value.size)
    }
}