package com.smartdigimkt.b1;

import android.content.Context;
import android.os.Handler;
import com.smartdigimkt.a1.d;
import com.smartdigimkt.z0.e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    private static final String g = "a";
    private static volatile a h;
    private Context a = com.smartdigimkt.m6.b.p().k();
    private com.smartdigimkt.c1.a b = new com.smartdigimkt.c1.a();
    private Map<String, e> c = new ConcurrentHashMap();
    private Map<String, Boolean> d = new ConcurrentHashMap();
    private Map<String, Handler> e = new ConcurrentHashMap();
    private Map<String, Integer> f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.smartdigimkt.b1.a$a, reason: collision with other inner class name */
    public class C0708a implements d {
        public C0708a() {
        }

        @Override // com.smartdigimkt.a1.d
        public void a(String str) {
            synchronized (a.a()) {
                a.this.d.put(str, Boolean.FALSE);
            }
        }
    }

    public void b(String str) {
        if (this.e.containsKey(str)) {
            Handler handler = this.e.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.e.remove(str);
        }
    }

    public static a a() {
        if (h == null) {
            synchronized (a.class) {
                try {
                    if (h == null) {
                        h = new a();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    private a() {
    }

    public void b() {
        Map<String, e> map = this.c;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.d;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.e;
        if (map3 != null) {
            for (Map.Entry<String, Handler> entry : map3.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().removeCallbacksAndMessages(null);
                }
            }
            this.e.clear();
        }
        Map<String, Integer> map4 = this.f;
        if (map4 != null) {
            map4.clear();
        }
    }

    public void a(String str, String str2, com.smartdigimkt.x.e eVar, com.smartdigimkt.a1.b bVar) {
        Boolean bool;
        synchronized (a()) {
            try {
                if (this.a == null) {
                    com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.y);
                    cVar.g(str);
                    cVar.k(str2);
                    this.b.a(bVar, cVar);
                    return;
                }
                if (eVar != null && bVar != null) {
                    Map<String, Boolean> map = this.d;
                    if (map != null && map.containsKey(str2) && (bool = this.d.get(str2)) != null && bool.booleanValue()) {
                        com.smartdigimkt.y.c cVar2 = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.p, "Current unit is loading!");
                        cVar2.g(str);
                        cVar2.k(str2);
                        this.b.a(bVar, cVar2);
                        return;
                    }
                    this.d.put(str2, Boolean.TRUE);
                    new b(this.a, a(str2), bVar, this.b).a(str2, eVar, new C0708a());
                    return;
                }
                com.smartdigimkt.y.c cVar3 = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.b);
                cVar3.g(str);
                cVar3.k(str2);
                this.b.a(bVar, cVar3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e a(String str) {
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        com.smartdigimkt.n1.c cVarE = com.smartdigimkt.n1.b.b().e(com.smartdigimkt.u.a.f().a(), str);
        if (cVarE == null) {
            cVarE = com.smartdigimkt.n1.c.a(str);
        }
        e eVar = new e(str, "", 0, cVarE.A());
        this.c.put(str, eVar);
        return eVar;
    }

    public void a(int i, String str, String str2, com.smartdigimkt.z0.d dVar, com.smartdigimkt.a1.b bVar) {
        Handler handler;
        Handler handler2;
        Handler handler3;
        int iIntValue = this.f.containsKey(str2) ? this.f.get(str2).intValue() : 0;
        if (i == 1) {
            if (this.e.containsKey(str2) && (handler = this.e.get(str2)) != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f.put(str2, Integer.valueOf(i));
            return;
        }
        if (i == 2) {
            if (iIntValue == 1) {
                if (this.e.containsKey(str2) && (handler2 = this.e.get(str2)) != null) {
                    handler2.removeCallbacksAndMessages(null);
                }
                this.f.put(str2, Integer.valueOf(i));
                return;
            }
            return;
        }
        if (i == 3) {
            if (iIntValue == 2 || iIntValue == 4) {
                this.f.put(str2, 1);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        if (iIntValue == 0) {
            this.f.put(str2, 0);
            return;
        }
        if (this.e.containsKey(str2) && (handler3 = this.e.get(str2)) != null) {
            handler3.removeCallbacksAndMessages(null);
        }
        this.f.put(str2, Integer.valueOf(i));
    }
}
