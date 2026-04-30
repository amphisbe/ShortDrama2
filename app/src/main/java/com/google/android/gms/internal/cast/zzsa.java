package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zzrg;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzsa extends zzrg.zzi implements Runnable {
    private final Runnable zzb;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.run();
        } catch (Error | RuntimeException e) {
            zzl(e);
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.cast.zzrg
    public final String zze() {
        return "task=[" + this.zzb.toString() + "]";
    }

    public zzsa(Runnable runnable) {
        runnable.getClass();
        this.zzb = runnable;
    }
}
