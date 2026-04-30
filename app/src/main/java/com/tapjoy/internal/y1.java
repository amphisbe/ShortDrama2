package com.tapjoy.internal;

import android.content.Context;
import java.util.Hashtable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class y1 {
    public final Context a;
    public final String b;
    public final Hashtable c;

    public y1(t1 t1Var, Context context, String str, Hashtable hashtable) {
        Context context2;
        t1Var.getClass();
        if (context != null) {
            context2 = h.a;
        } else {
            context2 = null;
        }
        this.a = context2 != null ? context2 : context;
        this.b = str;
        this.c = hashtable;
    }
}
