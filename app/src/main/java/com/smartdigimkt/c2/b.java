package com.smartdigimkt.c2;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.i2.h;
import com.smartdigimkt.x.d;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b {
    private static volatile b b;
    public Map<String, SoftReference<View>> a = new HashMap();

    public void a(d dVar, String str, int i) {
    }

    public static b a() {
        b bVar;
        if (b != null) {
            return b;
        }
        synchronized (b.class) {
            try {
                if (b == null) {
                    b = new b();
                }
                bVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private b() {
    }

    public void b() {
        com.smartdigimkt.e2.b.a().b();
        com.smartdigimkt.e2.a.a().e();
    }

    public void a(Context context, List<d> list, h hVar, Map<String, Object> map) {
        new com.smartdigimkt.l2.a(context, list, hVar, map);
    }

    public void a(c cVar, h hVar) {
        new com.smartdigimkt.l2.a(cVar, hVar, new HashMap());
    }

    public void a(c cVar, h hVar, Map<String, Object> map) {
        new com.smartdigimkt.l2.a(cVar, hVar, map);
    }
}
