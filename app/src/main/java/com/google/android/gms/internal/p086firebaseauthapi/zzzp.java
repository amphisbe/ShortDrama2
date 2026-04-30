package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzzp implements zzael<zzahx> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzzk zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzzp(zzzk zzzkVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzahx zzahxVar) {
        zzahx zzahxVar2 = zzahxVar;
        if (zzahxVar2.zzf()) {
            this.zza.zza(new zzzl(zzahxVar2.zzc(), zzahxVar2.zze(), null));
        } else {
            this.zzb.zza(new zzagl(zzahxVar2.zzd(), zzahxVar2.zzb(), Long.valueOf(zzahxVar2.zza()), "Bearer"), null, null, Boolean.FALSE, null, this.zza, this);
        }
    }
}
