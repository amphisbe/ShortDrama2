package com.google.firebase.auth;

import LLlIiil.iIlLiL;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzal;
import com.google.android.gms.internal.p086firebaseauthapi.zzao;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@SafeParcelable.Class(creator = "PasskeyInfoCreator")
public final class zzan extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzan> CREATOR = new iIlLiL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f7319L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7320ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7321;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final JSONObject m6526LlLiLL(zzan zzanVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("credentialId", zzanVar.f7320ill);
        jSONObject.put("name", zzanVar.f7321);
        jSONObject.put("displayName", zzanVar.f7319L11);
        return jSONObject;
    }

    public static final zzan iI(JSONObject jSONObject) {
        return new zzan(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static zzal m6527ili11(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return zzal.zza(new ArrayList());
        }
        zzao zzaoVarZzg = zzal.zzg();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            zzaoVarZzg.zza(new zzan(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName")));
        }
        return zzaoVarZzg.zza();
    }

    public zzan(String str, String str2, String str3) {
        this.f7320ill = str;
        this.f7321 = str2;
        this.f7319L11 = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7320ill, false);
        SafeParcelWriter.writeString(parcel, 2, this.f7321, false);
        SafeParcelWriter.writeString(parcel, 3, this.f7319L11, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
