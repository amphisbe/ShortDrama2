package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzqn {

    @Nullable
    private final Context zza;
    private Boolean zzb;

    public zzqn() {
        this(null);
    }

    public zzqn(@Nullable Context context) {
        this.zza = context == null ? null : context.getApplicationContext();
    }

    public final zzpl zza(zzv zzvVar, zzd zzdVar) {
        int i;
        boolean zBooleanValue;
        boolean z;
        zzvVar.getClass();
        zzdVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (i = zzvVar.zzH) != -1) {
            Context context = this.zza;
            Boolean bool = this.zzb;
            boolean z2 = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                if (context != null) {
                    String parameters = zzcb.zza(context).getParameters("offloadVariableRateSupported");
                    if (parameters != null && parameters.equals("offloadVariableRateSupported=1")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.zzb = Boolean.valueOf(z);
                } else {
                    this.zzb = Boolean.FALSE;
                }
                zBooleanValue = this.zzb.booleanValue();
            }
            String str = zzvVar.zzo;
            str.getClass();
            int iZzh = zzas.zzh(str, zzvVar.zzk);
            if (iZzh != 0 && i2 >= zzep.zzD(iZzh)) {
                int iZzB = zzep.zzB(zzvVar.zzG);
                if (iZzB != 0) {
                    try {
                        AudioFormat audioFormatZzC = zzep.zzC(i, iZzB, iZzh);
                        if (i2 >= 31) {
                            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatZzC, zzdVar.zza());
                            if (playbackOffloadSupport == 0) {
                                return zzpl.zza;
                            }
                            zzpk zzpkVar = new zzpk();
                            if (i2 > 32 && playbackOffloadSupport == 2) {
                                z2 = true;
                            }
                            zzpkVar.zza(true);
                            zzpkVar.zzb(z2);
                            zzpkVar.zzc(zBooleanValue);
                            return zzpkVar.zzd();
                        }
                        if (!AudioManager.isOffloadedPlaybackSupported(audioFormatZzC, zzdVar.zza())) {
                            return zzpl.zza;
                        }
                        zzpk zzpkVar2 = new zzpk();
                        zzpkVar2.zza(true);
                        zzpkVar2.zzc(zBooleanValue);
                        return zzpkVar2.zzd();
                    } catch (IllegalArgumentException unused) {
                        return zzpl.zza;
                    }
                }
                return zzpl.zza;
            }
            return zzpl.zza;
        }
        return zzpl.zza;
    }
}
