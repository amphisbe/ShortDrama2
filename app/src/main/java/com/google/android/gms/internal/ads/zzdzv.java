package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class zzdzv extends Exception {
    private final int zza;

    public zzdzv(int i) {
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }

    public zzdzv(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzdzv(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
