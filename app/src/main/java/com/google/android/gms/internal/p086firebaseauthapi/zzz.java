package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzz extends zzae {
    private final /* synthetic */ zzh zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzae
    public final int zza(int i) {
        return i + 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzz(zzaa zzaaVar, zzx zzxVar, CharSequence charSequence, zzh zzhVar) {
        super(zzxVar, charSequence);
        this.zzb = zzhVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzae
    public final int zzb(int i) {
        return this.zzb.zza(((zzae) this).zza, i);
    }
}
