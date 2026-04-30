package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.FirebaseUserMetadata;
import org.json.JSONException;
import org.json.JSONObject;
import p017IiLi.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@SafeParcelable.Class(creator = "DefaultFirebaseUserMetadataCreator")
public final class zzaf implements FirebaseUserMetadata {
    public static final Parcelable.Creator<zzaf> CREATOR = new ILL();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f7289ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f7290;

    public static zzaf Ilil(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new zzaf(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long I1I() {
        return this.f7289ill;
    }

    public final long IL1Iii() {
        return this.f7290;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final JSONObject m6521iILLL1() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("lastSignInTimestamp", this.f7289ill);
            jSONObject.put("creationTimestamp", this.f7290);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public zzaf(long j, long j2) {
        this.f7289ill = j;
        this.f7290 = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 1, I1I());
        SafeParcelWriter.writeLong(parcel, 2, IL1Iii());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
