package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzfyo {
    public static String zza(byte[] bArr, boolean z) {
        return zzc(true).zzj(bArr, 0, bArr.length);
    }

    private static zzgrz zzc(boolean z) {
        return z ? zzgrz.zzm().zzh() : zzgrz.zzl();
    }

    public static byte[] zzb(String str, boolean z) throws IllegalArgumentException {
        byte[] bArrZzk = zzc(z).zzk(str);
        if (bArrZzk.length == 0 && str.length() > 0) {
            throw new IllegalArgumentException("Unable to decode ".concat(str));
        }
        return bArrZzk;
    }
}
