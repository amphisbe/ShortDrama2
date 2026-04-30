package com.smartdigimkt.e2;

import android.view.View;
import com.smartdigimkt.c2.c;
import com.smartdigimkt.i2.e;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    private static volatile a b;
    public com.smartdigimkt.h2.a a;

    public static a a() {
        a aVar;
        if (b != null) {
            return b;
        }
        synchronized (a.class) {
            try {
                if (b == null) {
                    b = new a();
                }
                aVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void b(c cVar, View view, Map map, e eVar) {
        new com.smartdigimkt.r2.a().b(cVar, view, map, eVar);
    }

    private void c(c cVar, View view, Map map, e eVar) {
        new com.smartdigimkt.r2.a().c(cVar, view, map, eVar);
    }

    public void b() {
        com.smartdigimkt.h2.a aVar = this.a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void c() {
        com.smartdigimkt.h2.a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void d() {
        com.smartdigimkt.h2.a aVar = this.a;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void e() {
        if (b != null) {
            b = null;
        }
    }

    private a() {
    }

    public void a(View view, c cVar, Map map, e eVar) {
        int iH = cVar.h();
        if (iH == 1) {
            a(cVar, view, map, eVar);
            return;
        }
        if (iH == 2) {
            b(cVar, view, map, eVar);
            return;
        }
        if (iH == 4) {
            a(cVar, view, eVar);
        } else if (iH != 5) {
            eVar.a(view, new ArrayList());
        } else {
            c(cVar, view, map, eVar);
        }
    }

    private void a(c cVar, View view, Map map, e eVar) {
        com.smartdigimkt.r2.a aVar = new com.smartdigimkt.r2.a();
        aVar.a(cVar, view, map, eVar);
        this.a = aVar.l;
    }

    private void a(c cVar, View view, e eVar) {
        new com.smartdigimkt.r2.a().a(cVar, view, eVar);
    }
}
