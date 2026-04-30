package com.smartdigimkt.c3;

import android.text.TextUtils;
import com.smartdigimkt.x.d;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class l {
    private static ConcurrentHashMap<String, Boolean> e = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Boolean> a;
    private ConcurrentHashMap<String, Boolean> b;
    private ConcurrentHashMap<String, Boolean> c;
    private ConcurrentHashMap<String, Boolean> d;

    public static l a() {
        return b.a;
    }

    private void e(String str, boolean z) {
        if (this.c == null) {
            this.c = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.c.put(str, Boolean.valueOf(z));
    }

    public boolean b(String str) {
        if (this.a == null || TextUtils.isEmpty(str) || !this.a.containsKey(str)) {
            return false;
        }
        return this.a.get(str).booleanValue();
    }

    public boolean c(String str) {
        if (this.b == null || TextUtils.isEmpty(str) || !this.b.containsKey(str)) {
            return false;
        }
        return this.b.get(str).booleanValue();
    }

    public void d(String str, boolean z) {
        if (this.b == null) {
            this.b = new ConcurrentHashMap<>();
        }
        this.b.put(str, Boolean.valueOf(z));
    }

    public static final class b {
        public static l a = new l();

        private b() {
        }
    }

    private l() {
        this.a = new ConcurrentHashMap<>();
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
    }

    public void a(CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        for (com.smartdigimkt.x.d dVar : copyOnWriteArrayList) {
            if (dVar != null) {
                a(dVar);
                e(dVar.j(), false);
            }
        }
    }

    public void b(com.smartdigimkt.x.d dVar) {
        if (dVar != null) {
            a(dVar);
            e(dVar.j(), false);
        }
    }

    public void c(String str, boolean z) {
        if (this.a == null) {
            this.a = new ConcurrentHashMap<>();
        }
        this.a.put(str, Boolean.valueOf(z));
    }

    private boolean d(String str) {
        File file = new File(com.smartdigimkt.e0.d.b(com.smartdigimkt.e0.a.ANYTHINK_VC) + File.separator + com.smartdigimkt.v0.p.e(str));
        try {
            if (file.exists() && file.isFile()) {
                return file.canRead();
            }
            return false;
        } catch (Throwable th) {
            if (!com.smartdigimkt.b.b.a) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public void b(String str, boolean z) {
        if (this.d == null) {
            this.d = new ConcurrentHashMap<>();
        }
        this.d.put(str, Boolean.valueOf(z));
    }

    public void e(String str) {
        if (this.d.containsKey(str)) {
            this.d.remove(str);
        }
    }

    public void a(String str, boolean z) {
        if (e == null) {
            e = new ConcurrentHashMap<>();
        }
        e.put(str, Boolean.valueOf(z));
    }

    private boolean b(boolean z, String str) {
        boolean zA = a(this.b, str);
        if (zA || !z || TextUtils.isEmpty(i.a().c(str))) {
            return zA;
        }
        this.b.put(str, Boolean.TRUE);
        return true;
    }

    private void a(com.smartdigimkt.x.d dVar) {
        List<d.c.a> listB;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        ConcurrentHashMap<String, Boolean> concurrentHashMap2;
        if (dVar != null) {
            String strU2 = dVar.u2();
            if (!TextUtils.isEmpty(strU2) && (concurrentHashMap2 = this.a) != null && !concurrentHashMap2.containsKey(strU2)) {
                this.a.put(strU2, Boolean.FALSE);
            }
            String strB2 = dVar.B2();
            if (!TextUtils.isEmpty(strB2) && (concurrentHashMap = this.b) != null && !concurrentHashMap.containsKey(strB2)) {
                this.b.put(strB2, Boolean.FALSE);
            }
            d.c cVarU1 = dVar.U1();
            if (cVarU1 == null || (listB = cVarU1.b()) == null) {
                return;
            }
            for (d.c.a aVar : listB) {
                if (aVar != null) {
                    a(aVar.b);
                }
            }
        }
    }

    private void a(List<String> list) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        if (list == null || list.size() == 0) {
            return;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && (concurrentHashMap = e) != null && !concurrentHashMap.containsKey(str)) {
                boolean zD = com.smartdigimkt.f0.b.a(com.smartdigimkt.u.a.f().d()).d(str);
                if (!TextUtils.isEmpty(str)) {
                    e.put(str, Boolean.valueOf(zD));
                }
            }
        }
    }

    private boolean a(ConcurrentHashMap<String, Boolean> concurrentHashMap, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (concurrentHashMap != null) {
            if (concurrentHashMap.containsKey(str)) {
                return concurrentHashMap.get(str).booleanValue();
            }
            concurrentHashMap.put(str, Boolean.FALSE);
            return false;
        }
        new ConcurrentHashMap().put(str, Boolean.FALSE);
        return false;
    }

    public boolean a(String str) {
        if (!TextUtils.isEmpty(str) && this.d.containsKey(str)) {
            return this.d.get(str).booleanValue();
        }
        return false;
    }

    public boolean a(boolean z, d.c cVar) {
        List<d.c.a> listB;
        List<String> list;
        if (cVar != null && (listB = cVar.b()) != null) {
            for (d.c.a aVar : listB) {
                if (aVar != null && (list = aVar.b) != null) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (!a(z, it.next())) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean a(boolean z, String str) {
        boolean zA = a(e, str);
        if (zA || com.smartdigimkt.f0.b.a(com.smartdigimkt.u.a.f().d()).d(str)) {
            return true;
        }
        return zA;
    }
}
