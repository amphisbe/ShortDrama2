package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth.IL1Iii;
import com.google.firebase.auth.FirebaseAuth.ILil;
import p017IiLi.AbstractC0014;
import p017IiLi.LIl;
import p017IiLi.LLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class I1I extends AbstractC0014 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ EmailAuthCredential f26766I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ boolean f26767IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ FirebaseUser f26768ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ FirebaseAuth f7235IL;

    public I1I(FirebaseAuth firebaseAuth, boolean z, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential) {
        this.f26767IL1Iii = z;
        this.f26768ILil = firebaseUser;
        this.f26766I1I = emailAuthCredential;
        this.f7235IL = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    @Override // p017IiLi.AbstractC0014
    /* JADX INFO: renamed from: I丨L */
    public final Task mo469IL(String str) {
        TextUtils.isEmpty(str);
        if (this.f26767IL1Iii) {
            return this.f7235IL.f26758Ilil.zzb(this.f7235IL.f26755IL1Iii, (FirebaseUser) Preconditions.checkNotNull(this.f26768ILil), this.f26766I1I, str, (LLL) this.f7235IL.new ILil());
        }
        return this.f7235IL.f26758Ilil.zza(this.f7235IL.f26755IL1Iii, this.f26766I1I, str, (LIl) this.f7235IL.new IL1Iii());
    }
}
