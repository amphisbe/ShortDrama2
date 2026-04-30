package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzlk {
    public static final List zza(Object obj, long j) {
        int i;
        zzkz zzkzVar = (zzkz) zzni.zzf(obj, j);
        if (!zzkzVar.zzc()) {
            int size = zzkzVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size + size;
            }
            zzkz zzkzVarZzd = zzkzVar.zzd(i);
            zzni.zzs(obj, j, zzkzVarZzd);
            return zzkzVarZzd;
        }
        return zzkzVar;
    }
}
