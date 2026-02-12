package com.example.propertylist

import android.app.Application
import coil.Coil
import coil.ImageLoader
import com.example.propertylist.interviewsetup.mocknetwork.LocalImageFetcher

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val imageLoader = ImageLoader.Builder(applicationContext)
            .components { add(LocalImageFetcher.UrlResourceMapper()) }
            .build()

        Coil.setImageLoader(imageLoader)
    }
}
