package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzuo extends zzajy<zzuo, zza> implements zzale {
    private static final zzuo zzc;
    private static volatile zzalp<zzuo> zzd;
    private int zze;
    private zzaip zzf = zzaip.zza;
    private zzwd zzg;

    public static final class zza extends zzajy.zza<zzuo, zza> implements zzale {
        public final zza zza() {
            zzh();
            zzuo.zza((zzuo) this.zza);
            return this;
        }

        private zza() {
            super(zzuo.zzc);
        }

        public final zza zza(zzaip zzaipVar) {
            zzh();
            zzuo.zza((zzuo) this.zza, zzaipVar);
            return this;
        }

        public final zza zza(zzwd zzwdVar) {
            zzh();
            zzuo.zza((zzuo) this.zza, zzwdVar);
            return this;
        }
    }

    public static zza zza() {
        return zzc.zzm();
    }

    static {
        zzuo zzuoVar = new zzuo();
        zzc = zzuoVar;
        zzajy.zza((Class<zzuo>) zzuo.class, zzuoVar);
    }

    public static zzuo zza(InputStream inputStream, zzajk zzajkVar) throws IOException {
        return (zzuo) zzajy.zza(zzc, inputStream, zzajkVar);
    }

    public final zzaip zzc() {
        return this.zzf;
    }

    private zzuo() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzuq.zza[i - 1]) {
            case 1:
                return new zzuo();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003ဉ\u0000", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzuo> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzuo.class) {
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

    public static /* synthetic */ void zza(zzuo zzuoVar) {
        zzuoVar.zzg = null;
        zzuoVar.zze &= -2;
    }

    public static /* synthetic */ void zza(zzuo zzuoVar, zzaip zzaipVar) {
        zzaipVar.getClass();
        zzuoVar.zzf = zzaipVar;
    }

    public static /* synthetic */ void zza(zzuo zzuoVar, zzwd zzwdVar) {
        zzwdVar.getClass();
        zzuoVar.zzg = zzwdVar;
        zzuoVar.zze |= 1;
    }
}
