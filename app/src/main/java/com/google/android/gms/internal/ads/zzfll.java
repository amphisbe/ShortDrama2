package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfll {
    public static zzfjx zzc(final zzflc zzflcVar) {
        return new zzfjx() { // from class: com.google.android.gms.internal.ads.zzflk
            @Override // com.google.android.gms.internal.ads.zzfjx
            public final /* synthetic */ Object zza(Object obj) {
                if (((Boolean) zzbgn.zzc.zze()).booleanValue()) {
                    zzflcVar.zza();
                }
                return obj;
            }
        };
    }

    public static void zzd(com.google.common.util.concurrent.lL lLVar, zzflm zzflmVar, zzflc zzflcVar) {
        zzh(lLVar, zzflmVar, zzflcVar, false);
    }

    public static void zze(com.google.common.util.concurrent.lL lLVar, zzflm zzflmVar, zzflc zzflcVar) {
        zzh(lLVar, zzflmVar, zzflcVar, true);
    }

    public static int zzg(zzfgn zzfgnVar) {
        int iZzg = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzg(zzfgnVar) - 1;
        return (iZzg == 0 || iZzg == 1) ? 7 : 23;
    }

    public static void zzb(com.google.common.util.concurrent.lL lLVar, zzflc zzflcVar) {
        if (((Boolean) zzbgn.zzc.zze()).booleanValue()) {
            zzgui.zzr(zzgua.zzw(lLVar), new zzflh(zzflcVar), zzcbv.zzg);
        }
    }

    public static void zzf(com.google.common.util.concurrent.lL lLVar, zzflm zzflmVar, zzflc zzflcVar) {
        if (((Boolean) zzbgn.zzc.zze()).booleanValue()) {
            zzgui.zzr(zzgua.zzw(lLVar), new zzflj(zzflmVar, zzflcVar), zzcbv.zzg);
        }
    }

    private static void zzh(com.google.common.util.concurrent.lL lLVar, zzflm zzflmVar, zzflc zzflcVar, boolean z) {
        if (((Boolean) zzbgn.zzc.zze()).booleanValue()) {
            zzgui.zzr(zzgua.zzw(lLVar), new zzfli(zzflmVar, zzflcVar, z), zzcbv.zzg);
        }
    }

    public static boolean zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzjH), str);
    }
}
