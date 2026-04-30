package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzafb {
    private final zzafa zza;
    private final zzaem zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private long[] zzm;
    private int[] zzn;

    private static int zzj(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    public final boolean zzc(int i) {
        return this.zzc == i || this.zzd == i;
    }

    public final void zzd(int i) {
        this.zzg = i;
        this.zzh = i;
    }

    private final long zzh(int i) {
        return (this.zze * ((long) i)) / ((long) this.zzf);
    }

    private final zzaee zzi(int i) {
        return new zzaee(((long) this.zzn[i]) * zzh(1), this.zzm[i]);
    }

    public final void zza(long j, boolean z) {
        if (this.zzl == -1) {
            this.zzl = j;
        }
        if (z) {
            if (this.zzk == this.zzn.length) {
                long[] jArr = this.zzm;
                this.zzm = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.zzn;
                this.zzn = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.zzm;
            int i = this.zzk;
            jArr2[i] = j;
            this.zzn[i] = this.zzj;
            this.zzk = i + 1;
        }
        this.zzj++;
    }

    public final void zzb() {
        int i;
        this.zzm = Arrays.copyOf(this.zzm, this.zzk);
        this.zzn = Arrays.copyOf(this.zzn, this.zzk);
        if ((this.zzc & 1651965952) != 1651965952 || this.zza.zzf == 0 || (i = this.zzk) <= 0) {
            return;
        }
        this.zzf = i;
    }

    public final boolean zze(zzadb zzadbVar) throws IOException {
        int i = this.zzh;
        zzaem zzaemVar = this.zzb;
        int iZzy = i - zzaemVar.zzy(zzadbVar, i, false);
        this.zzh = iZzy;
        boolean z = iZzy == 0;
        if (z) {
            if (this.zzg > 0) {
                zzaemVar.zzx(zzh(this.zzi), Arrays.binarySearch(this.zzn, this.zzi) >= 0 ? 1 : 0, this.zzg, 0, null);
            }
            this.zzi++;
        }
        return z;
    }

    public final void zzf(long j) {
        if (this.zzk == 0) {
            this.zzi = 0;
        } else {
            this.zzi = this.zzn[zzep.zzm(this.zzm, j, true, true)];
        }
    }

    public final zzaeb zzg(long j) {
        if (this.zzk == 0) {
            zzaee zzaeeVar = new zzaee(0L, this.zzl);
            return new zzaeb(zzaeeVar, zzaeeVar);
        }
        int iZzh = (int) (j / zzh(1));
        int iZzl = zzep.zzl(this.zzn, iZzh, true, true);
        if (this.zzn[iZzl] == iZzh) {
            zzaee zzaeeVarZzi = zzi(iZzl);
            return new zzaeb(zzaeeVarZzi, zzaeeVarZzi);
        }
        zzaee zzaeeVarZzi2 = zzi(iZzl);
        int i = iZzl + 1;
        return i < this.zzm.length ? new zzaeb(zzaeeVarZzi2, zzi(i)) : new zzaeb(zzaeeVarZzi2, zzaeeVarZzi2);
    }

    public zzafb(int i, zzafa zzafaVar, zzaem zzaemVar) {
        int i2;
        int iZzj;
        this.zza = zzafaVar;
        int iZzc = zzafaVar.zzc();
        boolean z = true;
        if (iZzc != 1) {
            if (iZzc == 2) {
                iZzc = 2;
            } else {
                z = false;
            }
        }
        zzgmd.zza(z);
        if (iZzc == 2) {
            i2 = 1667497984;
        } else {
            i2 = 1651965952;
        }
        this.zzc = zzj(i, i2);
        this.zze = zzafaVar.zzd();
        this.zzb = zzaemVar;
        if (iZzc == 2) {
            iZzj = zzj(i, 1650720768);
        } else {
            iZzj = -1;
        }
        this.zzd = iZzj;
        this.zzl = -1L;
        this.zzm = new long[512];
        this.zzn = new int[512];
        this.zzf = zzafaVar.zzd;
    }
}
