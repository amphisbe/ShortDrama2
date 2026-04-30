package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzctw implements zzekw {
    public final List zza;

    public zzctw(List list) {
        this.zza = list;
    }

    public static zzehk zza(@NonNull zzejq zzejqVar) {
        return new zzehl(zzejqVar, zzctv.zza);
    }

    public static zzehk zzb(@NonNull zzehk zzehkVar) {
        return new zzehl(zzehkVar, zzctu.zza);
    }

    public zzctw(zzcto zzctoVar) {
        this.zza = Collections.singletonList(zzgui.zza(zzctoVar));
    }

    @Override // com.google.android.gms.internal.ads.zzekw
    public final void zzm() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzgui.zzr((com.google.common.util.concurrent.lL) it.next(), new zzctt(this), zzguz.zza());
        }
    }
}
