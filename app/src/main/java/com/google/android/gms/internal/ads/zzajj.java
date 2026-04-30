package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzajj implements zzaeh {
    public final int zza;
    public final zzgsr zzb;

    public final String toString() {
        zzgsr zzgsrVar = this.zzb;
        ArrayList arrayList = new ArrayList(zzgsrVar.zzc());
        for (int i = 0; i < zzgsrVar.zzc(); i++) {
            arrayList.add(zzep.zzx(zzgsrVar.zzd(i)));
        }
        String strZzx = zzep.zzx(this.zza);
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder(strZzx.length() + 37 + string.length() + 1);
        sb.append("UnsupportedBrands{major=");
        sb.append(strZzx);
        sb.append(", compatible=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    public zzajj(int i, @Nullable int[] iArr) {
        zzgsr zzgsrVarZza;
        this.zza = i;
        if (iArr != null) {
            zzgsrVarZza = zzgsr.zzb(iArr);
        } else {
            zzgsrVarZza = zzgsr.zza();
        }
        this.zzb = zzgsrVarZza;
    }
}
