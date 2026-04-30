package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzgdo {
    private final Context zza;
    private final zzgjd zzb;
    private final zzgbk zzc;
    private final String zzd;

    public final String zza(boolean z, long j) {
        String string;
        zzgjb zzgjbVarZza = this.zzb.zza(55);
        try {
            try {
                try {
                    zzgjbVarZza.zza();
                    zzavi zzaviVarZza = zzavj.zza();
                    zzaviVarZza.zzb(this.zzd);
                    zzaviVarZza.zza("0.808261137");
                    zzaviVarZza.zzd(this.zza.getPackageName());
                    zzaviVarZza.zzc(System.currentTimeMillis() / 1000);
                    zzaviVarZza.zzf((System.currentTimeMillis() - j) / 1000);
                    try {
                        zzaviVarZza.zze(r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0).versionCode);
                    } catch (PackageManager.NameNotFoundException unused) {
                        zzaviVarZza.zze(-1L);
                    }
                    zzgbk zzgbkVar = this.zzc;
                    if (!zzgbkVar.zzc()) {
                        zzgbkVar.zza();
                    }
                    zzavp zzavpVarZzf = zzgbkVar.zzf(((zzavj) zzaviVarZza.zzbu()).zzaN(), null);
                    zzavpVarZzf.zzc(5);
                    zzavpVarZzf.zzd(2);
                    string = zzfyo.zza(((zzavq) zzavpVarZzf.zzbu()).zzaN(), true);
                } catch (Throwable th) {
                    zzgjbVarZza.zzb(th);
                    throw th;
                }
            } catch (UnsupportedEncodingException e) {
                zzgjbVarZza.zzb(e);
                string = Integer.toString(7);
            }
            zzgjbVarZza.zzc();
            return string;
        } catch (Throwable th2) {
            zzgjbVarZza.zzc();
            throw th2;
        }
    }

    public zzgdo(Context context, zzgjd zzgjdVar, zzgbk zzgbkVar, zzfxt zzfxtVar) {
        this.zza = context;
        this.zzb = zzgjdVar;
        this.zzc = zzgbkVar;
        this.zzd = zzfxtVar.zzb();
    }
}
