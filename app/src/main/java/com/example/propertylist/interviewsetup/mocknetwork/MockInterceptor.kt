package com.example.propertylist.interviewsetup.mocknetwork

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.io.IOException
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

object MockInterceptor : Interceptor {
    @Throws(IOException::class)
    override fun intercept(chain: Interceptor.Chain): Response = runBlocking {
        val request = chain.request()
        val url = request.url.toString()
        val token = request.url.queryParameter("token")
        val nearby = request.url.queryParameter("nearby")

        return@runBlocking when {
            url.contains("GetDeviceToken") -> {
                createSuccessResponse(request, TOKEN_RESPONSE)
            }

            url.contains("GetPropertyList/3000") && token == "c10fef24-2044-4f39-a88c-173cd364ce5d" && nearby != "true" -> {
                createSuccessResponse(request, SUCCESS_RESPONSE_3000)
            }

            url.contains("GetPropertyList/3000") && token == "c10fef24-2044-4f39-a88c-173cd364ce5d" && nearby == "true" -> {
                createSuccessResponse(request, SUCCESS_RESPONSE_3000_NEARBY)
            }

            url.contains("GetPropertyList") && token.isNullOrBlank() -> {
                createFailedResponse(request, ERROR_RESPONSE)
            }

            else -> chain.proceed(request)
        }
    }

    private suspend fun createSuccessResponse(request: Request, json: String): Response {
        val mediaType = "application/json".toMediaType()
        withContext(Dispatchers.IO) {
            delay(200)
        }
        return Response.Builder()
            .code(200)
            .message(json)
            .request(request)
            .protocol(okhttp3.Protocol.HTTP_1_0)
            .body(
                json.toByteArray().toResponseBody(mediaType)
            )
            .addHeader("content-type", "application/json")
            .build()
    }

    private fun createFailedResponse(request: Request, message: String): Response {
        val mediaType = "application/json".toMediaType()
        return Response.Builder()
            .code(401)
            .message(message)
            .request(request)
            .protocol(okhttp3.Protocol.HTTP_1_0)
            .body(
                message.toByteArray().toResponseBody(mediaType)
            )
            .addHeader("content-type", "application/json")
            .build()
    }

}

private const val SUCCESS_RESPONSE_3000= """
    {
        "errorMessage": null,
        "hasError": false,
        "hasResponse": true,
        "responseObject": [
            {
                "price": "${'$'}826,500",
                "agency": {
                    "brandingColors": {
                        "primary": "#57B5E0"
                    },
                    "logo": "https://propertylist.net/image/170x32/agency/1cd548/logo.png"
                },
                "id": "1",
                "mainImage": "https://propertylist.net/image/640x480/property/98cee1/main.jpg",
                "auctionAt": "/Date(1722547200000+0000)/"
            },
            {
                "price": "${'$'}526,500",
                "agency": {
                    "brandingColors": {
                        "primary": "#0bbab4"
                    },
                    "logo": "https://propertylist.net/image/170x32/agency/8be683/logo.png"
                },
                "id": "2",
                "mainImage": "https://propertylist.net/image/640x480/property/5e84d9/main.jpg",
                "auctionAt": "/Date(1722633600000+0000)/"
            }
        ]
    }
"""

private const val SUCCESS_RESPONSE_3000_NEARBY = """
    {   
        "errorMessage": null,
        "hasError": false,
        "hasResponse": true,
        "responseObject": [
            {
                "price": "${'$'}726,500",
                "agency": {
                    "brandingColors": {
                        "primary": "#163c72"
                    },
                    "logo": "https://propertylist.net/image/170x32/agency/cf0626/logo.png"
                },
                "id": "3",
                "mainImage": "https://propertylist.net/image/640x480/property/20bfc8/main.jpg",
                "auctionAt": "/Date(1722460800000+0000)/"
            },
            {
                "price": "${'$'}560,520",
                "agency": {
                    "brandingColors": {
                        "primary": "#fcfa3b"
                    },
                    "logo": "https://propertylist.net/image/170x32/agency/4ce9fc/logo.png"
                },
                "id": "4",
                "mainImage": "https://propertylist.net/image/640x480/property/885862/main.jpg",
                "auctionAt": "/Date(1722720000000+0000)/"
            }
        ]
    }
"""

private const val TOKEN_RESPONSE = """
    {
        "errorMessage": null,
        "hasError": false,
        "hasResponse": true,
        "responseObject": [
            {
                "deviceToken": "c10fef24-2044-4f39-a88c-173cd364ce5d"
            }
        ]
    }
"""

private const val ERROR_RESPONSE = """
    {
        "errorMessage": "A valid token is required to access this resource",
        "hasError": true,
        "hasResponse": false,
        "responseObject": null
    }
"""
