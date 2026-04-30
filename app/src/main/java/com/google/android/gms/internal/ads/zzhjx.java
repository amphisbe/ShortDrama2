package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhjx extends zzhwo implements zzhya {
    private static final zzhjx zza;
    private static volatile zzhyh zzb;

    public static zzhjx zzb() {
        return zza;
    }

    static {
        zzhjx zzhjxVar = new zzhjx();
        zza = zzhjxVar;
        zzhwo.zzbu(zzhjx.class, zzhjxVar);
    }

    public static zzhjx zza(zzhvi zzhviVar, zzhvy zzhvyVar) throws zzhxd {
        return (zzhjx) zzhwo.zzbT(zza, zzhviVar, zzhvyVar);
    }

    private zzhjx() {
    }

    @Override // com.google.android.gms.internal.ads.zzhwo
    public final Object zzdh(zzhwn zzhwnVar, Object obj, Object obj2) {
        zzhyh zzhwjVar;
        int iOrdinal = zzhwnVar.ordinal();
        if (iOrdinal != 0) {
            byte[] bArr = null;
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal != 5) {
                            if (iOrdinal == 6) {
                                zzhyh zzhyhVar = zzb;
                                if (zzhyhVar == null) {
                                    synchronized (zzhjx.class) {
                                        try {
                                            zzhwjVar = zzb;
                                            if (zzhwjVar == null) {
                                                zzhwjVar = new zzhwj(zza);
                                                zzb = zzhwjVar;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    return zzhwjVar;
                                }
                                return zzhyhVar;
                            }
                            throw null;
                        }
                        return zza;
                    }
                    return new zzhjw(bArr);
                }
                return new zzhjx();
            }
            return zzhwo.zzbv(zza, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
