package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzw implements zzu {
    private zzw() {
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzu
    public final zzn zza(String str) {
        return new zzp(Pattern.compile(str));
    }
}
