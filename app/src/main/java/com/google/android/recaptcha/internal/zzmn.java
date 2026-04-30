package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzmn extends zzmu {
    public zzmn(int i) {
        super(i, null);
    }

    @Override // com.google.android.recaptcha.internal.zzmu
    public final void zza() {
        if (!zzj()) {
            for (int i = 0; i < zzb(); i++) {
                ((zzkh) zzg(i).getKey()).zzg();
            }
            Iterator it = zzc().iterator();
            while (it.hasNext()) {
                ((zzkh) ((Map.Entry) it.next()).getKey()).zzg();
            }
        }
        super.zza();
    }
}
