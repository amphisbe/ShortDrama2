package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzeqq implements zzifh {
    private final zzifq zza;

    private zzeqq(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzeqq zza(zzifq zzifqVar) {
        return new zzeqq(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeqp((Set) this.zza.zzb());
    }
}
