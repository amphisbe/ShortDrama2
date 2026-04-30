package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzaxd {
    private final com.google.common.util.concurrent.lL zza;

    public final com.google.common.util.concurrent.lL zza() {
        return this.zza;
    }

    public zzaxd(final Context context, Executor executor) {
        this.zza = zzgui.zzd(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzaxc
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = context;
                try {
                    return zzfrz.zza(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, executor);
    }
}
