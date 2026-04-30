package com.google.firebase.auth;

import LLlIiil.C1;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@SafeParcelable.Class(creator = "TwitterAuthCredentialCreator")
public class TwitterAuthCredential extends AuthCredential {

    @NonNull
    public static final Parcelable.Creator<TwitterAuthCredential> CREATOR = new C1();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7264ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7265;

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new TwitterAuthCredential(this.f7264ill, this.f7265);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return "twitter.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return "twitter.com";
    }

    public TwitterAuthCredential(String str, String str2) {
        this.f7264ill = Preconditions.checkNotEmpty(str);
        this.f7265 = Preconditions.checkNotEmpty(str2);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static zzahr m6507I(TwitterAuthCredential twitterAuthCredential, String str) {
        Preconditions.checkNotNull(twitterAuthCredential);
        return new zzahr(null, twitterAuthCredential.f7264ill, twitterAuthCredential.mo6440ili11(), null, twitterAuthCredential.f7265, null, str, null, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7264ill, false);
        SafeParcelWriter.writeString(parcel, 2, this.f7265, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
