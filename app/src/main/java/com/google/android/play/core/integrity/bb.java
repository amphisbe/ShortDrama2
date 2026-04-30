package com.google.android.play.core.integrity;

import android.content.Context;
import p019IlILil.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class bb {
    private static ac a;

    public static synchronized ac a(Context context, boolean z) {
        try {
            if (a == null) {
                ab abVar = new ab(null);
                abVar.a(IiL.IL1Iii(context));
                a = abVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
