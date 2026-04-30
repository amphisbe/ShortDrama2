package com.smartdigimkt.c8;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class i extends d {
    private final String b;
    private final boolean c;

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
        if (!this.c) {
            return null;
        }
        HashMap map = new HashMap();
        String strW = com.smartdigimkt.n8.c.w();
        if (!TextUtils.isEmpty(strW)) {
            map.put("User-Agent", strW);
        }
        return map;
    }

    @Override // com.smartdigimkt.c8.d
    public String m() {
        return this.b;
    }

    public i(String str, String str2, boolean z) {
        this.c = z;
        this.b = str.replaceAll("\\{req_id\\}", str2 == null ? "" : str2);
    }
}
