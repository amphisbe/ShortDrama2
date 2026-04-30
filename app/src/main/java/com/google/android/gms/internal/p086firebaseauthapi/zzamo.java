package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
abstract class zzamo<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t);

    public abstract B zza();

    public abstract T zza(T t, T t2);

    public abstract void zza(B b, int i, int i2);

    public abstract void zza(B b, int i, long j);

    public abstract void zza(B b, int i, zzaip zzaipVar);

    public abstract void zza(B b, int i, T t);

    public abstract void zza(T t, zzanf zzanfVar) throws IOException;

    public abstract boolean zza(zzals zzalsVar);

    public final boolean zza(B b, zzals zzalsVar, int i) throws IOException {
        int iZzd = zzalsVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 == 0) {
            zzb(b, i2, zzalsVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zza(b, i2, zzalsVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zza((Object) b, i2, zzalsVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzakf.zza();
            }
            zza((Object) b, i2, zzalsVar.zzf());
            return true;
        }
        B bZza = zza();
        int i4 = 4 | (i2 << 3);
        int i5 = i + 1;
        if (i5 >= zza) {
            throw zzakf.zzh();
        }
        while (zzalsVar.zzc() != Integer.MAX_VALUE && zza(bZza, zzalsVar, i5)) {
        }
        if (i4 != zzalsVar.zzd()) {
            throw zzakf.zzb();
        }
        zza(b, i2, zze(bZza));
        return true;
    }

    public abstract int zzb(T t);

    public abstract void zzb(B b, int i, long j);

    public abstract void zzb(T t, zzanf zzanfVar) throws IOException;

    public abstract void zzb(Object obj, B b);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t);

    public abstract T zzd(Object obj);

    public abstract T zze(B b);

    public abstract void zzf(Object obj);
}
