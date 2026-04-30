package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final /* synthetic */ class zzerk implements zzgtq {
    static final /* synthetic */ zzerk zza = new zzerk();

    private /* synthetic */ zzerk() {
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return appSetIdInfo == null ? zzgui.zza(new zzero(null, -1)) : zzgui.zza(new zzero(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
