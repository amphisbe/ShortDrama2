package com.google.android.gms.internal.ads;

import com.smartdigimkt.o1.b;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzcqo {
    private final zzdvi zza;
    private final zzfgf zzb;

    public zzcqo(zzdvi zzdviVar, zzfgf zzfgfVar) {
        this.zza = zzdviVar;
        this.zzb = zzfgfVar;
    }

    public final void zza(long j, int i) {
        zzdvh zzdvhVarZza = this.zza.zza();
        zzdvhVarZza.zza(this.zzb.zzb.zzb);
        zzdvhVarZza.zzc("action", "ad_closed");
        zzdvhVarZza.zzc("show_time", String.valueOf(j));
        zzdvhVarZza.zzc("ad_format", "app_open_ad");
        int i2 = i - 1;
        zzdvhVarZza.zzc("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "u" : "ac" : "cb" : b.h : "bb" : "h");
        zzdvhVarZza.zzd();
    }
}
