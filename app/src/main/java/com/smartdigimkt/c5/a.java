package com.smartdigimkt.c5;

import com.smartdigimkt.sdk.api.business.express.IExpressAdManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class a {
    private static volatile IExpressAdManager a;

    public static void a(IExpressAdManager iExpressAdManager) {
        a = iExpressAdManager;
    }

    public static boolean b() {
        try {
            return a != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static IExpressAdManager a() {
        return a;
    }
}
