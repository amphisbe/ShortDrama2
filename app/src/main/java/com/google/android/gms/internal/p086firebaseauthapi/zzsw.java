package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzsw extends zzajy<zzsw, zza> implements zzale {
    private static final zzsw zzc;
    private static volatile zzalp<zzsw> zzd;
    private int zze;
    private zzaip zzf = zzaip.zza;

    public static final class zza extends zzajy.zza<zzsw, zza> implements zzale {
        private zza() {
            super(zzsw.zzc);
        }

        public final zza zza(zzaip zzaipVar) {
            zzh();
            zzsw.zza((zzsw) this.zza, zzaipVar);
            return this;
        }
    }

    public final int zza() {
        return this.zze;
    }

    static {
        zzsw zzswVar = new zzsw();
        zzc = zzswVar;
        zzajy.zza((Class<zzsw>) zzsw.class, zzswVar);
    }

    public static zzsw zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzsw) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zzsw> zze() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzaip zzd() {
        return this.zzf;
    }

    private zzsw() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzsy.zza[i - 1]) {
            case 1:
                return new zzsw();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzsw> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzsw.class) {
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

    public static /* synthetic */ void zza(zzsw zzswVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzswVar.zzf = zzaipVar;
    }
}
