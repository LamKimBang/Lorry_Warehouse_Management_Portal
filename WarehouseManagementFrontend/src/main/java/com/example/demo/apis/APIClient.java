package com.example.demo.apis;

import java.net.CookieManager;
import java.net.CookiePolicy;

import com.google.gson.GsonBuilder;

import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class APIClient {
	
    private static Retrofit retrofit = null;
    private static final CookieManager cookieManager = new CookieManager(null, CookiePolicy.ACCEPT_ALL);

    public static Retrofit getClient() {
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
        OkHttpClient client = new OkHttpClient.Builder()
        		.cookieJar(new JavaNetCookieJar(cookieManager))
        		.addInterceptor(interceptor)
        		.build();
        
        retrofit = new Retrofit.Builder()
                .baseUrl("http://localhost:9091/wms_sem4/")
                .addConverterFactory(GsonConverterFactory.create(
                	new GsonBuilder().setDateFormat("dd/MM/yyyy").create()))
                .client(client)
                .build();
        return retrofit;
    }
}