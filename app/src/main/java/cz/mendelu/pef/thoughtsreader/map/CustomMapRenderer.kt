package cz.mendelu.pef.thoughtsreader.map

import android.content.Context
import android.graphics.Bitmap
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.MarkerOptions
import com.google.maps.android.clustering.Cluster
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.clustering.view.DefaultClusterRenderer
import cz.mendelu.pef.thoughtsreader.R
import cz.mendelu.pef.thoughtsreader.model.db.Place

class CustomMapRenderer(
    // context nemam k dispozici, tak z nej bude promenna
    val context: Context,
    map: GoogleMap,
    //musi rict, co se bude vykreslovat -> trida Place
    manager: ClusterManager<Place>
) : DefaultClusterRenderer<Place>(context, map, manager) {

    private val icons: MutableMap<Int, Bitmap> = mutableMapOf()

    override fun onBeforeClusterItemRendered(item: Place, markerOptions: MarkerOptions) {
        super.onBeforeClusterItemRendered(item, markerOptions)
        markerOptions.icon(BitmapDescriptorFactory.fromBitmap(getIcon(place = item)))
    }

    override fun shouldRenderAsCluster(cluster: Cluster<Place>): Boolean {
        // pokud je vetsi nez 5 -> budu clusterovat
        return cluster.size > 5
    }

    // cachovani bitmapy
    private fun getIcon(place: Place): Bitmap {
        return MarkerUtil.createBitmapMarker(context, R.drawable.location)
    }
}
//        if (!icons.containsKey(restaurant.type.hashCode())){
////            when (restaurant.type) {
////                "Czech" -> {
////                    icons[restaurant.type!!.hashCode()] =

//
////        if (!icons.containsKey(place.type)) {
////            icons[place.type!!] = MarkerUtil.createBitmapMarker(context)
////        }
////        return icons[place.type]!!

