package com.smartdigimkt.v0;

import android.net.ConnectivityManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class j {
    private static final String a = "NetManager";
    private static ConnectivityManager b;

    public static synchronized ConnectivityManager a() {
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (b != null || com.smartdigimkt.m6.b.p().k() == null) {
        } else {
            b = (ConnectivityManager) com.smartdigimkt.m6.b.p().k().getSystemService("connectivity");
        }
        return b;
    }

    private j() {
    }
}
