package com.zaid221.tank.data

import retrofit2.http.GET
import retrofit2.http.Path

interface TankService {
    @GET("api/tanks/{id}/dashboard")
    suspend fun getTankInfo(@Path("id")id: String) : TankInfo
}