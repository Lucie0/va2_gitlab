package cz.mendelu.pef.hw2.map

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SurroundSound
import androidx.core.content.ContextCompat
import cz.mendelu.pef.hw2.R

// todo
//import cz.mendelu.pef.mapapplication2023.R
//import cz.mendelu.pef.mapapplication2023.database.Place


class MarkerUtil {

    companion object {

        fun createMarkerIconFromResource(context: Context, resource: Int): Bitmap {
            val drawable = ContextCompat.getDrawable(context, resource)
            drawable!!.setBounds(0, 0, drawable.intrinsicWidth, drawable.intrinsicHeight)
            val bm = Bitmap.createBitmap(
                drawable.intrinsicWidth,
                drawable.intrinsicHeight,
                Bitmap.Config.ARGB_8888
            )

            val canvas = Canvas(bm)
            drawable.draw(canvas)
            return bm
        }


        fun createBitmapMarker(
            context: Context,
            icon: Int
        ): Bitmap {
            return createMarkerIconFromResource(context, icon) //R.drawable.sound_detection_dog_barking_24px)
        }
    }


}
