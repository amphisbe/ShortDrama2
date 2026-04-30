package com.google.firebase.auth;

import LLlIiil.I11li1;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@SafeParcelable.Class(creator = "PhoneAuthCredentialCreator")
public class PhoneAuthCredential extends AuthCredential implements Cloneable {

    @NonNull
    public static final Parcelable.Creator<PhoneAuthCredential> CREATOR = new I11li1();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f7250IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f7251L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f7252LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7253ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7254;

    public final PhoneAuthCredential I1(boolean z) {
        this.f7252LlIl = false;
        return this;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static PhoneAuthCredential m6501iiIIi11(String str, String str2) {
        return new PhoneAuthCredential(str, str2, null, true, null);
    }

    public static PhoneAuthCredential lL(String str, String str2) {
        return new PhoneAuthCredential(null, null, str, true, str2);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String m6502I() {
        return this.f7254;
    }

    public /* synthetic */ Object clone() {
        return new PhoneAuthCredential(this.f7253ill, m6502I(), this.f7251L11, this.f7252LlIl, this.f7250IIiI);
    }

    @Override // com.google.firebase.auth.AuthCredential
    public String iI() {
        return "phone";
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: ili丨11 */
    public String mo6440ili11() {
        return "phone";
    }

    public final String zzb() {
        return this.f7251L11;
    }

    public final String zzc() {
        return this.f7253ill;
    }

    public final String zzd() {
        return this.f7250IIiI;
    }

    public final boolean zze() {
        return this.f7252LlIl;
    }

    public PhoneAuthCredential(String str, String str2, String str3, boolean z, String str4) {
        boolean z2;
        if ((!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) || (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4))) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2, "Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.");
        this.f7253ill = str;
        this.f7254 = str2;
        this.f7251L11 = str3;
        this.f7252LlIl = z;
        this.f7250IIiI = str4;
    }

    @Override // com.google.firebase.auth.AuthCredential
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public final AuthCredential mo6439LlLiLL() {
        return (PhoneAuthCredential) clone();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7253ill, false);
        SafeParcelWriter.writeString(parcel, 2, m6502I(), false);
        SafeParcelWriter.writeString(parcel, 4, this.f7251L11, false);
        SafeParcelWriter.writeBoolean(parcel, 5, this.f7252LlIl);
        SafeParcelWriter.writeString(parcel, 6, this.f7250IIiI, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
