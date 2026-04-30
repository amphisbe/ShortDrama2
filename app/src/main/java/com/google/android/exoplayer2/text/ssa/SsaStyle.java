package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016IiL.I1I;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class SsaStyle {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Integer f26177I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26178IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26179ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f26180Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final float f5946IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean f5947IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f5948iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f5949lLi1LL;

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26187IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final PointF f26188ILil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final Pattern f26185I1I = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final Pattern f5955IL = Pattern.compile(Util.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Pattern f26186Ilil = Pattern.compile(Util.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final Pattern f5956lLi1LL = Pattern.compile("\\\\an(\\d+)");

        public static PointF I1I(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f5955IL.matcher(str);
            Matcher matcher2 = f26186Ilil.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    Log.i("SsaStyle.Overrides", sb.toString());
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) Assertions.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) Assertions.checkNotNull(strGroup2)).trim()));
        }

        public static int IL1Iii(String str) {
            Matcher matcher = f5956lLi1LL.matcher(str);
            if (matcher.find()) {
                return SsaStyle.m5334IL((String) Assertions.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        public static ILil ILil(String str) {
            Matcher matcher = f26185I1I.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) Assertions.checkNotNull(matcher.group(1));
                try {
                    PointF pointFI1I = I1I(str2);
                    if (pointFI1I != null) {
                        pointF = pointFI1I;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iIL1Iii = IL1Iii(str2);
                    if (iIL1Iii != -1) {
                        i = iIL1Iii;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new ILil(i, pointF);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static String m5337IL(String str) {
            return f26185I1I.matcher(str).replaceAll("");
        }

        public ILil(int i, PointF pointF) {
            this.f26187IL1Iii = i;
            this.f26188ILil = pointF;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    public static boolean I1I(int i) {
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
                return true;
            default:
                return false;
        }
    }

    public static boolean Ilil(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            Log.w("SsaStyle", sb.toString(), e);
            return false;
        }
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f26181I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26182IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26183ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f26184Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f5950IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final int f5951IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final int f5952L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int f5953iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int f5954lLi1LL;

        public static IL1Iii IL1Iii(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                String strIlil = I1I.Ilil(strArrSplit[i9].trim());
                strIlil.getClass();
                switch (strIlil) {
                    case "italic":
                        i6 = i9;
                        break;
                    case "underline":
                        i7 = i9;
                        break;
                    case "strikeout":
                        i8 = i9;
                        break;
                    case "primarycolour":
                        i3 = i9;
                        break;
                    case "bold":
                        i5 = i9;
                        break;
                    case "name":
                        i = i9;
                        break;
                    case "fontsize":
                        i4 = i9;
                        break;
                    case "alignment":
                        i2 = i9;
                        break;
                }
            }
            if (i != -1) {
                return new IL1Iii(i, i2, i3, i4, i5, i6, i7, i8, strArrSplit.length);
            }
            return null;
        }

        public IL1Iii(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f26182IL1Iii = i;
            this.f26183ILil = i2;
            this.f26181I1I = i3;
            this.f5950IL = i4;
            this.f26184Ilil = i5;
            this.f5954lLi1LL = i6;
            this.f5953iILLL1 = i7;
            this.f5951IiL = i8;
            this.f5952L11I = i9;
        }
    }

    public static SsaStyle ILil(String str, IL1Iii iL1Iii) {
        Assertions.checkArgument(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = iL1Iii.f5952L11I;
        if (length != i) {
            Log.w("SsaStyle", Util.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[iL1Iii.f26182IL1Iii].trim();
            int i2 = iL1Iii.f26183ILil;
            int iM5334IL = i2 != -1 ? m5334IL(strArrSplit[i2].trim()) : -1;
            int i3 = iL1Iii.f26181I1I;
            Integer numM5336lLi1LL = i3 != -1 ? m5336lLi1LL(strArrSplit[i3].trim()) : null;
            int i4 = iL1Iii.f5950IL;
            float fM5335iILLL1 = i4 != -1 ? m5335iILLL1(strArrSplit[i4].trim()) : -3.4028235E38f;
            int i5 = iL1Iii.f26184Ilil;
            boolean z = i5 != -1 && Ilil(strArrSplit[i5].trim());
            int i6 = iL1Iii.f5954lLi1LL;
            boolean z2 = i6 != -1 && Ilil(strArrSplit[i6].trim());
            int i7 = iL1Iii.f5953iILLL1;
            boolean z3 = i7 != -1 && Ilil(strArrSplit[i7].trim());
            int i8 = iL1Iii.f5951IiL;
            return new SsaStyle(strTrim, iM5334IL, numM5336lLi1LL, fM5335iILLL1, z, z2, z3, i8 != -1 && Ilil(strArrSplit[i8].trim()));
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(str.length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            Log.w("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Integer m5336lLi1LL(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.checkArgument(j <= 4294967295L);
            return Integer.valueOf(Color.argb(L11I.Ilil(((j >> 24) & 255) ^ 255), L11I.Ilil(j & 255), L11I.Ilil((j >> 8) & 255), L11I.Ilil((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            Log.w("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    public SsaStyle(String str, int i, Integer num, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f26178IL1Iii = str;
        this.f26179ILil = i;
        this.f26177I1I = num;
        this.f5946IL = f;
        this.f26180Ilil = z;
        this.f5949lLi1LL = z2;
        this.f5948iILLL1 = z3;
        this.f5947IiL = z4;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m5334IL(String str) {
        String str2;
        try {
            int i = Integer.parseInt(str.trim());
            if (I1I(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = "Ignoring unknown alignment: ".concat(strValueOf);
        } else {
            str2 = new String("Ignoring unknown alignment: ");
        }
        Log.w("SsaStyle", str2);
        return -1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static float m5335iILLL1(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
            sb.append("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            Log.w("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }
}
