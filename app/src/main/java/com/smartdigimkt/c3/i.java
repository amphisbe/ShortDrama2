package com.smartdigimkt.c3;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.smartdigimkt.v0.x;
import com.smartdigimkt.v0.y;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class i {
    private static final String f = "H5DownLoadManager";
    public static final String g = "ending_page_source";
    public static final String h = "ending_page_save_time";
    private static volatile i i;
    private CopyOnWriteArrayList<String> a;
    private ConcurrentMap<String, com.smartdigimkt.c3.d> b;
    private n c;
    private j d;
    private boolean e = false;

    public class a extends com.smartdigimkt.s0.a {
        final /* synthetic */ String e0;
        final /* synthetic */ b f0;

        /* JADX INFO: renamed from: com.smartdigimkt.c3.i$a$a, reason: collision with other inner class name */
        public class C0718a implements d {
            @Override // com.smartdigimkt.c3.i.d
            public void a() {
            }

            public C0718a() {
            }

            @Override // com.smartdigimkt.c3.i.d
            public void a(String str, String str2) {
                try {
                    i.this.a.remove(str2);
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (i.this.d.a(str2, str)) {
                        b bVar = a.this.f0;
                        if (bVar != null) {
                            bVar.a(str2, "", false);
                            return;
                        }
                        return;
                    }
                    b bVar2 = a.this.f0;
                    if (bVar2 != null) {
                        bVar2.b(str2, "save file failed");
                    }
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                    b bVar3 = a.this.f0;
                    if (bVar3 != null) {
                        bVar3.b(str2, e.getMessage());
                    }
                }
            }

            @Override // com.smartdigimkt.c3.i.d
            public void a(String str) {
                try {
                    i.this.a.remove(a.this.e0);
                    a aVar = a.this;
                    b bVar = aVar.f0;
                    if (bVar != null) {
                        bVar.b(aVar.e0, str);
                    }
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                    a aVar2 = a.this;
                    b bVar2 = aVar2.f0;
                    if (bVar2 != null) {
                        bVar2.b(aVar2.e0, str);
                    }
                }
            }
        }

        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        public a(String str, b bVar) {
            this.e0 = str;
            this.f0 = bVar;
        }

        @Override // com.smartdigimkt.s0.a
        public void f() {
            if (TextUtils.isEmpty(i.this.d.a(this.e0))) {
                g.a(this.e0, i.this.d.c(this.e0), new C0718a());
                return;
            }
            i.this.a.remove(this.e0);
            b bVar = this.f0;
            if (bVar != null) {
                bVar.a(this.e0, "", true);
            }
        }
    }

    public interface b {
        void a(String str, String str2, boolean z);

        void b(String str, String str2);
    }

    public interface c extends b {
    }

    public interface d {
        void a();

        void a(String str);

        void a(String str, String str2);
    }

    public interface e extends b {
    }

    private void c(String str, b bVar) {
        try {
            if (this.a.contains(str)) {
                return;
            }
            this.a.add(str);
            h.a().a(new a(str, bVar));
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
        }
    }

    public static i a() {
        if (i == null) {
            synchronized (i.class) {
                try {
                    if (i == null) {
                        i = new i();
                    }
                } finally {
                }
            }
        }
        return i;
    }

    private void b(String str, e eVar) {
        String strB;
        try {
            strB = this.c.b(str);
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (!TextUtils.isEmpty(this.c.a(str))) {
                if (eVar != null) {
                    eVar.a(str, "", true);
                }
            } else if (!this.b.containsKey(strB)) {
                com.smartdigimkt.c3.d dVar = new com.smartdigimkt.c3.d(this.b, this.c, eVar, str, strB);
                this.b.put(strB, dVar);
                g.a(str, strB, dVar);
            } else {
                com.smartdigimkt.c3.d dVar2 = this.b.get(strB);
                if (dVar2 != null) {
                    dVar2.a(eVar);
                }
            }
        } catch (Exception e3) {
            e = e3;
            if (eVar != null) {
                eVar.b(str, "downloadzip failed");
            }
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
        }
    }

    private String d(String str) {
        j jVar = this.d;
        return jVar != null ? jVar.b(str) : str;
    }

    private long e(String str) {
        try {
            Object objB = x.b(com.smartdigimkt.u.a.f().d(), "ending_page_save_time" + str, 0L);
            if (objB != null && (objB instanceof Long)) {
                return ((Long) objB).longValue();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0L;
    }

    public String f(String str) {
        n nVar = this.c;
        if (nVar != null) {
            return nVar.a(str);
        }
        return null;
    }

    private i() {
        try {
            this.c = n.b();
            this.d = j.b();
            this.a = new CopyOnWriteArrayList<>();
            this.b = new ConcurrentHashMap();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void h(String str) {
        try {
            x.d(com.smartdigimkt.u.a.f().d(), "ending_page_save_time" + str, Long.valueOf(System.currentTimeMillis()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String g(String str) {
        try {
            Object objB = x.b(com.smartdigimkt.u.a.f().d(), "ending_page_source" + str, "");
            if (objB != null && (objB instanceof String)) {
                String str2 = (String) objB;
                if (y.b(str2)) {
                    return str2;
                }
                return null;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String c(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri uri = Uri.parse(str);
                String path = uri.getPath();
                if (!TextUtils.isEmpty(path) && TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                    if (path.toLowerCase().endsWith(".zip")) {
                        return f(str);
                    }
                    return d(str);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }

    public void a(String str, e eVar) {
        b(str, eVar);
    }

    public void a(String str) {
        a(str, (b) null);
    }

    public void a(String str, b bVar) {
        c(str, bVar);
    }

    private void a(String str, String str2) {
        try {
            x.d(com.smartdigimkt.u.a.f().d(), "ending_page_source" + str2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b(String str) {
        b(str, (b) null);
    }

    public void b(String str, b bVar) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                String path = Uri.parse(str).getPath();
                if (!TextUtils.isEmpty(path)) {
                    if (path.toLowerCase().endsWith(".zip")) {
                        a(str, (e) bVar);
                        return;
                    } else {
                        a(str, bVar);
                        return;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (bVar != null) {
            bVar.b(str, "The URL does not contain a path ");
        }
    }
}
