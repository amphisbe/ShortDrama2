package com.smartdigimkt.b1;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.a1.d;
import com.smartdigimkt.a1.f;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v0.y;
import com.smartdigimkt.z0.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    private static final String n = "b";
    private Context a;
    private e c;
    private com.smartdigimkt.c1.a d;
    private com.smartdigimkt.a1.b e;
    private d f;
    private int b = 0;
    private volatile boolean g = false;
    private Timer h = new Timer();
    private volatile List<String> i = new ArrayList();
    private volatile boolean j = false;
    private volatile boolean k = false;
    private volatile boolean l = false;
    private String m = "";

    public class a extends TimerTask {
        final /* synthetic */ String X;
        final /* synthetic */ com.smartdigimkt.x.d Y;

        public a(String str, com.smartdigimkt.x.d dVar) {
            this.X = str;
            this.Y = dVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (b.this.g) {
                return;
            }
            b.this.g = true;
            b.this.a(this.X, -1, "", false, this.Y);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.b1.b$b, reason: collision with other inner class name */
    public class RunnableC0709b implements Runnable {
        final /* synthetic */ com.smartdigimkt.x.e X;

        public RunnableC0709b(com.smartdigimkt.x.e eVar) {
            this.X = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            String unused = b.n;
            com.smartdigimkt.x.e eVar = this.X;
            if (eVar != null && eVar.f() != null && this.X.f().size() > 0) {
                com.smartdigimkt.c1.b.a(b.this.a, this.X.f());
            }
            String unused2 = b.n;
        }
    }

    public static class c implements com.smartdigimkt.f0.c {
        private b a;
        private String b;
        private com.smartdigimkt.x.d c;

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, 1, str, true, this.c);
            }
        }

        public c(b bVar, String str, com.smartdigimkt.x.d dVar) {
            this.a = bVar;
            this.b = str;
            this.c = dVar;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, 1, str2, false, this.c);
            }
        }
    }

    private void b(String str) {
        if (this.l) {
            return;
        }
        if ((this.j || this.k) && this.i.size() == 0) {
            this.g = true;
            this.l = true;
            this.h.cancel();
            this.d.a(this.e, str);
            this.f.a(str);
        }
    }

    private void c(String str) {
        this.c.a(str);
    }

    public b(Context context, e eVar, com.smartdigimkt.a1.b bVar, com.smartdigimkt.c1.a aVar) {
        this.a = context.getApplicationContext();
        this.c = eVar;
        this.e = bVar;
        this.d = aVar;
    }

    private void a(String str, com.smartdigimkt.x.d dVar) {
        this.g = true;
        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.A);
        cVar.k(str);
        cVar.a(dVar);
        this.d.b(this.e, cVar);
        this.f.a(str);
    }

    private void b(String str, List<com.smartdigimkt.x.d> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (com.smartdigimkt.x.d dVar : list) {
            if (!TextUtils.isEmpty(dVar.k())) {
                this.i.add(dVar.k());
                com.smartdigimkt.f0.b.a(this.a).a(dVar.k(), new c(this, str, dVar));
            }
        }
    }

    public void a(String str, int i, String str2, boolean z, com.smartdigimkt.x.d dVar) {
        if (!z) {
            this.h.cancel();
            a(str, dVar);
            return;
        }
        if (i == 1) {
            synchronized (this) {
                try {
                    this.i.remove(str2);
                    if (this.i.size() == 0) {
                        b(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (i == 2) {
            this.k = true;
            b(str);
        } else if (i == 3) {
            this.j = true;
            b(str);
        }
    }

    private void b(String str, String str2, com.smartdigimkt.x.d dVar) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        f fVar = new f(this, str, dVar);
        new com.smartdigimkt.q0.e().a(dVar);
        i.a().a(str2, fVar);
    }

    private String b() {
        return this.c.c();
    }

    private void a(String str, int i, com.smartdigimkt.x.d dVar) {
        this.h.schedule(new a(str, dVar), i);
    }

    public void a(String str, com.smartdigimkt.x.e eVar, d dVar) throws Throwable {
        com.smartdigimkt.y.c cVar;
        com.smartdigimkt.x.d dVar2;
        this.f = dVar;
        if (eVar == null) {
            com.smartdigimkt.y.c cVar2 = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.d);
            cVar2.k(str);
            this.d.a(this.e, cVar2);
            this.f.a(str);
            return;
        }
        List<com.smartdigimkt.x.d> listA = a(str, eVar);
        a(eVar);
        int i = 0;
        if (listA != null && listA.size() != 0) {
            com.smartdigimkt.x.d dVar3 = listA.get(0);
            a(str, 60000, dVar3);
            c(eVar.A());
            a(str, listA);
            String strTrim = dVar3.d0().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                b(str, strTrim, dVar3);
                if (listA.size() > 0) {
                    while (i < listA.size()) {
                        listA.get(i).D(dVar3.d0());
                        listA.get(i).h(true);
                        i++;
                    }
                }
            } else {
                String strTrim2 = dVar3.c0().trim();
                if (!TextUtils.isEmpty(strTrim2)) {
                    String strA = a(str, strTrim2, dVar3);
                    if (listA.size() > 0) {
                        while (i < listA.size()) {
                            listA.get(i).C(strA);
                            listA.get(i).h(strTrim2.contains("<MBTPLMARK>"));
                            i++;
                        }
                    }
                } else {
                    this.k = true;
                    this.j = true;
                }
            }
            b(str, listA);
            return;
        }
        if (this.m.contains("INSTALLED")) {
            cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.u, com.smartdigimkt.g1.d.U);
        } else {
            cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.d);
        }
        cVar.k(str);
        if (eVar.f() != null && eVar.f().size() > 0 && (dVar2 = eVar.f().get(0)) != null) {
            cVar.a(dVar2);
        }
        this.d.a(this.e, cVar);
        this.f.a(str);
    }

    private List<com.smartdigimkt.x.d> a(String str, com.smartdigimkt.x.e eVar) {
        ArrayList arrayList = new ArrayList();
        if (eVar != null) {
            try {
                if (eVar.f() != null && eVar.f().size() > 0) {
                    ArrayList<com.smartdigimkt.x.d> arrayListF = eVar.f();
                    arrayListF.size();
                    for (int i = 0; i < arrayListF.size(); i++) {
                        com.smartdigimkt.x.d dVar = arrayListF.get(i);
                        if (dVar != null && dVar.w1() != 99 && (!TextUtils.isEmpty(dVar.d0()) || !TextUtils.isEmpty(dVar.c0()) || !TextUtils.isEmpty(dVar.k()))) {
                            if (v.b(dVar)) {
                                dVar.h0(v.a(this.a, dVar.n()) ? 1 : 2);
                            }
                            if (l.a(this.a, dVar)) {
                                arrayList.add(dVar);
                            } else {
                                this.m = com.smartdigimkt.g1.d.U;
                            }
                        }
                    }
                    arrayList.size();
                    return arrayList;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.lang.String r14, java.lang.String r15, com.smartdigimkt.x.d r16) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r1 = ""
            if (r0 != 0) goto La3
            r2 = 0
            com.smartdigimkt.e0.a r0 = com.smartdigimkt.e0.a.ANYTHINK_700_HTML     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r0 = com.smartdigimkt.e0.d.b(r0)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = com.smartdigimkt.v0.z.b(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = com.smartdigimkt.v0.s.a(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            if (r4 == 0) goto L2c
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            goto L2c
        L26:
            r0 = move-exception
            r14 = r0
            goto L96
        L2a:
            r0 = move-exception
            goto L5c
        L2c:
            java.lang.String r4 = ".html"
            java.lang.String r3 = r3.concat(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            android.net.Uri r0 = android.net.Uri.parse(r15)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r0.getPath()     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2a
            byte[] r0 = r15.getBytes()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5a
            r3.write(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5a
            r3.flush()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5a
            java.lang.String r1 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L5a
            r3.close()     // Catch: java.lang.Exception -> L55
            goto L68
        L55:
            r0 = move-exception
            goto L65
        L57:
            r0 = move-exception
            r14 = r0
            goto L97
        L5a:
            r0 = move-exception
            r2 = r3
        L5c:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L26
            if (r2 == 0) goto L68
            r2.close()     // Catch: java.lang.Exception -> L55
            goto L68
        L65:
            r0.printStackTrace()
        L68:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L8b
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L8b
            boolean r0 = r0.canRead()
            if (r0 != 0) goto L80
            goto L8b
        L80:
            r4 = 2
            r6 = 1
            r2 = r13
            r3 = r14
            r5 = r15
            r7 = r16
            r2.a(r3, r4, r5, r6, r7)
            goto L95
        L8b:
            r9 = 2
            r11 = 0
            r7 = r13
            r8 = r14
            r10 = r15
            r12 = r16
            r7.a(r8, r9, r10, r11, r12)
        L95:
            return r1
        L96:
            r3 = r2
        L97:
            if (r3 == 0) goto La2
            r3.close()     // Catch: java.lang.Exception -> L9d
            goto La2
        L9d:
            r0 = move-exception
            r15 = r0
            r15.printStackTrace()
        La2:
            throw r14
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.b1.b.a(java.lang.String, java.lang.String, com.smartdigimkt.x.d):java.lang.String");
    }

    private void a(com.smartdigimkt.x.e eVar) {
        new Thread(new RunnableC0709b(eVar)).start();
    }

    private int a(String str) {
        try {
            int iB = this.c.b();
            if (iB > this.c.a()) {
                return 0;
            }
            return iB;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private void a(String str, List<com.smartdigimkt.x.d> list) {
        int size = this.b;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    size += list.size();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (size > this.c.a()) {
            size = 0;
        }
        if (y.b(str)) {
            this.c.b(size);
        }
    }
}
