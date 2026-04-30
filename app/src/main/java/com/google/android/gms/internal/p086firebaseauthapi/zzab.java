package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzab extends zzae {
    private final /* synthetic */ zzo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(zzac zzacVar, zzx zzxVar, CharSequence charSequence, zzo zzoVar) {
        super(zzxVar, charSequence);
        this.zzb = zzoVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzae
    public final int zza(int i) {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzae
    public final int zzb(int i) {
        if (this.zzb.zza(i)) {
            return this.zzb.zzb();
        }
        return -1;
    }
}
