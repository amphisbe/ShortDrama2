package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzp extends zzn implements Serializable {
    private final Pattern zza;

    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzn
    public final zzo zza(CharSequence charSequence) {
        return new zzs(this.zza.matcher(charSequence));
    }

    public zzp(Pattern pattern) {
        this.zza = (Pattern) zzy.zza(pattern);
    }
}
