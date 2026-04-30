package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaap implements zzael<zzagl> {
    final /* synthetic */ zzzk zza;
    private final /* synthetic */ zzafp zzb;
    private final /* synthetic */ zzade zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zzc.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaap(zzzk zzzkVar, zzafp zzafpVar, zzade zzadeVar) {
        this.zzb = zzafpVar;
        this.zzc = zzadeVar;
        this.zza = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagl zzaglVar) {
        this.zzb.zza(zzaglVar.zzc());
        this.zza.zza.zza(this.zzb, new zzaao(this, this.zzc));
    }
}
