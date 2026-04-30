package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.AdditionalUserInfo;
import java.util.Map;
import p017IiLi.LlLLL;
import p017IiLi.i11LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SafeParcelable.Class(creator = "DefaultAdditionalUserInfoCreator")
public final class zzv implements AdditionalUserInfo {
    public static final Parcelable.Creator<zzv> CREATOR = new i11LL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Map f7304L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f7305LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7306ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7307;

    public zzv(boolean z) {
        this.f7305LlIl = z;
        this.f7307 = null;
        this.f7306ill = null;
        this.f7304L11 = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean I1I() {
        return this.f7305LlIl;
    }

    public final String IL1Iii() {
        return this.f7306ill;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, IL1Iii(), false);
        SafeParcelWriter.writeString(parcel, 2, this.f7307, false);
        SafeParcelWriter.writeBoolean(parcel, 3, I1I());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzv(String str, String str2, boolean z) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        this.f7306ill = str;
        this.f7307 = str2;
        this.f7304L11 = LlLLL.m462IL(str2);
        this.f7305LlIl = z;
    }
}
