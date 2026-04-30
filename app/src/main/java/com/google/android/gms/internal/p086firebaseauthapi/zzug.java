package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzug extends zzajy<zzug, zza> implements zzale {
    private static final zzug zzc;
    private static volatile zzalp<zzug> zzd;
    private int zze;
    private int zzf;
    private zzuj zzg;
    private zzaip zzh = zzaip.zza;

    public static final class zza extends zzajy.zza<zzug, zza> implements zzale {
        public final zza zza(zzaip zzaipVar) {
            zzh();
            zzug.zza((zzug) this.zza, zzaipVar);
            return this;
        }

        private zza() {
            super(zzug.zzc);
        }

        public final zza zza(zzuj zzujVar) {
            zzh();
            zzug.zza((zzug) this.zza, zzujVar);
            return this;
        }

        public final zza zza(int i) {
            zzh();
            ((zzug) this.zza).zzf = 0;
            return this;
        }
    }

    public final int zza() {
        return this.zzf;
    }

    static {
        zzug zzugVar = new zzug();
        zzc = zzugVar;
        zzajy.zza((Class<zzug>) zzug.class, zzugVar);
    }

    public static zzug zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzug) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zza zzb() {
        return zzc.zzm();
    }

    public static zzalp<zzug> zzf() {
        return (zzalp) zzc.zza(zzajy.zzf.zzg, (Object) null, (Object) null);
    }

    public final zzuj zzd() {
        zzuj zzujVar = this.zzg;
        return zzujVar == null ? zzuj.zze() : zzujVar;
    }

    public final zzaip zze() {
        return this.zzh;
    }

    private zzug() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzuf.zza[i - 1]) {
            case 1:
                return new zzug();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzug> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzug.class) {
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

    public static /* synthetic */ void zza(zzug zzugVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzugVar.zzh = zzaipVar;
    }

    public static /* synthetic */ void zza(zzug zzugVar, zzuj zzujVar) {
        zzujVar.getClass();
        zzugVar.zzg = zzujVar;
        zzugVar.zze |= 1;
    }
}
