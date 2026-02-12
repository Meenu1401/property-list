package com.example.propertylist.model

import kotlinx.serialization.Serializable

@Serializable
data class Token(
    val deviceToken: String?
)
