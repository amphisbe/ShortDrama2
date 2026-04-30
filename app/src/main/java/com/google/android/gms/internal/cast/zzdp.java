package com.google.android.gms.internal.cast;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzdp extends zzdu {
    final /* synthetic */ zzdv zza;
    final /* synthetic */ zzdq zzb;

    public zzdp(zzdq zzdqVar, zzdv zzdvVar) {
        this.zzb = zzdqVar;
        this.zza = zzdvVar;
    }

    @Override // com.google.android.gms.internal.cast.zzdv
    public final void zzb(int i) throws RemoteException {
        zzdq.zze.d("onRemoteDisplayEnded", new Object[0]);
        zzdv zzdvVar = this.zza;
        if (zzdvVar != null) {
            zzdvVar.zzb(i);
        }
        zzdq zzdqVar = this.zzb;
        if (zzdqVar.zzf != null) {
            zzdqVar.zzf.onRemoteDisplayEnded(new Status(i));
        }
    }
}
