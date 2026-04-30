package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzazp implements Runnable {
    final /* synthetic */ zzazq zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }

    public zzazp(zzazq zzazqVar) {
        Objects.requireNonNull(zzazqVar);
        this.zza = zzazqVar;
    }
}
