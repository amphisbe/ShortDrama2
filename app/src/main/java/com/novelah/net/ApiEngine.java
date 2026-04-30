package com.novelah.net;

import com.example.mvvm.baseNet.NetHelper;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/novelah/net/ApiEngine;", "", "<init>", "()V", "DEFAULT_TIME_OUT", "", "retrofit", "Lretrofit2/Retrofit;", "getApiService", "Lcom/novelah/net/ApiService;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiEngine {
    private static final long DEFAULT_TIME_OUT = 10;

    @NotNull
    public static final ApiEngine INSTANCE = new ApiEngine();

    @NotNull
    private static Retrofit retrofit;

    static {
        new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.novelah.net.IL1Iii
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
            }
        }).level(HttpLoggingInterceptor.Level.BODY);
        Cache cache = new Cache(new File(NetHelper.INSTANCE.getmContext().getCacheDir(), "OKHttpCache"), 104857600L);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(10L, timeUnit);
        builder.readTimeout(10L, timeUnit);
        builder.writeTimeout(10L, timeUnit);
        builder.addInterceptor(new BaseUrlInterceptor());
        builder.addInterceptor(new LoggingInterceptor());
        builder.addInterceptor(new EncryptInterceptor());
        builder.cache(cache);
        builder.callTimeout(10L, timeUnit);
        OkHttpClient okHttpClientBuild = builder.build();
        Retrofit.Builder builder2 = new Retrofit.Builder();
        builder2.baseUrl("https://storymorph-api.pointsculture.com");
        builder2.client(okHttpClientBuild);
        builder2.addConverterFactory(GsonConverterFactory.create());
        retrofit = builder2.build();
    }

    @NotNull
    public final ApiService getApiService() {
        Object objCreate = retrofit.create(ApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ApiService) objCreate;
    }

    private ApiEngine() {
    }
}
