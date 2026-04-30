package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthProvider;

/* JADX INFO: renamed from: com.google.firebase.auth.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IiL extends PhoneAuthProvider.IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ PhoneAuthProvider.IL1Iii f26785IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f26786ILil;

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onCodeAutoRetrievalTimeOut(String str) {
    }

    public IiL(FirebaseAuth firebaseAuth, PhoneAuthProvider.IL1Iii iL1Iii) {
        this.f26785IL1Iii = iL1Iii;
        this.f26786ILil = firebaseAuth;
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onCodeSent(String str, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
        this.f26785IL1Iii.onVerificationCompleted(PhoneAuthProvider.IL1Iii(str, (String) Preconditions.checkNotNull(this.f26786ILil.f7222iILLL1.ILil())));
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
        this.f26785IL1Iii.onVerificationCompleted(phoneAuthCredential);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onVerificationFailed(FirebaseException firebaseException) {
        this.f26785IL1Iii.onVerificationFailed(firebaseException);
    }
}
