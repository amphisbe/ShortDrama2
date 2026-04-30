package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zztc extends zzajy<zztc, zza> implements zzale {
    private static final zztc zzc;
    private static volatile zzalp<zztc> zzd;
    private int zze;
    private zzaip zzf = zzaip.zza;

    public static final class zza extends zzajy.zza<zztc, zza> implements zzale {
        private zza() {
            super(zztc.zzc);
        }

        public final zza zza(zzaip zzaipVar) {
            zzh();
            zztc.zza((zztc) this.zza, zzaipVar);
            return this;
        }
    }

    public final int zza() {
        return this.zze;
    }

    static {
        zztc zztcVar = new zztc();
        zzc = zztcVar;
        zzajy.zza((Class<zztc>) zztc.class, zztcVar);
    }

    public static zztc zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zztc) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zztc> zze() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzaip zzd() {
        return this.zzf;
    }

    private zztc() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzte.zza[i - 1]) {
            case 1:
                return new zztc();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzalp<zztc> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zztc.class) {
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

    public static /* synthetic */ void zza(zztc zztcVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zztcVar.zzf = zzaipVar;
    }
}
