package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbdj extends zzcca {
    final /* synthetic */ zzbdp zza;

    @Override // com.google.android.gms.internal.ads.zzcca, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        this.zza.zzb();
        return super.cancel(z);
    }

    public zzbdj(zzbdp zzbdpVar) {
        Objects.requireNonNull(zzbdpVar);
        this.zza = zzbdpVar;
    }
}
