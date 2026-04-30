package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzvk {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzvz zzc;
    private static final zzvz zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzvz zzvzVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzvzVar = (zzvz) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzvzVar;
        zzd = new zzwb();
    }

    public static boolean zzE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static zzvz zzm() {
        return zzc;
    }

    public static zzvz zzn() {
        return zzd;
    }

    public static void zzA(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzA(i, list, z);
    }

    public static void zzB(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzC(i, list, z);
    }

    public static void zzC(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzG(i, list, z);
    }

    public static void zzD(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzI(i, list, z);
    }

    public static int zzh(int i, Object obj, zzvi zzviVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzud)) {
            return zztc.zzx(i2) + zztc.zzv((zzux) obj, zzviVar);
        }
        int i3 = zztc.zzb;
        int iZza = ((zzud) obj).zza();
        return zztc.zzx(i2) + zztc.zzx(iZza) + iZza;
    }

    public static void zzp(Class cls) {
        Class cls2;
        if (!zztp.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzq(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzc(i, list, z);
    }

    public static void zzr(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzg(i, list, z);
    }

    public static void zzs(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzi(i, list, z);
    }

    public static void zzt(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzk(i, list, z);
    }

    public static void zzu(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzm(i, list, z);
    }

    public static void zzv(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzo(i, list, z);
    }

    public static void zzw(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzr(i, list, z);
    }

    public static void zzx(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzt(i, list, z);
    }

    public static void zzy(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzw(i, list, z);
    }

    public static void zzz(int i, List list, zzwq zzwqVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzwqVar.zzy(i, list, z);
    }

    public static int zza(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zztq) {
            zztq zztqVar = (zztq) list;
            int iZzu = 0;
            while (i < size) {
                iZzu += zztc.zzu(zztqVar.zzd(i));
                i++;
            }
            return iZzu;
        }
        int iZzu2 = 0;
        while (i < size) {
            iZzu2 += zztc.zzu(((Integer) list.get(i)).intValue());
            i++;
        }
        return iZzu2;
    }

    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zztc.zzx(i << 3) + 4);
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zztc.zzx(i << 3) + 8);
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zztq) {
            zztq zztqVar = (zztq) list;
            int iZzu = 0;
            while (i < size) {
                iZzu += zztc.zzu(zztqVar.zzd(i));
                i++;
            }
            return iZzu;
        }
        int iZzu2 = 0;
        while (i < size) {
            iZzu2 += zztc.zzu(((Integer) list.get(i)).intValue());
            i++;
        }
        return iZzu2;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzum) {
            zzum zzumVar = (zzum) list;
            int iZzy = 0;
            while (i < size) {
                iZzy += zztc.zzy(zzumVar.zzd(i));
                i++;
            }
            return iZzy;
        }
        int iZzy2 = 0;
        while (i < size) {
            iZzy2 += zztc.zzy(((Long) list.get(i)).longValue());
            i++;
        }
        return iZzy2;
    }

    public static int zzi(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zztq) {
            zztq zztqVar = (zztq) list;
            int iZzx = 0;
            while (i < size) {
                int iZzd = zztqVar.zzd(i);
                iZzx += zztc.zzx((iZzd >> 31) ^ (iZzd + iZzd));
                i++;
            }
            return iZzx;
        }
        int iZzx2 = 0;
        while (i < size) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iZzx2 += zztc.zzx((iIntValue >> 31) ^ (iIntValue + iIntValue));
            i++;
        }
        return iZzx2;
    }

    public static int zzj(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzum) {
            zzum zzumVar = (zzum) list;
            int iZzy = 0;
            while (i < size) {
                long jZzd = zzumVar.zzd(i);
                iZzy += zztc.zzy((jZzd >> 63) ^ (jZzd + jZzd));
                i++;
            }
            return iZzy;
        }
        int iZzy2 = 0;
        while (i < size) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iZzy2 += zztc.zzy((jLongValue >> 63) ^ (jLongValue + jLongValue));
            i++;
        }
        return iZzy2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zztq) {
            zztq zztqVar = (zztq) list;
            int iZzx = 0;
            while (i < size) {
                iZzx += zztc.zzx(zztqVar.zzd(i));
                i++;
            }
            return iZzx;
        }
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zztc.zzx(((Integer) list.get(i)).intValue());
            i++;
        }
        return iZzx2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzum) {
            zzum zzumVar = (zzum) list;
            int iZzy = 0;
            while (i < size) {
                iZzy += zztc.zzy(zzumVar.zzd(i));
                i++;
            }
            return iZzy;
        }
        int iZzy2 = 0;
        while (i < size) {
            iZzy2 += zztc.zzy(((Long) list.get(i)).longValue());
            i++;
        }
        return iZzy2;
    }

    public static void zzo(zzvz zzvzVar, Object obj, Object obj2) {
        zzvzVar.zzf(obj, zzvzVar.zzd(zzvzVar.zzc(obj), zzvzVar.zzc(obj2)));
    }
}
