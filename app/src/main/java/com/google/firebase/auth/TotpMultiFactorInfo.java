package com.google.firebase.auth;

import LLlIiil.l;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzahp;
import com.google.android.gms.internal.p086firebaseauthapi.zzzh;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@SafeParcelable.Class(creator = "TotpMultiFactorInfoCreator")
public class TotpMultiFactorInfo extends MultiFactorInfo {

    @NonNull
    public static final Parcelable.Creator<TotpMultiFactorInfo> CREATOR = new l();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final long f7260L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final zzahp f7261LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7262ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7263;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static TotpMultiFactorInfo m6506I(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
        }
        long jOptLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") == null) {
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        return new TotpMultiFactorInfo(jSONObject.optString("uid"), jSONObject.optString("displayName"), jOptLong, new zzahp());
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public String mo6497LlLiLL() {
        return this.f7262ill;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public String getDisplayName() {
        return this.f7263;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public String iI() {
        return "totp";
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    /* JADX INFO: renamed from: ili丨11 */
    public long mo6498ili11() {
        return this.f7260L11;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f7262ill);
            jSONObject.putOpt("displayName", this.f7263);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f7260L11));
            jSONObject.putOpt("totpInfo", this.f7261LlIl);
            return jSONObject;
        } catch (JSONException e) {
            throw new zzzh(e);
        }
    }

    public TotpMultiFactorInfo(String str, String str2, long j, zzahp zzahpVar) {
        this.f7262ill = Preconditions.checkNotEmpty(str);
        this.f7263 = str2;
        this.f7260L11 = j;
        this.f7261LlIl = (zzahp) Preconditions.checkNotNull(zzahpVar, "totpInfo cannot be null.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, mo6497LlLiLL(), false);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeLong(parcel, 3, mo6498ili11());
        SafeParcelWriter.writeParcelable(parcel, 4, this.f7261LlIl, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
