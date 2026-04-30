package com.google.android.recaptcha.internal;

import androidx.activity.Ll1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzet implements zzfe {

    @NotNull
    public static final zzet zza = new zzet();

    private zzet() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) throws zzby {
        boolean z = true;
        if (zzrrVarArr.length != 1) {
            throw new zzby(4, 3, null);
        }
        Object objZza = zzekVar.zzc().zza(zzrrVarArr[0]);
        if (true != Ll1.IL1Iii(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzby(4, 5, null);
        }
        try {
            try {
                if (objZza instanceof String) {
                    objZza = zzekVar.zzh().zza((String) objZza);
                }
                zzel zzelVarZzc = zzekVar.zzc();
                try {
                    zzej.zza(objZza);
                } catch (zzby e) {
                    if (e.zzb() == 8 || e.zzb() == 6) {
                        z = false;
                    } else if (e.zzb() != 47) {
                        throw e;
                    }
                }
                zzelVarZzc.zze(i, Boolean.valueOf(z));
            } catch (zzby e2) {
                throw e2;
            }
        } catch (Exception e3) {
            throw new zzby(6, 8, e3);
        }
    }
}
