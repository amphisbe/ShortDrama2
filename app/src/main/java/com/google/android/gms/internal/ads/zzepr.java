package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzepr implements zzeya {
    private final Context zza;

    public zzepr(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final com.google.common.util.concurrent.lL zza() {
        return zzgui.zza(new zzeps(ContextCompat.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0));
    }
}
