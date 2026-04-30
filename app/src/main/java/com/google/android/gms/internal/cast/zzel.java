package com.google.android.gms.internal.cast;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzel extends zzen {
    private final Handler zza;

    @Override // com.google.android.gms.internal.cast.zzen
    public final void zza(zzek zzekVar) {
        this.zza.postDelayed(zzekVar.zzc(), 0L);
    }

    public zzel(Looper looper) {
        this.zza = new Handler(looper);
    }
}
