package cz.mendelu.pef.thoughtsreader.model

import androidx.annotation.NonNull
import androidx.room.ColumnInfo
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "labels")
data class Label(
    @NonNull
    @PrimaryKey//(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Long,
    @NonNull
    @ColumnInfo(name = "name")
    var name: String

) : Serializable  {
}