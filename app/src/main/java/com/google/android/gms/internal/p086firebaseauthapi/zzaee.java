package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaee implements zzaeg {
    private final /* synthetic */ Status zza;

    public zzaee(zzaea zzaeaVar, Status status) {
        this.zza = status;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaeg
    public final void zza(PhoneAuthProvider.IL1Iii iL1Iii, Object... objArr) {
        iL1Iii.onVerificationFailed(zzadg.zza(this.zza));
    }
}
