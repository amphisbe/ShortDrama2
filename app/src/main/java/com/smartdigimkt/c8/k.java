package com.smartdigimkt.c8;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class k extends d {
    private String b;
    private JSONObject c;
    private int d;
    private String e;
    private com.smartdigimkt.w6.l f;
    private Map<String, Object> g;

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return 1;
    }

    @Override // com.smartdigimkt.c8.d
    public byte[] j() {
        return a(this.c.toString());
    }

    public JSONObject n() {
        return this.c;
    }

    public k(int i, com.smartdigimkt.w6.l lVar, String str, Map<String, Object> map) {
        this.d = i;
        this.f = lVar;
        this.e = str;
        this.g = map;
        try {
            if (!TextUtils.isEmpty(str)) {
                this.c = new JSONObject(str);
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    this.c.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.c8.d
    public Map<String, String> g() {
        com.smartdigimkt.w6.g gVarI;
        Map<String, String> mapG = super.g();
        com.smartdigimkt.w6.l lVar = this.f;
        if (lVar != null && (gVarI = lVar.i()) != null && com.smartdigimkt.m3.f.a(this.d, gVarI)) {
            String strW = com.smartdigimkt.n8.c.w();
            if (!TextUtils.isEmpty(strW)) {
                mapG.put("User-Agent", strW);
            }
        }
        return mapG;
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        String strB = com.smartdigimkt.w7.d.b();
        this.b = strB;
        return strB;
    }
}
