package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zznj {
    private HashMap<String, String> zza = new HashMap<>();

    public final zzng zza() {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zzng zzngVar = new zzng(Collections.unmodifiableMap(this.zza));
        this.zza = null;
        return zzngVar;
    }
}
