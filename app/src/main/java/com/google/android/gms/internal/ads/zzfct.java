package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbdz;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfct implements zzfdm {
    private final zzfdm zza;
    private final zzfdm zzb;
    private final zzfiy zzc;
    private final String zzd;
    private zzcxv zze;
    private final Executor zzf;

    public zzfct(zzfdm zzfdmVar, zzfdm zzfdmVar2, zzfiy zzfiyVar, String str, Executor executor) {
        this.zza = zzfdmVar;
        this.zzb = zzfdmVar2;
        this.zzc = zzfiyVar;
        this.zzd = str;
        this.zzf = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzfdm
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzcxv zzd() {
        return this.zze;
    }

    public final synchronized com.google.common.util.concurrent.lL zzb(final zzfdn zzfdnVar, final zzfdl zzfdlVar, zzcxv zzcxvVar) {
        zzcxu zzcxuVarZza = zzfdlVar.zza(zzfdnVar.zzb);
        zzcxuVarZza.zzi(new zzfcu(this.zzd));
        final zzcxv zzcxvVar2 = (zzcxv) zzcxuVarZza.zzh();
        zzcxvVar2.zzb();
        zzcxvVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzcxvVar2.zzb().zzd;
        if (zzmVar.zzs != null || zzmVar.zzx != null) {
            this.zze = zzcxvVar2;
            return ((zzfdd) this.zza).zzb(zzfdnVar, zzfdlVar, zzcxvVar2);
        }
        zzfgn zzfgnVarZzb = zzcxvVar2.zzb();
        com.google.android.gms.ads.internal.client.zzm zzmVar2 = zzfgnVarZzb.zzd;
        String str = zzfgnVarZzb.zzg;
        com.google.android.gms.ads.internal.client.zzx zzxVar = zzfgnVarZzb.zzk;
        Executor executor = this.zzf;
        final zzfcs zzfcsVar = new zzfcs(zzfdlVar, zzfdnVar, zzmVar2, str, executor, zzxVar, null);
        return (zzgua) zzgui.zzj(zzgua.zzw(((zzfcz) this.zzb).zza(zzfdnVar, zzfdlVar, zzcxvVar2)), new zzgtq() { // from class: com.google.android.gms.internal.ads.zzfcr
            @Override // com.google.android.gms.internal.ads.zzgtq
            public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
                return this.zza.zze(zzfdnVar, zzfcsVar, zzfdlVar, zzcxvVar2, (zzfcy) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdm
    public final /* bridge */ /* synthetic */ com.google.common.util.concurrent.lL zzc(zzfdn zzfdnVar, zzfdl zzfdlVar, Object obj) {
        return zzb(zzfdnVar, zzfdlVar, null);
    }

    private final com.google.common.util.concurrent.lL zzg(zzfil zzfilVar, zzfdn zzfdnVar) {
        zzcxv zzcxvVar = zzfilVar.zza;
        this.zze = zzcxvVar;
        if (zzfilVar.zzc != null) {
            if (zzcxvVar.zzc() != null) {
                zzfilVar.zzc.zzp().zzu(zzfilVar.zza.zzc());
            }
            return zzgui.zza(zzfilVar.zzc);
        }
        zzcxvVar.zza().zzh(zzfilVar.zzb);
        return ((zzfdd) this.zza).zzb(zzfdnVar, null, zzfilVar.zza);
    }

    public final /* synthetic */ com.google.common.util.concurrent.lL zze(zzfdn zzfdnVar, zzfcs zzfcsVar, zzfdl zzfdlVar, zzcxv zzcxvVar, zzfcy zzfcyVar) {
        if (zzfcyVar != null) {
            zzfcs zzfcsVar2 = new zzfcs(zzfcsVar.zza, zzfcsVar.zzb, zzfcsVar.zzc, zzfcsVar.zzd, zzfcsVar.zze, zzfcsVar.zzf, zzfcyVar.zza);
            zzfil zzfilVar = zzfcyVar.zzc;
            if (zzfilVar != null) {
                this.zze = null;
                this.zzc.zza(zzfcsVar2);
                return zzg(zzfilVar, zzfdnVar);
            }
            zzfiy zzfiyVar = this.zzc;
            com.google.common.util.concurrent.lL lLVarZzb = zzfiyVar.zzb(zzfcsVar2);
            if (lLVarZzb != null) {
                this.zze = null;
                return zzgui.zzj(lLVarZzb, new zzgtq() { // from class: com.google.android.gms.internal.ads.zzfcq
                    @Override // com.google.android.gms.internal.ads.zzgtq
                    public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
                        return this.zza.zzf((zzfiu) obj);
                    }
                }, this.zzf);
            }
            zzfiyVar.zza(zzfcsVar2);
            zzfdnVar = new zzfdn(zzfdnVar.zzb, zzfcyVar.zzb);
        }
        com.google.common.util.concurrent.lL lLVarZzb2 = ((zzfdd) this.zza).zzb(zzfdnVar, zzfdlVar, zzcxvVar);
        this.zze = zzcxvVar;
        return lLVarZzb2;
    }

    public final /* synthetic */ com.google.common.util.concurrent.lL zzf(zzfiu zzfiuVar) throws zzdzv {
        zzfil zzfilVar;
        zzfiw zzfiwVar;
        if (zzfiuVar == null || (zzfilVar = zzfiuVar.zza) == null || (zzfiwVar = zzfiuVar.zzb) == null) {
            throw new zzdzv(1, "Empty prefetch");
        }
        zzbdz.zzb.zzc zzcVarZzs = zzbdz.zzb.zzs();
        zzbdz.zzb.zza.C0383zza c0383zzaZzs = zzbdz.zzb.zza.zzs();
        c0383zzaZzs.zzc(zzbdz.zzb.zzd.IN_MEMORY);
        c0383zzaZzs.zzg(zzbdz.zzb.zze.zzs());
        zzcVarZzs.zzh(c0383zzaZzs);
        zzfilVar.zza.zza().zzd().zzl(zzcVarZzs.zzbu());
        return zzg(zzfilVar, ((zzfcs) zzfiwVar).zzb);
    }
}
