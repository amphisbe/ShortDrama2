package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;
import com.google.android.gms.internal.p086firebaseauthapi.zzvq;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzwa extends zzajy<zzwa, zza> implements zzale {
    private static final zzwa zzc;
    private static volatile zzalp<zzwa> zzd;
    private int zze;
    private zzakc<zzb> zzf = zzajy.zzp();

    public static final class zza extends zzajy.zza<zzwa, zza> implements zzale {
        public final zza zza(zzb zzbVar) {
            zzh();
            zzwa.zza((zzwa) this.zza, zzbVar);
            return this;
        }

        private zza() {
            super(zzwa.zzc);
        }

        public final zza zza(int i) {
            zzh();
            ((zzwa) this.zza).zze = i;
            return this;
        }
    }

    public static final class zzb extends zzajy<zzb, zza> implements zzale {
        private static final zzb zzc;
        private static volatile zzalp<zzb> zzd;
        private int zze;
        private zzvq zzf;
        private int zzg;
        private int zzh;
        private int zzi;

        public static final class zza extends zzajy.zza<zzb, zza> implements zzale {
            public final zza zza(zzvq.zza zzaVar) {
                zzh();
                zzb.zza((zzb) this.zza, (zzvq) ((zzajy) zzaVar.zze()));
                return this;
            }

            private zza() {
                super(zzb.zzc);
            }

            public final zza zza(zzvq zzvqVar) {
                zzh();
                zzb.zza((zzb) this.zza, zzvqVar);
                return this;
            }

            public final zza zza(int i) {
                zzh();
                ((zzb) this.zza).zzh = i;
                return this;
            }

            public final zza zza(zzws zzwsVar) {
                zzh();
                zzb.zza((zzb) this.zza, zzwsVar);
                return this;
            }

            public final zza zza(zzvv zzvvVar) {
                zzh();
                zzb.zza((zzb) this.zza, zzvvVar);
                return this;
            }
        }

        public final int zza() {
            return this.zzh;
        }

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzajy.zza((Class<zzb>) zzb.class, zzbVar);
        }

        public static zza zzd() {
            return zzc.zzm();
        }

        public final boolean e_() {
            return (this.zze & 1) != 0;
        }

        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
        public final Object zza(int i, Object obj, Object obj2) {
            zzalp zzcVar;
            switch (zzwc.zza[i - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzajy.zza(zzc, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzc;
                case 5:
                    zzalp<zzb> zzalpVar = zzd;
                    if (zzalpVar != null) {
                        return zzalpVar;
                    }
                    synchronized (zzb.class) {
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

        public final zzvq zzb() {
            zzvq zzvqVar = this.zzf;
            return zzvqVar == null ? zzvq.zzd() : zzvqVar;
        }

        public final zzvv zzc() {
            zzvv zzvvVarZza = zzvv.zza(this.zzg);
            return zzvvVarZza == null ? zzvv.UNRECOGNIZED : zzvvVarZza;
        }

        public final zzws zzf() {
            zzws zzwsVarZza = zzws.zza(this.zzi);
            return zzwsVarZza == null ? zzws.UNRECOGNIZED : zzwsVarZza;
        }

        private zzb() {
        }

        public static /* synthetic */ void zza(zzb zzbVar, zzvq zzvqVar) {
            zzvqVar.getClass();
            zzbVar.zzf = zzvqVar;
            zzbVar.zze |= 1;
        }

        public static /* synthetic */ void zza(zzb zzbVar, zzws zzwsVar) {
            zzbVar.zzi = zzwsVar.zza();
        }

        public static /* synthetic */ void zza(zzb zzbVar, zzvv zzvvVar) {
            zzbVar.zzg = zzvvVar.zza();
        }
    }

    public final int zza() {
        return this.zzf.size();
    }

    static {
        zzwa zzwaVar = new zzwa();
        zzc = zzwaVar;
        zzajy.zza((Class<zzwa>) zzwa.class, zzwaVar);
    }

    public static zza zzc() {
        return zzc.zzm();
    }

    public final zzb zza(int i) {
        return this.zzf.get(i);
    }

    public final int zzb() {
        return this.zze;
    }

    public final List<zzb> zze() {
        return this.zzf;
    }

    private zzwa() {
    }

    public static zzwa zza(InputStream inputStream, zzajk zzajkVar) throws IOException {
        return (zzwa) zzajy.zza(zzc, inputStream, zzajkVar);
    }

    public static zzwa zza(byte[] bArr, zzajk zzajkVar) throws zzakf {
        return (zzwa) zzajy.zza(zzc, bArr, zzajkVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzajy
    public final Object zza(int i, Object obj, Object obj2) {
        zzalp zzcVar;
        switch (zzwc.zza[i - 1]) {
            case 1:
                return new zzwa();
            case 2:
                return new zza();
            case 3:
                return zzajy.zza(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", zzb.class});
            case 4:
                return zzc;
            case 5:
                zzalp<zzwa> zzalpVar = zzd;
                if (zzalpVar != null) {
                    return zzalpVar;
                }
                synchronized (zzwa.class) {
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

    public static /* synthetic */ void zza(zzwa zzwaVar, zzb zzbVar) {
        zzbVar.getClass();
        zzakc<zzb> zzakcVar = zzwaVar.zzf;
        if (!zzakcVar.zzc()) {
            zzwaVar.zzf = zzajy.zza(zzakcVar);
        }
        zzwaVar.zzf.add(zzbVar);
    }
}
