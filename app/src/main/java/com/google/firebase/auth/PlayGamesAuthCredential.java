package com.google.firebase.auth;

import LLlIiil.llliI;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@SafeParcelable.Class(creator = "PlayGamesAuthCredentialCreator")
public class PlayGamesAuthCredential extends AuthCredential {

    @NonNull
    public static final Parcelable.Creator<PlayGamesAuthCredential> CREATOR = new llliI();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7259ill;

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new PlayGamesAuthCredential(this.f7259ill);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return "playgames.google.com";
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return "playgames.google.com";
    }

    public PlayGamesAuthCredential(String str) {
        this.f7259ill = Preconditions.checkNotEmpty(str);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static zzahr m6505I(PlayGamesAuthCredential playGamesAuthCredential, String str) {
        Preconditions.checkNotNull(playGamesAuthCredential);
        return new zzahr(null, null, playGamesAuthCredential.mo6440ili11(), null, null, playGamesAuthCredential.f7259ill, str, null, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7259ill, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
