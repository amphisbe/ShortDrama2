package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzrj implements zzqo {
    public zzrj(zzri zzriVar) {
    }

    public static int zza(int i, int i2, int i3) {
        return zzgst.zza(((((long) i) * ((long) i2)) * ((long) i3)) / 1000000);
    }

    public static final int zzb(int i, int i2, int i3, int i4, int i5, int i6) {
        int iZzc;
        int i7 = 250000;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i2 == 5) {
                    i7 = 500000;
                } else if (i2 == 8) {
                    i7 = 1000000;
                    i2 = 8;
                }
                if (i6 != -1) {
                    iZzc = zzgsm.zzb(i6, 8, RoundingMode.CEILING);
                } else {
                    iZzc = zzc(i2);
                }
                return zzgst.zza((((long) i7) * ((long) iZzc)) / 1000000);
            }
            return zzgst.zza((((long) zzc(i2)) * 50000000) / 1000000);
        }
        int iZza = zza(250000, i5, i4);
        int iZza2 = zza(750000, i5, i4);
        String str = zzep.zza;
        return Math.max(iZza, Math.min(i * 4, iZza2));
    }

    private static int zzc(int i) {
        boolean z;
        int iZzf = zzade.zzf(i);
        if (iZzf != -2147483647) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zzh(z);
        return iZzf;
    }
}
