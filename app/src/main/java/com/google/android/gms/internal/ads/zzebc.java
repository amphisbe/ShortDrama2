package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzebc implements zzeci {
    private static final Pattern zzh = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzead zza;
    private final zzgus zzb;
    private final zzfgn zzc;
    private final ScheduledExecutorService zzd;
    private final zzeev zze;
    private final zzflm zzf;
    private final Context zzg;

    public zzebc(Context context, zzfgn zzfgnVar, zzead zzeadVar, zzgus zzgusVar, ScheduledExecutorService scheduledExecutorService, zzeev zzeevVar, zzflm zzflmVar) {
        this.zzg = context;
        this.zzc = zzfgnVar;
        this.zza = zzeadVar;
        this.zzb = zzgusVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzeevVar;
        this.zzf = zzflmVar;
    }

    public final /* synthetic */ zzeev zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzeci
    public final com.google.common.util.concurrent.lL zza(zzbxj zzbxjVar) {
        Context context = this.zzg;
        com.google.common.util.concurrent.lL lLVarZza = this.zza.zza(zzbxjVar);
        zzflc zzflcVarIL1Iii = L11.IL1Iii(context, 11);
        zzfll.zzb(lLVarZza, zzflcVarIL1Iii);
        com.google.common.util.concurrent.lL lLVarZzj = zzgui.zzj(lLVarZza, new zzgtq() { // from class: com.google.android.gms.internal.ads.zzebb
            @Override // com.google.android.gms.internal.ads.zzgtq
            public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
                return this.zza.zzb((zzeck) obj);
            }
        }, this.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzgh)).booleanValue()) {
            lLVarZzj = zzgui.zzh(zzgui.zzi(lLVarZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzgi)).intValue(), TimeUnit.SECONDS, this.zzd), TimeoutException.class, zzeba.zza, zzcbv.zzg);
        }
        zzfll.zzd(lLVarZzj, this.zzf, zzflcVarIL1Iii);
        zzgui.zzr(lLVarZzj, new zzeaz(this), zzcbv.zzg);
        return lLVarZzj;
    }

    public final /* synthetic */ com.google.common.util.concurrent.lL zzb(zzeck zzeckVar) {
        return zzgui.zza(new zzfgf(new zzfgc(this.zzc), zzfge.zza(new InputStreamReader(zzeckVar.zza()), zzeckVar.zzb().zzm)));
    }
}
