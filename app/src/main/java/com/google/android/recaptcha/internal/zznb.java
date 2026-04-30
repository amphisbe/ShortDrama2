package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zznb {
    public abstract int zza(Object obj);

    public abstract int zzb(Object obj);

    public abstract Object zzc(Object obj);

    public abstract Object zzd(Object obj);

    public abstract Object zze(Object obj, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract void zzh(Object obj, int i, int i2);

    public abstract void zzi(Object obj, int i, long j);

    public abstract void zzj(Object obj, int i, Object obj2);

    public abstract void zzk(Object obj, int i, zziv zzivVar);

    public abstract void zzl(Object obj, int i, long j);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, Object obj2);

    public abstract void zzo(Object obj, Object obj2);

    public abstract void zzp(Object obj, zzno zznoVar) throws IOException;

    public abstract void zzq(Object obj, zzno zznoVar) throws IOException;

    public abstract boolean zzs(zzmj zzmjVar);

    public final boolean zzr(Object obj, zzmj zzmjVar) throws IOException {
        int iZzd = zzmjVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                zzh(obj, i, zzmjVar.zzf());
                                return true;
                            }
                            throw zzlc.zza();
                        }
                        return false;
                    }
                    Object objZzf = zzf();
                    int i3 = i << 3;
                    while (zzmjVar.zzc() != Integer.MAX_VALUE && zzr(objZzf, zzmjVar)) {
                    }
                    if ((4 | i3) == zzmjVar.zzd()) {
                        zzg(objZzf);
                        zzj(obj, i, objZzf);
                        return true;
                    }
                    throw zzlc.zzb();
                }
                zzk(obj, i, zzmjVar.zzp());
                return true;
            }
            zzi(obj, i, zzmjVar.zzk());
            return true;
        }
        zzl(obj, i, zzmjVar.zzl());
        return true;
    }
}
