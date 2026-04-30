package com.tapjoy.internal;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class h {
    public static Context a;
    public static int b;
    public static final i2 c = new i2();

    public static synchronized void a(Context context) {
        if (context instanceof Application) {
            a = context;
        } else {
            a = context.getApplicationContext();
        }
    }
}
