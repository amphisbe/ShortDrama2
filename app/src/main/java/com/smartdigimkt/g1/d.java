package com.smartdigimkt.g1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.a3.a;
import com.smartdigimkt.b2.h;
import com.smartdigimkt.c0.f;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.c3.l;
import com.smartdigimkt.expressad.reward.player.ATRewardVideoActivity;
import com.smartdigimkt.g1.c;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v0.y;
import com.smartdigimkt.x.g;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class d implements com.smartdigimkt.g1.a {
    private static final String T = "RewardMVVideoAdapter";
    public static final String U = "APP ALREADY INSTALLED";
    public static final String V = "Offer list is empty";
    public static final String W = "1";
    public static final String X = "1";
    public static final int Y = 1;
    public static final int Z = 2;
    public static final int a0 = 3;
    public static final int b0 = 4;
    public static final int c0 = 5;
    public static final int d0 = 6;
    public static final int e0 = 7;
    private static final int f0 = 8;
    private static final int g0 = 9;
    private static final int h0 = 16;
    private static final int i0 = 17;
    private static final int j0 = 5000;
    private static final int k0 = 30000;
    private CopyOnWriteArrayList<com.smartdigimkt.x.d> A;
    private String G;
    private List<com.smartdigimkt.x.d> Q;
    private List<com.smartdigimkt.x.d> R;
    private Context a;
    private String b;
    private String c;
    private int d;
    private int e;
    private int f;
    private int g;
    private boolean h;
    private String i;
    private String j;
    private h k;
    private volatile com.smartdigimkt.g1.b l;
    private Runnable m;
    private com.smartdigimkt.f3.d n;
    private boolean t;
    private boolean u;
    private int w;
    private int x;
    private int y;
    private com.smartdigimkt.x.e z;
    private boolean o = false;
    private boolean p = false;
    public Object q = new Object();
    private CopyOnWriteArrayList<com.smartdigimkt.x.d> r = new CopyOnWriteArrayList<>();
    private int s = 2;
    private String v = "";
    private boolean B = false;
    public String C = "";
    public String D = "";
    public String E = "";
    private long F = 0;
    private Handler H = new a(Looper.getMainLooper());
    boolean I = false;
    private long J = 0;
    volatile boolean K = false;
    volatile boolean L = false;
    volatile boolean M = false;
    volatile boolean N = false;
    volatile boolean O = false;
    private String P = "";
    private boolean S = false;

    public class a extends Handler {
        /* JADX WARN: Removed duplicated region for block: B:77:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x020f  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r13) {
            /*
                Method dump skipped, instruction units count: 1100
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g1.d.a.handleMessage(android.os.Message):void");
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    public class b implements c.f {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.smartdigimkt.x.d b;
        final /* synthetic */ int c;

        public class a implements Runnable {
            final /* synthetic */ com.smartdigimkt.x.d X;
            final /* synthetic */ String Y;
            final /* synthetic */ String Z;
            final /* synthetic */ String e0;
            final /* synthetic */ CopyOnWriteArrayList f0;

            /* JADX INFO: renamed from: com.smartdigimkt.g1.d$b$a$a, reason: collision with other inner class name */
            public class C0754a implements c.m {
                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, String str4, String str5, a.C0696a c0696a) {
                    d dVar = d.this;
                    CopyOnWriteArrayList copyOnWriteArrayList = dVar.A;
                    b bVar = b.this;
                    if (!dVar.a(copyOnWriteArrayList, bVar.a, bVar.c)) {
                        d dVar2 = d.this;
                        dVar2.a(str3, (List<com.smartdigimkt.x.d>) dVar2.Q, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l == null || d.this.O) {
                            return;
                        }
                        d.this.O = true;
                        d.this.l.a(d.this.A, com.smartdigimkt.y.b.a(com.smartdigimkt.y.b.o, "errorCode: 3502 errorMessage: temp preload success but isReady false"));
                        return;
                    }
                    d dVar3 = d.this;
                    String str6 = dVar3.b;
                    a aVar = a.this;
                    dVar3.a(str6, aVar.f0, (List<com.smartdigimkt.x.d>) d.this.R, d.this.u);
                    if (d.this.H != null) {
                        d.this.H.removeMessages(5);
                    }
                    if (d.this.l == null || d.this.N) {
                        return;
                    }
                    d.this.N = true;
                    TextUtils.isEmpty(d.this.b);
                    d.this.l.a(d.this.A);
                }

                public C0754a() {
                }

                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, a.C0696a c0696a, com.smartdigimkt.y.c cVar) {
                    if (b.this.b.V1() == null || b.this.b.V1().size() <= 0 || !b.this.b.V1().contains(1)) {
                        a aVar = a.this;
                        d dVar = d.this;
                        dVar.a(aVar.Z, (List<com.smartdigimkt.x.d>) dVar.Q, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l == null || d.this.O) {
                            return;
                        }
                        d.this.l.a(d.this.Q, cVar);
                    }
                }
            }

            public a(com.smartdigimkt.x.d dVar, String str, String str2, String str3, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.X = dVar;
                this.Y = str;
                this.Z = str2;
                this.e0 = str3;
                this.f0 = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.smartdigimkt.g1.c cVarB = com.smartdigimkt.g1.c.b();
                boolean z = d.this.B;
                Handler handler = d.this.H;
                boolean z2 = d.this.t;
                boolean z3 = d.this.u;
                String strF = this.X.U1().f();
                int i = d.this.s;
                b bVar = b.this;
                cVarB.a(z, handler, z2, z3, null, strF, i, bVar.b, d.this.A, i.a().c(this.X.U1().f()), this.Y, this.Z, this.e0, this.X.O1(), d.this.n, new C0754a());
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.g1.d$b$b, reason: collision with other inner class name */
        public class RunnableC0755b implements Runnable {
            final /* synthetic */ String X;
            final /* synthetic */ String Y;
            final /* synthetic */ CopyOnWriteArrayList Z;

            /* JADX INFO: renamed from: com.smartdigimkt.g1.d$b$b$a */
            public class a implements c.m {
                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, String str4, String str5, a.C0696a c0696a) {
                    d dVar = d.this;
                    CopyOnWriteArrayList copyOnWriteArrayList = dVar.A;
                    b bVar = b.this;
                    if (!dVar.a(copyOnWriteArrayList, bVar.a, bVar.c)) {
                        d dVar2 = d.this;
                        dVar2.a(str3, (List<com.smartdigimkt.x.d>) dVar2.Q, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l == null || d.this.O) {
                            return;
                        }
                        d.this.O = true;
                        d.this.l.a(d.this.Q, com.smartdigimkt.y.b.a(com.smartdigimkt.y.b.o, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false"));
                        return;
                    }
                    d dVar3 = d.this;
                    String str6 = dVar3.b;
                    RunnableC0755b runnableC0755b = RunnableC0755b.this;
                    dVar3.a(str6, runnableC0755b.Z, (List<com.smartdigimkt.x.d>) d.this.R, d.this.u);
                    if (d.this.H != null) {
                        d.this.H.removeMessages(5);
                    }
                    if (d.this.l == null || d.this.N) {
                        return;
                    }
                    d.this.N = true;
                    d.this.l.a(d.this.A);
                }

                public a() {
                }

                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, a.C0696a c0696a, com.smartdigimkt.y.c cVar) {
                    if (b.this.b.V1() == null || b.this.b.V1().size() <= 0 || !b.this.b.V1().contains(3)) {
                        RunnableC0755b runnableC0755b = RunnableC0755b.this;
                        d dVar = d.this;
                        dVar.a(runnableC0755b.Y, (List<com.smartdigimkt.x.d>) dVar.Q, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l == null || d.this.O) {
                            return;
                        }
                        d.this.l.a(d.this.Q, cVar);
                    }
                }
            }

            public RunnableC0755b(String str, String str2, CopyOnWriteArrayList copyOnWriteArrayList) {
                this.X = str;
                this.Y = str2;
                this.Z = copyOnWriteArrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.smartdigimkt.g1.c cVarB = com.smartdigimkt.g1.c.b();
                boolean z = d.this.B;
                Handler handler = d.this.H;
                boolean z2 = d.this.t;
                boolean z3 = d.this.u;
                String str = this.X;
                String strO1 = b.this.b.O1();
                String str2 = d.this.c;
                String str3 = this.Y;
                String strG0 = b.this.b.g0();
                int i = d.this.s;
                b bVar = b.this;
                cVarB.a(z, handler, z2, z3, str, strO1, str2, str3, strG0, i, bVar.b, d.this.A, i.a().c(b.this.b.g0()), this.Y, d.this.n, new a(), false);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ CopyOnWriteArrayList X;
            final /* synthetic */ com.smartdigimkt.y.c Y;

            public c(CopyOnWriteArrayList copyOnWriteArrayList, com.smartdigimkt.y.c cVar) {
                this.X = copyOnWriteArrayList;
                this.Y = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.a(dVar.b, this.X, d.this.u);
                if (d.this.H != null) {
                    d.this.H.removeMessages(5);
                }
                if (d.this.O || d.this.l == null) {
                    return;
                }
                d.this.O = true;
                d.this.l.a(this.X, this.Y);
            }
        }

        @Override // com.smartdigimkt.g1.c.f
        public void a(String str, String str2, String str3, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
            copyOnWriteArrayList.size();
            d.this.K = true;
            if (this.a) {
                if (!d.this.L || d.this.M || d.this.H == null) {
                    boolean z = d.this.L;
                    boolean z2 = d.this.M;
                    return;
                }
                synchronized (d.this.q) {
                    try {
                        if (d.this.M) {
                            return;
                        }
                        d.this.M = true;
                        d.this.H.post(new RunnableC0755b(str3, str2, copyOnWriteArrayList));
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            for (com.smartdigimkt.x.d dVar : copyOnWriteArrayList) {
                if (dVar == null || dVar.U1() == null || TextUtils.isEmpty(dVar.U1().f()) || dVar.U1().f().contains("cmpt=1") || d.this.H == null) {
                    String str4 = str;
                    String str5 = str2;
                    String str6 = str3;
                    CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList2 = copyOnWriteArrayList;
                    d dVar2 = d.this;
                    if (dVar2.a(dVar2.A, this.a, this.c)) {
                        copyOnWriteArrayList2.get(0).N1();
                        d dVar3 = d.this;
                        dVar3.a(dVar3.b, copyOnWriteArrayList2, (List<com.smartdigimkt.x.d>) d.this.R, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l != null && !d.this.N) {
                            d.this.N = true;
                            d.this.l.a(d.this.A);
                        }
                    } else {
                        copyOnWriteArrayList2.get(0).N1();
                        d dVar4 = d.this;
                        dVar4.a(str5, (List<com.smartdigimkt.x.d>) dVar4.Q, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l != null && !d.this.O) {
                            d.this.O = true;
                            d.this.l.a(d.this.A, com.smartdigimkt.y.b.a(com.smartdigimkt.y.b.o, "errorCode: 3503 errorMessage: have no temp but isReady false"));
                        }
                    }
                    str = str4;
                    str2 = str5;
                    str3 = str6;
                    copyOnWriteArrayList = copyOnWriteArrayList2;
                } else {
                    d.this.H.post(new a(dVar, str, str2, str3, copyOnWriteArrayList));
                }
            }
        }

        public b(boolean z, com.smartdigimkt.x.d dVar, int i) {
            this.a = z;
            this.b = dVar;
            this.c = i;
        }

        @Override // com.smartdigimkt.g1.c.f
        public void a(CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, com.smartdigimkt.y.c cVar) {
            d.this.K = false;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.size();
            }
            if (d.this.l == null || d.this.H == null) {
                return;
            }
            d.this.H.post(new c(copyOnWriteArrayList, cVar));
        }
    }

    public class c implements c.l {
        final /* synthetic */ boolean a;
        final /* synthetic */ com.smartdigimkt.x.d b;
        final /* synthetic */ int c;

        public class a implements Runnable {
            final /* synthetic */ com.smartdigimkt.y.c X;

            public a(com.smartdigimkt.y.c cVar) {
                this.X = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.a(dVar.b, (List<com.smartdigimkt.x.d>) d.this.Q, d.this.u);
                if (d.this.H != null) {
                    d.this.H.removeMessages(5);
                }
                if (d.this.O || d.this.l == null) {
                    return;
                }
                d.this.O = true;
                com.smartdigimkt.y.c cVar = this.X;
                if (cVar != null) {
                    cVar.f("errorCode: 3202 errorMessage: temp resource download failed");
                }
                d.this.l.a(d.this.Q, this.X);
            }
        }

        public class b implements Runnable {
            final /* synthetic */ com.smartdigimkt.y.c X;

            public b(com.smartdigimkt.y.c cVar) {
                this.X = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.a(dVar.b, (List<com.smartdigimkt.x.d>) d.this.Q, d.this.u);
                if (d.this.H != null) {
                    d.this.H.removeMessages(5);
                }
                if (d.this.O || d.this.l == null) {
                    return;
                }
                d.this.O = true;
                com.smartdigimkt.y.c cVar = this.X;
                if (cVar != null) {
                    cVar.f("errorCode: 3203 errorMessage: tpl temp resource download failed");
                }
                d.this.l.a(d.this.Q, this.X);
            }
        }

        @Override // com.smartdigimkt.g1.c.l
        public void a(String str, String str2, String str3, String str4) {
        }

        public c(boolean z, com.smartdigimkt.x.d dVar, int i) {
            this.a = z;
            this.b = dVar;
            this.c = i;
        }

        @Override // com.smartdigimkt.g1.c.l
        public void a(String str, String str2, com.smartdigimkt.y.c cVar) {
            if (cVar != null) {
                cVar.f("errorCode: 3202 errorMessage: temp resource download failed");
            }
            if (!this.a && d.this.l != null && d.this.H != null) {
                if (this.b.V1() == null || this.b.V1().size() <= 0 || !this.b.V1().contains(1)) {
                    d.this.H.post(new a(cVar));
                    return;
                }
                return;
            }
            if (this.c == 1) {
                if (this.b.V1() != null && this.b.V1().size() > 0) {
                    if (this.b.V1().contains(3)) {
                        return;
                    }
                    if (this.b.g0().equals(this.b.B2()) && this.b.V1().contains(2)) {
                        return;
                    }
                }
                if (d.this.l == null || d.this.H == null) {
                    return;
                }
                d.this.H.post(new b(cVar));
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.g1.d$d, reason: collision with other inner class name */
    public class C0756d implements c.l {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;

        /* JADX INFO: renamed from: com.smartdigimkt.g1.d$d$a */
        public class a implements Runnable {
            final /* synthetic */ String X;
            final /* synthetic */ String Y;
            final /* synthetic */ String Z;

            /* JADX INFO: renamed from: com.smartdigimkt.g1.d$d$a$a, reason: collision with other inner class name */
            public class C0757a implements c.m {
                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, String str4, String str5, a.C0696a c0696a) {
                    d dVar = d.this;
                    CopyOnWriteArrayList copyOnWriteArrayList = dVar.A;
                    C0756d c0756d = C0756d.this;
                    if (dVar.a(copyOnWriteArrayList, c0756d.b, c0756d.c)) {
                        d dVar2 = d.this;
                        dVar2.a(dVar2.b, (List<com.smartdigimkt.x.d>) d.this.Q, (List<com.smartdigimkt.x.d>) d.this.R, d.this.u);
                        if (d.this.H != null) {
                            d.this.H.removeMessages(5);
                        }
                        if (d.this.l == null || d.this.N) {
                            return;
                        }
                        d.this.N = true;
                        TextUtils.isEmpty(d.this.b);
                        d.this.l.a(d.this.A);
                        return;
                    }
                    d dVar3 = d.this;
                    dVar3.a(str3, (List<com.smartdigimkt.x.d>) dVar3.Q, d.this.u);
                    if (d.this.H != null) {
                        d.this.H.removeMessages(5);
                    }
                    if (d.this.l == null || d.this.O) {
                        return;
                    }
                    d.this.O = true;
                    d.this.l.a(d.this.Q, com.smartdigimkt.y.b.a(com.smartdigimkt.y.b.i, "errorCode: 3505 errorMessage: tpl temp preload success but isReady false"));
                }

                public C0757a() {
                }

                @Override // com.smartdigimkt.g1.c.m
                public void a(String str, String str2, String str3, a.C0696a c0696a, com.smartdigimkt.y.c cVar) {
                    a aVar = a.this;
                    d dVar = d.this;
                    dVar.a(aVar.Z, (List<com.smartdigimkt.x.d>) dVar.Q, d.this.u);
                    if (d.this.H != null) {
                        d.this.H.removeMessages(5);
                    }
                    if (d.this.l == null || d.this.O) {
                        return;
                    }
                    d.this.O = true;
                    d.this.l.a(d.this.Q, cVar);
                }
            }

            public a(String str, String str2, String str3) {
                this.X = str;
                this.Y = str2;
                this.Z = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.smartdigimkt.g1.c cVarB = com.smartdigimkt.g1.c.b();
                boolean z = d.this.B;
                Handler handler = d.this.H;
                boolean z2 = d.this.t;
                boolean z3 = d.this.u;
                String str = this.X;
                String strO1 = C0756d.this.a.O1();
                String str2 = this.Y;
                String str3 = this.Z;
                String strG0 = C0756d.this.a.g0();
                int i = d.this.s;
                C0756d c0756d = C0756d.this;
                cVarB.a(z, handler, z2, z3, str, strO1, str2, str3, strG0, i, c0756d.a, d.this.A, i.a().c(C0756d.this.a.g0()), this.Z, d.this.n, new C0757a(), false);
            }
        }

        @Override // com.smartdigimkt.g1.c.l
        public void a(String str, String str2, String str3, String str4) {
            d.this.L = true;
            if (!d.this.K || d.this.M || d.this.H == null) {
                boolean z = d.this.K;
                boolean z2 = d.this.M;
                return;
            }
            synchronized (d.this.q) {
                try {
                    if (d.this.M) {
                        return;
                    }
                    d.this.M = true;
                    d.this.H.post(new a(str3, str, str2));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public C0756d(com.smartdigimkt.x.d dVar, boolean z, int i) {
            this.a = dVar;
            this.b = z;
            this.c = i;
        }

        @Override // com.smartdigimkt.g1.c.l
        public void a(String str, String str2, com.smartdigimkt.y.c cVar) {
            if (d.this.Q.get(0) != null) {
                d.this.Q.size();
            }
            if (this.a.V1() != null && this.a.V1().size() > 0) {
                if (this.a.V1().contains(3)) {
                    return;
                }
                if (this.a.g0().equals(this.a.B2()) && this.a.V1().contains(2)) {
                    return;
                }
            }
            d.this.L = false;
            d dVar = d.this;
            dVar.a(dVar.b, (List<com.smartdigimkt.x.d>) d.this.Q, d.this.u);
            if (d.this.H != null) {
                d.this.H.removeMessages(5);
            }
            if (d.this.l == null || d.this.O) {
                return;
            }
            d.this.O = true;
            if (cVar != null) {
                cVar.f("errorCode: 3203 errorMessage: tpl temp resource download failed");
            }
            d.this.l.a(d.this.Q, cVar);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ com.smartdigimkt.x.e X;

        public e(com.smartdigimkt.x.e eVar) {
            this.X = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.x.e eVar = this.X;
            if (eVar == null || eVar.f() == null || this.X.f().size() <= 0) {
                return;
            }
            d.this.c(this.X.f());
        }
    }

    private void b() {
    }

    private void c() {
    }

    private void d() {
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.smartdigimkt.g1.a
    public void a(h hVar) {
    }

    @Override // com.smartdigimkt.g1.a
    public boolean isReady() {
        return b(false);
    }

    private void a(String str, com.smartdigimkt.x.d dVar, String str2) {
    }

    private String f() {
        return "";
    }

    private String j() {
        try {
            return y.b(com.smartdigimkt.h1.a.e1) ? com.smartdigimkt.h1.a.e1 : "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private void l() {
        try {
            if (y.b(this.b)) {
                com.smartdigimkt.h1.a.a(this.b, 0);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void m() {
        Handler handler = this.H;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
    }

    public void e(boolean z) {
        this.u = z;
    }

    public boolean g(boolean z) {
        if (z) {
            List<com.smartdigimkt.x.d> list = this.R;
            if (list == null || list.size() <= 0) {
                return false;
            }
            for (com.smartdigimkt.x.d dVar : this.R) {
                if (dVar != null) {
                    dVar.R(1);
                    if (dVar.U1() != null && !TextUtils.isEmpty(dVar.U1().f())) {
                        l.a().b(this.b + "_" + dVar.N1() + "_" + dVar.U1().f(), true);
                    }
                }
            }
            return true;
        }
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        for (com.smartdigimkt.x.d dVar2 : this.A) {
            if (dVar2 != null) {
                dVar2.R(1);
                if (dVar2.U1() != null && !TextUtils.isEmpty(dVar2.U1().f())) {
                    l.a().b(this.b + "_" + dVar2.N1() + "_" + dVar2.U1().f(), true);
                }
            }
        }
        return true;
    }

    public void h(boolean z) {
        if (z) {
            List<com.smartdigimkt.x.d> list = this.R;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (com.smartdigimkt.x.d dVar : this.R) {
                if (dVar != null) {
                    dVar.R(0);
                    if (dVar.U1() != null && !TextUtils.isEmpty(dVar.U1().f())) {
                        l.a().b(this.b + "_" + dVar.N1() + "_" + dVar.U1().f(), false);
                    }
                }
            }
            return;
        }
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        for (com.smartdigimkt.x.d dVar2 : this.A) {
            if (dVar2 != null) {
                dVar2.R(0);
                if (dVar2.U1() != null && !TextUtils.isEmpty(dVar2.U1().f())) {
                    l.a().b(this.b + "_" + dVar2.N1() + "_" + dVar2.U1().f(), false);
                }
            }
        }
    }

    public CopyOnWriteArrayList<com.smartdigimkt.x.d> i() {
        return this.A;
    }

    public String k() {
        return this.b;
    }

    public d(Context context, String str, String str2) {
        try {
            this.a = context.getApplicationContext();
            this.b = str2;
            this.c = str;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void e() {
        try {
            Map<String, Long> map = f.i;
            if (map == null || map.size() <= 0) {
                return;
            }
            f.i.clear();
        } catch (Exception e2) {
            if (com.smartdigimkt.b.b.a) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.smartdigimkt.g1.a
    public void a(String str, String str2) {
    }

    public void b(String str) {
        this.E = str;
    }

    public void c(String str) {
        this.v = str;
    }

    public void d(boolean z) {
        this.t = z;
    }

    public void f(boolean z) {
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList;
        if (z || (copyOnWriteArrayList = this.A) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        com.smartdigimkt.b3.a.a().a(this.b, this.A);
    }

    private void a(String str, String str2, List<com.smartdigimkt.x.d> list) {
    }

    public boolean b(boolean z) {
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return false;
        }
        return a(this.A, !TextUtils.isEmpty(r0.g0()), this.A.get(0).s1(), z);
    }

    public void c(com.smartdigimkt.x.e eVar) {
        try {
            this.z = eVar;
            this.z.y();
            com.smartdigimkt.x.e eVar2 = this.z;
            if (eVar2 != null && eVar2.f() != null) {
                this.z.f().size();
            }
            a(this.z);
            com.smartdigimkt.x.e eVar3 = this.z;
            if (eVar3 != null) {
                this.C = eVar3.y();
            }
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
            CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = this.A;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            List<com.smartdigimkt.x.d> list = this.Q;
            if (list != null) {
                list.clear();
            }
            this.K = false;
            this.L = false;
            synchronized (this.q) {
                try {
                    if (this.M) {
                        this.M = false;
                    }
                    this.O = false;
                    this.N = false;
                    a("exception after load success", 0);
                    l();
                } finally {
                }
            }
        }
    }

    private void a(String str, List<com.smartdigimkt.x.d> list) {
    }

    private void a(String str, List<com.smartdigimkt.x.d> list, List<com.smartdigimkt.x.d> list2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<com.smartdigimkt.x.d> list, boolean z) {
    }

    private boolean b(com.smartdigimkt.x.d dVar) {
        try {
            if (com.smartdigimkt.b3.a.a() != null) {
                return com.smartdigimkt.b3.a.a().a(dVar);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    @Override // com.smartdigimkt.g1.a
    public boolean a() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c A[Catch: all -> 0x000d, TryCatch #7 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x0009, B:9:0x0012, B:11:0x0018, B:13:0x0022, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x0044, B:21:0x0055, B:25:0x0060, B:27:0x006c, B:29:0x007a, B:56:0x0110, B:58:0x011f, B:60:0x0125, B:62:0x012b, B:69:0x013b, B:32:0x0083, B:35:0x008c, B:95:0x01a0, B:70:0x013c, B:72:0x0144, B:74:0x014a, B:76:0x0154, B:81:0x0169, B:82:0x016e, B:84:0x0178, B:86:0x017e, B:90:0x018d, B:91:0x0190, B:93:0x0198, B:94:0x019c, B:79:0x015f, B:96:0x01a4), top: B:108:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0198 A[Catch: all -> 0x000d, TryCatch #7 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x0009, B:9:0x0012, B:11:0x0018, B:13:0x0022, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x0044, B:21:0x0055, B:25:0x0060, B:27:0x006c, B:29:0x007a, B:56:0x0110, B:58:0x011f, B:60:0x0125, B:62:0x012b, B:69:0x013b, B:32:0x0083, B:35:0x008c, B:95:0x01a0, B:70:0x013c, B:72:0x0144, B:74:0x014a, B:76:0x0154, B:81:0x0169, B:82:0x016e, B:84:0x0178, B:86:0x017e, B:90:0x018d, B:91:0x0190, B:93:0x0198, B:94:0x019c, B:79:0x015f, B:96:0x01a4), top: B:108:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019c A[Catch: all -> 0x000d, TryCatch #7 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x0009, B:9:0x0012, B:11:0x0018, B:13:0x0022, B:15:0x002f, B:17:0x0039, B:18:0x003e, B:20:0x0044, B:21:0x0055, B:25:0x0060, B:27:0x006c, B:29:0x007a, B:56:0x0110, B:58:0x011f, B:60:0x0125, B:62:0x012b, B:69:0x013b, B:32:0x0083, B:35:0x008c, B:95:0x01a0, B:70:0x013c, B:72:0x0144, B:74:0x014a, B:76:0x0154, B:81:0x0169, B:82:0x016e, B:84:0x0178, B:86:0x017e, B:90:0x018d, B:91:0x0190, B:93:0x0198, B:94:0x019c, B:79:0x015f, B:96:0x01a4), top: B:108:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.concurrent.CopyOnWriteArrayList<com.smartdigimkt.x.d> b(com.smartdigimkt.x.e r9) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g1.d.b(com.smartdigimkt.x.e):java.util.concurrent.CopyOnWriteArrayList");
    }

    private int g() {
        try {
            int iA = y.b(this.b) ? com.smartdigimkt.h1.a.a(this.b) : 0;
            com.smartdigimkt.f3.d dVar = this.n;
            if (dVar != null) {
                if (iA <= dVar.D()) {
                    return iA;
                }
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    private String h() {
        return "";
    }

    public void a(int i) {
        this.s = i;
    }

    public String a(boolean z) {
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayListC;
        com.smartdigimkt.x.d dVar;
        if (z) {
            if (TextUtils.isEmpty(this.D) && (copyOnWriteArrayListC = com.smartdigimkt.c3.e.a().c(this.b)) != null && copyOnWriteArrayListC.size() > 0 && (dVar = copyOnWriteArrayListC.get(0)) != null) {
                this.D = dVar.N1();
            }
            return this.D;
        }
        return this.C;
    }

    public void a(com.smartdigimkt.f3.d dVar) {
        try {
            this.n = dVar;
            if (dVar == null || dVar.A() * 1000 == com.smartdigimkt.b0.a.u2) {
                return;
            }
            com.smartdigimkt.b0.a.u2 = this.n.A() * 1000;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public boolean a(List<com.smartdigimkt.x.d> list, boolean z, int i, boolean z2) {
        return a(list, z, i, false, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(List<com.smartdigimkt.x.d> list) {
        if (this.a == null || list == null || list.size() == 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            com.smartdigimkt.x.d dVar = list.get(i);
            if (dVar != null) {
                v.a(this.a, dVar.n());
            }
        }
    }

    public boolean a(List<com.smartdigimkt.x.d> list, boolean z, int i) {
        return a(list, z, i, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(List<com.smartdigimkt.x.d> list, boolean z, int i, boolean z2, boolean z3) {
        if (list != null && list.size() > 0) {
            com.smartdigimkt.x.d dVar = list.get(0);
            if (com.smartdigimkt.c3.e.a().a(94, this.b, this.u, list.size(), z, i, list, z2)) {
                if (z) {
                    if (dVar.H2()) {
                        return true;
                    }
                    if (dVar.V1() != null && dVar.V1().size() > 0) {
                        if (dVar.V1().contains(3)) {
                            return true;
                        }
                        if (dVar.g0().equals(dVar.B2()) && dVar.V1().contains(2)) {
                            return true;
                        }
                    }
                    if (l.a().a(this.b + "_" + dVar.N1() + "_" + dVar.g0())) {
                        return true;
                    }
                } else {
                    if (dVar != null && dVar.H2()) {
                        return true;
                    }
                    if ((dVar == null || dVar.V1() == null || dVar.V1().size() <= 0 || !dVar.V1().contains(1)) && dVar != null && dVar.U1() != null && !TextUtils.isEmpty(dVar.U1().f())) {
                        String str = this.b + "_" + dVar.N1() + "_" + dVar.U1().f();
                        if (z3) {
                            l.a().b(str, true);
                        }
                        if (l.a().a(str)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private boolean c(com.smartdigimkt.x.d dVar) {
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

    public void c(boolean z) {
        this.S = z;
    }

    public static boolean a(List<com.smartdigimkt.x.d> list, String str, boolean z, int i, boolean z2) {
        if (list != null && list.size() > 0) {
            com.smartdigimkt.x.d dVar = list.get(0);
            if (com.smartdigimkt.c3.e.a().a(94, str, false, list.size(), z, i, list, z2)) {
                if (z) {
                    if (dVar.H2()) {
                        return true;
                    }
                    if (dVar.V1() != null && dVar.V1().size() > 0) {
                        if (dVar.V1().contains(3)) {
                            return true;
                        }
                        if (dVar.g0().equals(dVar.B2()) && dVar.V1().contains(2)) {
                            return true;
                        }
                    }
                    if (l.a().a(str + "_" + dVar.N1() + "_" + dVar.g0())) {
                        return true;
                    }
                } else {
                    if (dVar != null && dVar.H2()) {
                        return true;
                    }
                    if ((dVar.V1() == null || dVar.V1().size() <= 0 || !dVar.V1().contains(1)) && dVar.U1() != null && !TextUtils.isEmpty(dVar.U1().f())) {
                        if (l.a().a(str + "_" + dVar.N1() + "_" + dVar.U1().f())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void a(Activity activity, h hVar, String str, String str2, int i, String str3, com.smartdigimkt.v6.a aVar) {
        try {
            this.k = hVar;
            if (this.a != null && !y.a(this.b)) {
                Context context = (activity == null || activity.isFinishing()) ? this.a : activity;
                Intent intent = new Intent(context, (Class<?>) ATRewardVideoActivity.class);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.putExtra(ATRewardVideoActivity.c1, this.b);
                intent.putExtra(com.smartdigimkt.b.b.z, this.c);
                intent.putExtra(ATRewardVideoActivity.e1, str);
                intent.putExtra(ATRewardVideoActivity.f1, i);
                intent.putExtra(ATRewardVideoActivity.g1, this.t);
                intent.putExtra(ATRewardVideoActivity.h1, this.u);
                intent.putExtra(ATRewardVideoActivity.n1, str3);
                intent.putExtra(ATRewardVideoActivity.o1, aVar);
                CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayListC = com.smartdigimkt.c3.e.a().c(this.b);
                boolean z = false;
                copyOnWriteArrayListC.get(0).N1();
                if (copyOnWriteArrayListC.size() > 0) {
                    copyOnWriteArrayListC.size();
                    com.smartdigimkt.x.d dVar = copyOnWriteArrayListC.get(0);
                    if (dVar != null) {
                        this.D = dVar.N1();
                    }
                    if (dVar != null && !TextUtils.isEmpty(dVar.g0())) {
                        z = true;
                    }
                    b();
                } else {
                    h hVar2 = this.k;
                    if (hVar2 != null) {
                        hVar2.onShowFail("load failed");
                        return;
                    }
                }
                intent.putExtra(ATRewardVideoActivity.f29281i1, z);
                if (this.t) {
                    intent.putExtra(ATRewardVideoActivity.k1, this.w);
                    intent.putExtra(ATRewardVideoActivity.f29282l1, this.x);
                    intent.putExtra(ATRewardVideoActivity.m1, this.y);
                }
                if (!TextUtils.isEmpty(str2)) {
                    intent.putExtra(ATRewardVideoActivity.d1, str2);
                }
                com.smartdigimkt.g1.e.a().a(this.c, this.b, this.n);
                try {
                    Activity activityC = com.smartdigimkt.k3.c.d().c();
                    if (activityC != null) {
                        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activityC, intent);
                        return;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                intent.addFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return;
            }
            h hVar3 = this.k;
            if (hVar3 != null) {
                hVar3.onShowFail("context or unitid is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            h hVar4 = this.k;
            if (hVar4 != null) {
                hVar4.onShowFail("show failed, exception is " + e2.getMessage());
            }
        }
    }

    public void b(List<com.smartdigimkt.x.d> list) {
        this.R = list;
    }

    public void a(com.smartdigimkt.x.e eVar, int i) {
        this.e = 1;
        this.g = i;
        this.h = true;
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = this.A;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        List<com.smartdigimkt.x.d> list = this.Q;
        if (list != null) {
            list.clear();
        }
        this.K = false;
        this.L = false;
        synchronized (this.q) {
            try {
                if (this.M) {
                    this.M = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.O = false;
        this.N = false;
        if (this.a == null) {
            a("Context is null", 0);
            return;
        }
        if (y.a(this.b)) {
            a("UnitId is null", 0);
            return;
        }
        if (this.n == null) {
            a("RewardUnitSetting is null", 0);
            return;
        }
        e();
        d();
        c();
        c(eVar);
    }

    private void a(int i, String str, int i2) {
        if (this.H != null) {
            if (TextUtils.isEmpty(str)) {
                str = "load fail exception";
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg1 = i;
            messageObtain.arg2 = i2;
            if (str.contains(g.A)) {
                this.H.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.H.sendMessage(messageObtain);
            }
        }
    }

    private void a(String str, int i) {
        if (this.H != null) {
            if (TextUtils.isEmpty(str)) {
                this.H.sendEmptyMessage(4);
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = str;
            messageObtain.arg2 = i;
            if (str.contains(g.A)) {
                this.H.sendMessageAtFrontOfQueue(messageObtain);
            } else {
                this.H.sendMessage(messageObtain);
            }
        }
    }

    @Override // com.smartdigimkt.g1.a
    public void a(com.smartdigimkt.g1.b bVar) {
        this.l = bVar;
    }

    public void a(Runnable runnable) {
        this.m = runnable;
    }

    private void a(com.smartdigimkt.x.e eVar) throws Throwable {
        this.z = eVar;
        a(b(eVar), true, false);
    }

    private void a(CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, boolean z, boolean z2) throws Throwable {
        this.z = this.z;
        this.z.f().size();
        this.Q = copyOnWriteArrayList;
        a(this.z, copyOnWriteArrayList);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            copyOnWriteArrayList.size();
            if (z) {
                m();
            }
            com.smartdigimkt.x.e eVar = this.z;
            if (eVar != null) {
                a(eVar.A());
            }
            a(copyOnWriteArrayList);
            if (copyOnWriteArrayList.size() > 0) {
                copyOnWriteArrayList.size();
                a(this.c, this.b, copyOnWriteArrayList);
            }
            com.smartdigimkt.x.d dVar = copyOnWriteArrayList.get(0);
            this.A = copyOnWriteArrayList;
            a(dVar);
            return;
        }
        if (TextUtils.isEmpty(this.P)) {
            this.P = U;
        }
        a(this.P.contains("INSTALL") ? com.smartdigimkt.y.b.u : com.smartdigimkt.y.b.d, this.P, 3);
    }

    private void a(com.smartdigimkt.x.d dVar) throws Throwable {
        boolean zIsEmpty = TextUtils.isEmpty(dVar.g0());
        boolean z = !zIsEmpty;
        int iS1 = dVar.s1();
        this.K = false;
        this.L = false;
        synchronized (this.q) {
            try {
                if (this.M) {
                    this.M = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.O = false;
        this.N = false;
        com.smartdigimkt.g1.c.b().a(this.a, z, iS1, this.u, this.t ? 287 : 94, this.c, this.b, dVar.N1(), this.A, new b(z, dVar, iS1), new c(z, dVar, iS1));
        if (zIsEmpty) {
            return;
        }
        com.smartdigimkt.g1.c.b().a(this.a, dVar, this.c, this.b, dVar.N1(), new C0756d(dVar, z, iS1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, List<com.smartdigimkt.x.d> list, List<com.smartdigimkt.x.d> list2, boolean z) {
        if (list2 != null && list2.size() > 0) {
            list2.size();
            for (com.smartdigimkt.x.d dVar : list2) {
                if (dVar.U1() != null && !TextUtils.isEmpty(dVar.U1().f())) {
                    com.smartdigimkt.a3.a.g(str + "_" + dVar.j() + "_" + dVar.N1() + "_" + dVar.U1().f());
                    com.smartdigimkt.a3.a.b(dVar.S(), dVar);
                }
            }
        }
        if (z) {
            a(str, list, list2);
        }
    }

    private void a(com.smartdigimkt.x.d dVar, String str, String str2, com.smartdigimkt.f3.d dVar2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strC = i.a().c(str);
            Message messageObtain = Message.obtain();
            messageObtain.what = 16;
            messageObtain.obj = new Object[]{dVar, strC, str2, dVar2, str};
            Handler handler = this.H;
            if (handler != null) {
                handler.sendMessage(messageObtain);
            }
        } catch (Exception unused) {
        }
    }

    private void a(com.smartdigimkt.x.e eVar, List<com.smartdigimkt.x.d> list) {
        com.smartdigimkt.l7.b.a().g(new e(eVar));
    }

    private void a(List<com.smartdigimkt.x.d> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.d += list.size();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        com.smartdigimkt.f3.d dVar = this.n;
        if (dVar == null || this.d > dVar.D()) {
            this.d = 0;
        }
        if (y.b(this.b)) {
            com.smartdigimkt.h1.a.a(this.b, this.d);
        }
    }

    private void a(String str) {
        if (y.b(str)) {
            com.smartdigimkt.h1.a.e1 = str;
        }
    }

    public void a(int i, int i2, int i3) {
        this.w = i;
        this.x = i2;
        this.y = i3;
    }
}
