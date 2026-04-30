package com.example.mvvm.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ExecutorService f25039IL1Iii = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile int f25040ILil = 0;

    public static boolean IL1Iii(Context context) {
        return (context == null || ILil(context) == 0) ? false : true;
    }

    public static synchronized String I1I(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            return activeNetworkInfo.getTypeName();
        }
        return "NO_NETWORK";
    }

    public static synchronized int ILil(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return 0;
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                f25040ILil = 0;
            } else if ("WIFI".equals(activeNetworkInfo.getTypeName())) {
                f25040ILil = 1;
            } else if (Proxy.getDefaultHost() != null) {
                f25040ILil = 2;
            } else {
                f25040ILil = 3;
            }
            return f25040ILil;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m4421IL(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null || !networkCapabilities.hasTransport(0)) ? false : true;
    }
}
