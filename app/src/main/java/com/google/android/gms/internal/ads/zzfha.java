package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfha {
    private final zzffu zza;
    private final zzffx zzb;
    private final zzfng zzc;
    private final zzfmy zzd;
    private final zzflm zze;
    private final zzcpe zzf;

    @VisibleForTesting
    public zzfha(zzfng zzfngVar, zzfmy zzfmyVar, zzffu zzffuVar, zzffx zzffxVar, zzcpe zzcpeVar, zzflm zzflmVar) {
        this.zza = zzffuVar;
        this.zzb = zzffxVar;
        this.zzc = zzfngVar;
        this.zzd = zzfmyVar;
        this.zzf = zzcpeVar;
        this.zze = zzflmVar;
    }

    public final void zzc(String str, int i, @Nullable zzdbd zzdbdVar) {
        zzffu zzffuVar = this.zza;
        if (zzffuVar.zzai) {
            this.zzd.zza(str, this.zzb.zzb, i);
            return;
        }
        this.zzc.zzb(str, zzffuVar.zzax, this.zze, zzdbdVar);
    }

    public final void zza(List list, @Nullable zzdbd zzdbdVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzc((String) it.next(), 2, zzdbdVar);
        }
    }

    public final void zzb(List list, int i) {
        com.google.common.util.concurrent.lL lLVarZza;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzlb)).booleanValue() && zzcpe.zzc(str)) {
                lLVarZza = this.zzf.zzb(str, com.google.android.gms.ads.internal.client.zzbb.zze());
            } else {
                lLVarZza = zzgui.zza(str);
            }
            zzgui.zzr(lLVarZza, new zzfgz(this, i), zzcbv.zza);
        }
    }
}
