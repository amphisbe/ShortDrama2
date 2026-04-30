package com.google.android.gms.internal.ads;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum zzfpa {
    CTV("ctv"),
    MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    OTHER("other");

    private final String zzd;

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }

    zzfpa(String str) {
        this.zzd = str;
    }
}
