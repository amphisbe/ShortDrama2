package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfqx implements Runnable {
    final /* synthetic */ zzfrc zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh().zzc();
    }

    public zzfqx(zzfrc zzfrcVar) {
        Objects.requireNonNull(zzfrcVar);
        this.zza = zzfrcVar;
    }
}
