package com.google.firebase.auth;

import LLlIiil.L111;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@SafeParcelable.Class(creator = "EmailAuthCredentialCreator")
public class EmailAuthCredential extends AuthCredential {

    @NonNull
    public static final Parcelable.Creator<EmailAuthCredential> CREATOR = new L111();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f7210IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f7211L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f7212LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7213ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7214;

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return new EmailAuthCredential(this.f7213ill, this.f7214, this.f7211L11, this.f7212LlIl, this.f7210IIiI);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return !TextUtils.isEmpty(this.f7214) ? "password" : "emailLink";
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return "password";
    }

    public final String zzb() {
        return this.f7212LlIl;
    }

    public final String zzc() {
        return this.f7213ill;
    }

    public final String zzd() {
        return this.f7214;
    }

    public final String zze() {
        return this.f7211L11;
    }

    public final boolean zzf() {
        return !TextUtils.isEmpty(this.f7211L11);
    }

    public final boolean zzg() {
        return this.f7210IIiI;
    }

    public EmailAuthCredential(String str, String str2, String str3, String str4, boolean z) {
        this.f7213ill = Preconditions.checkNotEmpty(str);
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f7214 = str2;
        this.f7211L11 = str3;
        this.f7212LlIl = str4;
        this.f7210IIiI = z;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final EmailAuthCredential m6442I(FirebaseUser firebaseUser) {
        this.f7212LlIl = firebaseUser.zze();
        this.f7210IIiI = true;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7213ill, false);
        SafeParcelWriter.writeString(parcel, 2, this.f7214, false);
        SafeParcelWriter.writeString(parcel, 3, this.f7211L11, false);
        SafeParcelWriter.writeString(parcel, 4, this.f7212LlIl, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.f7210IIiI);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
