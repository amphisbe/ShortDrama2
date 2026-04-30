package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzgcm implements zzgdg {
    private final Map zza;
    private final zzauc zzb;
    private final zzgjb zzc;
    private final long zzd;

    public final Void zza() throws Exception {
        zzauz zzauzVar;
        try {
            try {
                this.zzc.zza();
                com.google.common.util.concurrent.lL lLVar = (com.google.common.util.concurrent.lL) this.zza.get("gs");
                if (lLVar != null && (zzauzVar = (zzauz) lLVar.get(this.zzd, TimeUnit.MILLISECONDS)) != null) {
                    zzauc zzaucVar = this.zzb;
                    synchronized (zzaucVar) {
                        zzaucVar.zzad(zzauzVar.zzh());
                        zzaucVar.zzN(zzauzVar.zzd());
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException e) {
                this.zzc.zzb(e);
            }
            this.zzc.zzc();
            return null;
        } catch (Throwable th) {
            this.zzc.zzc();
            throw th;
        }
    }

    public zzgcm(zzauc zzaucVar, Map map, zzfxt zzfxtVar, zzgjd zzgjdVar) {
        this.zza = map;
        this.zzb = zzaucVar;
        this.zzc = zzgjdVar.zza(112);
        this.zzd = zzfxtVar.zzj();
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zza();
        return null;
    }
}
