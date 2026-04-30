package com.smartdigimkt.r3;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.webkit.WebView;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.e7.a;
import com.smartdigimkt.g5.i;
import com.smartdigimkt.n8.l;
import com.smartdigimkt.r3.e;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import com.smartdigimkt.sdk.basead.webtemplet.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class c implements e.a {
    public static final String p = "c";
    private String a;
    private boolean b;
    private int c;
    private String d;
    private List<String> e;
    private h f;
    com.smartdigimkt.w6.f g;
    com.smartdigimkt.w6.g h;
    com.smartdigimkt.v6.a i;
    private com.smartdigimkt.n3.e<Void, com.smartdigimkt.v3.h> j;
    private volatile boolean l;
    com.smartdigimkt.h7.b k = new a();
    private boolean m = false;
    private boolean n = false;
    private boolean o = false;

    public class a implements com.smartdigimkt.h7.b {
        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return false;
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(com.smartdigimkt.v3.i.a("20001", "Load timeout!"));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strS = c.this.g.s();
            String strA = com.smartdigimkt.i7.b.b().a(c.this.i);
            com.smartdigimkt.i7.b.b().c(strA, System.currentTimeMillis());
            c.this.a(strS);
            com.smartdigimkt.i7.b.b().b(strA, System.currentTimeMillis());
            c.this.g.F();
            c.this.g.D();
            com.smartdigimkt.i7.b.b().a(strA).b();
            c.this.a(3);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.r3.c$c, reason: collision with other inner class name */
    public class RunnableC0843c implements Runnable {

        /* JADX INFO: renamed from: com.smartdigimkt.r3.c$c$a */
        public class a implements Runnable {
            final /* synthetic */ ExecutorService X;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strD = com.smartdigimkt.d7.d.c().d(4, l.b(c.this.g.k0()));
                    if (new File(strD).exists()) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        String str = c.p;
                        mediaMetadataRetriever.setDataSource(strD);
                        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                        mediaMetadataRetriever.release();
                        c.this.g.o(Integer.parseInt(strExtractMetadata));
                        c.this.g.n(Integer.parseInt(strExtractMetadata2));
                        c.this.g.a(Long.parseLong(strExtractMetadata3));
                        String strA = com.smartdigimkt.i7.b.b().a(c.this.i);
                        com.smartdigimkt.i7.b.b().d(strA, System.currentTimeMillis());
                        com.smartdigimkt.i7.b.b().a(strA).e();
                    } else {
                        String str2 = c.p;
                    }
                    synchronized (this.X) {
                        this.X.notifyAll();
                    }
                } catch (Throwable unused) {
                    c.this.a(4);
                }
            }

            public a(ExecutorService executorService) {
                this.X = executorService;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
            executorServiceNewFixedThreadPool.submit(new a(executorServiceNewFixedThreadPool));
            try {
                synchronized (executorServiceNewFixedThreadPool) {
                    executorServiceNewFixedThreadPool.wait(2000L);
                }
                executorServiceNewFixedThreadPool.shutdownNow();
                String str = c.p;
                c.this.a(4);
            } catch (Throwable unused) {
                c.this.a(4);
            }
        }

        public RunnableC0843c() {
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;

        public class a implements i.b {
            public a() {
            }

            @Override // com.smartdigimkt.g5.i.b
            public void a(com.smartdigimkt.v3.h hVar) {
                c.this.a(hVar);
            }

            @Override // com.smartdigimkt.g5.i.b
            public void onPageFinished(WebView webView, String str) {
                c.this.a(2);
            }
        }

        public d(String str, String str2) {
            this.X = str;
            this.Y = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = this.X;
                String str2 = this.Y;
                MraidWebView mraidWebView = new MraidWebView(com.smartdigimkt.m6.b.p().k());
                a aVar = new a();
                c cVar = c.this;
                com.smartdigimkt.g5.i.a(str, str2, mraidWebView, aVar, cVar.g, cVar.i, 5, false);
            } catch (Throwable th) {
                c.this.a(com.smartdigimkt.v3.i.a("Incomplete resource allocation!", "Mraid preload fail with exception:" + th.getMessage()));
            }
        }
    }

    public class e implements b.f {
        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
        }

        public e() {
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
            String str3 = c.p;
        }
    }

    public class f implements a.d {
        private volatile boolean a = false;
        private final com.smartdigimkt.h7.b b = new a();
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ boolean e;

        public class a implements com.smartdigimkt.h7.b {
            @Override // com.smartdigimkt.h7.b
            public boolean a() {
                return false;
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.a(false, com.smartdigimkt.v3.i.a("Adx template zip url load fail:", "h5 template load timeout"), 7, "h5 template load timeout", 0L);
            }
        }

        public class b implements Runnable {
            final /* synthetic */ String X;
            final /* synthetic */ String Y;
            final /* synthetic */ long Z;

            public class a implements b.InterfaceC0881b {
                @Override // com.smartdigimkt.sdk.basead.webtemplet.b.InterfaceC0881b
                public void a(WebView webView) {
                    b bVar = b.this;
                    f.this.a(true, bVar.X, bVar.Z);
                }

                public a() {
                }

                @Override // com.smartdigimkt.sdk.basead.webtemplet.b.InterfaceC0881b
                public void a(com.smartdigimkt.v3.h hVar) {
                    f.this.a(false, hVar, TextUtils.equals(hVar.a(), "30010") ? 5 : 4, hVar.c(), b.this.Z);
                }
            }

            public b(String str, String str2, long j) {
                this.X = str;
                this.Y = str2;
                this.Z = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    WTWebView wTWebView = new WTWebView(com.smartdigimkt.m6.b.p().k());
                    try {
                        int i = c.this.i.b;
                        Object aVar = (i == 1 || i == 3) ? new com.smartdigimkt.i6.a() : i != 4 ? null : new com.smartdigimkt.j6.a();
                        String str = this.X;
                        String string = new File(this.Y).toURI().toString();
                        a aVar2 = new a();
                        c cVar = c.this;
                        com.smartdigimkt.sdk.basead.webtemplet.b.a(str, string, wTWebView, aVar2, cVar.g, cVar.i, 1, aVar);
                    } catch (Throwable th) {
                        f.this.a(false, com.smartdigimkt.v3.i.a("Incomplete resource allocation!", "Adx template preload fail with exception:" + th.getMessage()), 6, "Mraid preload fail with exception:" + th.getMessage(), 0L);
                    }
                } catch (Throwable th2) {
                    f.this.a(false, com.smartdigimkt.v3.i.a("Incomplete resource allocation!", "Adx template preload fail with exception:" + th2.getMessage()), 6, "Mraid preload fail with exception:" + th2.getMessage(), 0L);
                }
            }
        }

        public f(long j, long j2, boolean z) {
            this.c = j;
            this.d = j2;
            this.e = z;
            a();
        }

        private void a() {
            com.smartdigimkt.h7.e.b().a(this.b, this.c);
        }

        private void b() {
            com.smartdigimkt.h7.e.b().a(this.b);
        }

        @Override // com.smartdigimkt.e7.a.d
        public void a(String str, String str2, long j) {
            if (TextUtils.isEmpty(str) || !TextUtils.equals(c.this.g.v(), str)) {
                return;
            }
            if (c.this.h.b0() == 1) {
                com.smartdigimkt.l7.b.a().e(new b(com.smartdigimkt.r3.d.a((com.smartdigimkt.v6.a) null, c.this.g, 3), str2, j));
            } else {
                a(false, (String) null, j);
            }
        }

        @Override // com.smartdigimkt.e7.a.d
        public void a(String str, int i, String str2) {
            if (TextUtils.equals(c.this.g.v(), str)) {
                a(false, com.smartdigimkt.v3.i.a("Adx template zip url load fail:", "Adx template zip url load fail:" + str2), i, str2, 0L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(boolean z, String str, long j) {
            if (this.a && z && !TextUtils.isEmpty(str)) {
                com.smartdigimkt.r3.d.d(str);
            }
            a(true, z, (com.smartdigimkt.v3.h) null, 0, "", j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(boolean z, com.smartdigimkt.v3.h hVar, int i, String str, long j) {
            a(z, false, hVar, i, str, j);
        }

        private void a(boolean z, boolean z2, com.smartdigimkt.v3.h hVar, int i, String str, long j) {
            if (this.a) {
                return;
            }
            this.a = true;
            b();
            if (!z) {
                c cVar = c.this;
                com.smartdigimkt.i7.d.a(cVar.g, cVar.i, false, System.currentTimeMillis() - this.d, i, str, 0L);
                if (!this.e) {
                    c.this.a(hVar);
                    return;
                } else {
                    c.this.a(5);
                    return;
                }
            }
            c cVar2 = c.this;
            com.smartdigimkt.i7.d.a(cVar2.g, cVar2.i, System.currentTimeMillis() - this.d, j);
            c.this.a(5);
        }
    }

    public class g implements com.smartdigimkt.n3.d<Void, com.smartdigimkt.v3.h> {
        private g() {
        }

        public /* synthetic */ g(c cVar, a aVar) {
            this();
        }

        @Override // com.smartdigimkt.n3.d
        public void a(Void r1) {
            if (c.this.f != null) {
                String unused = c.this.d;
                c.this.f.a();
            }
            c.this.i();
        }

        @Override // com.smartdigimkt.n3.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(com.smartdigimkt.v3.h hVar) {
            if (c.this.f != null) {
                String unused = c.this.d;
                c.this.f.a(hVar);
            }
            c.this.i();
        }
    }

    public interface h {
        void a();

        void a(com.smartdigimkt.v3.h hVar);
    }

    public static final class i {
        static final int a = 1;
        static final int b = 2;
        static final int c = 3;
        static final int d = 4;
        static final int e = 5;

        private i() {
        }
    }

    private void b() {
        if (this.g.F() <= 0 && this.g.D() <= 0) {
            com.smartdigimkt.l7.b.a().b((Runnable) new b(), 4);
            return;
        }
        this.g.F();
        this.g.D();
        a(3);
    }

    private void d() {
        List<String> listC = this.g.c(this.h, this.i.w);
        if (listC == null) {
            a(com.smartdigimkt.v3.i.a("30003", "Incomplete resource allocation! MissResource: " + this.g.B()));
            return;
        }
        int size = listC.size();
        if (size == 0) {
            c();
            a(1);
            return;
        }
        this.e = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = listC.get(i2);
            if (!TextUtils.isEmpty(str)) {
                if (this.g.b(str)) {
                    if (!com.smartdigimkt.r3.d.a(this.g, this.h) && !this.e.contains(str)) {
                        this.h.F0();
                        this.e.add(str);
                    }
                } else if (!com.smartdigimkt.r3.d.b(str) && !this.e.contains(str)) {
                    this.e.add(str);
                }
            }
        }
        if (com.smartdigimkt.m3.i.c(this.g, this.i) && this.g.r0() && com.smartdigimkt.r3.d.a(this.g, this.h) && !TextUtils.isEmpty(this.g.s())) {
            this.e.remove(this.g.s());
        }
        int size2 = this.e.size();
        if (size2 == 0) {
            c();
            a(1);
            return;
        }
        synchronized (this) {
            try {
                com.smartdigimkt.r3.e.a().a(this);
                ArrayList arrayList = new ArrayList(this.e);
                for (int i3 = 0; i3 < size2; i3++) {
                    String str2 = (String) arrayList.get(i3);
                    boolean zB = this.g.b(str2);
                    int iF0 = this.h.F0();
                    if (zB) {
                        if (com.smartdigimkt.r3.d.a(this.g, this.h)) {
                            com.smartdigimkt.r3.e.a().a(str2, iF0);
                        } else {
                            new com.smartdigimkt.r3.g(this.a, this.g, this.h, this.i).a();
                        }
                    } else if (!com.smartdigimkt.r3.d.c(str2)) {
                        if (com.smartdigimkt.r3.d.b(str2)) {
                            com.smartdigimkt.r3.d.b(str2, 100);
                            com.smartdigimkt.r3.e.a().a(str2, 100);
                        } else {
                            com.smartdigimkt.r3.d.b(str2, 0);
                            new com.smartdigimkt.r3.f(this.a, this.b, this.g, str2).f();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c();
    }

    private void e() {
        if (!com.smartdigimkt.r3.d.a(this.g, this.h)) {
            a(4);
            return;
        }
        if (this.g.l0() <= 0 || this.g.j0() <= 0) {
            com.smartdigimkt.i7.b.b().e(com.smartdigimkt.i7.b.b().a(this.i), System.currentTimeMillis());
            com.smartdigimkt.l7.b.a().g(new RunnableC0843c());
        } else {
            this.g.l0();
            this.g.j0();
            a(4);
        }
    }

    private boolean f() {
        com.smartdigimkt.v6.a aVar = this.i;
        if (!aVar.v || !String.valueOf(aVar.b).equals("0")) {
            return false;
        }
        com.smartdigimkt.w6.f fVar = this.g;
        return (((fVar instanceof com.smartdigimkt.w6.d) && !TextUtils.isEmpty(((com.smartdigimkt.w6.d) fVar).W0())) || this.i.w || TextUtils.isEmpty(this.g.s())) ? false : true;
    }

    private boolean g() {
        if (!this.g.r0() || !String.valueOf(this.i.b).equals("0")) {
            return false;
        }
        com.smartdigimkt.w6.f fVar = this.g;
        if (((fVar instanceof com.smartdigimkt.w6.d) && !TextUtils.isEmpty(((com.smartdigimkt.w6.d) fVar).W0())) || this.i.w) {
            return false;
        }
        com.smartdigimkt.r3.d.a(this.g, this.h);
        return true;
    }

    private void h() {
        int iMin;
        com.smartdigimkt.v6.a aVar = this.i;
        if (aVar != null && aVar.t != null) {
            Context contextK = com.smartdigimkt.m6.b.p().k();
            try {
                iMin = Math.min(contextK.getResources().getDisplayMetrics().widthPixels, contextK.getResources().getDisplayMetrics().heightPixels) / 2;
            } catch (Throwable unused) {
                iMin = 0;
            }
            if (String.valueOf(this.i.b).equals("1") && !this.g.r0() && this.i.t.X0() != 1) {
                com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                int iW0 = this.i.t.W0();
                List<String> listQ = iW0 != 2 ? iW0 != 3 ? iW0 != 5 ? null : aVarB.q() : aVarB.s() : aVarB.o();
                if (listQ != null && listQ.size() > 0) {
                    for (String str : listQ) {
                        if (!TextUtils.isEmpty(str) && !com.smartdigimkt.r3.d.a(str, 3)) {
                            com.smartdigimkt.d7.b.a(contextK).a(new com.smartdigimkt.d7.e(3, str), iMin, iMin, null);
                        }
                    }
                }
            }
            if (this.i.t.l1() == 1 && !TextUtils.isEmpty(this.i.t.d1())) {
                com.smartdigimkt.d7.b.a(contextK).a(new com.smartdigimkt.d7.e(3, this.i.t.d1()), iMin, iMin, null);
            }
            if (this.i.t.V() == 4 && !TextUtils.isEmpty(this.i.t.H0()) && !com.smartdigimkt.d7.d.c().e(3, l.b(this.i.t.H0()))) {
                this.i.t.H0();
                new com.smartdigimkt.r3.a(this.i.t.H0()).f();
            }
        }
        List<String> listB = this.g.b(this.h, this.i.w);
        if (listB == null || listB.isEmpty()) {
            return;
        }
        for (String str2 : listB) {
            if (!TextUtils.isEmpty(str2)) {
                com.smartdigimkt.r3.d.a(str2, 3);
                if (!com.smartdigimkt.r3.d.a(str2, 3)) {
                    com.smartdigimkt.d7.b.a(com.smartdigimkt.m6.b.p().k()).a(new com.smartdigimkt.d7.e(3, str2), new e());
                }
            }
        }
    }

    public void c() {
        List<String> listA = this.g.a(this.h, this.i.w);
        listA.size();
        if (listA.size() > 0) {
            for (int i2 = 0; i2 < listA.size(); i2++) {
                String str = listA.get(i2);
                if (!com.smartdigimkt.r3.d.b(str)) {
                    new com.smartdigimkt.r3.f(this.a, this.b, this.g, str).f();
                }
            }
        }
    }

    public c(String str, boolean z, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        this.a = str;
        this.b = z;
        this.g = fVar;
        this.i = aVar;
        if (fVar.i() != null) {
            this.h = this.g.i();
        } else {
            this.h = this.i.t;
        }
        this.c = this.h.C0();
        com.smartdigimkt.r3.b bVar = new com.smartdigimkt.r3.b();
        this.j = bVar;
        bVar.a((com.smartdigimkt.n3.d) new g(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.smartdigimkt.r3.e.a().b(this);
        com.smartdigimkt.h7.e.b().a(this.k);
    }

    private void j() {
        com.smartdigimkt.h7.e.b().a(this.k, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.smartdigimkt.r3.c.h r6) {
        /*
            r5 = this;
            com.smartdigimkt.w6.f r0 = r5.g
            if (r0 == 0) goto L82
            com.smartdigimkt.n3.e<java.lang.Void, com.smartdigimkt.v3.h> r1 = r5.j
            if (r1 != 0) goto La
            goto L82
        La:
            java.lang.String r0 = r0.L()
            r5.d = r0
            r5.f = r6
            r5.j()
            com.smartdigimkt.w6.f r6 = r5.g
            int r6 = r6.N()
            com.smartdigimkt.v6.a r0 = r5.i
            int r0 = r0.b
            r1 = 2
            r2 = 3
            r3 = 1
            if (r6 == r3) goto L53
            if (r6 == r1) goto L29
            if (r6 == r2) goto L53
            goto L7e
        L29:
            r6 = 0
            r5.l = r6
            com.smartdigimkt.w6.g r4 = r5.h
            if (r4 == 0) goto L7e
            if (r0 == r3) goto L34
            if (r0 != r2) goto L35
        L34:
            r6 = r3
        L35:
            com.smartdigimkt.n3.e<java.lang.Void, com.smartdigimkt.v3.h> r0 = r5.j
            r0.a(r3)
            if (r6 == 0) goto L44
            com.smartdigimkt.n3.e<java.lang.Void, com.smartdigimkt.v3.h> r6 = r5.j
            r6.a(r1)
            r5.d()
        L44:
            boolean r6 = r5.l
            if (r6 == 0) goto L49
            return
        L49:
            com.smartdigimkt.w6.g r6 = r5.h
            boolean r6 = r6.Q1()
            r5.a(r6)
            goto L7e
        L53:
            boolean r4 = r5.f()
            r5.n = r4
            if (r4 == 0) goto L5c
            goto L5d
        L5c:
            r1 = r3
        L5d:
            boolean r4 = r5.g()
            r5.o = r4
            if (r4 == 0) goto L67
            int r1 = r1 + 1
        L67:
            if (r0 == r3) goto L6f
            if (r0 == r2) goto L6f
            r3 = 4
            if (r0 == r3) goto L6f
            goto L76
        L6f:
            if (r6 != r2) goto L76
            int r1 = r1 + 1
            r5.a()
        L76:
            com.smartdigimkt.n3.e<java.lang.Void, com.smartdigimkt.v3.h> r6 = r5.j
            r6.a(r1)
            r5.d()
        L7e:
            r5.h()
            return
        L82:
            java.lang.String r6 = "-9999"
            java.lang.String r0 = "mraid params error!"
            com.smartdigimkt.v3.h r6 = com.smartdigimkt.v3.i.a(r6, r0)
            r5.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.r3.c.a(com.smartdigimkt.r3.c$h):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L39
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L39
            java.net.URLConnection r6 = r2.openConnection()     // Catch: java.lang.Throwable -> L39
            r2 = 2000(0x7d0, float:2.803E-42)
            r6.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> L39
            r2 = 5000(0x1388, float:7.006E-42)
            r6.setReadTimeout(r2)     // Catch: java.lang.Throwable -> L39
            java.io.InputStream r6 = r6.getInputStream()     // Catch: java.lang.Throwable -> L39
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L35
            r2.<init>()     // Catch: java.lang.Throwable -> L35
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: java.lang.Throwable -> L35
            android.graphics.BitmapFactory.decodeStream(r6, r1, r2)     // Catch: java.lang.Throwable -> L35
            int r1 = r2.outWidth     // Catch: java.lang.Throwable -> L35
            int r2 = r2.outHeight     // Catch: java.lang.Throwable -> L30
            if (r6 == 0) goto L52
            r6.close()     // Catch: java.io.IOException -> L2e
            goto L52
        L2e:
            r6 = move-exception
            goto L4c
        L30:
            r2 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
            goto L3b
        L35:
            r2 = move-exception
            r1 = r6
        L37:
            r6 = r0
            goto L3b
        L39:
            r2 = move-exception
            goto L37
        L3b:
            r2.getMessage()     // Catch: java.lang.Throwable -> L64
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L64
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.io.IOException -> L47
            goto L50
        L47:
            r1 = move-exception
            r2 = r1
            r1 = r6
            r6 = r2
            r2 = r0
        L4c:
            r6.printStackTrace()
            goto L52
        L50:
            r1 = r6
            r2 = r0
        L52:
            if (r1 >= 0) goto L55
            r1 = r0
        L55:
            if (r2 >= 0) goto L58
            goto L59
        L58:
            r0 = r2
        L59:
            com.smartdigimkt.w6.f r6 = r5.g
            r6.f(r1)
            com.smartdigimkt.w6.f r6 = r5.g
            r6.e(r0)
            return
        L64:
            r6 = move-exception
            if (r1 == 0) goto L6f
            r1.close()     // Catch: java.io.IOException -> L6b
            goto L6f
        L6b:
            r0 = move-exception
            r0.printStackTrace()
        L6f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.r3.c.a(java.lang.String):void");
    }

    private void a(boolean z) {
        String strA = com.smartdigimkt.g5.i.a(this.i, this.g);
        if (TextUtils.isEmpty(strA)) {
            a(com.smartdigimkt.v3.i.a("Incomplete resource allocation!", "Mraid Html or url is empty."));
        } else if (!z) {
            a(2);
        } else {
            com.smartdigimkt.l7.b.a().e(new d(com.smartdigimkt.r3.d.a(this.i, this.g), strA));
        }
    }

    @Override // com.smartdigimkt.r3.e.a
    public void a(String str, int i2) {
        this.e.size();
        synchronized (this) {
            try {
                com.smartdigimkt.r3.d.b(str, i2);
                List<String> list = this.e;
                if (list != null && list.contains(str) && (!this.g.b(str) || this.h.F0() <= i2)) {
                    this.e.remove(str);
                    if (this.g.b(str)) {
                        com.smartdigimkt.r3.h.a(this.g, this.h);
                    }
                    if (this.e.isEmpty()) {
                        a(1);
                        return;
                    }
                    if (com.smartdigimkt.m3.i.c(this.g, this.i)) {
                        String strS = this.g.s();
                        if (TextUtils.equals(String.valueOf(this.i.t.Z()), "2")) {
                            strS = this.g.a(this.h);
                        }
                        if (this.g.b(str) && !TextUtils.isEmpty(strS)) {
                            this.e.remove(strS);
                            if (this.e.isEmpty()) {
                                a(1);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.smartdigimkt.r3.e.a
    public void a(String str, com.smartdigimkt.v3.h hVar) {
        this.e.size();
        hVar.c();
        synchronized (this) {
            byte b2 = -1;
            try {
                com.smartdigimkt.r3.d.b(str, -1);
                List<String> list = this.e;
                if (list != null) {
                    list.remove(str);
                }
                if (this.g.b(str) && com.smartdigimkt.m3.i.c(this.g, this.i)) {
                    com.smartdigimkt.i7.d.a(this.i, this.g, 1, hVar.c());
                }
                String strValueOf = String.valueOf(this.i.t.Z());
                switch (strValueOf.hashCode()) {
                    case 48:
                        if (strValueOf.equals("0")) {
                            b2 = 2;
                        }
                        break;
                    case 49:
                        if (strValueOf.equals("1")) {
                            b2 = 0;
                        }
                        break;
                    case 50:
                        if (strValueOf.equals("2")) {
                            b2 = 4;
                        }
                        break;
                    case 51:
                        if (strValueOf.equals("3")) {
                            b2 = 1;
                        }
                        break;
                    case 52:
                        if (strValueOf.equals("4")) {
                            b2 = 3;
                        }
                        break;
                }
                if (b2 == 0 || b2 == 1) {
                    a(hVar);
                } else if (b2 == 2) {
                    a(1);
                } else if (b2 == 3 || b2 == 4) {
                    String strS = this.g.s();
                    if (TextUtils.equals(String.valueOf(this.i.t.Z()), "2")) {
                        strS = this.g.a(this.h);
                    }
                    if (!this.g.b(str) && (TextUtils.isEmpty(strS) || !TextUtils.equals(strS, str))) {
                        a(hVar);
                        return;
                    }
                    if (TextUtils.isEmpty(strS)) {
                        a(hVar);
                        return;
                    }
                    if (this.g.b(str) && this.e.size() == 0) {
                        a(1);
                        return;
                    }
                    List<String> list2 = this.e;
                    if (list2 == null || (!list2.contains(this.g.k0()) && !this.e.contains(this.g.s()))) {
                        a(hVar);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        boolean z = this.n;
        if (i2 == 1 && !this.m) {
            this.m = true;
            if (z) {
                b();
            }
            if (this.o) {
                e();
            }
        }
        com.smartdigimkt.n3.e<Void, com.smartdigimkt.v3.h> eVar = this.j;
        if (eVar != null) {
            eVar.a(null, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.v3.h hVar) {
        hVar.c();
        this.l = true;
        com.smartdigimkt.n3.e<Void, com.smartdigimkt.v3.h> eVar = this.j;
        if (eVar != null) {
            eVar.a(hVar);
        }
    }

    private void a() {
        String strV = this.g.v();
        if (TextUtils.isEmpty(strV)) {
            a(5);
            return;
        }
        com.smartdigimkt.e7.a.a(com.smartdigimkt.m6.b.p().k()).a(strV, new f(this.h.d0(), System.currentTimeMillis(), this.h.f0() == 1));
    }
}
