package com.google.firebase.auth;

import LLlIiil.C1272LLlI1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.FacebookSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SafeParcelable.Class(creator = "FacebookAuthCredentialCreator")
public class FacebookAuthCredential extends AuthCredential {

    @NonNull
    public static final Parcelable.Creator<FacebookAuthCredential> CREATOR = new C1272LLlI1();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7215ill;

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new FacebookAuthCredential(this.f7215ill);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return FacebookSdk.FACEBOOK_COM;
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return FacebookSdk.FACEBOOK_COM;
    }

    public FacebookAuthCredential(String str) {
        this.f7215ill = Preconditions.checkNotEmpty(str);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static zzahr m6443I(FacebookAuthCredential facebookAuthCredential, String str) {
        Preconditions.checkNotNull(facebookAuthCredential);
        return new zzahr(null, facebookAuthCredential.f7215ill, facebookAuthCredential.mo6440ili11(), null, null, null, str, null, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7215ill, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
