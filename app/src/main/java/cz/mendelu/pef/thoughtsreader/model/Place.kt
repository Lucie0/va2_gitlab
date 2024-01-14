package cz.mendelu.pef.thoughtsreader.model

import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.clustering.ClusterItem
import java.io.Serializable

data class Place(
    var latitude: Double,
    var longitude: Double,
    var vicinity: String,
    var name: String,
) : Serializable, ClusterItem {

    var id: Long? = null
    var type: Int? = null

    override fun getPosition(): LatLng {
        return LatLng(latitude, longitude)
    }

    override fun getTitle(): String? {
        return type.toString()
    }

    override fun getSnippet(): String? {
        return type.toString()
    }

    override fun getZIndex(): Float? {
        return 0.0f
    }


}
