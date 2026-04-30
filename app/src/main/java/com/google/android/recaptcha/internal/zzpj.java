package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzpj extends zzks implements zzly {
    private static final zzpj zzb;
    private int zzd;
    private zzph zze;
    private zzph zzf;

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzks.zzC(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzpj();
        }
        zzpf zzpfVar = null;
        if (i2 == 4) {
            return new zzpi(zzpfVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    static {
        zzpj zzpjVar = new zzpj();
        zzb = zzpjVar;
        zzks.zzF(zzpj.class, zzpjVar);
    }

    public static zzpj zzj(byte[] bArr) throws zzlc {
        return (zzpj) zzks.zzv(zzb, bArr);
    }

    public final zzph zzf() {
        zzph zzphVar = this.zze;
        return zzphVar == null ? zzph.zzg() : zzphVar;
    }

    public final zzph zzg() {
        zzph zzphVar = this.zzf;
        return zzphVar == null ? zzph.zzg() : zzphVar;
    }

    private zzpj() {
    }
}
