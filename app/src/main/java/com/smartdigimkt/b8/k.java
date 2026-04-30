package com.smartdigimkt.b8;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class k extends a {
    private static String u = "k";
    boolean t;

    public void a(boolean z) {
        this.t = z;
    }

    public k(int i, String str, com.smartdigimkt.w6.l lVar, Map<String, Object> map) {
        super(new com.smartdigimkt.c8.j(i, str, lVar, map));
        this.t = false;
    }

    private void k() {
        String string;
        try {
            string = new JSONObject(this.e.g()).toString();
        } catch (Throwable unused) {
            string = new JSONObject().toString();
        }
        String str = string;
        int iL2 = this.e.l();
        com.smartdigimkt.c8.d dVar = this.e;
        com.smartdigimkt.w6.l lVarN = dVar instanceof com.smartdigimkt.c8.j ? ((com.smartdigimkt.c8.j) dVar).n() : null;
        if (lVarN != null) {
            com.smartdigimkt.q3.c.a().a(iL2, this.b, str, lVarN.Q0());
        }
    }

    @Override // com.smartdigimkt.b8.a
    public void a(int i) {
        if (this.t) {
            this.e.m();
            if (com.smartdigimkt.q3.c.a().a(i)) {
                k();
            }
        }
    }
}
