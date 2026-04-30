package com.thinkup.core.common.inner.mixad;

import android.text.TextUtils;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.mn.oo.o.o;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class o {
    private static volatile o o;
    private final Map<String, com.thinkup.core.common.inner.mixad.n.o.o> m = new HashMap(2);
    private final Map<String, o.InterfaceC0934o> n = new HashMap(2);
    private final Map<String, o.InterfaceC0935o> o0 = new HashMap(2);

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

    public final o.InterfaceC0935o m(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.o0.remove(str);
        }
        return null;
    }

    public final o.InterfaceC0934o n(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.n.remove(str);
        }
        return null;
    }

    public final void o(String str, com.thinkup.core.common.inner.mixad.n.o.o oVar) {
        if (oVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.m.put(str, oVar);
    }

    public final com.thinkup.core.common.inner.mixad.n.o.o o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.m.remove(str);
    }

    public final void o(String str, o.InterfaceC0935o interfaceC0935o) {
        if (interfaceC0935o == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.o0.put(str, interfaceC0935o);
    }

    public final void o(String str, o.InterfaceC0934o interfaceC0934o) {
        if (interfaceC0934o == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.n.put(str, interfaceC0934o);
    }
}
