package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zzakv implements zzald {
    private zzald[] zza;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzald
    public final zzala zza(Class<?> cls) {
        for (zzald zzaldVar : this.zza) {
            if (zzaldVar.zzb(cls)) {
                return zzaldVar.zza(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzald
    public final boolean zzb(Class<?> cls) {
        for (zzald zzaldVar : this.zza) {
            if (zzaldVar.zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    public zzakv(zzald... zzaldVarArr) {
        this.zza = zzaldVarArr;
    }
}
