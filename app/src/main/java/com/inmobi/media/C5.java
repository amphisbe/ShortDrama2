package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class C5 {
    public static void a() {
        try {
            Iterator it = D5.a.iterator();
            while (it.hasNext()) {
                C2196f7 c2196f7 = (C2196f7) ((WeakReference) it.next()).get();
                if (c2196f7 != null) {
                    c2196f7.a();
                }
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
