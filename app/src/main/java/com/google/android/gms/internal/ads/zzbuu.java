package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzbuu extends zzbjo {
    final /* synthetic */ zzbuv zza;

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zze(zzbjc zzbjcVar) {
        zzbuv zzbuvVar = this.zza;
        zzbuvVar.zzd().onCustomFormatAdLoaded(zzbuvVar.zzc(zzbjcVar));
    }

    public /* synthetic */ zzbuu(zzbuv zzbuvVar, byte[] bArr) {
        Objects.requireNonNull(zzbuvVar);
        this.zza = zzbuvVar;
    }
}
