package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzcu {
    private static final String zzb;
    public final String zza;

    public zzcu(String str) {
        this.zza = str;
    }

    static {
        String str = zzep.zza;
        zzb = Integer.toString(0, 36);
    }

    public final Bundle zza() {
        Bundle bundle = new Bundle();
        bundle.putString(zzb, this.zza);
        return bundle;
    }
}
