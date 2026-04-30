package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzpj extends zztp implements zzuy {
    private static final zzpj zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    @Override // com.google.android.gms.internal.cast.zztp
    public final Object zzb(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zztp.zzE(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzpj();
        }
        zzms zzmsVar = null;
        if (i2 == 4) {
            return new zzpi(zzmsVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zztp.zzH(zzpj.class, zzpjVar);
    }

    private zzpj() {
    }
}
