package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzguh {
    private final boolean zza;
    private final zzgpe zzb;

    public /* synthetic */ zzguh(boolean z, zzgpe zzgpeVar, byte[] bArr) {
        this.zza = z;
        this.zzb = zzgpeVar;
    }

    public final com.google.common.util.concurrent.lL zza(Callable callable, Executor executor) {
        return new zzgtw(this.zzb, this.zza, executor, callable);
    }
}
