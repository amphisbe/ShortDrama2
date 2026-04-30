package com.google.firebase.auth.internal;

import LLlIiil.IiL;
import LLlIiil.lIiI;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.p086firebaseauthapi.zzagl;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.FirebaseUserMetadata;
import com.google.firebase.auth.zze;
import com.google.firebase.lLi1LL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p017IiLi.C1173il;
import p017IiLi.L11I;
import p017IiLi.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@SafeParcelable.Class(creator = "DefaultFirebaseUserCreator")
public class zzad extends FirebaseUser {
    public static final Parcelable.Creator<zzad> CREATOR = new L11I();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public zzaf f7279I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f7280IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f7281ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f7282L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f26796LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f7283LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public List f26797i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Boolean f7284iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public zzbl f26798iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public zzagl f7285ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f7286lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public zze f7287li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public zzz f7288;

    public zzad(lLi1LL lli1ll, List list) {
        Preconditions.checkNotNull(lli1ll);
        this.f7282L11 = lli1ll.Lil();
        this.f7283LlIl = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f26796LLL = "2";
        I1IILIIL(list);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final synchronized FirebaseUser I1IILIIL(List list) {
        try {
            Preconditions.checkNotNull(list);
            this.f7280IIiI = new ArrayList(list.size());
            this.f7286lliiI1 = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                lIiI liii = (lIiI) list.get(i);
                if (liii.getProviderId().equals("firebase")) {
                    this.f7288 = (zzz) liii;
                } else {
                    this.f7286lliiI1.add(liii.getProviderId());
                }
                this.f7280IIiI.add((zzz) liii);
            }
            if (this.f7288 == null) {
                this.f7288 = (zzz) this.f7280IIiI.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public boolean I1() {
        IiL iiLIL1Iii;
        Boolean bool = this.f7284iI1iI;
        if (bool == null || bool.booleanValue()) {
            zzagl zzaglVar = this.f7285ill;
            String strILil = "";
            if (zzaglVar != null && (iiLIL1Iii = l.IL1Iii(zzaglVar.zzc())) != null) {
                strILil = iiLIL1Iii.ILil();
            }
            boolean z = true;
            if (mo6479LlLiLL().size() > 1 || (strILil != null && strILil.equals("custom"))) {
                z = false;
            }
            this.f7284iI1iI = Boolean.valueOf(z);
        }
        return this.f7284iI1iI.booleanValue();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: I丨 */
    public String mo6478I() {
        Map map;
        zzagl zzaglVar = this.f7285ill;
        if (zzaglVar == null || zzaglVar.zzc() == null || (map = (Map) l.IL1Iii(this.f7285ill.zzc()).IL1Iii().get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    public final void LL(zzaf zzafVar) {
        this.f7279I1L11L = zzafVar;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final List LiL1() {
        return this.f26797i1;
    }

    public final zzad Liil1L1l(String str) {
        this.f26796LLL = str;
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public List mo6479LlLiLL() {
        return this.f7280IIiI;
    }

    @Override // LLlIiil.lIiI
    public String getProviderId() {
        return this.f7288.getProviderId();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public /* synthetic */ LLlIiil.L11I iI() {
        return new C1173il(this);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: iIl1il丨 */
    public final zzagl mo6480iIl1il() {
        return this.f7285ill;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final zze m6517iI1LI() {
        return this.f7287li11;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: iiIIi丨11 */
    public String mo6481iiIIi11() {
        return this.f7288.m6525ili11();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: ili丨11 */
    public FirebaseUserMetadata mo6482ili11() {
        return this.f7279I1L11L;
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final void m6518i1I1I1l(zze zzeVar) {
        this.f7287li11 = zzeVar;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final List m6519iILiiLl() {
        return this.f7280IIiI;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public final /* synthetic */ FirebaseUser mo6483lIIiIlL() {
        this.f7284iI1iI = Boolean.FALSE;
        return this;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final lLi1LL lL() {
        return lLi1LL.m6746ILl(this.f7282L11);
    }

    public final void zza(boolean z) {
        this.f7281ILLIi = z;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final String zze() {
        return this.f7285ill.zzf();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final List zzg() {
        return this.f7286lliiI1;
    }

    public final boolean zzk() {
        return this.f7281ILLIi;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final List m65201() {
        zzbl zzblVar = this.f26798iIilII1;
        return zzblVar != null ? zzblVar.zza() : new ArrayList();
    }

    @Override // com.google.firebase.auth.FirebaseUser
    /* JADX INFO: renamed from: 丨i1丨1丨LL */
    public final void mo6484i11LL(List list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.f26797i1 = list;
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void LI11(List list) {
        this.f26798iIilII1 = zzbl.m6523ili11(list);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final void ill1LI1l(zzagl zzaglVar) {
        this.f7285ill = (zzagl) Preconditions.checkNotNull(zzaglVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, mo6480iIl1il(), i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.f7288, i, false);
        SafeParcelWriter.writeString(parcel, 3, this.f7282L11, false);
        SafeParcelWriter.writeString(parcel, 4, this.f7283LlIl, false);
        SafeParcelWriter.writeTypedList(parcel, 5, this.f7280IIiI, false);
        SafeParcelWriter.writeStringList(parcel, 6, zzg(), false);
        SafeParcelWriter.writeString(parcel, 7, this.f26796LLL, false);
        SafeParcelWriter.writeBooleanObject(parcel, 8, Boolean.valueOf(I1()), false);
        SafeParcelWriter.writeParcelable(parcel, 9, mo6482ili11(), i, false);
        SafeParcelWriter.writeBoolean(parcel, 10, this.f7281ILLIi);
        SafeParcelWriter.writeParcelable(parcel, 11, this.f7287li11, i, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.f26798iIilII1, i, false);
        SafeParcelWriter.writeTypedList(parcel, 13, LiL1(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.FirebaseUser
    public final String zzd() {
        return mo6480iIl1il().zzc();
    }

    public zzad(zzagl zzaglVar, zzz zzzVar, String str, String str2, List list, List list2, String str3, Boolean bool, zzaf zzafVar, boolean z, zze zzeVar, zzbl zzblVar, List list3) {
        this.f7285ill = zzaglVar;
        this.f7288 = zzzVar;
        this.f7282L11 = str;
        this.f7283LlIl = str2;
        this.f7280IIiI = list;
        this.f7286lliiI1 = list2;
        this.f26796LLL = str3;
        this.f7284iI1iI = bool;
        this.f7279I1L11L = zzafVar;
        this.f7281ILLIi = z;
        this.f7287li11 = zzeVar;
        this.f26798iIilII1 = zzblVar;
        this.f26797i1 = list3;
    }
}
