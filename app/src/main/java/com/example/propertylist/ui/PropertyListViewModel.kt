package com.example.propertylist.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.propertylist.interviewsetup.mocknetwork.MockInterceptor
import com.example.propertylist.model.ApiResponse
import com.example.propertylist.model.Property
import com.example.propertylist.model.Token
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

class PropertyListViewModel : ViewModel() {
    private val apiClient = createApiClient()
    private val token: MutableStateFlow<String?> = MutableStateFlow(null)
    val propertyListMelbourne: MutableStateFlow<List<Property>> = MutableStateFlow(emptyList())
    val propertyListNearby: MutableStateFlow<List<Property>> = MutableStateFlow(emptyList())

    /**
     * Fetches token first, then property lists. Use this for Refresh so the token
     * is always set before fetching properties.
     */
    fun refresh() {
        viewModelScope.launch {
            token.value = apiClient.getDeviceToken().body()?.responseObject?.getOrNull(0)?.deviceToken
            delay(1000)
            propertyListMelbourne.value = apiClient.getPropertyList(MELBOURNE_SUBURB, token.value, null).body()?.responseObject.orEmpty()
            propertyListNearby.value = apiClient.getPropertyList(MELBOURNE_SUBURB, token.value, true).body()?.responseObject.orEmpty()
        }
    }

    private interface PropertyListApi {
        @GET("/PropertyList/RestService/GetDeviceToken")
        suspend fun getDeviceToken(): Response<ApiResponse<Token>>

        @GET("/PropertyList/RestService/GetPropertyList/{suburb}")
        suspend fun getPropertyList(
            @Path("suburb") suburb: String?,
            @Query("token") token: String?,
            @Query("nearby") nearby: Boolean?
        ): Response<ApiResponse<Property>>
    }

    private fun createApiClient(): PropertyListApi {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(
                OkHttpClient.Builder()
                    .addInterceptor(MockInterceptor)
                    .build()
            )
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()

        return retrofit.create(PropertyListApi::class.java)
    }

    companion object {
        private const val BASE_URL = "https://www.propertylist.com.au"
        private const val MELBOURNE_SUBURB = "3000"
    }
}
