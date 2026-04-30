package com.smartdigimkt.p6;

import android.text.TextUtils;
import com.smartdigimkt.w6.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    public static String e = "a";
    private static volatile a f;
    ConcurrentHashMap<String, Long> a = new ConcurrentHashMap<>();
    ConcurrentHashMap<String, Long> b = new ConcurrentHashMap<>();
    Map<String, C0833a> c = new ConcurrentHashMap(5);
    Map<String, com.smartdigimkt.w6.i> d;

    /* JADX INFO: renamed from: com.smartdigimkt.p6.a$a, reason: collision with other inner class name */
    public static class C0833a {
        String a;
        String b;
        long c;
    }

    public boolean a(int i, com.smartdigimkt.l8.e eVar, com.smartdigimkt.l8.f fVar) {
        return false;
    }

    public boolean b(com.smartdigimkt.l8.f fVar) {
        if (fVar.F0() == 0) {
            return false;
        }
        return (this.a.get(fVar.h()) != null ? this.a.get(fVar.h()).longValue() : 0L) + fVar.F0() >= System.currentTimeMillis();
    }

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                try {
                    if (f == null) {
                        f = new a();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    private a() {
    }

    public void b(String str, long j) {
        this.a.put(str, Long.valueOf(j));
    }

    public void b(String str) {
        JSONObject jSONObjectOptJSONObject;
        this.d = new ConcurrentHashMap(3);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                        this.d.put(next, new com.smartdigimkt.w6.i(jSONObjectOptJSONObject));
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public boolean a(com.smartdigimkt.l8.f fVar) {
        if (fVar.k() == 7) {
            return false;
        }
        if (fVar.p() == 0) {
            return false;
        }
        return (this.b.get(fVar.h()) != null ? this.b.get(fVar.h()).longValue() : 0L) + fVar.p() >= System.currentTimeMillis();
    }

    public void a(String str, long j) {
        this.b.put(str, Long.valueOf(j));
    }

    public long a(String str) {
        Long l = this.b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private boolean a(List<i.a> list, C0833a c0833a) {
        if (c0833a != null && list != null) {
            try {
                list.toString();
                for (int i = 0; i < list.size(); i++) {
                    i.a aVar = list.get(i);
                    if (aVar != null) {
                        String strA = aVar.a();
                        if (TextUtils.isEmpty(strA)) {
                            continue;
                        } else {
                            long jB = aVar.b();
                            Map<String, Long> mapC = aVar.c();
                            if (strA.equals("-88888")) {
                                if (!TextUtils.isEmpty(c0833a.b) && mapC != null && !mapC.isEmpty()) {
                                    for (Map.Entry<String, Long> entry : mapC.entrySet()) {
                                        String key = entry.getKey();
                                        Long value = entry.getValue();
                                        if (value.longValue() > 0 && !TextUtils.isEmpty(key) && c0833a.b.contains(key) && c0833a.c + value.longValue() > System.currentTimeMillis()) {
                                            return true;
                                        }
                                    }
                                }
                            } else if (!TextUtils.isEmpty(c0833a.a)) {
                                if (TextUtils.isEmpty(c0833a.b)) {
                                    if (strA.equals(c0833a.a) && ((mapC == null || mapC.isEmpty()) && jB > 0 && c0833a.c + jB > System.currentTimeMillis())) {
                                        return true;
                                    }
                                } else if (mapC == null || mapC.isEmpty()) {
                                    if (jB > 0 && c0833a.c + jB > System.currentTimeMillis()) {
                                        return true;
                                    }
                                } else {
                                    for (Map.Entry<String, Long> entry2 : mapC.entrySet()) {
                                        String key2 = entry2.getKey();
                                        Long value2 = entry2.getValue();
                                        if (value2.longValue() > 0 && !TextUtils.isEmpty(key2) && c0833a.b.contains(key2) && c0833a.c + value2.longValue() > System.currentTimeMillis()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }
}
