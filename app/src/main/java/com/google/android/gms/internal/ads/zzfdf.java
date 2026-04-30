package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfdf implements zzglu {
    final /* synthetic */ zzfdi zza;

    @Override // com.google.android.gms.internal.ads.zzglu
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzbxj zzbxjVar = (zzbxj) obj;
        zzfdg zzfdgVar = new zzfdg(zzbxjVar, new zzfio(zzbxjVar.zzj), null);
        zzfdi zzfdiVar = this.zza;
        zzfdiVar.zzd(zzfdgVar);
        return zzfdiVar.zzc();
    }

    public zzfdf(zzfdi zzfdiVar) {
        Objects.requireNonNull(zzfdiVar);
        this.zza = zzfdiVar;
    }
}
