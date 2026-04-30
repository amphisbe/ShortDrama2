package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzavv implements PackageManager$OnChecksumsReadyListener {
    final zzgvb zza = zzgvb.zze();

    public final void onChecksumsReady(List list) {
        int size;
        int i;
        if (list == null) {
            this.zza.zza("");
            return;
        }
        try {
            size = list.size();
        } catch (Throwable unused) {
        }
        for (i = 0; i < size; i++) {
            ApkChecksum apkChecksumIL1Iii = iIi1.IL1Iii(list.get(i));
            if (apkChecksumIL1Iii.getType() == 8) {
                zzgvb zzgvbVar = this.zza;
                zzgrz zzgrzVarZzi = zzgrz.zzn().zzi();
                byte[] value = apkChecksumIL1Iii.getValue();
                zzgvbVar.zza(zzgrzVarZzi.zzj(value, 0, value.length));
                return;
            }
            this.zza.zza("");
        }
        this.zza.zza("");
    }
}
