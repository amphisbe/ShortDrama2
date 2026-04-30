package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzan<E> extends zzaf<E> {
    private final zzal<E> zza;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaf
    public final E zza(int i) {
        return this.zza.get(i);
    }

    public zzan(zzal<E> zzalVar, int i) {
        super(zzalVar.size(), i);
        this.zza = zzalVar;
    }
}
