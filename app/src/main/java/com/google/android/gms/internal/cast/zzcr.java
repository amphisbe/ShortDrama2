package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.framework.media.uicontroller.UIController;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzcr extends UIController {
    private boolean zza = true;

    public void zza(boolean z) {
        this.zza = z;
    }

    public abstract void zzb(long j);

    public final boolean zzc() {
        return this.zza;
    }
}
