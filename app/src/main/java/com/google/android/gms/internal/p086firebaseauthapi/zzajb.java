package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class zzajb {
    private static volatile int zze = 100;
    int zza;
    int zzb;
    int zzc;
    zzajf zzd;

    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zze(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract double zza() throws IOException;

    public abstract int zza(int i) throws zzakf;

    public abstract float zzb() throws IOException;

    public abstract void zzb(int i) throws zzakf;

    public abstract int zzc();

    public abstract void zzc(int i);

    public abstract int zzd() throws IOException;

    public abstract boolean zzd(int i) throws IOException;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    public abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zzaip zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;

    private zzajb() {
        this.zzb = zze;
        this.zzc = Integer.MAX_VALUE;
    }

    public static zzajb zza(byte[] bArr, int i, int i2, boolean z) {
        zzaja zzajaVar = new zzaja(bArr, i, i2, z);
        try {
            zzajaVar.zza(i2);
            return zzajaVar;
        } catch (zzakf e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void zzv() throws IOException {
        int iZzi;
        do {
            iZzi = zzi();
            if (iZzi != 0) {
                int i = this.zza;
                if (i < this.zzb) {
                    this.zza = i + 1;
                    this.zza--;
                } else {
                    throw zzakf.zzh();
                }
            } else {
                return;
            }
        } while (zzd(iZzi));
    }
}
