package cz.mendelu.pef.thoughtsreader.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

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
                            "ThoughtsReaderDatabase"
                        )
                            .createFromAsset("database/initDB.db")
                            .build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}
