package cz.mendelu.pef.hw2.map

import android.content.Context
import android.graphics.Bitmap
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.BitmapDescriptor
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.MarkerOptions
import com.google.maps.android.clustering.Cluster
import com.google.maps.android.clustering.ClusterManager
import com.google.maps.android.clustering.view.DefaultClusterRenderer
import cz.mendelu.pef.hw2.R
import cz.mendelu.pef.hw2.database.Restaurant

class CustomMapRenderer(
    // context nemam k dispozici, tak z nej bude promenna
    val context: Context,
    map: GoogleMap,
    //musi rict, co se bude vykreslovat -> trida Restaurant
    manager: ClusterManager<Restaurant>) : DefaultClusterRenderer<Restaurant>(context, map, manager) {
    private val icons: MutableMap<Int, Bitmap> = mutableMapOf()
    override fun onBeforeClusterItemRendered(item: Restaurant, markerOptions: MarkerOptions) {
        super.onBeforeClusterItemRendered(item, markerOptions)
        markerOptions.icon(BitmapDescriptorFactory.fromBitmap(getIcon(restaurant = item)))
    }

    override fun shouldRenderAsCluster(cluster: Cluster<Restaurant>): Boolean {
        // pokud je vetsi nez 2 -> budu clusterovat
        return cluster.size > 2
    }

    // cachovani bitmapy
    private fun getIcon(restaurant: Restaurant): Bitmap {

        if (!icons.containsKey(restaurant.type.hashCode())){
            when (restaurant.type) {
                "Czech" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.restaurant_24px)
                }
                "Mexican" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.tapas_24px)
                }
                "Chinese" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.sound_detection_dog_barking_24px)
                }
                "Indian" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.rice_bowl_24px)
                }

                "Japanese" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.ramen_dining_24px)
                }

                "Greek" -> {
                    icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context, R.drawable.set_meal_24px)
                }
            }
//            icons[restaurant.type!!.hashCode()] = MarkerUtil.createBitmapMarker(context)
        }


        return icons[restaurant.type.hashCode()]!!


//        return MarkerUtil.createBitmapMarker(context, R.drawable.set_meal_24px)
    }
}
//    private fun getIcon(restaurant: Restaurant): Bitmap {
//        if (!icons.containsKey(restaurant.type.hashCode())){
//            icons[restaurant.type!!] = MarkerUtil.createBitmapMarker(context)
//        }
//
//
//        return icons[restaurant.type]!!
//    }