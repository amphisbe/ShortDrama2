package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzzl;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorResolver;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorInfo;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;
import p017IiLi.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@SafeParcelable.Class(creator = "DefaultMultiFactorResolverCreator")
public final class zzaj extends MultiFactorResolver {
    public static final Parcelable.Creator<zzaj> CREATOR = new Ll1();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final zzad f7291IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f7292L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final zze f7293LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f7294ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final List f7295lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final zzao f7296;

    @Override // com.google.firebase.auth.MultiFactorResolver
    /* JADX INFO: renamed from: ili丨11 */
    public final MultiFactorSession mo6499ili11() {
        return this.f7296;
    }

    public zzaj(List list, zzao zzaoVar, String str, zze zzeVar, zzad zzadVar, List list2) {
        this.f7294ill = (List) Preconditions.checkNotNull(list);
        this.f7296 = (zzao) Preconditions.checkNotNull(zzaoVar);
        this.f7292L11 = Preconditions.checkNotEmpty(str);
        this.f7293LlIl = zzeVar;
        this.f7291IIiI = zzadVar;
        this.f7295lliiI1 = (List) Preconditions.checkNotNull(list2);
    }

    public static zzaj iI(zzzl zzzlVar, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        List<MultiFactorInfo> listZzc = zzzlVar.zzc();
        ArrayList arrayList = new ArrayList();
        for (MultiFactorInfo multiFactorInfo : listZzc) {
            if (multiFactorInfo instanceof PhoneMultiFactorInfo) {
                arrayList.add((PhoneMultiFactorInfo) multiFactorInfo);
            }
        }
        List<MultiFactorInfo> listZzc2 = zzzlVar.zzc();
        ArrayList arrayList2 = new ArrayList();
        for (MultiFactorInfo multiFactorInfo2 : listZzc2) {
            if (multiFactorInfo2 instanceof TotpMultiFactorInfo) {
                arrayList2.add((TotpMultiFactorInfo) multiFactorInfo2);
            }
        }
        return new zzaj(arrayList, zzao.m6522ili11(zzzlVar.zzc(), zzzlVar.zzb()), firebaseAuth.I1I().Lil(), zzzlVar.zza(), (zzad) firebaseUser, arrayList2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 1, this.f7294ill, false);
        SafeParcelWriter.writeParcelable(parcel, 2, mo6499ili11(), i, false);
        SafeParcelWriter.writeString(parcel, 3, this.f7292L11, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.f7293LlIl, i, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.f7291IIiI, i, false);
        SafeParcelWriter.writeTypedList(parcel, 6, this.f7295lliiI1, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
