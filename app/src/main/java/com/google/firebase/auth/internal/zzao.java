package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p017IiLi.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@SafeParcelable.Class(creator = "DefaultMultiFactorSessionCreator")
public final class zzao extends MultiFactorSession {
    public static final Parcelable.Creator<zzao> CREATOR = new lIiI();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public zzad f7297IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f7298L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f7299LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f7300ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7301;

    public zzao() {
    }

    public zzao(String str, String str2, List list, List list2, zzad zzadVar) {
        this.f7300ill = str;
        this.f7301 = str2;
        this.f7298L11 = list;
        this.f7299LlIl = list2;
        this.f7297IIiI = zzadVar;
    }

    public final String zzb() {
        return this.f7300ill;
    }

    public final String zzc() {
        return this.f7301;
    }

    public final boolean zzd() {
        return this.f7300ill != null;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static zzao m6522ili11(List list, String str) {
        Preconditions.checkNotNull(list);
        Preconditions.checkNotEmpty(str);
        zzao zzaoVar = new zzao();
        zzaoVar.f7298L11 = new ArrayList();
        zzaoVar.f7299LlIl = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MultiFactorInfo multiFactorInfo = (MultiFactorInfo) it.next();
            if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                zzaoVar.f7298L11.add((PhoneMultiFactorInfo) multiFactorInfo);
            } else if (multiFactorInfo instanceof TotpMultiFactorInfo) {
                zzaoVar.f7299LlIl.add((TotpMultiFactorInfo) multiFactorInfo);
            } else {
                throw new IllegalArgumentException("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: " + multiFactorInfo.iI());
            }
        }
        zzaoVar.f7301 = str;
        return zzaoVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.f7300ill, false);
        SafeParcelWriter.writeString(parcel, 2, this.f7301, false);
        SafeParcelWriter.writeTypedList(parcel, 3, this.f7298L11, false);
        SafeParcelWriter.writeTypedList(parcel, 4, this.f7299LlIl, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.f7297IIiI, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
