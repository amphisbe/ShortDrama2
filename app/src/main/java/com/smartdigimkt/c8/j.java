package com.smartdigimkt.c8;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class j extends d {
    private final int b;
    private String c;
    private final com.smartdigimkt.w6.l d;
    private final Map<String, Object> e;

    @Override // com.smartdigimkt.c8.d
    public byte[] j() {
        return new byte[0];
    }

    @Override // com.smartdigimkt.c8.d
    public int l() {
        return 2;
    }

    @Override // com.smartdigimkt.c8.d
    public Map<String, String> g() {
        if (this.d == null) {
            return null;
        }
        HashMap map = new HashMap();
        com.smartdigimkt.w6.g gVarI = this.d.i();
        if (gVarI != null && com.smartdigimkt.m3.f.a(this.b, gVarI)) {
            String strW = com.smartdigimkt.n8.c.w();
            if (!TextUtils.isEmpty(strW)) {
                map.put("User-Agent", strW);
            }
        }
        return map;
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        if (this.e != null && !TextUtils.isEmpty(this.c)) {
            try {
                for (Map.Entry<String, Object> entry : this.e.entrySet()) {
                    String key = entry.getKey();
                    this.c = this.c.replaceAll("\\{" + key + "\\}", (String) entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
        return this.c;
    }

    public com.smartdigimkt.w6.l n() {
        return this.d;
    }

    public j(int i, String str, com.smartdigimkt.w6.l lVar, Map<String, Object> map) {
        this.b = i;
        this.c = str;
        this.d = lVar;
        this.e = map;
    }
}
