package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzctq implements zzctr {
    private final Map zza;

    public zzctq(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzctr
    @Nullable
    public final zzehk zza(int i, String str) {
        return (zzehk) this.zza.get(str);
    }
}
