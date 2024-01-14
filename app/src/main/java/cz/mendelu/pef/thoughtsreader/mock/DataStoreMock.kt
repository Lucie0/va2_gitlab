package cz.mendelu.pef.thoughtsreader.mock

import cz.mendelu.pef.thoughtsreader.datastore.IDataStoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class DataStoreMock : IDataStoreRepository {

    var labels: String = ""

    override suspend fun setLabels(string: String) {
        labels = string
    }

    override suspend fun getLabels(): Flow<String> {
        return flowOf(labels)
    }

    override suspend fun emptyLabels() {
        labels = ""
    }

    fun setLabels1(string: String) {
        labels = string
    }

    fun getLabels1(): Flow<String> {
        return flowOf(labels)
    }

    fun emptyLabels1() {
        labels = ""
    }

}