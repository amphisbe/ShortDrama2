package com.smartdigimkt.p6;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class h {
    final String a = h.class.getSimpleName();
    Map<String, Integer> b = new ConcurrentHashMap();
    Map<String, Integer> c = new ConcurrentHashMap();
    int d = 0;
    int e = 0;

    public synchronized void a(g gVar) {
        if (gVar != null) {
            try {
                gVar.toString();
                String strA = gVar.a();
                int iE = gVar.e();
                if (iE == 4) {
                    b(strA);
                } else if (iE == 6) {
                    a(strA);
                }
            } finally {
            }
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d++;
            this.b.put(str, Integer.valueOf(a(this.b, str, 0) + 1));
        }
    }

    public synchronized void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.e++;
            this.c.put(str, Integer.valueOf(a(this.c, str, 0) + 1));
        }
    }

    public synchronized void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<Map.Entry<String, Integer>> it = this.b.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    int iA = a(this.b, key, 0);
                    int iA2 = a(this.c, key, 0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("dsp_id", key);
                    jSONObject2.put("show_c", iA);
                    jSONObject2.put("click_c", iA2);
                    jSONArray.put(jSONObject2);
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("ad_fc", jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private int a(Map<String, Integer> map, String str, int i) {
        Integer num;
        return (map == null || (num = map.get(str)) == null) ? i : num.intValue();
    }
}
