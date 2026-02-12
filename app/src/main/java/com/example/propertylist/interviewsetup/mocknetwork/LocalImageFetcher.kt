package com.example.propertylist.interviewsetup.mocknetwork

import android.content.Context
import androidx.core.content.ContextCompat
import coil.decode.DataSource
import coil.fetch.DrawableResult
import coil.fetch.Fetcher
import coil.fetch.FetchResult
import coil.map.Mapper
import coil.request.Options
import com.example.propertylist.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException

class LocalImageFetcher(private val context: Context, private val drawableResId: Int) : Fetcher {

    override suspend fun fetch(): FetchResult = withContext(Dispatchers.IO) {
        val drawable = ContextCompat.getDrawable(context, drawableResId)
            ?: throw IOException("Resource not found: $drawableResId")

        DrawableResult(
            drawable = drawable,
            isSampled = false,
            dataSource = DataSource.DISK
        )
    }

    class UrlResourceMapper : Mapper<String, Int> {

        private val resourceMap = mapOf(
            "https://propertylist.net/image/170x32/agency/1cd548/logo.png" to R.drawable.nice_home_property_logo,
            "https://propertylist.net/image/170x32/agency/8be683/logo.png" to R.drawable.butterfly_property_logo,
            "https://propertylist.net/image/170x32/agency/cf0626/logo.png" to R.drawable.dream_property_logo,
            "https://propertylist.net/image/170x32/agency/4ce9fc/logo.png" to R.drawable.better_property_logo,
            "https://propertylist.net/image/640x480/property/98cee1/main.jpg" to R.drawable.property_one,
            "https://propertylist.net/image/640x480/property/5e84d9/main.jpg" to R.drawable.property_two,
            "https://propertylist.net/image/640x480/property/20bfc8/main.jpg" to R.drawable.property_three,
            "https://propertylist.net/image/640x480/property/885862/main.jpg" to R.drawable.property_four
        )

        override fun map(data: String, options: Options): Int? {
            return resourceMap[data]
        }
    }
}
