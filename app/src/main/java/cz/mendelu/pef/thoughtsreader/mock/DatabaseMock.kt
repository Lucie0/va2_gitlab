package cz.mendelu.pef.thoughtsreader.mock

import cz.mendelu.pef.thoughtsreader.database.IThoughtsReaderRepository
import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class DatabaseMock: IThoughtsReaderRepository {

        private val alcohol = Label(1, "Alcohol")
        private val bar = Label(2, "Bar")
        private val cat = Label(3, "Cat")
        private val hat = Label(4, "Hat")
        private val restaurant = Label(5, "Restaurant")
        private val lunch = Label(6, "Lunch")
        private val pet = Label(7, "Pet")
        private val wetsuit = Label(8, "Wetsuit")

        val all = listOf(
            alcohol,
            bar,
            cat,
            hat,
            restaurant,
            lunch,
            pet,
            wetsuit
        )

    override fun getAllLabels(): Flow<List<Label>> {
        return flowOf(all)
    }

    override fun getAllPlaces(): Flow<List<Place>> {
        TODO("Not yet implemented")
    }

    override suspend fun insertPlace(item: Place): Long {
        TODO("Not yet implemented")
    }

    override suspend fun deletePlace(item: Place) {
        TODO("Not yet implemented")
    }

    override suspend fun findPlace(item: Place): Place? {
        TODO("Not yet implemented")
    }
}