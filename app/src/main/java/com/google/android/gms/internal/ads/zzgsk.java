package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgsk {
    public static long zza(double d) {
        zzgmd.zzb(zzb(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        if (exponent == -1023) {
            return jDoubleToRawLongBits + jDoubleToRawLongBits;
        }
        return jDoubleToRawLongBits | 4503599627370496L;
    }

    public static boolean zzb(double d) {
        if (Math.getExponent(d) <= 1023) {
            return true;
        }
        return false;
    }
}
