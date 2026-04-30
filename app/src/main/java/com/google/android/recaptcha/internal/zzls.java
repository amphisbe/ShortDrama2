package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzls {
    public static final boolean zza(Object obj) {
        return !((zzlr) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzlr zzlrVarZzb = (zzlr) obj;
        zzlr zzlrVar = (zzlr) obj2;
        if (!zzlrVar.isEmpty()) {
            if (!zzlrVarZzb.zze()) {
                zzlrVarZzb = zzlrVarZzb.zzb();
            }
            zzlrVarZzb.zzd(zzlrVar);
        }
        return zzlrVarZzb;
    }
}
