package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzaad implements zzael<zzahf> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzaem zzb;
    private final /* synthetic */ zzzk zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zzb.zza(str);
    }

    public zzaad(zzzk zzzkVar, zzade zzadeVar, zzaem zzaemVar) {
        this.zza = zzadeVar;
        this.zzb = zzaemVar;
        this.zzc = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzahf zzahfVar) {
        zzahf zzahfVar2 = zzahfVar;
        this.zzc.zza(new zzagl(zzahfVar2.zzc(), zzahfVar2.zzb(), Long.valueOf(zzahfVar2.zza()), "Bearer"), null, "password", Boolean.FALSE, null, this.zza, this);
    }
}
