package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.zze;
import java.util.List;
import p017IiLi.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@SafeParcelable.Class(creator = "DefaultAuthResultCreator")
public final class zzx implements AuthResult {
    public static final Parcelable.Creator<zzx> CREATOR = new IL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public zze f7308L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public zzad f7309ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public zzv f7310;

    public zzx(zzad zzadVar) {
        zzad zzadVar2 = (zzad) Preconditions.checkNotNull(zzadVar);
        this.f7309ill = zzadVar2;
        List listM6519iILiiLl = zzadVar2.m6519iILiiLl();
        this.f7310 = null;
        for (int i = 0; i < listM6519iILiiLl.size(); i++) {
            if (!TextUtils.isEmpty(((zzz) listM6519iILiiLl.get(i)).zza())) {
                this.f7310 = new zzv(((zzz) listM6519iILiiLl.get(i)).getProviderId(), ((zzz) listM6519iILiiLl.get(i)).zza(), zzadVar.zzk());
            }
        }
        if (this.f7310 == null) {
            this.f7310 = new zzv(zzadVar.zzk());
        }
        this.f7308L11 = zzadVar.m6517iI1LI();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final AdditionalUserInfo IL1Iii() {
        return this.f7310;
    }

    @Override // com.google.firebase.auth.AuthResult
    /* JADX INFO: renamed from: l丨Li1LL */
    public final FirebaseUser mo6441lLi1LL() {
        return this.f7309ill;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, mo6441lLi1LL(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, IL1Iii(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.f7308L11, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzx(zzad zzadVar, zzv zzvVar, zze zzeVar) {
        this.f7309ill = zzadVar;
        this.f7310 = zzvVar;
        this.f7308L11 = zzeVar;
    }
}
