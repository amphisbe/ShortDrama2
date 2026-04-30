package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzs extends zzo {
    private final Matcher zza;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzo
    public final int zza() {
        return this.zza.end();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzo
    public final boolean zza(int i) {
        return this.zza.find(i);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzo
    public final int zzb() {
        return this.zza.start();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzo
    public final boolean zzc() {
        return this.zza.matches();
    }

    public zzs(Matcher matcher) {
        this.zza = (Matcher) zzy.zza(matcher);
    }
}
