package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzua extends zzajy<zzua, zza> implements zzale {
    private static final zzua zzc;
    private static volatile zzalp<zzua> zzd;
    private int zze;
    private zzud zzf;

    public static final class zza extends zzajy.zza<zzua, zza> implements zzale {
        private zza() {
            super(zzua.zzc);
        }

        public final zza zza(zzud zzudVar) {
            zzh();
            zzua.zza((zzua) this.zza, zzudVar);
            return this;
        }
    }

    public static zza zza() {
        return zzc.zzm();
    }

    static {
        zzua zzuaVar = new zzua();
        zzc = zzuaVar;
        zzajy.zza((Class<zzua>) zzua.class, zzuaVar);
    }

    public static zzua zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzua) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public final zzud zzc() {
        zzud zzudVar = this.zzf;
        return zzudVar == null ? zzud.zze() : zzudVar;
    }

    private zzua() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zztz.zza[i - 1]) {
            case 1:
                return new zzua();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zze", "zzf"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzua> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzua.class) {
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

    public static /* synthetic */ void zza(zzua zzuaVar, zzud zzudVar) {
        zzudVar.getClass();
        zzuaVar.zzf = zzudVar;
        zzuaVar.zze |= 1;
    }
}
