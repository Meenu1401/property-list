package com.example.propertylist.model

import kotlinx.serialization.Serializable

@Serializable
data class Property(
    val price: String,
    val agency: Agency,
    val id: String,
    val mainImage: String,
    val auctionAt: String
)

@Serializable
data class Agency(
    val brandingColors: BrandingColors,
    val logo: String
)

@Serializable
data class BrandingColors(
    val primary: String
)
