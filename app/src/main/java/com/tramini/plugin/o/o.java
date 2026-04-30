package com.tramini.plugin.o;

import android.text.TextUtils;
import com.tramini.plugin.o.m.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class o {
    private static volatile o o;

    public static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private o() {
    }

    public static String m() {
        com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.m(com.tramini.plugin.o.m.n.o().m());
        if (mVarM == null) {
            return o.C1014o.m;
        }
        return o(mVarM.nn(), o.C1014o.m);
    }

    public static String n() {
        com.tramini.plugin.m.m mVarM = com.tramini.plugin.m.n.m(com.tramini.plugin.o.m.n.o().m());
        if (mVarM == null) {
            return o.C1014o.n;
        }
        return o(mVarM.o00(), o.C1014o.n);
    }

    private static String o(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }
}
