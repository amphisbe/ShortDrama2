package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfkd {
    public static final zzfkj zza(com.google.common.util.concurrent.lL lLVar, Object obj, zzfkk zzfkkVar) {
        return new zzfkj(zzfkkVar, obj, null, zzfkk.zza, Collections.EMPTY_LIST, lLVar, null);
    }

    public static final zzfkj zzc(Callable callable, zzgus zzgusVar, Object obj, zzfkk zzfkkVar) {
        return new zzfkj(zzfkkVar, obj, null, zzfkk.zza, Collections.EMPTY_LIST, zzgusVar.zzc(callable), null);
    }

    public static final zzfkj zzd(final zzfjy zzfjyVar, zzgus zzgusVar, Object obj, zzfkk zzfkkVar) {
        return zzc(new Callable() { // from class: com.google.android.gms.internal.ads.zzfkc
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() throws Exception {
                zzfjyVar.zza();
                return null;
            }
        }, zzgusVar, obj, zzfkkVar);
    }

    public static final zzfkj zzb(Callable callable, Object obj, zzfkk zzfkkVar) {
        return zzc(callable, zzfkkVar.zze(), obj, zzfkkVar);
    }
}
