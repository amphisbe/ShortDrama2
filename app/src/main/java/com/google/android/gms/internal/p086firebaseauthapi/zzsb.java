package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzsb extends zzajy<zzsb, zza> implements zzale {
    private static final zzsb zzc;
    private static volatile zzalp<zzsb> zzd;
    private int zze;
    private zzsh zzf;
    private zzux zzg;

    public static final class zza extends zzajy.zza<zzsb, zza> implements zzale {
        public final zza zza(zzsh zzshVar) {
            zzh();
            zzsb.zza((zzsb) this.zza, zzshVar);
            return this;
        }

        private zza() {
            super(zzsb.zzc);
        }

        public final zza zza(zzux zzuxVar) {
            zzh();
            zzsb.zza((zzsb) this.zza, zzuxVar);
            return this;
        }
    }

    public static zza zza() {
        return zzc.zzm();
    }

    static {
        zzsb zzsbVar = new zzsb();
        zzc = zzsbVar;
        zzajy.zza((Class<zzsb>) zzsb.class, zzsbVar);
    }

    public static zzsb zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzsb) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public final zzsh zzc() {
        zzsh zzshVar = this.zzf;
        return zzshVar == null ? zzsh.zzd() : zzshVar;
    }

    public final zzux zzd() {
        zzux zzuxVar = this.zzg;
        return zzuxVar == null ? zzux.zze() : zzuxVar;
    }

    private zzsb() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzsd.zza[i - 1]) {
            case 1:
                return new zzsb();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzsb> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzsb.class) {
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

    public static /* synthetic */ void zza(zzsb zzsbVar, zzsh zzshVar) {
        zzshVar.getClass();
        zzsbVar.zzf = zzshVar;
        zzsbVar.zze |= 1;
    }

    public static /* synthetic */ void zza(zzsb zzsbVar, zzux zzuxVar) {
        zzuxVar.getClass();
        zzsbVar.zzg = zzuxVar;
        zzsbVar.zze |= 2;
    }
}
