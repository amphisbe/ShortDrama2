package com.google.android.gms.internal.p086firebaseauthapi;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzl extends zzm {
    static final zzh zza = new zzl();

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzh
    public final boolean zza(char c) {
        return false;
    }

    private zzl() {
        super("CharMatcher.none()");
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzh
    public final int zza(CharSequence charSequence, int i) {
        zzy.zza(i, charSequence.length(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return -1;
    }
}
