package com.tramini.plugin.o.n;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class n extends m {
    private static n o;

    @Override // com.tramini.plugin.o.n.m
    public final int o0() {
        return 2;
    }

    @Override // com.tramini.plugin.o.n.m
    public final void om() {
    }

    @Override // com.tramini.plugin.o.n.m
    public final void on() {
    }

    @Override // com.tramini.plugin.o.n.m
    public final void oo() {
    }

    public static n o(Context context) {
        if (o == null) {
            synchronized (n.class) {
                o = new n(context.getApplicationContext());
            }
        }
        return o;
    }

    @Override // com.tramini.plugin.o.n.m
    public final String n() {
        return "tramini.db";
    }

    private n(Context context) {
        super(context);
    }

    private void m0() {
        try {
            m().execSQL("DROP TABLE IF EXISTS 'il'");
            m().execSQL("DROP TABLE IF EXISTS 'il_all'");
        } catch (Throwable unused) {
        }
    }
}
