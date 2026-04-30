package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaal implements zzael<zzagl> {
    final /* synthetic */ zzzk zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzade zzd;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zzd.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaal(zzzk zzzkVar, String str, String str2, zzade zzadeVar) {
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzadeVar;
        this.zza = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagl zzaglVar) {
        this.zza.zza.zza(new zzaic(zzaglVar.zzc(), this.zzb, this.zzc), new zzaak(this, this.zzd));
    }
}
