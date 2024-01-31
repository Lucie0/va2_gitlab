package cz.mendelu.pef.thoughtsreader.model.db

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterItem
import cz.mendelu.pef.thoughtsreader.database.Converters
import java.io.Serializable

@Entity(tableName = "places")
data class Place(
    @ColumnInfo(name = "latitude")
    var latitude: Double,

    @ColumnInfo(name = "longitude")
    var longitude: Double,

    @ColumnInfo(name = "vicinity")
    var vicinity: String,

    @ColumnInfo(name = "name")
    var name: String,

    @ColumnInfo(name = "openingHours")
    var openingHours: String?,

    @ColumnInfo(name = "rating")
    var rating: Double?,

    @TypeConverters(Converters::class)
    @ColumnInfo(name = "types")
    var types: List<String?>?,

) : Serializable, ClusterItem {

    @PrimaryKey
    var id: Long? = null
    var type: Int? = null

    override fun getPosition(): LatLng {
        return LatLng(latitude, longitude)
    }

    override fun getTitle(): String {
        return type.toString()
    }

    override fun getSnippet(): String? {
        return type.toString()
    }

    override fun getZIndex(): Float? {
        return 0.0f
    }


}
