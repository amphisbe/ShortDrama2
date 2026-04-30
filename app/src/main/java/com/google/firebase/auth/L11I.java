package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth.ILil;
import p017IiLi.AbstractC0014;
import p017IiLi.LLL;

/* JADX INFO: renamed from: com.google.firebase.auth.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L11I extends AbstractC0014 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f26787I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ FirebaseUser f26788IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ EmailAuthCredential f26789ILil;

    public L11I(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.f26788IL1Iii = firebaseUser;
        this.f26789ILil = emailAuthCredential;
        this.f26787I1I = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    @Override // p017IiLi.AbstractC0014
    /* JADX INFO: renamed from: I丨L */
    public final Task mo469IL(String str) {
        TextUtils.isEmpty(str);
        return this.f26787I1I.f26758Ilil.zza(this.f26787I1I.f26755IL1Iii, this.f26788IL1Iii, (AuthCredential) this.f26789ILil, str, (LLL) this.f26787I1I.new ILil());
    }
}
