package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzf {
    private static SharedPreferences zza;

    public static SharedPreferences zza(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (zza == null) {
                    zza = (SharedPreferences) com.google.android.gms.internal.flags.zzd.zza(new zze(context));
                }
                sharedPreferences = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }
}
