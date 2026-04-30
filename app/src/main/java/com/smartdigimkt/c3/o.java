package com.smartdigimkt.c3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v0.y;
import com.smartdigimkt.x.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class o {
    private static final String q = "UnitCacheCtroller";
    private com.smartdigimkt.e3.c c;
    private ConcurrentHashMap<String, com.smartdigimkt.e3.c> d;
    private ExecutorService h;
    private String j;
    private com.smartdigimkt.f3.d k;
    private int m;
    private com.smartdigimkt.n1.c p;
    private List<com.smartdigimkt.x.d> a = new ArrayList();
    private boolean b = true;
    private f e = new a();
    private CopyOnWriteArrayList<Map<String, c>> f = new CopyOnWriteArrayList<>();
    private long i = com.smartdigimkt.o1.b.P;
    private int l = 2;
    com.smartdigimkt.n1.c n = null;
    com.smartdigimkt.n1.c o = null;
    private Context g = com.smartdigimkt.m6.b.p().k();

    public class a implements f {
        @Override // com.smartdigimkt.c3.f
        public void a(long j, int i) {
            if (i == 5 || i == 4) {
                o.this.b = true;
                o.this.d();
            }
            if (i == 2) {
                o.this.b = true;
            }
        }

        public a() {
        }
    }

    public class b implements com.smartdigimkt.e3.c {
        final /* synthetic */ com.smartdigimkt.x.d a;

        @Override // com.smartdigimkt.e3.c
        public void a(String str) {
            com.smartdigimkt.e3.c cVar;
            if (o.this.c != null) {
                o.this.c.a(str);
            }
            if (o.this.d == null || o.this.d.size() <= 0 || this.a == null || (cVar = (com.smartdigimkt.e3.c) o.this.d.get(this.a.N1())) == null) {
                return;
            }
            cVar.a(str);
        }

        public b(com.smartdigimkt.x.d dVar) {
            this.a = dVar;
        }

        @Override // com.smartdigimkt.e3.c
        public void a(String str, String str2) {
            com.smartdigimkt.e3.c cVar;
            com.smartdigimkt.x.d dVar = this.a;
            if (dVar == null || dVar.V1() == null || this.a.V1().size() <= 0 || !this.a.V1().contains(0)) {
                if (o.this.c != null) {
                    o.this.c.a(str, str2);
                }
                if (o.this.d == null || o.this.d.size() <= 0 || this.a == null || (cVar = (com.smartdigimkt.e3.c) o.this.d.get(this.a.N1())) == null) {
                    return;
                }
                cVar.a(str, str2);
            }
        }
    }

    public o(Context context, List<com.smartdigimkt.x.d> list, ExecutorService executorService, String str, int i) {
        this.m = 1;
        List<com.smartdigimkt.x.d> list2 = this.a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.h = executorService;
        this.j = str;
        this.m = i;
        a(this.a);
    }

    private boolean a(d.c cVar) {
        return true;
    }

    public void c(List<com.smartdigimkt.x.d> list) {
        List<com.smartdigimkt.x.d> list2 = this.a;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        a(this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x016d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0036 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:5:0x000a, B:7:0x0013, B:10:0x0019, B:11:0x001f, B:13:0x0025, B:16:0x002e, B:17:0x0036, B:19:0x003c, B:22:0x004b, B:25:0x0052, B:27:0x0058, B:28:0x005a, B:30:0x0072, B:32:0x0076, B:33:0x007e, B:34:0x0082, B:40:0x0096, B:42:0x009a, B:43:0x00ae, B:45:0x00b2, B:47:0x00b8, B:49:0x00bc, B:51:0x00c0, B:52:0x00d4, B:54:0x00d8, B:67:0x0107, B:69:0x010c, B:71:0x0112, B:73:0x011f, B:75:0x0123, B:78:0x012b, B:79:0x0132, B:81:0x0136, B:83:0x013c, B:85:0x014a, B:93:0x015c, B:96:0x0162, B:98:0x016d, B:101:0x0173, B:102:0x0178, B:108:0x0185, B:107:0x0182, B:56:0x00de, B:58:0x00e2, B:62:0x00f7, B:63:0x00fd, B:65:0x0101, B:109:0x018a), top: B:114:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010c A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:5:0x000a, B:7:0x0013, B:10:0x0019, B:11:0x001f, B:13:0x0025, B:16:0x002e, B:17:0x0036, B:19:0x003c, B:22:0x004b, B:25:0x0052, B:27:0x0058, B:28:0x005a, B:30:0x0072, B:32:0x0076, B:33:0x007e, B:34:0x0082, B:40:0x0096, B:42:0x009a, B:43:0x00ae, B:45:0x00b2, B:47:0x00b8, B:49:0x00bc, B:51:0x00c0, B:52:0x00d4, B:54:0x00d8, B:67:0x0107, B:69:0x010c, B:71:0x0112, B:73:0x011f, B:75:0x0123, B:78:0x012b, B:79:0x0132, B:81:0x0136, B:83:0x013c, B:85:0x014a, B:93:0x015c, B:96:0x0162, B:98:0x016d, B:101:0x0173, B:102:0x0178, B:108:0x0185, B:107:0x0182, B:56:0x00de, B:58:0x00e2, B:62:0x00f7, B:63:0x00fd, B:65:0x0101, B:109:0x018a), top: B:114:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011f A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:5:0x000a, B:7:0x0013, B:10:0x0019, B:11:0x001f, B:13:0x0025, B:16:0x002e, B:17:0x0036, B:19:0x003c, B:22:0x004b, B:25:0x0052, B:27:0x0058, B:28:0x005a, B:30:0x0072, B:32:0x0076, B:33:0x007e, B:34:0x0082, B:40:0x0096, B:42:0x009a, B:43:0x00ae, B:45:0x00b2, B:47:0x00b8, B:49:0x00bc, B:51:0x00c0, B:52:0x00d4, B:54:0x00d8, B:67:0x0107, B:69:0x010c, B:71:0x0112, B:73:0x011f, B:75:0x0123, B:78:0x012b, B:79:0x0132, B:81:0x0136, B:83:0x013c, B:85:0x014a, B:93:0x015c, B:96:0x0162, B:98:0x016d, B:101:0x0173, B:102:0x0178, B:108:0x0185, B:107:0x0182, B:56:0x00de, B:58:0x00e2, B:62:0x00f7, B:63:0x00fd, B:65:0x0101, B:109:0x018a), top: B:114:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.o.d():void");
    }

    public void e(com.smartdigimkt.x.d dVar) {
        List<com.smartdigimkt.x.d> list = this.a;
        if (list != null && dVar != null) {
            list.add(dVar);
        }
        a(this.a);
    }

    private void b() {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i = 0;
                    while (i < this.f.size()) {
                        try {
                            Map<String, c> map = this.f.get(i);
                            Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                c value = it.next().getValue();
                                if (value != null && value.c() != null && value.q() && value.r()) {
                                    value.t();
                                    this.f.remove(map);
                                    i--;
                                }
                            }
                            i++;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void f() {
        int iH;
        try {
            CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
            if (copyOnWriteArrayList != null) {
                synchronized (copyOnWriteArrayList) {
                    try {
                        for (Map<String, c> map : this.f) {
                            if (map != null) {
                                Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    c value = it.next().getValue();
                                    if (value != null && (iH = value.h()) != 1 && iH != 5) {
                                        if (com.smartdigimkt.v0.n.h(this.g) != 9 && this.l == 2) {
                                            return;
                                        }
                                        if (iH == 2 || iH == 0) {
                                            value.x();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void a(com.smartdigimkt.e3.c cVar) {
        this.c = cVar;
    }

    public void c() {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = 0;
                        while (i < this.f.size()) {
                            Map<String, c> map = this.f.get(i);
                            Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                c value = it.next().getValue();
                                if (value != null) {
                                    if (jCurrentTimeMillis - value.m() > this.i * 1000 && value.h() == 1) {
                                        value.f("download timeout");
                                        value.b(this.l);
                                        value.b();
                                        this.f.remove(map);
                                        i--;
                                    }
                                    if (value.h() != 1 && value.h() != 5 && value.h() != 0) {
                                        value.b();
                                        this.f.remove(map);
                                        i--;
                                    }
                                }
                            }
                            i++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public void e() {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        for (Map<String, c> map : this.f) {
                            if (map != null) {
                                Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    c value = it.next().getValue();
                                    if (value != null && value.h() == 1) {
                                        value.f("playing and stop download");
                                        value.b();
                                        this.f.remove(map);
                                        return;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(String str, com.smartdigimkt.e3.c cVar) {
        if (this.d == null) {
            this.d = new ConcurrentHashMap<>();
        }
        this.d.put(str, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097 A[Catch: Exception -> 0x01ee, TRY_ENTER, TryCatch #0 {Exception -> 0x01ee, blocks: (B:15:0x0027, B:17:0x002f, B:19:0x0043, B:21:0x004b, B:29:0x0097, B:31:0x00a1, B:33:0x00aa, B:34:0x00b0, B:36:0x00b8, B:37:0x00cc, B:39:0x00d0, B:40:0x00d7, B:42:0x00df, B:44:0x00f5, B:45:0x00fd, B:47:0x0101), top: B:93:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.util.List<com.smartdigimkt.x.d> r12) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.o.a(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.util.List<com.smartdigimkt.x.d> r11) {
        /*
            java.util.Iterator r11 = r11.iterator()
            r0 = 1
            r1 = r0
        L6:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto Lc6
            java.lang.Object r2 = r11.next()
            com.smartdigimkt.x.d r2 = (com.smartdigimkt.x.d) r2
            java.lang.String r3 = r2.B2()
            java.lang.String r4 = r2.u2()
            java.lang.String r5 = r2.k()
            java.lang.String r6 = r2.i()
            com.smartdigimkt.x.d$c r7 = r2.U1()
            if (r7 == 0) goto L31
            com.smartdigimkt.x.d$c r7 = r2.U1()
            java.lang.String r7 = r7.f()
            goto L33
        L31:
            java.lang.String r7 = ""
        L33:
            r2.U1()
            r8 = 0
            if (r1 == 0) goto L51
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 != 0) goto L51
            java.lang.String r9 = "cmpt=1"
            boolean r9 = r7.contains(r9)
            if (r9 != 0) goto L51
            r9 = 94
            boolean r7 = a(r9, r2, r7)
            if (r7 != 0) goto L51
            goto Lc3
        L51:
            boolean r7 = r2.H2()
            boolean r9 = com.smartdigimkt.v0.v.h(r3)
            if (r7 == 0) goto L60
            if (r9 == 0) goto L5e
            goto L60
        L5e:
            r7 = r8
            goto L61
        L60:
            r7 = r0
        L61:
            if (r1 == 0) goto L6c
            if (r7 == 0) goto L6c
            boolean r2 = b(r3, r2)
            if (r2 != 0) goto L6c
            goto Lc3
        L6c:
            if (r1 == 0) goto L92
            boolean r2 = com.smartdigimkt.v0.y.a(r4)
            if (r2 != 0) goto L92
            com.smartdigimkt.c3.a r2 = com.smartdigimkt.c3.a.a()
            java.lang.String r2 = r2.a(r4)
            boolean r3 = com.smartdigimkt.v0.y.a(r2)
            if (r3 != 0) goto Lc3
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            long r2 = r3.length()
            r9 = 0
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L92
            goto Lc3
        L92:
            if (r1 == 0) goto Lab
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto Lab
            java.lang.String r2 = com.smartdigimkt.v0.u.a(r5)
            android.graphics.Bitmap r2 = com.smartdigimkt.f0.a.a(r2)
            if (r2 == 0) goto Laa
            boolean r2 = r2.isRecycled()
            if (r2 == 0) goto Lab
        Laa:
            r1 = r8
        Lab:
            if (r1 == 0) goto L6
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 != 0) goto L6
            java.lang.String r2 = com.smartdigimkt.v0.u.a(r6)
            android.graphics.Bitmap r2 = com.smartdigimkt.f0.a.a(r2)
            if (r2 == 0) goto Lc3
            boolean r2 = r2.isRecycled()
            if (r2 == 0) goto L6
        Lc3:
            r1 = r8
            goto L6
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.o.b(java.util.List):boolean");
    }

    public o(Context context, com.smartdigimkt.x.d dVar, ExecutorService executorService, String str, int i) {
        this.m = 1;
        List<com.smartdigimkt.x.d> list = this.a;
        if (list != null && dVar != null) {
            list.add(dVar);
        }
        this.h = executorService;
        this.j = str;
        this.m = i;
        a(this.a);
    }

    private int c(com.smartdigimkt.x.d dVar) {
        try {
            if (dVar.S() == 298) {
                if (this.o == null) {
                    this.o = com.smartdigimkt.n1.b.b().d(com.smartdigimkt.u.a.f().a(), this.j);
                }
                return this.o.E();
            }
            if (dVar.S() == 42) {
                return a((com.smartdigimkt.x.d) null);
            }
            if (this.k == null) {
                this.k = com.smartdigimkt.f3.c.b().a(com.smartdigimkt.u.a.f().a(), this.j, false);
            }
            return this.k.J();
        } catch (Throwable th) {
            th.getMessage();
            return 100;
        }
    }

    private int b(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return -1;
        }
        if (dVar.L1() != -1) {
            return dVar.L1();
        }
        return c(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0100 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.smartdigimkt.c3.c b(int r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.o.b(int, boolean):com.smartdigimkt.c3.c");
    }

    private static boolean d(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return false;
        }
        try {
            return dVar.B1() == 2;
        } catch (Throwable th) {
            if (!com.smartdigimkt.b.b.a) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0126 A[Catch: all -> 0x0096, Exception -> 0x0099, Merged into TryCatch #0 {all -> 0x0096, Exception -> 0x0099, blocks: (B:5:0x0010, B:6:0x0015, B:8:0x001d, B:9:0x002d, B:11:0x0033, B:13:0x0041, B:16:0x004b, B:17:0x0054, B:19:0x005a, B:22:0x0064, B:24:0x006e, B:26:0x0078, B:28:0x0086, B:38:0x00a1, B:43:0x00af, B:41:0x00a9, B:44:0x00b3, B:46:0x00c3, B:47:0x00cb, B:73:0x0126, B:75:0x0135, B:77:0x013b, B:79:0x0147, B:81:0x014f, B:82:0x0153, B:84:0x015a, B:86:0x0160, B:89:0x0165, B:92:0x0168, B:94:0x0173, B:96:0x0180, B:109:0x01a5, B:112:0x01ac, B:114:0x01b0, B:116:0x01ba, B:118:0x01c0, B:120:0x01c6, B:125:0x01d4, B:127:0x01de, B:129:0x01e4, B:131:0x01ea, B:132:0x01ee, B:50:0x00d9, B:52:0x00df, B:54:0x00e7, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:62:0x0100, B:64:0x0106, B:66:0x010c, B:68:0x0112, B:70:0x011c, B:72:0x0122, B:136:0x0204, B:135:0x0201), top: B:141:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135 A[Catch: all -> 0x0096, Exception -> 0x0099, Merged into TryCatch #0 {all -> 0x0096, Exception -> 0x0099, blocks: (B:5:0x0010, B:6:0x0015, B:8:0x001d, B:9:0x002d, B:11:0x0033, B:13:0x0041, B:16:0x004b, B:17:0x0054, B:19:0x005a, B:22:0x0064, B:24:0x006e, B:26:0x0078, B:28:0x0086, B:38:0x00a1, B:43:0x00af, B:41:0x00a9, B:44:0x00b3, B:46:0x00c3, B:47:0x00cb, B:73:0x0126, B:75:0x0135, B:77:0x013b, B:79:0x0147, B:81:0x014f, B:82:0x0153, B:84:0x015a, B:86:0x0160, B:89:0x0165, B:92:0x0168, B:94:0x0173, B:96:0x0180, B:109:0x01a5, B:112:0x01ac, B:114:0x01b0, B:116:0x01ba, B:118:0x01c0, B:120:0x01c6, B:125:0x01d4, B:127:0x01de, B:129:0x01e4, B:131:0x01ea, B:132:0x01ee, B:50:0x00d9, B:52:0x00df, B:54:0x00e7, B:57:0x00ef, B:59:0x00f5, B:61:0x00fb, B:62:0x0100, B:64:0x0106, B:66:0x010c, B:68:0x0112, B:70:0x011c, B:72:0x0122, B:136:0x0204, B:135:0x0201), top: B:141:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.smartdigimkt.c3.c> a(java.lang.String r25, int r26, boolean r27, java.util.List<com.smartdigimkt.x.d> r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c3.o.a(java.lang.String, int, boolean, java.util.List, boolean):java.util.List");
    }

    public static synchronized void b(c cVar) {
        com.smartdigimkt.x.d dVarC = cVar != null ? cVar.c() : null;
        if (dVarC == null) {
            return;
        }
        if (dVarC.S() == 94 || dVarC.S() == 287) {
            cVar.d(a(cVar));
        }
    }

    private static boolean b(String str, com.smartdigimkt.x.d dVar) {
        if (dVar.K2() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (dVar.f1() != 1 || d(dVar)) {
            return (dVar.V1() != null && dVar.V1().size() > 0 && dVar.V1().contains(2)) || y.b(i.a().c(str)) || y.b(j.b().a(str));
        }
        return true;
    }

    public static boolean a(c cVar, int i) {
        long jL = cVar.l();
        long jK = cVar.k();
        if (TextUtils.isEmpty(cVar.d())) {
            return true;
        }
        if (i == 0) {
            if (cVar.c() == null || TextUtils.isEmpty(cVar.c().u2())) {
                return false;
            }
            b(cVar);
            return true;
        }
        if (jK <= 0 || jL * 100 < jK * ((long) i)) {
            return false;
        }
        b(cVar);
        return true;
    }

    private boolean b(int i, com.smartdigimkt.x.d dVar, String str) {
        if (!TextUtils.isEmpty(dVar.g0()) || TextUtils.isEmpty(str)) {
            return true;
        }
        return l.a().a(this.j + "_" + dVar.N1() + "_" + str);
    }

    public void b(String str) {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList;
        try {
            synchronized (this.f) {
                try {
                    if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.f) != null && copyOnWriteArrayList.size() > 0) {
                        for (Map<String, c> map : this.f) {
                            if (map != null) {
                                for (Map.Entry<String, c> entry : map.entrySet()) {
                                    if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                        this.f.remove(map);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(c cVar, int i, boolean z) {
        return a(cVar, i);
    }

    private boolean a(String str, com.smartdigimkt.x.d dVar) {
        try {
            if (dVar.V1() != null && dVar.V1().size() > 0 && dVar.V1().contains(2)) {
                return true;
            }
            if ((!dVar.H2() || v.h(str)) && !y.a(str)) {
                return b(str, dVar);
            }
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private static boolean a(int i, com.smartdigimkt.x.d dVar, String str) {
        if (dVar.H2()) {
            return true;
        }
        if ((dVar.V1() == null || dVar.V1().size() <= 0 || !dVar.V1().contains(1)) && !TextUtils.isEmpty(str) && dVar.f1() == 0) {
            i.a().c(str);
            if (i.a().c(str) == null) {
                return false;
            }
        }
        return true;
    }

    public c a(int i, boolean z) {
        try {
            return b(i, z);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public c a(String str) {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                try {
                } catch (Throwable unused) {
                }
                for (Map<String, c> map : this.f) {
                    if (map != null && map.containsKey(str)) {
                        return map.get(str);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    private boolean a(CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList) {
        try {
            for (Map<String, c> map : copyOnWriteArrayList) {
                if (map != null) {
                    Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getValue().h() == 1) {
                            return true;
                        }
                    }
                }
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

    private static synchronized String a(c cVar, com.smartdigimkt.u0.a aVar) {
        return a(cVar);
    }

    private static synchronized String a(c cVar) {
        if (cVar == null) {
            return "";
        }
        String strU2 = cVar.c().u2();
        try {
            if (cVar.h() == 5) {
                String strJ = cVar.j();
                if (!y.a(strJ)) {
                    if (new File(strJ).length() > 0) {
                        strU2 = strJ;
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return strU2;
    }

    public void a() {
        CopyOnWriteArrayList<Map<String, c>> copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    try {
                        for (Map<String, c> map : this.f) {
                            if (map == null) {
                                return;
                            }
                            Iterator<Map.Entry<String, c>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                c value = it.next().getValue();
                                if (value != null) {
                                    value.t();
                                }
                            }
                        }
                        this.f.clear();
                    } finally {
                    }
                }
            } catch (Throwable unused) {
            }
        }
        List<com.smartdigimkt.x.d> list = this.a;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.a.clear();
    }

    private int a(com.smartdigimkt.x.d dVar) {
        try {
            com.smartdigimkt.n1.c cVar = this.n;
            if (cVar != null) {
                return cVar.E();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }
}
