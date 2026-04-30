package com.google.firebase.auth;

import LLlIiil.C1269ILl;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@SafeParcelable.Class(creator = "ActionCodeSettingsCreator")
public class ActionCodeSettings extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActionCodeSettings> CREATOR = new C1269ILl();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f7197I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final boolean f7198IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f7199ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f7200L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final boolean f26747LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f7201LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f7202iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f7203ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final String f7204lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String f7205li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f7206;

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f26748I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26749IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f26750ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f26751Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f7207IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public String f7208iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f7209lLi1LL;

        public IL1Iii() {
            this.f7209lLi1LL = false;
        }

        public ActionCodeSettings IL1Iii() {
            if (this.f26749IL1Iii != null) {
                return new ActionCodeSettings(this);
            }
            throw new IllegalArgumentException("Cannot build ActionCodeSettings with null URL. Call #setUrl(String) before calling build()");
        }
    }

    public final int zza() {
        return this.f7197I1L11L;
    }

    public ActionCodeSettings(IL1Iii iL1Iii) {
        this.f7203ill = iL1Iii.f26749IL1Iii;
        this.f7206 = iL1Iii.f26750ILil;
        this.f7200L11 = null;
        this.f7201LlIl = iL1Iii.f26748I1I;
        this.f7198IIiI = iL1Iii.f7207IL;
        this.f7204lliiI1 = iL1Iii.f26751Ilil;
        this.f26747LLL = iL1Iii.f7209lLi1LL;
        this.f7199ILLIi = iL1Iii.f7208iILLL1;
        this.f7205li11 = null;
    }

    public static IL1Iii lL() {
        return new IL1Iii();
    }

    public String I1() {
        return this.f7203ill;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String m6431I() {
        return this.f7201LlIl;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String m6432LlLiLL() {
        return this.f7204lliiI1;
    }

    public boolean iI() {
        return this.f7198IIiI;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String m6433iiIIi11() {
        return this.f7206;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean m6434ili11() {
        return this.f26747LLL;
    }

    public final void zza(int i) {
        this.f7197I1L11L = i;
    }

    public final String zzc() {
        return this.f7199ILLIi;
    }

    public final String zzd() {
        return this.f7200L11;
    }

    public final String zze() {
        return this.f7205li11;
    }

    public final String zzf() {
        return this.f7202iI1iI;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, I1(), false);
        SafeParcelWriter.writeString(parcel, 2, m6433iiIIi11(), false);
        SafeParcelWriter.writeString(parcel, 3, this.f7200L11, false);
        SafeParcelWriter.writeString(parcel, 4, m6431I(), false);
        SafeParcelWriter.writeBoolean(parcel, 5, iI());
        SafeParcelWriter.writeString(parcel, 6, m6432LlLiLL(), false);
        SafeParcelWriter.writeBoolean(parcel, 7, m6434ili11());
        SafeParcelWriter.writeString(parcel, 8, this.f7202iI1iI, false);
        SafeParcelWriter.writeInt(parcel, 9, this.f7197I1L11L);
        SafeParcelWriter.writeString(parcel, 10, this.f7199ILLIi, false);
        SafeParcelWriter.writeString(parcel, 11, this.f7205li11, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public ActionCodeSettings(String str, String str2, String str3, String str4, boolean z, String str5, boolean z2, String str6, int i, String str7, String str8) {
        this.f7203ill = str;
        this.f7206 = str2;
        this.f7200L11 = str3;
        this.f7201LlIl = str4;
        this.f7198IIiI = z;
        this.f7204lliiI1 = str5;
        this.f26747LLL = z2;
        this.f7202iI1iI = str6;
        this.f7197I1L11L = i;
        this.f7199ILLIi = str7;
        this.f7205li11 = str8;
    }
}
