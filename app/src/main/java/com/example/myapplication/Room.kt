package com.example.myapplication

import java.io.Serializable

data class Room(
    var id: String,
    var name: String,
    var price: Double,
    var isRented: Boolean,
    var tenantName: String? = null,
    var tenantPhone: String? = null
) : Serializable