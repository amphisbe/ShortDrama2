package com.smartdigimkt.k8;

import com.smartdigimkt.c8.l;
import com.smartdigimkt.sdk.api.AdError;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class c {
    public static final String c = "c";
    private static volatile c d;
    private final f a = new f(com.smartdigimkt.m6.b.p().k());
    private final e b = new e();

    public interface a {
        void a();

        void a(com.smartdigimkt.l8.e eVar);

        void a(AdError adError);

        void b();

        void b(com.smartdigimkt.l8.e eVar);
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    private c() {
    }

    public void a(String str, com.smartdigimkt.l8.e eVar, JSONObject jSONObject, int i) {
        this.a.a(com.smartdigimkt.m6.b.p().f(), str, eVar, jSONObject, i);
    }

    public com.smartdigimkt.l8.e a(String str, int i) {
        return this.a.a(com.smartdigimkt.m6.b.p().f(), str, i);
    }

    public com.smartdigimkt.l8.e a(String str) {
        return a(str, 0);
    }

    public void a(com.smartdigimkt.u7.a aVar) {
        if (aVar == null) {
            return;
        }
        String strC = aVar.c();
        try {
            boolean zE = aVar.e();
            com.smartdigimkt.l8.e eVarA = aVar.a();
            l lVar = new l(strC);
            d dVar = new d(this, aVar);
            if (eVarA == null) {
                this.b.a(lVar, dVar);
                return;
            }
            lVar.a(eVarA.a());
            boolean zW = eVarA.W();
            if (!zE && !zW) {
                if (!eVarA.X()) {
                    dVar.b(eVarA);
                    return;
                }
                long jQ = eVarA.Q();
                if (jQ <= 0) {
                    dVar.b(eVarA);
                } else {
                    dVar.a(jQ, eVarA);
                }
                this.b.a(lVar, dVar);
                return;
            }
            this.b.a(lVar, dVar);
        } catch (Throwable unused) {
        }
    }

    public void a(String str, com.smartdigimkt.l8.e eVar) {
        if (eVar == null) {
            return;
        }
        this.a.b(com.smartdigimkt.m6.b.p().f(), str, eVar.O());
    }
}
