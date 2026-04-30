package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbcx implements Runnable {
    final /* synthetic */ zzbdb zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg();
    }

    public zzbcx(zzbdb zzbdbVar) {
        Objects.requireNonNull(zzbdbVar);
        this.zza = zzbdbVar;
    }
}
