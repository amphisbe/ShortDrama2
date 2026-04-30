package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzrs extends zzajy<zzrs, zza> implements zzale {
    private static final zzrs zzc;
    private static volatile zzalp<zzrs> zzd;
    private int zze;
    private int zzf;
    private zzrv zzg;

    public static final class zza extends zzajy.zza<zzrs, zza> implements zzale {
        public final zza zza(int i) {
            zzh();
            ((zzrs) this.zza).zzf = i;
            return this;
        }

        private zza() {
            super(zzrs.zzc);
        }

        public final zza zza(zzrv zzrvVar) {
            zzh();
            zzrs.zza((zzrs) this.zza, zzrvVar);
            return this;
        }
    }

    public final int zza() {
        return this.zzf;
    }

    static {
        zzrs zzrsVar = new zzrs();
        zzc = zzrsVar;
        zzajy.zza((Class<zzrs>) zzrs.class, zzrsVar);
    }

    public static zzrs zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzrs) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public final zzrv zzd() {
        zzrv zzrvVar = this.zzg;
        return zzrvVar == null ? zzrv.zzd() : zzrvVar;
    }

    private zzrs() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzru.zza[i - 1]) {
            case 1:
                return new zzrs();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzrs> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzrs.class) {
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

    public static /* synthetic */ void zza(zzrs zzrsVar, zzrv zzrvVar) {
        zzrvVar.getClass();
        zzrsVar.zzg = zzrvVar;
        zzrsVar.zze |= 1;
    }
}
