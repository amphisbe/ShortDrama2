package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzaxg {
    private NetworkCapabilities zza;

    public final NetworkCapabilities zzb() {
        return this.zza;
    }

    public final /* synthetic */ void zzd(NetworkCapabilities networkCapabilities) {
        this.zza = networkCapabilities;
    }

    public static zzaxg zza(Context context) {
        if (context != null) {
            return new zzaxg((ConnectivityManager) context.getSystemService("connectivity"));
        }
        return null;
    }

    public final long zzc() {
        synchronized (zzaxg.class) {
            try {
                NetworkCapabilities networkCapabilities = this.zza;
                if (networkCapabilities != null) {
                    if (networkCapabilities.hasTransport(4)) {
                        return 2L;
                    }
                    if (this.zza.hasTransport(1)) {
                        return 1L;
                    }
                    if (this.zza.hasTransport(0)) {
                        return 0L;
                    }
                }
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public zzaxg(ConnectivityManager connectivityManager) {
        if (connectivityManager != null && Build.VERSION.SDK_INT >= 24) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new zzaxf(this));
            } catch (RuntimeException unused) {
                synchronized (zzaxg.class) {
                    this.zza = null;
                }
            }
        }
    }
}
