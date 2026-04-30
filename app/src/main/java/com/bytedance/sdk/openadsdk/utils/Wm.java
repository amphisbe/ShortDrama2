package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Wm {
    public static String gb(Context context) {
        int iGb = com.bytedance.sdk.component.utils.lK.gb(context, 0L);
        return iGb != 2 ? iGb != 3 ? iGb != 4 ? iGb != 5 ? iGb != 6 ? TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE : "5g" : "4g" : TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI : "3g" : "2g";
    }
}
