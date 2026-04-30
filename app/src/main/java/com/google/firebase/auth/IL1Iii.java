package com.google.firebase.auth;

import LLlIiil.lLi1LL;
import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p086firebaseauthapi.zzads;
import com.google.android.gms.internal.p086firebaseauthapi.zzafb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii extends lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Bundle f26769IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.auth.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0427IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Bundle f26770I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final FirebaseAuth f26771IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Bundle f26772ILil;

        public C0427IL1Iii(String str, FirebaseAuth firebaseAuth) {
            Bundle bundle = new Bundle();
            this.f26772ILil = bundle;
            Bundle bundle2 = new Bundle();
            this.f26770I1I = bundle2;
            this.f26771IL1Iii = firebaseAuth;
            bundle.putString("com.google.firebase.auth.KEY_API_KEY", firebaseAuth.I1I().LlLI1().ILil());
            bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", str);
            bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
            bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", zzads.zza().zzb());
            bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.m6460IiL());
            bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", firebaseAuth.I1I().Lil());
            bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.Ilil());
        }

        public IL1Iii IL1Iii() {
            return new IL1Iii(this.f26772ILil);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26773I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f26774IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26775ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f7236IL;

        public ILil(String str) {
            this.f26774IL1Iii = str;
        }

        public AuthCredential IL1Iii() {
            return zze.lL(this.f26774IL1Iii, this.f26775ILil, this.f26773I1I, this.f7236IL);
        }
    }

    public IL1Iii(Bundle bundle) {
        this.f26769IL1Iii = bundle;
    }

    public static ILil I1I(String str) {
        return new ILil(Preconditions.checkNotEmpty(str));
    }

    public static C0427IL1Iii IL1Iii(String str) {
        return ILil(str, FirebaseAuth.getInstance());
    }

    public static C0427IL1Iii ILil(String str, FirebaseAuth firebaseAuth) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseAuth);
        if (FacebookSdk.FACEBOOK_COM.equals(str) && !zzafb.zza(firebaseAuth.I1I())) {
            throw new IllegalArgumentException("Sign in with Facebook is not supported via this method; the Facebook TOS dictate that you must use the Facebook Android SDK for Facebook login.");
        }
        return new C0427IL1Iii(str, firebaseAuth);
    }
}
