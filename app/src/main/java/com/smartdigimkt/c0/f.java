package com.smartdigimkt.c0;

import android.text.TextUtils;
import com.smartdigimkt.v0.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class f {
    private static final String a = "f";
    public static final String b = "native";
    public static final String c = "reward";
    public static final String d = "interactive";
    public static final String e = "interstitial";
    public static final String f = "banner";
    public static final String g = "splash";
    public static final String h = "h5_native";
    public static Map<String, Long> i = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> j = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> k = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> l = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> m = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> n = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> o = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> p = new HashMap();
    public static Map<String, List<com.smartdigimkt.g0.a>> q = new HashMap();

    public static void a(String str, com.smartdigimkt.x.d dVar, String str2) {
        Map<String, List<com.smartdigimkt.g0.a>> mapB = b(str2);
        if (dVar == null || mapB == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(dVar.j())) {
                return;
            }
            com.smartdigimkt.g0.a aVar = new com.smartdigimkt.g0.a(dVar.j(), dVar.N1());
            if (!mapB.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar);
                mapB.put(str, arrayList);
                return;
            }
            List<com.smartdigimkt.g0.a> list = mapB.get(str);
            if (list != null && list.size() == 20) {
                list.remove(0);
            }
            if (list != null) {
                list.add(aVar);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void b(String str, com.smartdigimkt.x.d dVar, String str2) {
        Map<String, List<com.smartdigimkt.g0.a>> mapB = b(str2);
        if (dVar == null || mapB == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(dVar.j())) {
                return;
            }
            com.smartdigimkt.g0.a aVar = new com.smartdigimkt.g0.a(dVar.j(), dVar.N1());
            if (!mapB.containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVar);
                mapB.put(str, arrayList);
            } else {
                List<com.smartdigimkt.g0.a> list = mapB.get(str);
                if (list != null) {
                    list.add(aVar);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static Map<String, List<com.smartdigimkt.g0.a>> b(String str) {
        str.getClass();
        switch (str) {
            case "banner":
                return o;
            case "native":
                return k;
            case "reward":
                return l;
            case "splash":
                return p;
            case "h5_native":
                return q;
            case "interstitial":
                return n;
            case "interactive":
                return m;
            default:
                return null;
        }
    }

    public static String a(String str, String str2) {
        Map<String, List<com.smartdigimkt.g0.a>> mapB;
        List<com.smartdigimkt.g0.a> list;
        JSONArray jSONArray = new JSONArray();
        if (TextUtils.isEmpty(str2)) {
            mapB = a(str);
        } else {
            mapB = b(str2);
        }
        if (mapB != null) {
            try {
                if (y.b(str) && mapB.containsKey(str) && (list = mapB.get(str)) != null && list.size() > 0) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cid", list.get(i2).a());
                        jSONObject.put("rid", list.get(i2).c());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public static void a(Map... mapArr) {
        try {
            for (Map map : mapArr) {
                if (map != null) {
                    map.clear();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static Map<String, List<com.smartdigimkt.g0.a>> a(String str) {
        if (k.containsKey(str)) {
            return k;
        }
        if (l.containsKey(str)) {
            return l;
        }
        if (m.containsKey(str)) {
            return m;
        }
        if (n.containsKey(str)) {
            return n;
        }
        if (o.containsKey(str)) {
            return o;
        }
        if (p.containsKey(str)) {
            return p;
        }
        if (q.containsKey(str)) {
            return q;
        }
        return null;
    }
}
