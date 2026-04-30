package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zzeiv implements zzdjl {
    final /* synthetic */ zzcca zza;
    final /* synthetic */ zzffu zzb;
    final /* synthetic */ zzeix zzc;

    @Override // com.google.android.gms.internal.ads.zzdjl
    @Nullable
    public final zzffu zzb() {
        return this.zzb;
    }

    public zzeiv(zzeix zzeixVar, zzcca zzccaVar, zzffu zzffuVar) {
        this.zza = zzccaVar;
        this.zzb = zzffuVar;
        Objects.requireNonNull(zzeixVar);
        this.zzc = zzeixVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdjl
    public final void zza(boolean z, Context context, @Nullable zzczb zzczbVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzb();
            com.google.android.gms.ads.internal.overlay.zzn.zza(context, (AdOverlayInfoParcel) this.zza.get(), true, this.zzc.zzd());
        } catch (Exception unused) {
        }
    }
}
