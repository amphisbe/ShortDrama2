package com.smartdigimkt.f3;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class a {
    public static final int i = 1000;
    public static final int j = 1000;
    private Map<String, Integer> a;
    private Map<String, com.smartdigimkt.d3.c> b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;

    public void a(long j2) {
        this.h = j2;
    }

    public void b(long j2) {
        this.f = j2;
    }

    public void c(long j2) {
        this.c = j2;
    }

    public void d(long j2) {
        this.e = j2;
    }

    public long e() {
        return this.c * 1000;
    }

    public long f() {
        return this.e * 1000;
    }

    public static final a c() {
        a aVar = new a();
        HashMap map = new HashMap(5);
        map.put("1", 1000);
        map.put(b.j, 1000);
        map.put("8", 1000);
        HashMap map2 = new HashMap(3);
        map2.put("1", new com.smartdigimkt.d3.c("Virtual Item", 1));
        aVar.a(map);
        aVar.b(map2);
        aVar.c(43200L);
        aVar.e(5400L);
        aVar.d(com.smartdigimkt.o1.b.P);
        aVar.b(com.smartdigimkt.o1.b.P);
        aVar.f(5L);
        return aVar;
    }

    public Map<String, Integer> a() {
        if (this.a == null) {
            HashMap map = new HashMap();
            this.a = map;
            map.put("1", 1000);
            this.a.put(b.j, 1000);
            this.a.put("8", 1000);
        }
        return this.a;
    }

    public long b() {
        return this.h;
    }

    public long d() {
        return this.f;
    }

    public void e(long j2) {
        this.d = j2;
    }

    public void f(long j2) {
        this.g = j2;
    }

    public Map<String, com.smartdigimkt.d3.c> g() {
        return this.b;
    }

    public long h() {
        return this.d * 1000;
    }

    public long i() {
        return this.g;
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put(b.a, jSONObject2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Map<String, com.smartdigimkt.d3.c> map2 = this.b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, com.smartdigimkt.d3.c> entry2 : this.b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        com.smartdigimkt.d3.c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.c());
                            jSONObject3.put("amount", value.a());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.c);
            jSONObject.put(b.x, this.d);
            jSONObject.put("plct", this.e);
            jSONObject.put("dlct", this.f);
            jSONObject.put(b.A, this.g);
            jSONObject.put("current_time", this.h);
            return jSONObject;
        } catch (Exception e3) {
            e3.printStackTrace();
            return jSONObject;
        }
    }

    public void b(Map<String, com.smartdigimkt.d3.c> map) {
        this.b = map;
    }

    public void a(Map<String, Integer> map) {
        this.a = map;
    }

    public static a a(String str) {
        a aVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                a aVar2 = new a();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(b.a);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys != null && itKeys.hasNext()) {
                            String next = itKeys.next();
                            int iOptInt = jSONObjectOptJSONObject.optInt(next, 1000);
                            if (!TextUtils.isEmpty(next)) {
                                if (!TextUtils.isEmpty(next) && iOptInt == 0) {
                                    map.put(next, 1000);
                                } else {
                                    map.put(next, Integer.valueOf(iOptInt));
                                }
                            }
                        }
                        aVar2.a(map);
                    }
                    aVar2.b(com.smartdigimkt.d3.c.a(jSONObject.optJSONArray("reward")));
                    aVar2.c(jSONObject.optLong("getpf", 43200L));
                    aVar2.e(jSONObject.optLong(b.x, 5400L));
                    aVar2.d(jSONObject.optLong("plct", com.smartdigimkt.o1.b.P));
                    aVar2.b(jSONObject.optLong("dlct", com.smartdigimkt.o1.b.P));
                    aVar2.f(jSONObject.optLong(b.A, 5L));
                    aVar2.a(jSONObject.optLong("current_time"));
                    return aVar2;
                } catch (Exception e) {
                    e = e;
                    aVar = aVar2;
                    e.printStackTrace();
                    return aVar;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return aVar;
    }
}
