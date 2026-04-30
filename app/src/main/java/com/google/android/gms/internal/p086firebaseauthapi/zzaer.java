package com.google.android.gms.internal.p086firebaseauthapi;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzaer {
    private static final Map<String, zzaet> zza = new ArrayMap();

    public static PhoneAuthProvider.IL1Iii zza(String str, PhoneAuthProvider.IL1Iii iL1Iii, @Nullable zzady zzadyVar) {
        zza(str, zzadyVar);
        return new zzaeu(iL1Iii, str);
    }

    public static void zza() {
        zza.clear();
    }

    private static void zza(String str, @Nullable zzady zzadyVar) {
        zza.put(str, new zzaet(zzadyVar, DefaultClock.getInstance().currentTimeMillis()));
    }

    public static boolean zza(String str, PhoneAuthProvider.IL1Iii iL1Iii, @Nullable Activity activity, Executor executor) {
        Map<String, zzaet> map = zza;
        if (map.containsKey(str)) {
            zzaet zzaetVar = map.get(str);
            if (DefaultClock.getInstance().currentTimeMillis() - zzaetVar.zzb < 120000) {
                zzady zzadyVar = zzaetVar.zza;
                if (zzadyVar == null) {
                    return true;
                }
                zzadyVar.zza(iL1Iii, activity, executor, str);
                return true;
            }
            zza(str, null);
            return false;
        }
        zza(str, null);
        return false;
    }
}
