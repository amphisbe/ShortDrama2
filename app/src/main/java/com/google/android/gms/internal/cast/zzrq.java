package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.lL;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zzrq extends zzro implements lL {
    @Override // com.google.android.gms.internal.cast.zzro
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract lL zzc();

    @Override // com.google.common.util.concurrent.lL
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }
}
