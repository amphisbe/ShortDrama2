package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaec implements zzaeg {
    private final /* synthetic */ PhoneAuthCredential zza;

    public zzaec(zzaea zzaeaVar, PhoneAuthCredential phoneAuthCredential) {
        this.zza = phoneAuthCredential;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaeg
    public final void zza(PhoneAuthProvider.IL1Iii iL1Iii, Object... objArr) {
        iL1Iii.onVerificationCompleted(this.zza);
    }
}
