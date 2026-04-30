package com.google.android.recaptcha.internal;

import androidx.activity.Ll1;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzfc implements zzfe {

    @NotNull
    public static final zzfc zza = new zzfc();

    private zzfc() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) throws zzby {
        Object array;
        if (zzrrVarArr.length != 2) {
            throw new zzby(4, 3, null);
        }
        Object objZza = zzekVar.zzc().zza(zzrrVarArr[0]);
        if (true != Ll1.IL1Iii(objZza)) {
            objZza = null;
        }
        if (objZza == null) {
            throw new zzby(4, 5, null);
        }
        Object objZza2 = zzekVar.zzc().zza(zzrrVarArr[1]);
        if (true != (objZza2 instanceof Integer)) {
            objZza2 = null;
        }
        Integer num = (Integer) objZza2;
        if (num == null) {
            throw new zzby(4, 5, null);
        }
        int iIntValue = num.intValue();
        try {
            if (objZza instanceof Integer) {
                array = Integer.valueOf(((Number) objZza).intValue() / iIntValue);
            } else {
                if (!(objZza instanceof int[])) {
                    throw new zzby(4, 5, null);
                }
                int[] iArr = (int[]) objZza;
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i2 : iArr) {
                    arrayList.add(Integer.valueOf(i2 / iIntValue));
                }
                array = arrayList.toArray(new Integer[0]);
            }
            zzekVar.zzc().zze(i, array);
        } catch (ArithmeticException e) {
            throw new zzby(4, 6, e);
        }
    }
}
