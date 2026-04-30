package com.google.common.math;

import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I {
    public static boolean I1I(double d) {
        if (Math.getExponent(d) <= 1023) {
            return true;
        }
        return false;
    }

    public static double IL1Iii(double d) {
        LlLI1.m409IL(!Double.isNaN(d));
        return Math.max(d, 0.0d);
    }

    public static long ILil(double d) {
        LlLI1.Ilil(I1I(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        if (exponent == -1023) {
            return jDoubleToRawLongBits << 1;
        }
        return jDoubleToRawLongBits | 4503599627370496L;
    }

    public static double Ilil(double d) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m6334IL(double d) {
        if (Math.getExponent(d) >= -1022) {
            return true;
        }
        return false;
    }
}
