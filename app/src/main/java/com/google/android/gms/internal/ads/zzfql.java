package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfql implements Runnable {
    final /* synthetic */ zzfqm zza;
    private final WebView zzb;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }

    public zzfql(zzfqm zzfqmVar) {
        Objects.requireNonNull(zzfqmVar);
        this.zza = zzfqmVar;
        this.zzb = zzfqmVar.zzq();
    }
}
