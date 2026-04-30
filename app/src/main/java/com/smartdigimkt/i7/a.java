package com.smartdigimkt.i7;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private static volatile a b;
    private final Map<String, InterfaceC0776a> a = new ConcurrentHashMap(2);

    /* JADX INFO: renamed from: com.smartdigimkt.i7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0776a {
        void a(String str);
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private a() {
    }

    public void a(String str, InterfaceC0776a interfaceC0776a) {
        if (TextUtils.isEmpty(str) || interfaceC0776a == null) {
            return;
        }
        this.a.put(str, interfaceC0776a);
    }

    public void a(String str) {
        InterfaceC0776a interfaceC0776aRemove;
        if (TextUtils.isEmpty(str) || (interfaceC0776aRemove = this.a.remove(str)) == null) {
            return;
        }
        interfaceC0776aRemove.a(str);
    }
}
