package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhyo {
    private static final int zzc(int i, ArrayDeque arrayDeque) {
        int iBinarySearch = Arrays.binarySearch(zzhyq.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    public static final /* synthetic */ zzhvi zza(zzhvi zzhviVar, zzhvi zzhviVar2, ArrayDeque arrayDeque) {
        zzb(zzhviVar, arrayDeque);
        zzb(zzhviVar2, arrayDeque);
        zzhvi zzhyqVar = (zzhvi) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzhyqVar = new zzhyq((zzhvi) arrayDeque.pop(), zzhyqVar, null);
        }
        return zzhyqVar;
    }

    private static final void zzb(zzhvi zzhviVar, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (zzhviVar.zzg()) {
            int iZzc = zzc(zzhviVar.zzc(), arrayDeque);
            int iZzh = zzhyq.zzh(iZzc + 1);
            if (!arrayDeque.isEmpty() && ((zzhvi) arrayDeque.peek()).zzc() < iZzh) {
                int iZzh2 = zzhyq.zzh(iZzc);
                zzhvi zzhyqVar = (zzhvi) arrayDeque.pop();
                while (true) {
                    bArr = null;
                    if (arrayDeque.isEmpty() || ((zzhvi) arrayDeque.peek()).zzc() >= iZzh2) {
                        break;
                    } else {
                        zzhyqVar = new zzhyq((zzhvi) arrayDeque.pop(), zzhyqVar, bArr);
                    }
                }
                zzhyq zzhyqVar2 = new zzhyq(zzhyqVar, zzhviVar, bArr);
                while (!arrayDeque.isEmpty()) {
                    if (((zzhvi) arrayDeque.peek()).zzc() >= zzhyq.zzh(zzc(zzhyqVar2.zzc(), arrayDeque) + 1)) {
                        break;
                    } else {
                        zzhyqVar2 = new zzhyq((zzhvi) arrayDeque.pop(), zzhyqVar2, bArr);
                    }
                }
                arrayDeque.push(zzhyqVar2);
                return;
            }
            arrayDeque.push(zzhviVar);
            return;
        }
        if (zzhviVar instanceof zzhyq) {
            zzhyq zzhyqVar3 = (zzhyq) zzhviVar;
            zzb(zzhyqVar3.zzB(), arrayDeque);
            zzb(zzhyqVar3.zzC(), arrayDeque);
            return;
        }
        throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzhviVar.getClass())));
    }
}
