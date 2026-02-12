package com.example.propertylist.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val errorMessage: String?,
    val hasError: Boolean,
    val hasResponse: Boolean,
    val responseObject: List<T>?
)
