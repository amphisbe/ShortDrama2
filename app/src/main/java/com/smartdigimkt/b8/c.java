package com.smartdigimkt.b8;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.api.AdError;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class c extends a {
    private boolean t;
    private final int u;

    @Override // com.smartdigimkt.b8.a
    public void a(int i, com.smartdigimkt.w7.c cVar) {
        com.smartdigimkt.c8.d dVar = this.e;
        if (!TextUtils.isEmpty(dVar != null ? dVar.m() : "")) {
            super.a(i, cVar);
        } else if (cVar != null) {
            cVar.a(i, Integer.valueOf(this.u));
        }
    }

    @Override // com.smartdigimkt.b8.a
    public boolean g() {
        return true;
    }

    public c(Context context, int i, List<String> list) {
        super(new com.smartdigimkt.c8.b(context, i, list));
        this.u = list != null ? list.size() : 0;
    }

    public void a(boolean z) {
        this.t = z;
    }

    @Override // com.smartdigimkt.b8.a
    public Object a(Map<String, List<String>> map, Object obj) {
        return Integer.valueOf(this.u);
    }

    @Override // com.smartdigimkt.b8.a
    public void a(AdError adError) {
        if (!this.t || this.e == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, String> mapG = this.e.g();
            if (mapG != null) {
                try {
                    for (String str : mapG.keySet()) {
                        jSONObject.put(str, mapG.get(str));
                    }
                } catch (Exception unused) {
                }
            }
            String string = jSONObject.toString();
            String strK = this.e.k();
            String strM = this.e.m();
            com.smartdigimkt.i7.h.a().a(this.e.l(), strM, string, strK, com.smartdigimkt.a7.d.a(1001));
        } catch (Throwable unused2) {
        }
    }
}
