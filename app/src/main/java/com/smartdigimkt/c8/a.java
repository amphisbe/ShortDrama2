package com.smartdigimkt.c8;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class a extends d {
    String b;
    String c;
    String d;
    int e;
    int f;
    String g;
    String h;

    @Override // com.smartdigimkt.c8.d
    public int e() {
        return 34;
    }

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return 1;
    }

    @Override // com.smartdigimkt.c8.d
    public com.smartdigimkt.x7.c h() {
        return com.smartdigimkt.x7.c.a("request");
    }

    @Override // com.smartdigimkt.c8.d
    public String k() {
        HashMap map = new HashMap();
        String strB = com.smartdigimkt.n8.b.b(d().toString());
        String strB2 = com.smartdigimkt.n8.b.b(i().toString());
        map.put("p", strB);
        map.put("p2", strB2);
        map.put("request_id", this.c);
        map.put("bid_id", this.b);
        return new JSONObject(map).toString();
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        return !TextUtils.isEmpty(this.h) ? this.h : com.smartdigimkt.w7.d.a();
    }

    public a(com.smartdigimkt.v6.a aVar) {
        this.b = aVar.i;
        this.c = aVar.f;
        this.d = aVar.a;
        this.e = aVar.c;
        this.f = aVar.d;
        this.g = aVar.l;
        this.h = aVar.q;
    }

    @Override // com.smartdigimkt.c8.d
    public JSONObject d() {
        JSONObject jSONObjectD = super.d();
        try {
            jSONObjectD.put("app_id", com.smartdigimkt.m6.b.p().f());
            jSONObjectD.put("pl_id", this.d);
            jSONObjectD.put("session_id", com.smartdigimkt.m6.b.p().d(this.d));
            String strR = com.smartdigimkt.m6.b.p().r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObjectD.put(com.smartdigimkt.w7.a.h0, strR);
            }
            jSONObjectD.put(com.smartdigimkt.w7.a.m0, com.smartdigimkt.n8.c.v(com.smartdigimkt.m6.b.p().k()));
        } catch (Exception unused) {
        }
        return jSONObjectD;
    }
}
