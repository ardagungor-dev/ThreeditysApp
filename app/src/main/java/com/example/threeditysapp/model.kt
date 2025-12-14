package com.example.threeditysapp.model

import java.io.Serializable

data class Model(
    var id: String = "",
    val ad: String = "",
    val kategori: String = "",
    val fiyat: Double = 0.0,
    val globalFiyat: Double = 0.0,
    val resimUrl: String = "",
    val stok: Int = 0
) : Serializable