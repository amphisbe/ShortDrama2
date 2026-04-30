package com.bytedance.sdk.openadsdk.CJb;

import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum gq {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI),
    TYPE_MOBILE(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE),
    TYPE_UNKNOWN("unknown");

    private String Ofk;

    @Override // java.lang.Enum
    public String toString() {
        return this.Ofk;
    }

    gq(String str) {
        this.Ofk = str;
    }
}
