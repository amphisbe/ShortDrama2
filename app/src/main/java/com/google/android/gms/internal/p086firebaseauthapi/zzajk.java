package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzajy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class zzajk {
    static final zzajk zza = new zzajk(true);
    private static volatile boolean zzb;
    private final Map<zzajn, zzajy.zzd<?, ?>> zzc;

    public zzajk() {
        this.zzc = new HashMap();
    }

    public static zzajk zza() {
        return zza;
    }

    public final <ContainingType extends zzalc> zzajy.zzd<ContainingType, ?> zza(ContainingType containingtype, int i) {
        return (zzajy.zzd) this.zzc.get(new zzajn(containingtype, i));
    }

    private zzajk(boolean z) {
        this.zzc = Collections.EMPTY_MAP;
    }
}
