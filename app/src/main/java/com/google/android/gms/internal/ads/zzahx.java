package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzahx implements zzahu {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzahx(long j, int i, long j2, int i2, long j3, @Nullable long[] jArr) {
        this.zza = j;
        this.zzb = i;
        this.zzc = j2;
        this.zzd = i2;
        this.zze = j3;
        this.zzg = jArr;
        this.zzf = j3 != -1 ? j + j3 : -1L;
    }

    private final long zzh(int i) {
        return (this.zzc * ((long) i)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final boolean zzb() {
        return this.zzg != null;
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final long zzf() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final int zzg() {
        return this.zzd;
    }

    @Nullable
    public static zzahx zzd(zzahw zzahwVar, long j) {
        long jZzb = zzahwVar.zzb();
        if (jZzb == -9223372036854775807L) {
            return null;
        }
        zzadw zzadwVar = zzahwVar.zza;
        return new zzahx(j, zzadwVar.zzc, jZzb, zzadwVar.zzf, zzahwVar.zzc, zzahwVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final zzaeb zzc(long j) {
        double d;
        if (!zzb()) {
            zzaee zzaeeVar = new zzaee(0L, this.zza + ((long) this.zzb));
            return new zzaeb(zzaeeVar, zzaeeVar);
        }
        long j2 = this.zzc;
        String str = zzep.zza;
        long jMax = Math.max(0L, Math.min(j, j2));
        double d2 = (jMax * 100.0d) / j2;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i = (int) d2;
                long[] jArr = this.zzg;
                jArr.getClass();
                double d4 = jArr[i];
                if (i == 99) {
                    d = 256.0d;
                } else {
                    d = jArr[i + 1];
                }
                d3 = d4 + ((d2 - ((double) i)) * (d - d4));
            }
        }
        long j3 = this.zze;
        zzaee zzaeeVar2 = new zzaee(jMax, this.zza + Math.max(this.zzb, Math.min(Math.round((d3 / 256.0d) * j3), j3 - 1)));
        return new zzaeb(zzaeeVar2, zzaeeVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzahu
    public final long zze(long j) {
        long j2;
        double d;
        if (zzb()) {
            long j3 = j - this.zza;
            if (j3 > this.zzb) {
                long[] jArr = this.zzg;
                jArr.getClass();
                double d2 = (j3 * 256.0d) / this.zze;
                int iZzm = zzep.zzm(jArr, (long) d2, true, true);
                long jZzh = zzh(iZzm);
                long j4 = jArr[iZzm];
                int i = iZzm + 1;
                long jZzh2 = zzh(i);
                if (iZzm == 99) {
                    j2 = 256;
                } else {
                    j2 = jArr[i];
                }
                if (j4 == j2) {
                    d = 0.0d;
                } else {
                    d = (d2 - j4) / (j2 - j4);
                }
                return jZzh + Math.round(d * (jZzh2 - jZzh));
            }
            return 0L;
        }
        return 0L;
    }
}
