package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzalx {
    private static final zzamo<?, ?> zza = new zzamq();

    public static int zza(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzajg.zza(i, true);
    }

    public static int zzb(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzajg.zzi(i));
    }

    public static int zzc(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzajg.zzc(i, 0);
    }

    public static int zzd(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzajg.zza(i, 0L);
    }

    public static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzajg.zzi(i));
    }

    public static int zzf(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zzf(list) + (list.size() * zzajg.zzi(i));
    }

    public static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzajg.zzi(i));
    }

    public static int zzh(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzh(list) + (size * zzajg.zzi(i));
    }

    public static int zzi(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzi(list) + (size * zzajg.zzi(i));
    }

    public static int zzj(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzj(list) + (size * zzajg.zzi(i));
    }

    public static void zzk(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzk(i, list, z);
    }

    public static void zzl(int i, List<Long> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzl(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzm(i, list, z);
    }

    public static void zzn(int i, List<Long> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzn(i, list, z);
    }

    public static int zza(List<?> list) {
        return list.size();
    }

    public static int zzc(List<?> list) {
        return list.size() << 2;
    }

    public static int zzd(List<?> list) {
        return list.size() << 3;
    }

    public static int zza(int i, List<zzaip> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = size * zzajg.zzi(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzi += zzajg.zza(list.get(i2));
        }
        return iZzi;
    }

    public static int zzb(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzajz)) {
            int iZzc = 0;
            while (i < size) {
                iZzc += zzajg.zzc(list.get(i).intValue());
                i++;
            }
            return iZzc;
        }
        zzajz zzajzVar = (zzajz) list;
        int iZzc2 = 0;
        while (i < size) {
            iZzc2 += zzajg.zzc(zzajzVar.zzb(i));
            i++;
        }
        return iZzc2;
    }

    public static void zzc(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzd(i, list, z);
    }

    public static int zze(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzajz)) {
            int iZze = 0;
            while (i < size) {
                iZze += zzajg.zze(list.get(i).intValue());
                i++;
            }
            return iZze;
        }
        zzajz zzajzVar = (zzajz) list;
        int iZze2 = 0;
        while (i < size) {
            iZze2 += zzajg.zze(zzajzVar.zzb(i));
            i++;
        }
        return iZze2;
    }

    public static int zzf(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakr)) {
            int iZzd = 0;
            while (i < size) {
                iZzd += zzajg.zzd(list.get(i).longValue());
                i++;
            }
            return iZzd;
        }
        zzakr zzakrVar = (zzakr) list;
        int iZzd2 = 0;
        while (i < size) {
            iZzd2 += zzajg.zzd(zzakrVar.zzb(i));
            i++;
        }
        return iZzd2;
    }

    public static int zzg(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzajz)) {
            int iZzh = 0;
            while (i < size) {
                iZzh += zzajg.zzh(list.get(i).intValue());
                i++;
            }
            return iZzh;
        }
        zzajz zzajzVar = (zzajz) list;
        int iZzh2 = 0;
        while (i < size) {
            iZzh2 += zzajg.zzh(zzajzVar.zzb(i));
            i++;
        }
        return iZzh2;
    }

    public static int zzh(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakr)) {
            int iZzf = 0;
            while (i < size) {
                iZzf += zzajg.zzf(list.get(i).longValue());
                i++;
            }
            return iZzf;
        }
        zzakr zzakrVar = (zzakr) list;
        int iZzf2 = 0;
        while (i < size) {
            iZzf2 += zzajg.zzf(zzakrVar.zzb(i));
            i++;
        }
        return iZzf2;
    }

    public static int zzi(List<Integer> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzajz)) {
            int iZzj = 0;
            while (i < size) {
                iZzj += zzajg.zzj(list.get(i).intValue());
                i++;
            }
            return iZzj;
        }
        zzajz zzajzVar = (zzajz) list;
        int iZzj2 = 0;
        while (i < size) {
            iZzj2 += zzajg.zzj(zzajzVar.zzb(i));
            i++;
        }
        return iZzj2;
    }

    public static int zzj(List<Long> list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzakr)) {
            int iZzg = 0;
            while (i < size) {
                iZzg += zzajg.zzg(list.get(i).longValue());
                i++;
            }
            return iZzg;
        }
        zzakr zzakrVar = (zzakr) list;
        int iZzg2 = 0;
        while (i < size) {
            iZzg2 += zzajg.zzg(zzakrVar.zzb(i));
            i++;
        }
        return iZzg2;
    }

    public static int zza(int i, List<zzalc> list, zzalv<?> zzalvVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZza = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZza += zzajg.zza(i, list.get(i2), zzalvVar);
        }
        return iZza;
    }

    public static int zzb(int i, List<?> list, zzalv<?> zzalvVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzi = zzajg.zzi(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzakk) {
                iZza = zzajg.zza((zzakk) obj);
            } else {
                iZza = zzajg.zza((zzalc) obj, zzalvVar);
            }
            iZzi += iZza;
        }
        return iZzi;
    }

    public static void zze(int i, List<Long> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zze(i, list, z);
    }

    public static void zzf(int i, List<Float> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzf(i, list, z);
    }

    public static void zzg(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzg(i, list, z);
    }

    public static void zzh(int i, List<Long> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzh(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzi(i, list, z);
    }

    public static void zzj(int i, List<Long> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzj(i, list, z);
    }

    public static int zza(int i, Object obj, zzalv<?> zzalvVar) {
        if (obj instanceof zzakk) {
            return zzajg.zzb(i, (zzakk) obj);
        }
        return zzajg.zzb(i, (zzalc) obj, zzalvVar);
    }

    public static zzamo<?, ?> zza() {
        return zza;
    }

    public static <UT, UB> UB zza(Object obj, int i, List<Integer> list, zzakd zzakdVar, UB ub, zzamo<UT, UB> zzamoVar) {
        if (zzakdVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Integer num = list.get(i3);
                int iIntValue = num.intValue();
                if (zzakdVar.zza(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, num);
                    }
                    i2++;
                } else {
                    ub = (UB) zza(obj, i, iIntValue, ub, zzamoVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
            return ub;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (!zzakdVar.zza(iIntValue2)) {
                ub = (UB) zza(obj, i, iIntValue2, ub, zzamoVar);
                it.remove();
            }
        }
        return ub;
    }

    public static int zzb(int i, List<?> list) {
        int iZza;
        int iZza2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzi = zzajg.zzi(i) * size;
        if (!(list instanceof zzakn)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzaip) {
                    iZza = zzajg.zza((zzaip) obj);
                } else {
                    iZza = zzajg.zza((String) obj);
                }
                iZzi += iZza;
                i2++;
            }
            return iZzi;
        }
        zzakn zzaknVar = (zzakn) list;
        while (i2 < size) {
            Object objZza = zzaknVar.zza(i2);
            if (objZza instanceof zzaip) {
                iZza2 = zzajg.zza((zzaip) objZza);
            } else {
                iZza2 = zzajg.zza((String) objZza);
            }
            iZzi += iZza2;
            i2++;
        }
        return iZzi;
    }

    public static <UT, UB> UB zza(Object obj, int i, int i2, UB ub, zzamo<UT, UB> zzamoVar) {
        if (ub == null) {
            ub = zzamoVar.zzc(obj);
        }
        zzamoVar.zzb(ub, i, i2);
        return ub;
    }

    public static void zzb(int i, List<Double> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i, list, z);
    }

    public static <T, FT extends zzajt<FT>> void zza(zzajm<FT> zzajmVar, T t, T t2) {
        zzajr<T> zzajrVarZza = zzajmVar.zza(t2);
        if (zzajrVarZza.zza.isEmpty()) {
            return;
        }
        zzajmVar.zzb(t).zza((zzajr) zzajrVarZza);
    }

    public static void zzb(int i, List<?> list, zzanf zzanfVar, zzalv<?> zzalvVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i, list, (zzalv) zzalvVar);
    }

    public static void zzb(int i, List<String> list, zzanf zzanfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zzb(i, list);
    }

    public static <T> void zza(zzakz zzakzVar, T t, T t2, long j) {
        zzamp.zza(t, j, zzakzVar.zza(zzamp.zze(t, j), zzamp.zze(t2, j)));
    }

    public static <T, UT, UB> void zza(zzamo<UT, UB> zzamoVar, T t, T t2) {
        zzamoVar.zzc(t, zzamoVar.zza(zzamoVar.zzd(t), zzamoVar.zzd(t2)));
    }

    public static void zza(Class<?> cls) {
        zzajy.class.isAssignableFrom(cls);
    }

    public static void zza(int i, List<Boolean> list, zzanf zzanfVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i, list, z);
    }

    public static void zza(int i, List<zzaip> list, zzanf zzanfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i, list);
    }

    public static void zza(int i, List<?> list, zzanf zzanfVar, zzalv<?> zzalvVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzanfVar.zza(i, list, (zzalv) zzalvVar);
    }

    public static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
