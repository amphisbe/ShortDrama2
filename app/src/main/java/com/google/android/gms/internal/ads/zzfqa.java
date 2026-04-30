package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfqa implements zzfpt {
    private static zzfqa zza;
    private float zzb = 0.0f;
    private zzfpo zzc;
    private zzfps zzd;

    public zzfqa(zzfpp zzfppVar, zzfpl zzfplVar) {
    }

    public static zzfqa zza() {
        if (zza == null) {
            zza = new zzfqa(new zzfpp(), new zzfpl());
        }
        return zza;
    }

    public final float zzg() {
        return this.zzb;
    }

    public final void zzb(Context context) {
        this.zzc = new zzfpo(new Handler(), context, new zzfpk(), this);
    }

    @Override // com.google.android.gms.internal.ads.zzfpt
    public final void zzd(boolean z) {
        if (z) {
            zzfrc.zzb().zzc();
        } else {
            zzfrc.zzb().zze();
        }
    }

    public final void zzf(float f) {
        this.zzb = f;
        if (this.zzd == null) {
            this.zzd = zzfps.zza();
        }
        Iterator it = this.zzd.zzf().iterator();
        while (it.hasNext()) {
            ((zzfoy) it.next()).zzg().zzo(f);
        }
    }

    public final void zzc() {
        zzfpr.zza().zzg(this);
        zzfpr.zza().zze();
        zzfrc.zzb().zzc();
        this.zzc.zza();
    }

    public final void zze() {
        zzfrc.zzb().zzd();
        zzfpr.zza().zzf();
        this.zzc.zzb();
    }
}
