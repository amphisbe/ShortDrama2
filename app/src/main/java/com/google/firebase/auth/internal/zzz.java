package com.google.firebase.auth.internal;

import LLlIiil.lIiI;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzage;
import com.google.android.gms.internal.p086firebaseauthapi.zzagr;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;
import p017IiLi.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SafeParcelable.Class(creator = "DefaultAuthUserInfoCreator")
public final class zzz extends AbstractSafeParcelable implements lIiI {
    public static final Parcelable.Creator<zzz> CREATOR = new iILLL1();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f7311I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Uri f7312IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f7313L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f26799LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f7314LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f7315iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7316ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f7317lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7318;

    public zzz(zzagr zzagrVar) {
        Preconditions.checkNotNull(zzagrVar);
        this.f7316ill = zzagrVar.zzd();
        this.f7318 = Preconditions.checkNotEmpty(zzagrVar.zzf());
        this.f7313L11 = zzagrVar.zzb();
        Uri uriZza = zzagrVar.zza();
        if (uriZza != null) {
            this.f7314LlIl = uriZza.toString();
            this.f7312IIiI = uriZza;
        }
        this.f7317lliiI1 = zzagrVar.zzc();
        this.f26799LLL = zzagrVar.zze();
        this.f7315iI1iI = false;
        this.f7311I1L11L = zzagrVar.zzg();
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static zzz m6524LlLiLL(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new zzz(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e) {
            throw new zzzh(e);
        }
    }

    public final String getDisplayName() {
        return this.f7313L11;
    }

    public final String getEmail() {
        return this.f7317lliiI1;
    }

    public final String getPhoneNumber() {
        return this.f26799LLL;
    }

    @Override // LLlIiil.lIiI
    public final String getProviderId() {
        return this.f7318;
    }

    public final boolean iI() {
        return this.f7315iI1iI;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final String m6525ili11() {
        return this.f7316ill;
    }

    public final String zza() {
        return this.f7311I1L11L;
    }

    public final String zzb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f7316ill);
            jSONObject.putOpt("providerId", this.f7318);
            jSONObject.putOpt("displayName", this.f7313L11);
            jSONObject.putOpt("photoUrl", this.f7314LlIl);
            jSONObject.putOpt("email", this.f7317lliiI1);
            jSONObject.putOpt("phoneNumber", this.f26799LLL);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f7315iI1iI));
            jSONObject.putOpt("rawUserInfo", this.f7311I1L11L);
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new zzzh(e);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, m6525ili11(), false);
        SafeParcelWriter.writeString(parcel, 2, getProviderId(), false);
        SafeParcelWriter.writeString(parcel, 3, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 4, this.f7314LlIl, false);
        SafeParcelWriter.writeString(parcel, 5, getEmail(), false);
        SafeParcelWriter.writeString(parcel, 6, getPhoneNumber(), false);
        SafeParcelWriter.writeBoolean(parcel, 7, iI());
        SafeParcelWriter.writeString(parcel, 8, this.f7311I1L11L, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzz(zzage zzageVar, String str) {
        Preconditions.checkNotNull(zzageVar);
        Preconditions.checkNotEmpty(str);
        this.f7316ill = Preconditions.checkNotEmpty(zzageVar.zzi());
        this.f7318 = str;
        this.f7317lliiI1 = zzageVar.zzh();
        this.f7313L11 = zzageVar.zzg();
        Uri uriZzc = zzageVar.zzc();
        if (uriZzc != null) {
            this.f7314LlIl = uriZzc.toString();
            this.f7312IIiI = uriZzc;
        }
        this.f7315iI1iI = zzageVar.zzm();
        this.f7311I1L11L = null;
        this.f26799LLL = zzageVar.zzj();
    }

    public zzz(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        this.f7316ill = str;
        this.f7318 = str2;
        this.f7317lliiI1 = str3;
        this.f26799LLL = str4;
        this.f7313L11 = str5;
        this.f7314LlIl = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f7312IIiI = Uri.parse(this.f7314LlIl);
        }
        this.f7315iI1iI = z;
        this.f7311I1L11L = str7;
    }
}
