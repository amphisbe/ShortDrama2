package com.thinkup.core.common.oo0;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class o {
    private static volatile o o;
    private final Map<String, InterfaceC0954o> m = new ConcurrentHashMap(2);

    /* JADX INFO: renamed from: com.thinkup.core.common.oo0.o$o, reason: collision with other inner class name */
    public interface InterfaceC0954o {
        void o(String str);
    }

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

    public final void o(String str, InterfaceC0954o interfaceC0954o) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.m.put(str, interfaceC0954o);
    }

    public final void o(String str) {
        InterfaceC0954o interfaceC0954oRemove;
        if (TextUtils.isEmpty(str) || (interfaceC0954oRemove = this.m.remove(str)) == null) {
            return;
        }
        interfaceC0954oRemove.o(str);
    }
}
