package com.google.firebase.auth;

import LLlIiil.LL1IL;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzag;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@SafeParcelable.Class(creator = "DefaultOAuthCredentialCreator")
public class zze extends OAuthCredential {
    public static final Parcelable.Creator<zze> CREATOR = new LL1IL();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String f7322IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f7323L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final String f26803LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final zzahr f7324LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7325ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String f7326lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7327;

    public static zze I1(zzahr zzahrVar) {
        Preconditions.checkNotNull(zzahrVar, "Must specify a non-null webSignInCredential");
        return new zze(null, null, null, zzahrVar, null, null, null);
    }

    public static zze I1IILIIL(String str, String str2, String str3, String str4, String str5) {
        Preconditions.checkNotEmpty(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new zze(str, str2, str3, null, str4, str5, null);
    }

    public static zze lL(String str, String str2, String str3, String str4) {
        Preconditions.checkNotEmpty(str, "Must specify a non-empty providerId");
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        return new zze(str, str2, str3, null, null, null, str4);
    }

    @Override // com.google.firebase.auth.OAuthCredential
    /* JADX INFO: renamed from: I丨 */
    public String mo6500I() {
        return this.f7326lliiI1;
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new zze(this.f7325ill, this.f7327, this.f7323L11, this.f7324LlIl, this.f7322IIiI, this.f7326lliiI1, this.f26803LLL);
    }

    @Override // com.google.firebase.auth.OAuthCredential
    public String getAccessToken() {
        return this.f7323L11;
    }

    @Override // com.google.firebase.auth.OAuthCredential
    public String getIdToken() {
        return this.f7327;
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return this.f7325ill;
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return this.f7325ill;
    }

    public zze(String str, String str2, String str3, zzahr zzahrVar, String str4, String str5, String str6) {
        this.f7325ill = zzag.zzb(str);
        this.f7327 = str2;
        this.f7323L11 = str3;
        this.f7324LlIl = zzahrVar;
        this.f7322IIiI = str4;
        this.f7326lliiI1 = str5;
        this.f26803LLL = str6;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static zzahr m6528iiIIi11(zze zzeVar, String str) {
        Preconditions.checkNotNull(zzeVar);
        zzahr zzahrVar = zzeVar.f7324LlIl;
        if (zzahrVar != null) {
            return zzahrVar;
        }
        return new zzahr(zzeVar.getIdToken(), zzeVar.getAccessToken(), zzeVar.mo6440ili11(), null, zzeVar.mo6500I(), null, str, zzeVar.f7322IIiI, zzeVar.f26803LLL);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, mo6440ili11(), false);
        SafeParcelWriter.writeString(parcel, 2, getIdToken(), false);
        SafeParcelWriter.writeString(parcel, 3, getAccessToken(), false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.f7324LlIl, i, false);
        SafeParcelWriter.writeString(parcel, 5, this.f7322IIiI, false);
        SafeParcelWriter.writeString(parcel, 6, mo6500I(), false);
        SafeParcelWriter.writeString(parcel, 7, this.f26803LLL, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
