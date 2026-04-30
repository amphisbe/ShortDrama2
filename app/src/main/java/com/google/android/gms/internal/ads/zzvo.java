package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzvo extends zzadp {
    final /* synthetic */ zzvy zza;

    @Override // com.google.android.gms.internal.ads.zzadp, com.google.android.gms.internal.ads.zzaed
    public final long zza() {
        return this.zza.zzQ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvo(zzvy zzvyVar, zzaed zzaedVar) {
        super(zzaedVar);
        Objects.requireNonNull(zzvyVar);
        this.zza = zzvyVar;
    }
}
