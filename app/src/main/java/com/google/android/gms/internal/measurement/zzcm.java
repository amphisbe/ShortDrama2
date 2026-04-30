package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class zzcm {
    public static final zzcm zza;
    static final zzcm zzb;

    public abstract zzcc zza();

    public abstract zzcb zzb();

    public abstract zzco zzc();

    public abstract zzcn zzd();

    public abstract String zze();

    public abstract boolean zzf();

    static {
        zzcl zzclVarZza = new zzcd().zza("").zza(false).zza(zzco.ALL_CHECKS);
        zzcn zzcnVar = zzcn.READ_AND_WRITE;
        zza = zzclVarZza.zza(zzcnVar).zza();
        zzb = new zzcd().zza("").zza(false).zza(zzco.NO_CHECKS).zza(zzcnVar).zza();
        new zzcd().zza("").zza(false).zza(zzco.SKIP_COMPLIANCE_CHECK).zza(zzcnVar).zza();
    }
}
