package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcjv;
import com.google.android.gms.internal.ads.zzifh;
import com.google.android.gms.internal.ads.zzifq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzca implements zzifh {
    private final zzifq zza;

    private zzca(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzca zza(zzifq zzifqVar) {
        return new zzca(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzbz(((zzcjv) this.zza).zza());
    }
}
