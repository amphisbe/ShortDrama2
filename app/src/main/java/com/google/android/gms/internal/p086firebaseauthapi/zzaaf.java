package com.google.android.gms.internal.p086firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzaaf implements zzael<zzahz> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzael zzb;
    private final /* synthetic */ zzaac zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(String str) {
        this.zzb.zza(str);
    }

    public zzaaf(zzaac zzaacVar, zzade zzadeVar, zzael zzaelVar) {
        this.zza = zzadeVar;
        this.zzb = zzaelVar;
        this.zzc = zzaacVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzahz zzahzVar) {
        zzahz zzahzVar2 = zzahzVar;
        if (TextUtils.isEmpty(zzahzVar2.zze())) {
            this.zzc.zza.zza(new zzagl(zzahzVar2.zzd(), zzahzVar2.zzb(), Long.valueOf(zzahzVar2.zza()), "Bearer"), null, "phone", Boolean.valueOf(zzahzVar2.zzf()), null, this.zza, this.zzb);
        } else {
            this.zza.zza(new Status(17025), PhoneAuthCredential.lL(zzahzVar2.zzc(), zzahzVar2.zze()));
        }
    }
}
