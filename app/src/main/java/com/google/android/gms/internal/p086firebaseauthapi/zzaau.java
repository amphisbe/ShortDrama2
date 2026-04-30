package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaau implements zzael<zzagb> {
    private final /* synthetic */ zzael zza;
    private final /* synthetic */ zzade zzb;
    private final /* synthetic */ zzagl zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(str);
    }

    public zzaau(zzaav zzaavVar, zzael zzaelVar, zzade zzadeVar, zzagl zzaglVar) {
        this.zza = zzaelVar;
        this.zzb = zzadeVar;
        this.zzc = zzaglVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzagb zzagbVar) {
        List<zzage> listZza = zzagbVar.zza();
        if (listZza == null || listZza.isEmpty()) {
            this.zza.zza("No users");
        } else {
            this.zzb.zza(this.zzc, listZza.get(0));
        }
    }
}
