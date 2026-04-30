package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzbn {
    public static final zzbn zza = new zzbn(zzgpe.zzi());
    private final zzgpe zzb;

    public final zzgpe zza() {
        return this.zzb;
    }

    public final boolean zzb(int i) {
        int i2 = 0;
        while (true) {
            zzgpe zzgpeVar = this.zzb;
            if (i2 >= zzgpeVar.size()) {
                return false;
            }
            zzbm zzbmVar = (zzbm) zzgpeVar.get(i2);
            if (zzbmVar.zzb() && zzbmVar.zzd() == i) {
                return true;
            }
            i2++;
        }
    }

    static {
        String str = zzep.zza;
        Integer.toString(0, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbn.class != obj.getClass()) {
            return false;
        }
        return this.zzb.equals(((zzbn) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public zzbn(List list) {
        this.zzb = zzgpe.zzq(list);
    }
}
