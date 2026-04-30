package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzhel {
    public static final zzhel zza = new zzhek().zza();
    private final Map zzb;

    public final boolean equals(Object obj) {
        if (obj instanceof zzhel) {
            return this.zzb.equals(((zzhel) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final boolean zza() {
        return this.zzb.isEmpty();
    }
}
