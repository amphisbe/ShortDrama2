package com.smartdigimkt.c8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class n extends d {
    private final com.smartdigimkt.a7.d b;
    private final boolean c;

    @Override // com.smartdigimkt.c8.d
    public byte[] j() {
        JSONObject jSONObject;
        try {
            String str = this.b.c;
            boolean z = str != null && str.contains(com.smartdigimkt.o0.b.d);
            try {
                jSONObject = new JSONObject(this.b.e);
                try {
                    if (this.c) {
                        jSONObject.put("ofl", 1);
                    }
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
                jSONObject = null;
            }
            return z ? jSONObject != null ? a(jSONObject.toString()) : new byte[0] : jSONObject != null ? jSONObject.toString().getBytes() : new byte[0];
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // com.smartdigimkt.c8.d
    public Map<String, String> g() {
        String str = this.b.c;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception unused) {
        }
        return map;
    }

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return this.b.b;
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        return this.b.d;
    }

    public n(com.smartdigimkt.a7.d dVar, boolean z) {
        this.b = dVar;
        this.c = z;
    }
}
