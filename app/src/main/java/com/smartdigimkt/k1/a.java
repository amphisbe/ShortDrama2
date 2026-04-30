package com.smartdigimkt.k1;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a {
    private static final String b = "a";
    private ConcurrentHashMap<String, c> a;

    public static class b {
        private static final a a = new a();

        private b() {
        }
    }

    public static a a() {
        return b.a;
    }

    private a() {
        this.a = new ConcurrentHashMap<>();
    }

    public void a(c cVar, com.smartdigimkt.x.d dVar) {
        if (dVar == null || cVar == null) {
            return;
        }
        try {
            String str = dVar.N1() + "_" + dVar.j() + "_" + dVar.i0();
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
            this.a.put(str, cVar);
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }

    public void b(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return;
        }
        try {
            String str = dVar.N1() + "_" + dVar.j() + "_" + dVar.i0();
            if (this.a.containsKey(str)) {
                this.a.remove(str);
            }
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
        }
    }

    public c a(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return null;
        }
        try {
            String str = dVar.N1() + "_" + dVar.j() + "_" + dVar.i0();
            if (this.a.containsKey(str)) {
                return this.a.get(str);
            }
            c cVar = new c(dVar, dVar.i0(), dVar.N1());
            this.a.put(str, cVar);
            return cVar;
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.getMessage();
            }
            return null;
        }
    }
}
