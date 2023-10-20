package cz.mendelu.pef.petstore

import android.app.Application
import android.content.Context
import dagger.hilt.android.HiltAndroidApp

// todo
// refreshovani zaznamu pri vraceni se z detailu -- backstackhandle?
// zobrazovani obrazku -- fce validphotourls
// ui detail screeny
// VM u detailscreen zrusit, neni potreba
// smazat pet v detail screene (reseni, co se deje)
// Adding screena
// -- ui
// -- logika

@HiltAndroidApp // receni, ze hlavni app trida
class PetsApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext
    }

    companion object {
        lateinit var appContext: Context
            private set
    }

}