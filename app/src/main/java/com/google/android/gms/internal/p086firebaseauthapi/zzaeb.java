package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaeb implements zzaeg {
    private final /* synthetic */ String zza;

    public zzaeb(zzaea zzaeaVar, String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaeg
    public final void zza(PhoneAuthProvider.IL1Iii iL1Iii, Object... objArr) {
        iL1Iii.onCodeAutoRetrievalTimeOut(this.zza);
    }
}
