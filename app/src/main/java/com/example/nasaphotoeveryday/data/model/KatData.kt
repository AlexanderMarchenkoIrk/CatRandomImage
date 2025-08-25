package com.example.nasaphotoeveryday.data.model

import kotlinx.serialization.Serializable

@Serializable
data class KatData(
    val id: String,
    val width: Int,
    val height: Int,
    val url: String,

)