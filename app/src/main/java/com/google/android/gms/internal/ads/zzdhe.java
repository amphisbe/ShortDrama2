package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdhe extends zzdem implements zzbmp {
    @Override // com.google.android.gms.internal.ads.zzbmp
    public final synchronized void zza() {
        zzs(zzdhd.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbmp
    public final void zzb(@Nullable final zzbyh zzbyhVar) {
        zzs(new zzdel() { // from class: com.google.android.gms.internal.ads.zzdhb
            @Override // com.google.android.gms.internal.ads.zzdel
            public final /* synthetic */ void zza(Object obj) {
                ((zzbmp) obj).zzb(zzbyhVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzbmp
    public final void zzc() {
        zzs(zzdhc.zza);
    }

    public zzdhe(Set set) {
        super(set);
    }
}
