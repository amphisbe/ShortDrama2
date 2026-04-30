package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzxh extends zzajy<zzxh, zza> implements zzale {
    private static final zzxh zzc;
    private static volatile zzalp<zzxh> zzd;
    private int zze;
    private zzaip zzf = zzaip.zza;

    public static final class zza extends zzajy.zza<zzxh, zza> implements zzale {
        private zza() {
            super(zzxh.zzc);
        }

        public final zza zza(zzaip zzaipVar) {
            zzh();
            zzxh.zza((zzxh) this.zza, zzaipVar);
            return this;
        }
    }

    public final int zza() {
        return this.zze;
    }

    static {
        zzxh zzxhVar = new zzxh();
        zzc = zzxhVar;
        zzajy.zza((Class<zzxh>) zzxh.class, zzxhVar);
    }

    public static zzxh zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzxh) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zzxh> zze() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzaip zzd() {
        return this.zzf;
    }

    private zzxh() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzxg.zza[i - 1]) {
            case 1:
                return new zzxh();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzxh> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzxh.class) {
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

    public static /* synthetic */ void zza(zzxh zzxhVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzxhVar.zzf = zzaipVar;
    }
}
