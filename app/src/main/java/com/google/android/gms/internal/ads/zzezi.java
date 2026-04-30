package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final /* synthetic */ class zzezi implements zzgtq {
    static final /* synthetic */ zzezi zza = new zzezi();

    private /* synthetic */ zzezi() {
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return appSetIdInfo == null ? zzgui.zza(new zzezk(null, -1)) : zzgui.zza(new zzezk(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
