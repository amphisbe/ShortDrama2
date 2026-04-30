package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzdn implements com.google.android.gms.cast.internal.zzas {
    final /* synthetic */ zzdp zza;

    public zzdn(zzdp zzdpVar) {
        this.zza = zzdpVar;
    }

    @Override // com.google.android.gms.cast.internal.zzas
    public final void zza(String str, long j, int i, @Nullable Object obj, long j2, long j3) {
        try {
            zzdp zzdpVar = this.zza;
            Status status = new Status(i);
            if (true != (obj instanceof com.google.android.gms.cast.internal.zzap)) {
                obj = null;
            }
            zzdpVar.setResult(new zzdq(status, obj != null ? ((com.google.android.gms.cast.internal.zzap) obj).zza : null));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.cast.internal.zzas
    public final void zzb(String str, long j, long j2, long j3) {
        try {
            zzdp zzdpVar = this.zza;
            zzdpVar.setResult(new zzdo(zzdpVar, new Status(2103)));
        } catch (IllegalStateException unused) {
        }
    }
}
