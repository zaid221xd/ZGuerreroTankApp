package com.zaid221.tank.data

data class TankInfo(
    val flowLpm: Double,
    val lastReadingAt: String,
    val liters: Double,
    val maxLiters: Int,
    val name: String,
    val percentage: Double,
    val pump: Pump,
    val secondsSinceLastReading: Int,
    val status: String,
    val tankId: String
)