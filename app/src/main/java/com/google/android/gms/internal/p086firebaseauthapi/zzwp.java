package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzwp extends zzajy<zzwp, zza> implements zzale {
    private static final zzwp zzc;
    private static volatile zzalp<zzwp> zzd;
    private int zze;
    private String zzf = "";
    private zzvu zzg;

    public static final class zza extends zzajy.zza<zzwp, zza> implements zzale {
        public final zza zza(zzvu zzvuVar) {
            zzh();
            zzwp.zza((zzwp) this.zza, zzvuVar);
            return this;
        }

        private zza() {
            super(zzwp.zzc);
        }

        public final zza zza(String str) {
            zzh();
            zzwp.zza((zzwp) this.zza, str);
            return this;
        }
    }

    public final zzvu zza() {
        zzvu zzvuVar = this.zzg;
        return zzvuVar == null ? zzvu.zzc() : zzvuVar;
    }

    static {
        zzwp zzwpVar = new zzwp();
        zzc = zzwpVar;
        zzajy.zza((Class<zzwp>) zzwp.class, zzwpVar);
    }

    public static zzwp zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzwp) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzwp zzd() {
        return zzc;
    }

    public final String zze() {
        return this.zzf;
    }

    private zzwp() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzwr.zza[i - 1]) {
            case 1:
                return new zzwp();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzwp> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzwp.class) {
                    try {
                        zzcVar = zzd;
                        if (zzcVar == null) {
                            zzcVar = new zzajy.zzc(zzc);
                            zzd = zzcVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return zzcVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static /* synthetic */ void zza(zzwp zzwpVar, zzvu zzvuVar) {
        zzvuVar.getClass();
        zzwpVar.zzg = zzvuVar;
        zzwpVar.zze |= 1;
    }

    public static /* synthetic */ void zza(zzwp zzwpVar, String str) {
        str.getClass();
        zzwpVar.zzf = str;
    }
}
