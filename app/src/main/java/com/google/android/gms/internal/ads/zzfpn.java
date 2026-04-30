package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfpn implements Runnable {
    final /* synthetic */ zzfpo zza;

    @Override // java.lang.Runnable
    public final void run() {
        zzfpo zzfpoVar = this.zza;
        AtomicBoolean atomicBooleanZzf = zzfpoVar.zzf();
        float fZzc = zzfpoVar.zzc();
        atomicBooleanZzf.set(false);
        if (((Float) zzfpoVar.zze().getAndSet(Float.valueOf(fZzc))).floatValue() != fZzc) {
            zzfpoVar.zzd().post(new zzfpm(this, fZzc));
        }
    }

    public zzfpn(zzfpo zzfpoVar) {
        Objects.requireNonNull(zzfpoVar);
        this.zza = zzfpoVar;
    }
}
