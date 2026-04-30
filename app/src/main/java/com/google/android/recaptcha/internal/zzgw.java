package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzgw {
    @NotNull
    public static final Map zza() {
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(-4, zzbg.zzo), TuplesKt.to(-12, zzbg.zzp), TuplesKt.to(-6, zzbg.zzk), TuplesKt.to(-11, zzbg.zzm), TuplesKt.to(-13, zzbg.zzq), TuplesKt.to(-14, zzbg.zzr), TuplesKt.to(-2, zzbg.zzl), TuplesKt.to(-7, zzbg.zzs), TuplesKt.to(-5, zzbg.zzt), TuplesKt.to(-9, zzbg.zzu), TuplesKt.to(-8, zzbg.zzE), TuplesKt.to(-15, zzbg.zzn), TuplesKt.to(-1, zzbg.zzv), TuplesKt.to(-3, zzbg.zzx), TuplesKt.to(-10, zzbg.zzy));
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            mapMutableMapOf.put(-16, zzbg.zzw);
        }
        if (i >= 27) {
            mapMutableMapOf.put(1, zzbg.zzA);
            mapMutableMapOf.put(2, zzbg.zzB);
            mapMutableMapOf.put(0, zzbg.zzC);
            mapMutableMapOf.put(3, zzbg.zzD);
        }
        if (i >= 29) {
            mapMutableMapOf.put(4, zzbg.zzz);
        }
        return mapMutableMapOf;
    }
}
