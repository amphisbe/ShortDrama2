package com.google.android.recaptcha.internal;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzba {
    public static final void zzb(@NotNull zzbc... zzbcVarArr) {
        zzbb.zzc = new zzaz(zzbcVarArr);
    }

    @NotNull
    public static final zzbb zza() {
        zzbb zzbbVar = zzbb.zzb;
        if (zzbbVar == null) {
            zzbb zzbbVar2 = new zzbb((Map) zzbb.zzc.invoke(), null);
            zzbb.zzb = zzbbVar2;
            return zzbbVar2;
        }
        return zzbbVar;
    }
}
