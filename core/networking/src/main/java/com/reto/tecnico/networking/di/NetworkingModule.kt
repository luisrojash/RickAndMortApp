package com.reto.tecnico.networking.di

import android.content.Context
import com.chuckerteam.chucker.api.ChuckerInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkingModule {


    @Named("baseUrl")
    @Provides
    @Singleton
    fun provideBaseUrl(): String = "https://rickandmortyapi.com/api/"


    @Provides
    fun provideRetrofit(
        @Named("baseUrl") baseUrl: String,
        okHttpClient: OkHttpClient,
    ): Retrofit =
        Retrofit.Builder()
            .client(okHttpClient)
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()


    fun provideOkHttpClient(
        @ApplicationContext context: Context,
        httpLoggingInterceptor: HttpLoggingInterceptor,
        @Named("baseUrl") baseUrl: String,
    ): OkHttpClient =
        OkHttpClient.Builder().apply {
            connectTimeout(300, java.util.concurrent.TimeUnit.SECONDS)
            readTimeout(300, java.util.concurrent.TimeUnit.SECONDS)
            writeTimeout(300, java.util.concurrent.TimeUnit.SECONDS)
            addInterceptor(httpLoggingInterceptor)
            addInterceptor(ChuckerInterceptor.Builder(context).build())
        }.build()

    @Singleton
    @Provides
    fun providesHttpLoggingInterceptor() = HttpLoggingInterceptor()
        .apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

}
