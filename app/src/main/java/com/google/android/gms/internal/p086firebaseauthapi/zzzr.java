package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzzr implements zzael<zzafq> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzzk zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzzr(zzzk zzzkVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzafq zzafqVar) {
        zzafq zzafqVar2 = zzafqVar;
        if (zzafqVar2.zzf()) {
            this.zza.zza(new zzzl(zzafqVar2.zzc(), zzafqVar2.zze(), null));
        } else {
            this.zzb.zza(new zzagl(zzafqVar2.zzd(), zzafqVar2.zzb(), Long.valueOf(zzafqVar2.zza()), "Bearer"), null, null, Boolean.valueOf(zzafqVar2.zzg()), null, this.zza, this);
        }
    }
}
