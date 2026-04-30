package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfrf {
    private final BlockingQueue zza;
    private final ThreadPoolExecutor zzb;
    private final ArrayDeque zzc = new ArrayDeque();
    private zzfre zzd = null;

    public final void zzb(zzfre zzfreVar) {
        this.zzd = null;
        zzc();
    }

    private final void zzc() {
        zzfre zzfreVar = (zzfre) this.zzc.poll();
        this.zzd = zzfreVar;
        if (zzfreVar != null) {
            zzfreVar.executeOnExecutor(this.zzb, new Object[0]);
        }
    }

    public zzfrf() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.zza = linkedBlockingQueue;
        this.zzb = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    public final void zza(zzfre zzfreVar) {
        zzfreVar.zzb(this);
        this.zzc.add(zzfreVar);
        if (this.zzd == null) {
            zzc();
        }
    }
}
