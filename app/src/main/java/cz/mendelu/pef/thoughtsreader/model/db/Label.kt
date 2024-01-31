package cz.mendelu.pef.thoughtsreader.model.db

import androidx.annotation.NonNull
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "labels")
data class Label(
    @NonNull
    @PrimaryKey//(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int,
    @NonNull
    @ColumnInfo(name = "name")
    var name: String

) : Serializable  {
}