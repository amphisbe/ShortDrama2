package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class b {
    private static final b a;

    public static b a() {
        return a;
    }

    public abstract void a(AccessibleObject accessibleObject);

    static {
        b cVar;
        if (d.a() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        a = cVar;
    }
}
