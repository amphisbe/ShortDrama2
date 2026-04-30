package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzcu {
    private static final ThreadLocal<Boolean> zza = new zzct();

    public static SharedPreferences zza(Context context, String str, int i, zzcm zzcmVar) {
        zzcp zzcpVar;
        if (zzcf.zza().zza(str, zzcmVar, zzcj.SHARED_PREFS_TYPE).equals("")) {
            zzcpVar = new zzcp();
        } else {
            zzcpVar = null;
        }
        if (zzcpVar != null) {
            return zzcpVar;
        }
        ThreadLocal<Boolean> threadLocal = zza;
        LlLI1.m409IL(threadLocal.get().booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th) {
            zza.set(Boolean.TRUE);
            throw th;
        }
    }
}
