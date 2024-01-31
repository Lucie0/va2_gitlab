package cz.mendelu.pef.thoughtsreader

import cz.mendelu.pef.thoughtsreader.mock.ServerMock
import cz.mendelu.pef.thoughtsreader.ui.screens.places.PlacesScreenVM
import org.junit.Assert
import org.junit.Test
import javax.inject.Inject
import javax.inject.Named


class PlacesUnitTest {
    lateinit var api: ServerMock

//    lateinit var remoteRepository: FakeRemoteRepository
    @Inject
    @Named("test_repository")
    lateinit var viewModel: PlacesScreenVM

    @Test
    fun adding_to_list(){
        api = ServerMock
//        remoteRepository = FakeRemoteRepository()
//        remoteRepository.fakeNetworkError = true

//        viewModel = PlacesScreenVM()

        val initSize = viewModel.types.value.size
        viewModel.addTypeToList("Test")
        Assert.assertEquals(initSize+1, viewModel.types.value.size)
    }

//    @Test
//    fun removing_to_list() {
//        api = ServerMock
//        remoteRepository = RemoteRepositoryImpl(api)
//        viewModel = PlacesScreenVM(remoteRepository)
//
//        viewModel.addTypeToList("Test")
//        viewModel.addTypeToList("Test1")
//        val initSize = viewModel.types.value.size
//        viewModel.removeTypeFromList("Test")
//        Assert.assertEquals(initSize-1, viewModel.types.value.size)
//    }

//    @Test
//    fun adding_to_list(){
//        remoteRepository = FakeRemoteRepository()
////        remoteRepository.fakeNetworkError = true
//
//        viewModel = PlacesScreenVM(remoteRepository)
//
//        val initSize = viewModel.types.value.size
//        viewModel.addTypeToList("Test")
//        Assert.assertEquals(initSize+1, viewModel.types.value.size)
//    }
}