package net.azarquiel.avesretrofitjpc.api

import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import net.azarquiel.avesretrofitjpc.BuildConfig
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

/**
 * Created by Paco Pulido.
 */

object WebAccess {

    val avesService : AvesService by lazy {

        val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .baseUrl(BuildConfig.API_BASE_URL)
            .build()

        return@lazy retrofit.create(AvesService::class.java)
    }
}
