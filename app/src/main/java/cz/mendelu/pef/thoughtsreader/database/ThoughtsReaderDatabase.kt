package cz.mendelu.pef.thoughtsreader.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import cz.mendelu.pef.thoughtsreader.model.db.Label
import cz.mendelu.pef.thoughtsreader.model.db.Place

@Database(
    entities = [Label::class, Place::class],
    version = 2,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class ThoughtsReaderDatabase :
    RoomDatabase() { // abychom pracovali se soubory, potrebujeme context

    abstract fun trDao(): ThoughtsReaderDao // propojeni mezi db a daem

    companion object {
        private var INSTANCE: ThoughtsReaderDatabase? = null

        fun getDatabase(context: Context): ThoughtsReaderDatabase {
            if (INSTANCE == null) {
                synchronized(ThoughtsReaderDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            ThoughtsReaderDatabase::class.java,
                            "thoughts_reader_database"
                        )
                            .createFromAsset("database/init.db")
                            .addTypeConverter(Converters())
                            .build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}
