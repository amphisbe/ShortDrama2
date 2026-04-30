package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import com.google.firebase.auth.UserProfileChangeRequest;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzabd implements zzael<zzagl> {
    private final /* synthetic */ UserProfileChangeRequest zza;
    private final /* synthetic */ zzade zzb;
    private final /* synthetic */ zzzk zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zzb.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzabd(zzzk zzzkVar, UserProfileChangeRequest userProfileChangeRequest, zzade zzadeVar) {
        this.zza = userProfileChangeRequest;
        this.zzb = zzadeVar;
        this.zzc = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagl zzaglVar) {
        zzagl zzaglVar2 = zzaglVar;
        zzahb zzahbVar = new zzahb();
        zzahbVar.zzd(zzaglVar2.zzc());
        if (this.zza.zzb() || this.zza.getDisplayName() != null) {
            zzahbVar.zzb(this.zza.getDisplayName());
        }
        if (this.zza.zzc() || this.zza.m6508ili11() != null) {
            zzahbVar.zzg(this.zza.zza());
        }
        zzzk.zza(this.zzc, this.zzb, zzaglVar2, zzahbVar, this);
    }
}
