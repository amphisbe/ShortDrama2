package com.google.firebase.auth;

import LLlIiil.I11L;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SafeParcelable.Class(creator = "PhoneMultiFactorInfoCreator")
public class PhoneMultiFactorInfo extends MultiFactorInfo {

    @NonNull
    public static final Parcelable.Creator<PhoneMultiFactorInfo> CREATOR = new I11L();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final long f7255L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f7256LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7257ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7258;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static PhoneMultiFactorInfo m6504I(JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            return new PhoneMultiFactorInfo(jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("phoneNumber"));
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public String mo6497LlLiLL() {
        return this.f7257ill;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public String getDisplayName() {
        return this.f7258;
    }

    public String getPhoneNumber() {
        return this.f7256LlIl;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public String iI() {
        return "phone";
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    /* JADX INFO: renamed from: ili丨11 */
    public long mo6498ili11() {
        return this.f7255L11;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f7257ill);
            jSONObject.putOpt("displayName", this.f7258);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f7255L11));
            jSONObject.putOpt("phoneNumber", this.f7256LlIl);
            return jSONObject;
        } catch (JSONException e) {
            throw new zzzh(e);
        }
    }

    public PhoneMultiFactorInfo(String str, String str2, long j, String str3) {
        this.f7257ill = Preconditions.checkNotEmpty(str);
        this.f7258 = str2;
        this.f7255L11 = j;
        this.f7256LlIl = Preconditions.checkNotEmpty(str3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, mo6497LlLiLL(), false);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeLong(parcel, 3, mo6498ili11());
        SafeParcelWriter.writeString(parcel, 4, getPhoneNumber(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
