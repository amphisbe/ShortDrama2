package com.google.firebase.auth;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth.IL1Iii;
import com.google.firebase.auth.FirebaseAuth.ILil;
import p017IiLi.AbstractC0014;

/* JADX INFO: renamed from: com.google.firebase.auth.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C2059il extends AbstractC0014 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final /* synthetic */ FirebaseUser f26804I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ String f26805IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ boolean f26806ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final /* synthetic */ String f26807Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ String f7328IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final /* synthetic */ FirebaseAuth f7329lLi1LL;

    public C2059il(FirebaseAuth firebaseAuth, String str, boolean z, FirebaseUser firebaseUser, String str2, String str3) {
        this.f26805IL1Iii = str;
        this.f26806ILil = z;
        this.f26804I1I = firebaseUser;
        this.f7328IL = str2;
        this.f26807Ilil = str3;
        this.f7329lLi1LL = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [Ii丨丨Li.LLL, com.google.firebase.auth.FirebaseAuth$ILil] */
    @Override // p017IiLi.AbstractC0014
    /* JADX INFO: renamed from: I丨L */
    public final Task mo469IL(String str) {
        TextUtils.isEmpty(str);
        if (this.f26806ILil) {
            return this.f7329lLi1LL.f26758Ilil.zzb(this.f7329lLi1LL.f26755IL1Iii, (FirebaseUser) Preconditions.checkNotNull(this.f26804I1I), this.f26805IL1Iii, this.f7328IL, this.f26807Ilil, str, this.f7329lLi1LL.new ILil());
        }
        return this.f7329lLi1LL.f26758Ilil.zzb(this.f7329lLi1LL.f26755IL1Iii, this.f26805IL1Iii, this.f7328IL, this.f26807Ilil, str, this.f7329lLi1LL.new IL1Iii());
    }
}
