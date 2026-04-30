package com.smartdigimkt.c8;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class c extends d {
    private Map<String, String> b;
    private boolean c;

    public void a(boolean z) {
        this.c = z;
    }

    @Override // com.smartdigimkt.c8.d
    public int e() {
        return 187;
    }

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return 1;
    }

    public void a(Map<String, String> map) {
        this.b = map;
    }

    @Override // com.smartdigimkt.c8.d
    public List<String> f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("anti");
        return arrayList;
    }

    public Map<String, String> n() {
        return this.b;
    }

    public boolean o() {
        return this.c;
    }

    @Override // com.smartdigimkt.c8.d
    public JSONObject d() {
        JSONObject jSONObjectD = super.d();
        try {
            jSONObjectD.put("app_id", b());
            Map<String, String> map = this.b;
            if (map != null && !map.isEmpty()) {
                jSONObjectD.put("cached", new JSONObject(this.b));
            }
            String strR = com.smartdigimkt.m6.b.p().r();
            if (!TextUtils.isEmpty(strR)) {
                jSONObjectD.put(com.smartdigimkt.w7.a.h0, strR);
            }
            String strH = com.smartdigimkt.m6.b.p().h();
            if (!TextUtils.isEmpty(strH)) {
                jSONObjectD.put(com.smartdigimkt.w7.a.i0, strH);
            } else {
                String strT = com.smartdigimkt.m6.b.p().t();
                com.smartdigimkt.m6.b.p().e(strT);
                jSONObjectD.put(com.smartdigimkt.w7.a.i0, strT);
            }
            jSONObjectD.put(com.smartdigimkt.w7.a.m0, com.smartdigimkt.n8.c.v(com.smartdigimkt.m6.b.p().k()));
            if (com.smartdigimkt.m6.b.p().C()) {
                jSONObjectD.put("is_test", 1);
            }
            jSONObjectD.put(com.smartdigimkt.w7.a.g0, com.smartdigimkt.r6.h.e().g());
            try {
                JSONObject jSONObject = new JSONObject();
                com.smartdigimkt.b7.a.a(com.smartdigimkt.m6.b.p().k()).a(jSONObject);
                if (jSONObject.length() > 0) {
                    jSONObjectD.put("sdk_ext", jSONObject.toString());
                }
            } catch (Throwable unused) {
            }
            jSONObjectD.putOpt("pil_s_fu", 1);
        } catch (Throwable unused2) {
        }
        return jSONObjectD;
    }

    @Override // com.smartdigimkt.c8.d
    public com.smartdigimkt.x7.c h() {
        return com.smartdigimkt.x7.c.a("app_strategy", b());
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        return com.smartdigimkt.w7.d.e();
    }
}
