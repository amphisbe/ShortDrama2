package com.google.firebase.auth;

import LLlIiil.lIlii;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;
import com.smartdigimkt.v0.u;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@SafeParcelable.Class(creator = "GoogleAuthCredentialCreator")
public class GoogleAuthCredential extends AuthCredential {

    @NonNull
    public static final Parcelable.Creator<GoogleAuthCredential> CREATOR = new lIlii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7233ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7234;

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new GoogleAuthCredential(this.f7233ill, this.f7234);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return u.a.e;
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return u.a.e;
    }

    public GoogleAuthCredential(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.f7233ill = str;
        this.f7234 = str2;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static zzahr m6486I(GoogleAuthCredential googleAuthCredential, String str) {
        Preconditions.checkNotNull(googleAuthCredential);
        return new zzahr(googleAuthCredential.f7233ill, googleAuthCredential.f7234, googleAuthCredential.mo6440ili11(), null, null, null, str, null, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7233ill, false);
        SafeParcelWriter.writeString(parcel, 2, this.f7234, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
