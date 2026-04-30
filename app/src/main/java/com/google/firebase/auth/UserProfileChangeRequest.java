package com.google.firebase.auth;

import LLlIiil.LlLLL;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@SafeParcelable.Class(creator = "UserProfileChangeRequestCreator")
@SafeParcelable.Reserved({1})
public class UserProfileChangeRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UserProfileChangeRequest> CREATOR = new LlLLL();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Uri f7266IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f7267L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f7268LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7269ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7270;

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26790I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26791IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Uri f26792ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f7271IL;

        public UserProfileChangeRequest IL1Iii() {
            String str = this.f26791IL1Iii;
            Uri uri = this.f26792ILil;
            return new UserProfileChangeRequest(str, uri == null ? null : uri.toString(), this.f26790I1I, this.f7271IL);
        }
    }

    public String getDisplayName() {
        return this.f7269ill;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public Uri m6508ili11() {
        return this.f7266IIiI;
    }

    public final String zza() {
        return this.f7270;
    }

    public final boolean zzb() {
        return this.f7267L11;
    }

    public final boolean zzc() {
        return this.f7268LlIl;
    }

    public UserProfileChangeRequest(String str, String str2, boolean z, boolean z2) {
        Uri uri;
        this.f7269ill = str;
        this.f7270 = str2;
        this.f7267L11 = z;
        this.f7268LlIl = z2;
        if (TextUtils.isEmpty(str2)) {
            uri = null;
        } else {
            uri = Uri.parse(str2);
        }
        this.f7266IIiI = uri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 3, this.f7270, false);
        SafeParcelWriter.writeBoolean(parcel, 4, this.f7267L11);
        SafeParcelWriter.writeBoolean(parcel, 5, this.f7268LlIl);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
