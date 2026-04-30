package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhxl {
    public static final List zza(Object obj, long j) {
        int i;
        zzhxa zzhxaVar = (zzhxa) zzhzj.zzn(obj, j);
        if (!zzhxaVar.zza()) {
            int size = zzhxaVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size + size;
            }
            zzhxa zzhxaVarZzh = zzhxaVar.zzh(i);
            zzhzj.zzo(obj, j, zzhxaVarZzh);
            return zzhxaVarZzh;
        }
        return zzhxaVar;
    }
}
