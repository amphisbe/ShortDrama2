package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzti extends zzajy<zzti, zza> implements zzale {
    private static final zzti zzc;
    private static volatile zzalp<zzti> zzd;
    private int zze;
    private zzaip zzf = zzaip.zza;

    public static final class zza extends zzajy.zza<zzti, zza> implements zzale {
        private zza() {
            super(zzti.zzc);
        }

        public final zza zza(zzaip zzaipVar) {
            zzh();
            zzti.zza((zzti) this.zza, zzaipVar);
            return this;
        }
    }

    public final int zza() {
        return this.zze;
    }

    static {
        zzti zztiVar = new zzti();
        zzc = zztiVar;
        zzajy.zza((Class<zzti>) zzti.class, zztiVar);
    }

    public static zzti zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzti) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zzti> zze() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzaip zzd() {
        return this.zzf;
    }

    private zzti() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zztk.zza[i - 1]) {
            case 1:
                return new zzti();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzti> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzti.class) {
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

    public static /* synthetic */ void zza(zzti zztiVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zztiVar.zzf = zzaipVar;
    }
}
