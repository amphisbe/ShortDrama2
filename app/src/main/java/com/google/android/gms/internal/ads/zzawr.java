package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzawr implements Runnable {
    final /* synthetic */ zzaws zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzaws zzawsVar = this.zza;
        synchronized (zzawsVar.zzp()) {
            if (zzawsVar.zzq()) {
                return;
            }
            zzawsVar.zzr(true);
            try {
                zzawsVar.zzn();
            } catch (Exception e) {
                this.zza.zzo().zzc(2023, -1L, e);
            }
            zzaws zzawsVar2 = this.zza;
            synchronized (zzawsVar2.zzp()) {
                zzawsVar2.zzr(false);
            }
        }
    }

    public zzawr(zzaws zzawsVar) {
        Objects.requireNonNull(zzawsVar);
        this.zza = zzawsVar;
    }
}
