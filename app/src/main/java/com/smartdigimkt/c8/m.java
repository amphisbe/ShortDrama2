package com.smartdigimkt.c8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class m extends d {
    private final com.smartdigimkt.v3.e b;

    @Override // com.smartdigimkt.c8.d
    public byte[] j() {
        return new byte[0];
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
        com.smartdigimkt.v3.e eVar = this.b;
        if (eVar != null) {
            return eVar.b;
        }
        return 2;
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        com.smartdigimkt.v3.e eVar = this.b;
        return eVar != null ? eVar.d : "";
    }

    public m(com.smartdigimkt.v3.e eVar) {
        this.b = eVar;
    }
}
