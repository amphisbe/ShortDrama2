package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfok implements Runnable {
    final /* synthetic */ zzfom zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzy();
    }

    public zzfok(zzfom zzfomVar) {
        Objects.requireNonNull(zzfomVar);
        this.zza = zzfomVar;
    }
}
