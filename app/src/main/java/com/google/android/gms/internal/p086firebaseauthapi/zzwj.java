package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzwj extends zzajy<zzwj, zza> implements zzale {
    private static final zzwj zzc;
    private static volatile zzalp<zzwj> zzd;
    private String zze = "";

    public static final class zza extends zzajy.zza<zzwj, zza> implements zzale {
        private zza() {
            super(zzwj.zzc);
        }

        public final zza zza(String str) {
            zzh();
            zzwj.zza((zzwj) this.zza, str);
            return this;
        }
    }

    public static zza zza() {
        return zzc.zzm();
    }

    static {
        zzwj zzwjVar = new zzwj();
        zzc = zzwjVar;
        zzajy.zza((Class<zzwj>) zzwj.class, zzwjVar);
    }

    public static zzwj zza(zzaip zzaipVar, zzajk zzajkVar) throws zzakf {
        return (zzwj) zzajy.zza(zzc, zzaipVar, zzajkVar);
    }

    public static zzwj zzc() {
        return zzc;
    }

    public final String zzd() {
        return this.zze;
    }

    private zzwj() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzwl.zza[i - 1]) {
            case 1:
                return new zzwj();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zze"});
            case 4:
                return zzc;
            case 5:
                zzalp<zzwj> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzwj.class) {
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

    public static /* synthetic */ void zza(zzwj zzwjVar, String str) {
        str.getClass();
        zzwjVar.zze = str;
    }
}
