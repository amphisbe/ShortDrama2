package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdhr extends zzdem {
    private boolean zzb;

    public final synchronized void zzc() {
        zzs(zzdhn.zza);
        this.zzb = true;
    }

    public final synchronized void zzd() {
        try {
            if (!this.zzb) {
                zzs(zzdhp.zza);
                this.zzb = true;
            }
            zzs(zzdho.zza);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void zza() {
        zzs(zzdhq.zza);
    }

    public final void zzb() {
        zzs(zzdhm.zza);
    }

    public zzdhr(Set set) {
        super(set);
    }
}
