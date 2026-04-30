package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zziez {
    public abstract void zza(String str);

    public static zziez zzb(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new zzieu(cls.getSimpleName()) : new zziew(cls.getSimpleName());
    }
}
