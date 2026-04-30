package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract /* synthetic */ class L11 {
    public static zzflc IL1Iii(Context context, int i) {
        boolean zBooleanValue;
        if (zzflp.zza()) {
            int i2 = i - 2;
            if (i2 != 20 && i2 != 21) {
                if (i2 != 110) {
                    switch (i2) {
                        case 2:
                        case 3:
                        case 6:
                        case 7:
                        case 8:
                            zBooleanValue = ((Boolean) zzbgn.zzc.zze()).booleanValue();
                            break;
                        case 4:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            zBooleanValue = ((Boolean) zzbgn.zzd.zze()).booleanValue();
                            break;
                        case 5:
                            zBooleanValue = ((Boolean) zzbgn.zzb.zze()).booleanValue();
                            break;
                    }
                } else {
                    zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzjP)).booleanValue();
                }
            } else {
                zBooleanValue = ((Boolean) zzbgn.zze.zze()).booleanValue();
            }
            if (zBooleanValue) {
                return new zzfle(context, i);
            }
        }
        return new zzfmd();
    }

    public static zzflc ILil(Context context, int i, int i2, com.google.android.gms.ads.internal.client.zzm zzmVar) {
        zzflc zzflcVarIL1Iii = IL1Iii(context, i);
        if (zzflcVarIL1Iii instanceof zzfle) {
            zzflcVarIL1Iii.zza();
            zzflcVarIL1Iii.zzp(i2);
            zzflcVarIL1Iii.zzf(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzd(zzmVar.zzm));
            String str = zzmVar.zzp;
            if (zzfll.zza(str)) {
                zzflcVarIL1Iii.zze(str);
            }
        }
        return zzflcVarIL1Iii;
    }
}
