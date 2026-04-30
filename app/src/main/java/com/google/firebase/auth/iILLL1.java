package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthProvider;
import p017IiLi.i1;

/* JADX INFO: renamed from: com.google.firebase.auth.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class iILLL1 extends PhoneAuthProvider.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ PhoneAuthProvider.IL1Iii f26793I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ ILil f26794IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ i1 f26795ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ FirebaseAuth f7272IL;

    public iILLL1(FirebaseAuth firebaseAuth, ILil iLil, i1 i1Var, PhoneAuthProvider.IL1Iii iL1Iii) {
        this.f26794IL1Iii = iLil;
        this.f26795ILil = i1Var;
        this.f26793I1I = iL1Iii;
        this.f7272IL = firebaseAuth;
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onCodeAutoRetrievalTimeOut(String str) {
        this.f26793I1I.onCodeAutoRetrievalTimeOut(str);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onCodeSent(String str, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
        this.f26793I1I.onCodeSent(str, forceResendingToken);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
        this.f26793I1I.onVerificationCompleted(phoneAuthCredential);
    }

    @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
    public final void onVerificationFailed(FirebaseException firebaseException) {
        if (zzadg.zza(firebaseException)) {
            this.f26794IL1Iii.I1I(true);
            this.f26794IL1Iii.ILL();
            FirebaseAuth.m6454LLlI1(this.f26794IL1Iii);
            return;
        }
        if (!TextUtils.isEmpty(this.f26795ILil.I1I())) {
            if (zzadg.zzb(firebaseException) && this.f7272IL.llI().m447IL("PHONE_PROVIDER") && TextUtils.isEmpty(this.f26795ILil.ILil())) {
                this.f26794IL1Iii.Ilil(true);
                this.f26794IL1Iii.ILL();
                FirebaseAuth.m6454LLlI1(this.f26794IL1Iii);
                return;
            } else {
                this.f26794IL1Iii.ILL();
                firebaseException.getMessage();
                this.f26793I1I.onVerificationFailed(firebaseException);
                return;
            }
        }
        this.f26794IL1Iii.ILL();
        firebaseException.getMessage();
        this.f26793I1I.onVerificationFailed(firebaseException);
    }
}
