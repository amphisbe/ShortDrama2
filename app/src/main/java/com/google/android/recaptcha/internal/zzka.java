package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzka extends zzks implements zzly {
    private static final zzka zzb;
    private long zzd;
    private int zze;

    public final int zzf() {
        return this.zze;
    }

    public final long zzg() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new zzmi(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzka();
        }
        zzjy zzjyVar = null;
        if (i2 == 4) {
            return new zzjz(zzjyVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    static {
        zzka zzkaVar = new zzka();
        zzb = zzkaVar;
        zzks.zzF(zzka.class, zzkaVar);
    }

    public static zzjz zzi() {
        return (zzjz) zzb.zzp();
    }

    private zzka() {
    }
}
