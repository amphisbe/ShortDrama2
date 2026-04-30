package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzhgh extends RuntimeException {
    public zzhgh(String str) {
        super(str);
    }

    public zzhgh(String str, Throwable th) {
        super(str, th);
    }

    public zzhgh(Throwable th) {
        super(th);
    }

    public static Object zza(zzhgg zzhggVar) {
        try {
            return zzhggVar.zza();
        } catch (Exception e) {
            throw new zzhgh(e);
        }
    }
}
