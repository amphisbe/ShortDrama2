package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzbxs extends zzbxu {
    private final String zza;
    private final int zzb;

    @Override // com.google.android.gms.internal.ads.zzbxv
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbxv
    public final int zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbxs)) {
            return false;
        }
        zzbxs zzbxsVar = (zzbxs) obj;
        if (Objects.equal(this.zza, zzbxsVar.zza)) {
            if (Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(zzbxsVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    public zzbxs(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}
