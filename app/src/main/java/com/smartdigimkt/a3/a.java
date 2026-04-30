package com.smartdigimkt.a3;

import android.text.TextUtils;
import com.smartdigimkt.b.b;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.x.d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a {
    private static final String a = "TemplateWebviewCache";
    private static ConcurrentHashMap<String, C0696a> b = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> c = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> d = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> e = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> f = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> g = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> h = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> i = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> j = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0696a> k = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.smartdigimkt.a3.a$a, reason: collision with other inner class name */
    public static class C0696a {
        private WindVaneWebView a;
        private boolean b;

        public void a(WindVaneWebView windVaneWebView) {
            this.a = windVaneWebView;
        }

        public void a(String str) {
            WindVaneWebView windVaneWebView = this.a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        public WindVaneWebView b() {
            return this.a;
        }

        public boolean c() {
            return this.b;
        }

        public String a() {
            WindVaneWebView windVaneWebView = this.a;
            if (windVaneWebView != null) {
                return (String) windVaneWebView.getTag();
            }
            return "";
        }

        public void a(boolean z) {
            this.b = z;
        }
    }

    public static void a(String str, C0696a c0696a, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                i.put(str, c0696a);
                return;
            } else {
                h.put(str, c0696a);
                return;
            }
        }
        if (z2) {
            k.put(str, c0696a);
        } else {
            j.put(str, c0696a);
        }
    }

    public static C0696a b(String str) {
        if (h.containsKey(str)) {
            return h.get(str);
        }
        if (i.containsKey(str)) {
            return i.get(str);
        }
        if (j.containsKey(str)) {
            return j.get(str);
        }
        if (k.containsKey(str)) {
            return k.get(str);
        }
        return null;
    }

    public static void c(String str) {
        for (Map.Entry<String, C0696a> entry : h.entrySet()) {
            if (entry.getKey().contains(str)) {
                h.remove(entry.getKey());
            }
        }
    }

    public static void d(String str) {
        for (Map.Entry<String, C0696a> entry : i.entrySet()) {
            if (entry.getKey().contains(str)) {
                i.remove(entry.getKey());
            }
        }
    }

    public static void e(String str) {
        for (Map.Entry<String, C0696a> entry : j.entrySet()) {
            if (entry.getKey().startsWith(str)) {
                j.remove(entry.getKey());
            }
        }
    }

    public static void f(String str) {
        for (Map.Entry<String, C0696a> entry : k.entrySet()) {
            if (entry.getKey().startsWith(str)) {
                k.remove(entry.getKey());
            }
        }
    }

    public static void g(String str) {
        if (h.containsKey(str)) {
            h.remove(str);
        }
        if (j.containsKey(str)) {
            j.remove(str);
        }
        if (i.containsKey(str)) {
            i.remove(str);
        }
        if (k.containsKey(str)) {
            k.remove(str);
        }
    }

    public static void c() {
        h.clear();
    }

    public static void a() {
        h.clear();
        i.clear();
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : h.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    h.remove(str2);
                }
            }
        } else {
            h.clear();
        }
        i.clear();
    }

    public static void b() {
        j.clear();
        k.clear();
    }

    public static void b(int i2, d dVar) {
        if (dVar == null) {
            return;
        }
        try {
            String strO1 = dVar.O1();
            if (i2 == 94) {
                if (dVar.D2()) {
                    ConcurrentHashMap<String, C0696a> concurrentHashMap = c;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(strO1);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0696a> concurrentHashMap2 = f;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(strO1);
                    return;
                }
                return;
            }
            if (i2 != 287) {
                ConcurrentHashMap<String, C0696a> concurrentHashMap3 = b;
                if (concurrentHashMap3 != null) {
                    concurrentHashMap3.remove(strO1);
                    return;
                }
                return;
            }
            if (dVar.D2()) {
                ConcurrentHashMap<String, C0696a> concurrentHashMap4 = d;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(strO1);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0696a> concurrentHashMap5 = g;
            if (concurrentHashMap5 != null) {
                concurrentHashMap5.remove(strO1);
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(String str, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                for (Map.Entry<String, C0696a> entry : i.entrySet()) {
                    if (entry.getKey().startsWith(str)) {
                        i.remove(entry.getKey());
                    }
                }
                return;
            }
            for (Map.Entry<String, C0696a> entry2 : h.entrySet()) {
                if (entry2.getKey().startsWith(str)) {
                    h.remove(entry2.getKey());
                }
            }
            return;
        }
        if (z2) {
            for (Map.Entry<String, C0696a> entry3 : k.entrySet()) {
                if (entry3.getKey().startsWith(str)) {
                    k.remove(entry3.getKey());
                }
            }
            return;
        }
        for (Map.Entry<String, C0696a> entry4 : j.entrySet()) {
            if (entry4.getKey().startsWith(str)) {
                j.remove(entry4.getKey());
            }
        }
    }

    public static C0696a a(int i2, d dVar) {
        if (dVar == null) {
            return null;
        }
        try {
            String strO1 = dVar.O1();
            if (i2 != 94) {
                if (i2 != 287) {
                    ConcurrentHashMap<String, C0696a> concurrentHashMap = b;
                    if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                        return b.get(strO1);
                    }
                } else if (dVar.D2()) {
                    ConcurrentHashMap<String, C0696a> concurrentHashMap2 = d;
                    if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                        return d.get(strO1);
                    }
                } else {
                    ConcurrentHashMap<String, C0696a> concurrentHashMap3 = g;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return g.get(strO1);
                    }
                }
            } else if (dVar.D2()) {
                ConcurrentHashMap<String, C0696a> concurrentHashMap4 = c;
                if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                    return c.get(strO1);
                }
            } else {
                ConcurrentHashMap<String, C0696a> concurrentHashMap5 = f;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f.get(strO1);
                }
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static void b(int i2) {
        try {
            if (i2 == 94) {
                ConcurrentHashMap<String, C0696a> concurrentHashMap = f;
                if (concurrentHashMap != null) {
                    concurrentHashMap.clear();
                    return;
                }
                return;
            }
            if (i2 != 287) {
                ConcurrentHashMap<String, C0696a> concurrentHashMap2 = b;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.clear();
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0696a> concurrentHashMap3 = g;
            if (concurrentHashMap3 != null) {
                concurrentHashMap3.clear();
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
    }

    public static void b(int i2, String str, C0696a c0696a) {
        try {
            if (i2 == 94) {
                if (f == null) {
                    f = new ConcurrentHashMap<>();
                }
                f.put(str, c0696a);
            } else if (i2 != 287) {
                if (b == null) {
                    b = new ConcurrentHashMap<>();
                }
                b.put(str, c0696a);
            } else {
                if (g == null) {
                    g = new ConcurrentHashMap<>();
                }
                g.put(str, c0696a);
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
    }

    public static ConcurrentHashMap<String, C0696a> a(int i2, boolean z) {
        if (i2 == 94) {
            return z ? c : f;
        }
        if (i2 != 287) {
            return b;
        }
        return z ? d : g;
    }

    public static void a(int i2) {
        ConcurrentHashMap<String, C0696a> concurrentHashMap;
        try {
            if (i2 != 94) {
                if (i2 == 287 && (concurrentHashMap = d) != null) {
                    concurrentHashMap.clear();
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0696a> concurrentHashMap2 = c;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.clear();
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(int i2, String str, C0696a c0696a) {
        try {
            if (i2 == 94) {
                if (c == null) {
                    c = new ConcurrentHashMap<>();
                }
                c.put(str, c0696a);
            } else {
                if (i2 != 287) {
                    return;
                }
                if (d == null) {
                    d = new ConcurrentHashMap<>();
                }
                d.put(str, c0696a);
            }
        } catch (Exception e2) {
            if (b.a) {
                e2.printStackTrace();
            }
        }
    }
}
