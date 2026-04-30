package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzbns implements Runnable {
    final /* synthetic */ zzbnv zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }

    public zzbns(zzbnv zzbnvVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }
}
