package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzgue extends zzguc implements com.google.common.util.concurrent.lL {
    @Override // com.google.android.gms.internal.ads.zzguc
    public /* bridge */ /* synthetic */ Future zza() {
        throw null;
    }

    public abstract com.google.common.util.concurrent.lL zzc();

    @Override // com.google.common.util.concurrent.lL
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }
}
