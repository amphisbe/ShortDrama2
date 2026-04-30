package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzeqh implements zzeya {
    private final com.google.common.util.concurrent.lL zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzeqh(com.google.common.util.concurrent.lL lLVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = lLVar;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 6;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final com.google.common.util.concurrent.lL zza() {
        com.google.common.util.concurrent.lL lLVar = this.zza;
        zzeqg zzeqgVar = zzeqg.zza;
        Executor executor = this.zzb;
        com.google.common.util.concurrent.lL lLVarZzj = zzgui.zzj(lLVar, zzeqgVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzny)).intValue() > 0) {
            lLVarZzj = zzgui.zzi(lLVarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgui.zzh(lLVarZzj, Throwable.class, zzeqf.zza, executor);
    }
}
