package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzaog {
    public static int zza(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long zzb(zzeg zzegVar, int i, int i2) {
        zzegVar.zzh(i);
        if (zzegVar.zzd() >= 5) {
            int iZzB = zzegVar.zzB();
            if ((8388608 & iZzB) == 0 && ((iZzB >> 8) & 8191) == i2 && (iZzB & 32) != 0 && zzegVar.zzs() >= 7 && zzegVar.zzd() >= 7 && (zzegVar.zzs() & 16) == 16) {
                byte[] bArr = new byte[6];
                zzegVar.zzm(bArr, 0, 6);
                long j = bArr[0];
                long j2 = bArr[1];
                long j3 = bArr[2];
                long j4 = bArr[3] & 255;
                return ((j & 255) << 25) | ((j2 & 255) << 17) | ((j3 & 255) << 9) | (j4 + j4) | ((((long) bArr[4]) & 255) >> 7);
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }
}
