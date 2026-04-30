package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfcp implements zzfiv {
    private final zzfdm zza;

    public zzfcp(zzfdm zzfdmVar) {
        this.zza = zzfdmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfiv
    public final com.google.common.util.concurrent.lL zza(zzfiw zzfiwVar) {
        zzfcs zzfcsVar = (zzfcs) zzfiwVar;
        return ((zzfco) this.zza).zzb(zzfcsVar.zzb, zzfcsVar.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfiv
    public final void zzb(zzfil zzfilVar) {
        zzfilVar.zza = ((zzfco) this.zza).zza();
    }
}
