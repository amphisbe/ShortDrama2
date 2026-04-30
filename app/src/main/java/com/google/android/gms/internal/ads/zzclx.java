package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzclx implements zzedh {
    private final zzckz zza;
    private final zzclw zzb;
    private zzebo zzc;

    public /* synthetic */ zzclx(zzckz zzckzVar, zzclw zzclwVar, byte[] bArr) {
        this.zza = zzckzVar;
        this.zzb = zzclwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzedh
    public final zzedi zza() {
        zzifp.zzc(this.zzc, zzebo.class);
        return new zzcly(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzedh
    public final /* bridge */ /* synthetic */ zzedh zzb(zzebo zzeboVar) {
        this.zzc = zzeboVar;
        return this;
    }
}
