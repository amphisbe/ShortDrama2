package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class zzbge {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbge(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzbge zzd(String str, String str2) {
        return new zzbge("gad:dynamite_module:experiment_id", "", 4);
    }

    public static zzbge zza(String str, boolean z) {
        return new zzbge(str, Boolean.valueOf(z), 1);
    }

    public static zzbge zzb(String str, long j) {
        return new zzbge(str, Long.valueOf(j), 2);
    }

    public static zzbge zzc(String str, double d) {
        return new zzbge(str, Double.valueOf(d), 3);
    }

    public final Object zze() {
        zzbhk zzbhkVarZza = zzbhm.zza();
        if (zzbhkVarZza == null) {
            if (zzbhm.zzb() != null) {
                zzbhm.zzb().zza();
            }
            return this.zzb;
        }
        int i = this.zzc - 1;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return zzbhkVarZza.zzd(this.zza, (String) this.zzb);
                }
                return zzbhkVarZza.zzc(this.zza, ((Double) this.zzb).doubleValue());
            }
            return zzbhkVarZza.zzb(this.zza, ((Long) this.zzb).longValue());
        }
        return zzbhkVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
    }
}
