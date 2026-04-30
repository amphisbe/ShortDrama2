package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzczg extends zzdem {
    private boolean zzb;

    public final synchronized void zza() {
        if (this.zzb) {
            return;
        }
        zzs(zzczf.zza);
        this.zzb = true;
    }

    public zzczg(Set set) {
        super(set);
        this.zzb = false;
    }
}
