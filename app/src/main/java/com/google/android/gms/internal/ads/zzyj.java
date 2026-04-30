package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzyj {
    public final zzbg zza;
    public final int[] zzb;

    public zzyj(zzbg zzbgVar, int[] iArr, int i) {
        if (iArr.length == 0) {
            zzdt.zzf("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.zza = zzbgVar;
        this.zzb = iArr;
    }
}
