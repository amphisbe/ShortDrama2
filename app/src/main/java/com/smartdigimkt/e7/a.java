package com.smartdigimkt.e7;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.e7.b;
import com.smartdigimkt.n8.l;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class a {
    private static final String d = "H5TemplateLoader";
    private static volatile a e;
    Context a;
    private final ConcurrentHashMap<String, List<d>> b = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.smartdigimkt.e7.a$a, reason: collision with other inner class name */
    public class RunnableC0735a implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ d Y;
        final /* synthetic */ String Z;
        final /* synthetic */ long e0;

        public RunnableC0735a(String str, d dVar, String str2, long j) {
            this.X = str;
            this.Y = dVar;
            this.Z = str2;
            this.e0 = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.X)) {
                this.Y.a(this.Z, 3, "H5Template load fail:h5TemplateFilePath is empty");
            } else {
                this.Y.a(this.Z, this.X, this.e0);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ d X;
        final /* synthetic */ String Y;
        final /* synthetic */ int Z;
        final /* synthetic */ String e0;

        public b(d dVar, String str, int i, String str2) {
            this.X = dVar;
            this.Y = str;
            this.Z = i;
            this.e0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.a(this.Y, this.Z, this.e0);
        }
    }

    public class c implements b.a {
        final /* synthetic */ com.smartdigimkt.d7.e a;

        @Override // com.smartdigimkt.e7.b.a
        public void a(com.smartdigimkt.d7.e eVar) {
            String str = eVar.b;
            a.this.b(this.a.b);
        }

        public c(com.smartdigimkt.d7.e eVar) {
            this.a = eVar;
        }

        @Override // com.smartdigimkt.e7.b.a
        public void a(com.smartdigimkt.d7.e eVar, String str) {
            a.this.a(eVar.b, 1, str);
        }
    }

    public interface d {
        void a(String str, int i, String str2);

        void a(String str, String str2, long j);
    }

    public static class e {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        public static final int f = 6;
        public static final int g = 7;
    }

    private a(Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
        } else {
            this.a = com.smartdigimkt.m6.b.p().k();
        }
    }

    public static a a(Context context) {
        if (e == null) {
            synchronized (a.class) {
                try {
                    if (e == null) {
                        e = new a(context);
                    }
                } finally {
                }
            }
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        String strB = l.b(str);
        String strD = com.smartdigimkt.d7.d.c().d(5, strB);
        String strD2 = com.smartdigimkt.d7.d.c().d(6, strB);
        File file = new File(strD2);
        if (file.exists()) {
            file.delete();
        }
        if (new com.smartdigimkt.o8.a().a(strD, strD2) == 0) {
            a(str);
        } else {
            a(str, 2, "H5temp url unzip fail");
        }
    }

    private void a(String str, String str2) {
        LinkedList<d> linkedList;
        synchronized (this.b) {
            File file = new File(com.smartdigimkt.d7.d.c().d(5, l.b(str)));
            if (file.exists()) {
                file.delete();
            }
            try {
                linkedList = (LinkedList) this.b.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Long l = this.c.get(str);
                long jCurrentTimeMillis = l != null ? System.currentTimeMillis() - l.longValue() : 0L;
                for (d dVar : linkedList) {
                    if (dVar != null) {
                        String str3 = str;
                        String str4 = str2;
                        com.smartdigimkt.l7.b.a().e(new RunnableC0735a(str4, dVar, str3, jCurrentTimeMillis));
                        str2 = str4;
                        str = str3;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, String str2) {
        synchronized (this.b) {
            try {
                String strB = l.b(str);
                File file = new File(com.smartdigimkt.d7.d.c().d(5, strB));
                if (file.exists()) {
                    file.delete();
                }
                File file2 = new File(com.smartdigimkt.d7.d.c().d(6, strB));
                if (file2.exists()) {
                    file2.delete();
                }
                LinkedList<d> linkedList = (LinkedList) this.b.remove(str);
                if (linkedList != null) {
                    for (d dVar : linkedList) {
                        if (dVar != null) {
                            String str3 = str;
                            int i2 = i;
                            String str4 = str2;
                            com.smartdigimkt.l7.b.a().e(new b(dVar, str3, i2, str4));
                            str = str3;
                            i = i2;
                            str2 = str4;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, d dVar) {
        if (dVar == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            dVar.a(str, 1, "No url info.");
            return;
        }
        if (!str.endsWith(".zip")) {
            dVar.a(str, 1, "Not zip file url");
            return;
        }
        String strA = com.smartdigimkt.d7.d.c().a(str);
        if (!TextUtils.isEmpty(strA)) {
            dVar.a(str, strA, 0L);
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.c.contains(str)) {
                    this.c.put(str, Long.valueOf(System.currentTimeMillis()));
                }
                if (!this.b.containsKey(str)) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(dVar);
                    this.b.put(str, linkedList);
                    if (com.smartdigimkt.d7.d.c().e(5, l.b(str))) {
                        b(str);
                    } else {
                        a(new com.smartdigimkt.d7.e(5, str), dVar);
                    }
                    return;
                }
                LinkedList linkedList2 = (LinkedList) this.b.get(str);
                if (linkedList2 != null && !linkedList2.contains(dVar)) {
                    linkedList2.add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(com.smartdigimkt.d7.e eVar, d dVar) {
        com.smartdigimkt.e7.b bVar = new com.smartdigimkt.e7.b(eVar);
        bVar.a(new c(eVar));
        bVar.f();
    }

    private void a(String str) {
        String strA = com.smartdigimkt.d7.d.c().a(str);
        if (!TextUtils.isEmpty(strA)) {
            a(str, strA);
        } else {
            a(str, 3, "h5temp html file not exist");
        }
    }

    public void a() {
        try {
            ConcurrentHashMap<String, List<d>> concurrentHashMap = this.b;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Throwable unused) {
        }
    }
}
