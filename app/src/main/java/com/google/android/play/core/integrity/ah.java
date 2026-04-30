package com.google.android.play.core.integrity;

import android.content.Context;
import p019IlILil.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ah {
    private static z a;

    public static synchronized z a(Context context) {
        try {
            if (a == null) {
                y yVar = new y(null);
                yVar.a(IiL.IL1Iii(context));
                a = yVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
