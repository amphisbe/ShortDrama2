package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzayi implements Runnable {
    final /* synthetic */ zzayk zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd();
    }

    public zzayi(zzayk zzaykVar) {
        Objects.requireNonNull(zzaykVar);
        this.zza = zzaykVar;
    }
}
