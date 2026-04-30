package com.mbridge.msdk.foundation.same.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.tools.u0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class b {
    private static b a;

    public void a() {
    }

    public void b() {
    }

    public void a(String str) {
    }

    public Bitmap b(String str) {
        if (u0.k(str)) {
            return null;
        }
        return d.a().c(str);
    }

    public b(Context context) {
    }

    public static b a(Context context) {
        if (a == null) {
            a = new b(context);
        }
        return a;
    }

    public boolean c(String str) {
        if (u0.k(str)) {
            return false;
        }
        return d.a().d(str);
    }

    public void a(String str, c cVar) {
        d.a().b(str, null, cVar);
    }
}
