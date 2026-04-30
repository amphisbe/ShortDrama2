package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class zzwm extends zzajy<zzwm, zza> implements zzale {
    private static final zzwm zzc;
    private static volatile zzalp<zzwm> zzd;
    private int zze;
    private int zzf;
    private zzwp zzg;

    public static final class zza extends zzajy.zza<zzwm, zza> implements zzale {
        private zza() {
            super(zzwm.zzc);
        }

        public final zza zza(zzwp zzwpVar) {
            zzh();
            zzwm.zza((zzwm) this.zza, zzwpVar);
            return this;
        }
    }

    public final int zza() {
        return this.zzf;
    }

    static {
        zzwm zzwmVar = new zzwm();
        zzc = zzwmVar;
        zzajy.zza((Class<zzwm>) zzwm.class, zzwmVar);
    }

    public static zzwm zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzwm) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zzwm> zze() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzwp zzd() {
        zzwp zzwpVar = this.zzg;
        return zzwpVar == null ? zzwp.zzd() : zzwpVar;
    }

    private zzwm() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzwo.zza[i - 1]) {
            case 1:
                return new zzwm();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzwm> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzwm.class) {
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

    public static /* synthetic */ void zza(zzwm zzwmVar, zzwp zzwpVar) {
        zzwpVar.getClass();
        zzwmVar.zzg = zzwpVar;
        zzwmVar.zze |= 1;
    }
}
