package cz.mendelu.pef.thoughtsreader

import android.app.Application
import android.content.Context
import dagger.hilt.android.HiltAndroidApp

// API Key
//AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo

// request
// https://maps.googleapis.com/maps/api/place/nearbysearch/json?location=49.1951,16.6068&radius=1500&type=restaurant&key=AIzaSyDEAPIcxeoyw46WsU7S4he4JYgETAn_UHo

// todo proc pada bez internetu -- Interceptor
// todo Info screen

@HiltAndroidApp
class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
    }

    companion object {
        lateinit var appContext: Context
            private set
    }

}