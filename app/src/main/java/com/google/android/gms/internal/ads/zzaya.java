package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzaya implements Runnable {
    final /* synthetic */ zzayd zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzr();
    }

    public zzaya(zzayd zzaydVar) {
        Objects.requireNonNull(zzaydVar);
        this.zza = zzaydVar;
    }
}
