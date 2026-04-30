package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzalb {
    public final String zza;
    public final int zzb;

    @Nullable
    @ColorInt
    public final Integer zzc;

    @Nullable
    @ColorInt
    public final Integer zzd;
    public final float zze;
    public final boolean zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;
    public final int zzj;

    private zzalb(String str, int i, @Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = num;
        this.zzd = num2;
        this.zze = f;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = z3;
        this.zzi = z4;
        this.zzj = i2;
    }

    private static boolean zze(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            zzdt.zzd("SsaStyle", sb.toString(), e);
            return false;
        }
    }

    @Nullable
    public static zzalb zza(String str, zzakz zzakzVar) {
        zzalb zzalbVar;
        String strTrim;
        int iZzd;
        Integer numZzb;
        Integer numZzb2;
        int i;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        zzgmd.zza(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i3 = zzakzVar.zzk;
        if (length != i3) {
            Object[] objArr = {Integer.valueOf(i3), Integer.valueOf(length), str};
            String str2 = zzep.zza;
            zzdt.zzc("SsaStyle", String.format(Locale.US, "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
            return null;
        }
        try {
            strTrim = strArrSplit[zzakzVar.zza].trim();
            int i4 = zzakzVar.zzb;
            iZzd = i4 != -1 ? zzd(strArrSplit[i4].trim()) : -1;
            int i5 = zzakzVar.zzc;
            numZzb = i5 != -1 ? zzb(strArrSplit[i5].trim()) : null;
            int i6 = zzakzVar.zzd;
            numZzb2 = i6 != -1 ? zzb(strArrSplit[i6].trim()) : null;
            i = zzakzVar.zze;
            f = -3.4028235E38f;
        } catch (RuntimeException e) {
            e = e;
            zzalbVar = null;
        }
        try {
            if (i != -1) {
                String strTrim2 = strArrSplit[i].trim();
                zzalbVar = null;
                try {
                    f = Float.parseFloat(strTrim2);
                } catch (NumberFormatException e2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(strTrim2).length() + 29);
                    sb.append("Failed to parse font size: '");
                    sb.append(strTrim2);
                    sb.append("'");
                    zzdt.zzd("SsaStyle", sb.toString(), e2);
                }
            } else {
                zzalbVar = null;
            }
            int i7 = zzakzVar.zzf;
            if (i7 == -1 || !zze(strArrSplit[i7].trim())) {
                z = false;
                z2 = false;
            } else {
                z = false;
                z2 = true;
            }
            int i8 = zzakzVar.zzg;
            if (i8 == -1 || !zze(strArrSplit[i8].trim())) {
                z3 = z;
                z4 = true;
            } else {
                z4 = true;
                z3 = true;
            }
            int i9 = zzakzVar.zzh;
            boolean z5 = (i9 == -1 || !zze(strArrSplit[i9].trim())) ? z : z4;
            int i10 = zzakzVar.zzi;
            boolean z6 = (i10 == -1 || !zze(strArrSplit[i10].trim())) ? z : z4;
            int i11 = zzakzVar.zzj;
            if (i11 != -1) {
                String strTrim3 = strArrSplit[i11].trim();
                try {
                    int i12 = Integer.parseInt(strTrim3.trim());
                    if (i12 == z4 || i12 == 3) {
                        i2 = i12;
                    }
                } catch (NumberFormatException unused) {
                }
                zzdt.zzc("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim3)));
                i2 = -1;
            } else {
                i2 = -1;
            }
            return new zzalb(strTrim, iZzd, numZzb, numZzb2, f, z2, z3, z5, z6, i2);
        } catch (RuntimeException e3) {
            e = e3;
            StringBuilder sb2 = new StringBuilder(str.length() + 36);
            sb2.append("Skipping malformed 'Style:' line: '");
            sb2.append(str);
            sb2.append("'");
            zzdt.zzd("SsaStyle", sb2.toString(), e);
            return zzalbVar;
        }
    }

    @Nullable
    @ColorInt
    public static Integer zzb(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            zzgmd.zza(j <= 4294967295L);
            return Integer.valueOf(Color.argb(zzgst.zza(((j >> 24) & 255) ^ 255), zzgst.zza(j & 255), zzgst.zza((j >> 8) & 255), zzgst.zza((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            zzdt.zzd("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzd(String str) {
        int i;
        try {
            i = Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return i;
            default:
                zzdt.zzc("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(str)));
                return -1;
        }
    }
}
