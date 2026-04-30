package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcbv;
import com.google.common.util.concurrent.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzb {
    private final Runnable zza = new zza(this);
    private volatile Thread zzb;

    public abstract void zza();

    public final /* synthetic */ void zzc(Thread thread) {
        this.zzb = thread;
    }

    public lL zzb() {
        return zzcbv.zza.zza(this.zza);
    }
}
