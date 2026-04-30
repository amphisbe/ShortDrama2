package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzaln implements zzaki {
    private final zzeg zza = new zzeg();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i, int i2, zzakh zzakhVar, zzdg zzdgVar) {
        String strZzK;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        zzeg zzegVar = this.zza;
        zzegVar.zzb(bArr, i + i2);
        zzegVar.zzh(i);
        int i13 = 1;
        int i14 = 0;
        int i15 = 2;
        zzgmd.zza(zzegVar.zzd() >= 2);
        int iZzt = zzegVar.zzt();
        if (iZzt == 0) {
            strZzK = "";
        } else {
            int iZzg = zzegVar.zzg();
            Charset charsetZzR = zzegVar.zzR();
            int iZzg2 = zzegVar.zzg() - iZzg;
            if (charsetZzR == null) {
                charsetZzR = StandardCharsets.UTF_8;
            }
            strZzK = zzegVar.zzK(iZzt - iZzg2, charsetZzR);
        }
        if (strZzK.isEmpty()) {
            zzdgVar.zza(new zzaka(zzgpe.zzi(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strZzK);
        int i16 = this.zzc;
        zzb(spannableStringBuilder, i16, 0, 0, spannableStringBuilder.length(), 16711680);
        int i17 = i16;
        int i18 = this.zzd;
        zzc(spannableStringBuilder, i18, -1, 0, spannableStringBuilder.length(), 16711680);
        int i19 = i18;
        String str = this.zze;
        int length = spannableStringBuilder.length();
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fMax = this.zzf;
        while (zzegVar.zzd() >= 8) {
            int iZzg3 = zzegVar.zzg();
            int iZzB = zzegVar.zzB();
            int iZzB2 = zzegVar.zzB();
            if (iZzB2 == 1937013100) {
                zzgmd.zza(zzegVar.zzd() >= i15 ? i13 : i14);
                int iZzt2 = zzegVar.zzt();
                int i20 = i14;
                while (i20 < iZzt2) {
                    zzgmd.zza(zzegVar.zzd() >= 12 ? i13 : i14);
                    int iZzt3 = zzegVar.zzt();
                    int iZzt4 = zzegVar.zzt();
                    zzegVar.zzk(i15);
                    int i21 = iZzt2;
                    int iZzs = zzegVar.zzs();
                    zzegVar.zzk(i13);
                    int iZzB3 = zzegVar.zzB();
                    int i22 = i13;
                    int i23 = i15;
                    if (iZzt4 > spannableStringBuilder.length()) {
                        int length2 = spannableStringBuilder.length();
                        i7 = i17;
                        i8 = i19;
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzt4).length() + 44 + String.valueOf(length2).length() + 2);
                        sb.append("Truncating styl end (");
                        sb.append(iZzt4);
                        sb.append(") to cueText.length() (");
                        sb.append(length2);
                        sb.append(").");
                        zzdt.zzc("Tx3gParser", sb.toString());
                        iZzt4 = spannableStringBuilder.length();
                    } else {
                        i7 = i17;
                        i8 = i19;
                    }
                    if (iZzt3 >= iZzt4) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzt3).length() + 36 + String.valueOf(iZzt4).length() + 2);
                        sb2.append("Ignoring styl with start (");
                        sb2.append(iZzt3);
                        sb2.append(") >= end (");
                        sb2.append(iZzt4);
                        sb2.append(").");
                        zzdt.zzc("Tx3gParser", sb2.toString());
                        i11 = i7;
                        i10 = i20;
                        i9 = i21;
                        i12 = i8;
                    } else {
                        i9 = i21;
                        i10 = i20;
                        int i24 = i7;
                        zzb(spannableStringBuilder, iZzs, i24, iZzt3, iZzt4, 0);
                        i11 = i24;
                        i12 = i8;
                        zzc(spannableStringBuilder, iZzB3, i12, iZzt3, iZzt4, 0);
                    }
                    i15 = i23;
                    iZzt2 = i9;
                    i17 = i11;
                    i19 = i12;
                    i13 = i22;
                    i20 = i10 + 1;
                    i14 = 0;
                }
                i3 = i13;
                i4 = i19;
                i5 = i17;
                i6 = i15;
            } else {
                i3 = i13;
                int i25 = i15;
                i4 = i19;
                i5 = i17;
                if (iZzB2 == 1952608120 && this.zzb) {
                    i6 = i25;
                    zzgmd.zza(zzegVar.zzd() >= i6 ? i3 : 0);
                    float fZzt = zzegVar.zzt();
                    int i26 = this.zzg;
                    String str2 = zzep.zza;
                    fMax = Math.max(0.0f, Math.min(fZzt / i26, 0.95f));
                } else {
                    i6 = i25;
                }
            }
            zzegVar.zzh(iZzg3 + iZzB);
            i17 = i5;
            i15 = i6;
            i19 = i4;
            i14 = 0;
            i13 = i3;
        }
        zzcl zzclVar = new zzcl();
        zzclVar.zza(spannableStringBuilder);
        zzclVar.zzf(fMax, 0);
        zzclVar.zzg(0);
        zzdgVar.zza(new zzaka(zzgpe.zzj(zzclVar.zzr()), -9223372036854775807L, -9223372036854775807L));
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = i & 1;
            int i8 = i & 2;
            boolean z = true;
            if (i7 != 0) {
                if (i8 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                    z = false;
                }
            } else if (i8 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            } else {
                z = false;
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (i7 != 0 || z) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    public zzaln(List list) {
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.zzc = bArr[24];
            this.zzd = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.zze = true == "Serif".equals(zzep.zzj(bArr, 43, bArr.length + (-43))) ? "serif" : "sans-serif";
            int i = bArr[25] * 20;
            this.zzg = i;
            boolean z = (bArr[0] & 32) != 0;
            this.zzb = z;
            if (z) {
                this.zzf = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.95f));
                return;
            } else {
                this.zzf = 0.85f;
                return;
            }
        }
        this.zzc = 0;
        this.zzd = -1;
        this.zze = "sans-serif";
        this.zzb = false;
        this.zzf = 0.85f;
        this.zzg = -1;
    }
}
