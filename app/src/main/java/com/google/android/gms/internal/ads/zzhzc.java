package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzhzc {
    private static volatile int zza = 100;

    public abstract void zza(Object obj, int i, long j);

    public abstract void zzb(Object obj, int i, int i2);

    public abstract void zzc(Object obj, int i, long j);

    public abstract void zzd(Object obj, int i, zzhvi zzhviVar);

    public abstract void zze(Object obj, int i, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract Object zzh(Object obj);

    public abstract void zzi(Object obj, Object obj2);

    public abstract void zzj(Object obj);

    public final boolean zzk(Object obj, zzhym zzhymVar, int i) throws IOException {
        int iZzc = zzhymVar.zzc();
        int i2 = iZzc >>> 3;
        int i3 = iZzc & 7;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 == 5) {
                                zzb(obj, i2, zzhymVar.zzk());
                                return true;
                            }
                            throw new zzhxc("Protocol message tag had invalid wire type.");
                        }
                        if (i != 0) {
                            return false;
                        }
                        throw new zzhxd("Protocol message end-group tag did not match expected tag.");
                    }
                    Object objZzf = zzf();
                    int i4 = i2 << 3;
                    int i5 = i + 1;
                    if (i5 < zza) {
                        while (zzhymVar.zzb() != Integer.MAX_VALUE && zzk(objZzf, zzhymVar, i5)) {
                        }
                        if ((i4 | 4) == zzhymVar.zzc()) {
                            zze(obj, i2, zzg(objZzf));
                            return true;
                        }
                        throw new zzhxd("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new zzhxd("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                zzd(obj, i2, zzhymVar.zzq());
                return true;
            }
            zzc(obj, i2, zzhymVar.zzj());
            return true;
        }
        zza(obj, i2, zzhymVar.zzh());
        return true;
    }
}
