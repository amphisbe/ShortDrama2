package com.google.android.recaptcha.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzoa extends zzks implements zzly {
    private static final zzoa zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private zzkx zzj = zzks.zzw();

    @Override // com.google.android.recaptcha.internal.zzks
    public final Object zzh(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return zzks.zzC(zzb, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007,", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new zzoa();
        }
        zznx zznxVar = null;
        if (i2 == 4) {
            return new zzny(zznxVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    static {
        zzoa zzoaVar = new zzoa();
        zzb = zzoaVar;
        zzks.zzF(zzoa.class, zzoaVar);
    }

    public static /* synthetic */ void zzJ(zzoa zzoaVar, Iterable iterable) {
        zzkx zzkxVar = zzoaVar.zzj;
        if (!zzkxVar.zzc()) {
            zzoaVar.zzj = zzks.zzx(zzkxVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzoaVar.zzj.zzh(((zznz) it.next()).zza());
        }
    }

    public static zzny zzf() {
        return (zzny) zzb.zzp();
    }

    private zzoa() {
    }

    public static /* synthetic */ void zzK(zzoa zzoaVar, String str) {
        str.getClass();
        zzoaVar.zze = str;
    }

    public static /* synthetic */ void zzM(zzoa zzoaVar, String str) {
        str.getClass();
        zzoaVar.zzg = str;
    }

    public static /* synthetic */ void zzj(zzoa zzoaVar, String str) {
        str.getClass();
        zzoaVar.zzh = str;
    }

    public static /* synthetic */ void zzk(zzoa zzoaVar, String str) {
        str.getClass();
        zzoaVar.zzi = str;
    }
}
