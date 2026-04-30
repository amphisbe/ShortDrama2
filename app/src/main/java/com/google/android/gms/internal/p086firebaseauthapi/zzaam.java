package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import com.thinkup.core.common.n.mo;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaam implements zzael<zzahh> {
    private final /* synthetic */ zzahi zza;
    private final /* synthetic */ zzade zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zzb.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaam(zzzk zzzkVar, zzahi zzahiVar, zzade zzadeVar) {
        this.zza = zzahiVar;
        this.zzb = zzadeVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzahh zzahhVar) {
        zzahh zzahhVar2 = zzahhVar;
        zzahi zzahiVar = this.zza;
        if (zzahiVar instanceof zzahm) {
            this.zzb.zzb(zzahhVar2.zza());
            return;
        }
        if (zzahiVar instanceof zzaho) {
            this.zzb.zza(zzahhVar2);
            return;
        }
        throw new IllegalArgumentException("startMfaEnrollmentRequest must be an instance of either StartPhoneMfaEnrollmentRequest or StartTotpMfaEnrollmentRequest but was " + this.zza.getClass().getName() + mo.ono);
    }
}
