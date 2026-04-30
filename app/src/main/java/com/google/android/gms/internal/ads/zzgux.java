package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgtb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgux extends zzgtb.zzf implements Runnable {
    private final Runnable zza;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final String zzd() {
        String string = this.zza.toString();
        StringBuilder sb = new StringBuilder(string.length() + 7);
        sb.append("task=[");
        sb.append(string);
        sb.append("]");
        return sb.toString();
    }

    public zzgux(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }
}
