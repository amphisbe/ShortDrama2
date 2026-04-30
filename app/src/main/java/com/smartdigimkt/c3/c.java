package com.smartdigimkt.c3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.smartdigimkt.g7.a;
import com.smartdigimkt.l0.b;
import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class c implements Serializable {
    public static final String O = "2000077";
    private static final long P = -510642107992871538L;
    protected static final String Q = "CampaignDownLoadTask";
    private static final int R = 1;
    private static final int S = 2000;
    private static final int T = 1;
    private static final int U = 2;
    private static final int V = 3;
    private static final int W = 4;
    private static final int X = 5;
    private static final String Y = "errorMsg";
    private static final int Z = 10010;
    private long B;
    private com.smartdigimkt.e3.c C;
    private com.smartdigimkt.e3.c D;
    private String H;
    private b.C0794b I;
    com.smartdigimkt.c3.b J;
    private int N;
    private boolean c;
    private int d;
    private String e;
    private String f;
    private Runnable g;
    private f j;
    private ExecutorService k;
    private p l;
    private Class m;
    private Object n;
    private Class o;
    private Object p;
    private com.smartdigimkt.x.d q;
    private String r;
    private Context t;
    private long u;
    private String v;
    private String y;
    private boolean a = false;
    private int b = 1;
    private volatile int h = 0;
    private CopyOnWriteArrayList<f> i = new CopyOnWriteArrayList<>();
    private boolean s = false;
    private long w = 0;
    private int x = 0;
    private boolean z = false;
    private boolean A = false;
    private int E = 100;
    private boolean F = false;
    private boolean G = false;
    private int K = 1;
    private f L = new a();
    private Handler M = new b(Looper.getMainLooper());

    public class a implements f {
        public a() {
        }

        @Override // com.smartdigimkt.c3.f
        public void a(long j, int i) {
            if (c.this.s) {
                return;
            }
            c.this.a(j, i);
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == c.Z) {
                Object obj = message.obj;
                if (obj != null) {
                    c.this.b((String) obj);
                    return;
                }
                return;
            }
            if (i == 1) {
                c cVar = c.this;
                cVar.a(cVar.w, c.this.h);
                return;
            }
            if (i == 2) {
                if (c.this.h != 2) {
                    c.this.h = 2;
                    c cVar2 = c.this;
                    cVar2.a(cVar2.w, c.this.h);
                    return;
                }
                return;
            }
            if (i == 3) {
                if (c.this.h == 4 || c.this.h == 2 || c.this.h == 5) {
                    return;
                }
                c.this.h = 4;
                c cVar3 = c.this;
                cVar3.a(cVar3.w, c.this.h);
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                c.this.x();
            } else {
                c.this.h = 5;
                c.this.a = false;
                c cVar4 = c.this;
                cVar4.a(cVar4.w, c.this.h);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.c3.c$c, reason: collision with other inner class name */
    public class C0717c extends a.b {
        @Override // com.smartdigimkt.g7.a.b
        public void a(a.C0762a c0762a) {
        }

        public C0717c() {
        }

        @Override // com.smartdigimkt.g7.a.b
        public boolean a(int i, long j, long j2) {
            if (c.this.u != j2) {
                c.this.u = j2;
            }
            c cVar = c.this;
            cVar.a(j, cVar.h);
            if (i >= c.this.E) {
                c.this.w();
                c.this.u();
                return true;
            }
            if (c.this.h != 2 && c.this.h != 4) {
                return false;
            }
            int i2 = c.this.h == 4 ? 3 : 2;
            Message messageObtain = Message.obtain();
            messageObtain.what = i2;
            c.this.M.sendMessage(messageObtain);
            return true;
        }

        @Override // com.smartdigimkt.g7.a.b
        public void a(String str, String str2) {
            c.this.c("errorCode:" + str + ",errorMsg:" + str2);
        }
    }

    private static void a(Context context, String str, String str2) {
    }

    private void p() {
        try {
            if (this.m == null || this.n == null) {
                int i = com.smartdigimkt.h1.a.W0;
                this.m = com.smartdigimkt.h1.a.class;
                this.n = com.smartdigimkt.h1.a.class.newInstance();
                this.m.getMethod("insertExcludeId", String.class, com.smartdigimkt.x.d.class).invoke(this.n, this.r, this.q);
            }
            if (this.o == null || this.p == null) {
                Class<?> cls = Class.forName("com.smartdigimkt.expressad.atnative.controller.NativeController");
                this.o = cls;
                this.p = cls.newInstance();
                this.o.getMethod("insertExcludeId", String.class, com.smartdigimkt.x.d.class).invoke(this.p, this.r, this.q);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void b() {
    }

    public void u() {
        b(false);
    }

    public void v() {
        c(false);
        o();
        if (this.J != null) {
            this.h = 1;
            this.s = true;
            this.J.a();
        }
    }

    private void n() {
        try {
            if (!TextUtils.isEmpty(this.v) && this.b != 3) {
                c(true);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private void s() {
        if (this.F) {
            return;
        }
        this.F = true;
        com.smartdigimkt.e3.c cVar = this.C;
        if (cVar != null) {
            cVar.a(this.v);
        }
        com.smartdigimkt.e3.c cVar2 = this.D;
        if (cVar2 != null) {
            cVar2.a(this.v);
        }
    }

    public com.smartdigimkt.x.d c() {
        return this.q;
    }

    public String d() {
        return this.v;
    }

    public void e(int i) {
        this.K = i;
    }

    public boolean f() {
        return this.s;
    }

    public String g() {
        return this.e;
    }

    public int h() {
        return this.h;
    }

    public f i() {
        return this.L;
    }

    public String j() {
        return this.y;
    }

    public long k() {
        return this.u;
    }

    public long l() {
        return this.w;
    }

    public long m() {
        return this.B;
    }

    public void o() {
        if (this.J == null) {
            com.smartdigimkt.c3.b bVar = new com.smartdigimkt.c3.b(this.v, this.E, this.K);
            this.J = bVar;
            bVar.a(new C0717c());
        }
    }

    public boolean q() {
        return this.G;
    }

    public boolean r() {
        return this.A;
    }

    public void t() {
        if (this.i != null) {
            this.i = null;
        }
    }

    public void x() {
        if (TextUtils.isEmpty(this.v)) {
            return;
        }
        if (this.h == 5) {
            s();
            return;
        }
        if (this.b == 3) {
            w();
            return;
        }
        if (this.E == 0) {
            w();
            return;
        }
        c(false);
        o();
        if (this.J != null) {
            this.h = 1;
            this.s = true;
            this.J.b();
        }
    }

    public c(Context context, com.smartdigimkt.x.d dVar, ExecutorService executorService, String str) {
        this.c = false;
        if (context == null && dVar == null) {
            return;
        }
        this.B = System.currentTimeMillis();
        this.t = com.smartdigimkt.u.a.f().d();
        this.q = dVar;
        this.r = str;
        this.k = executorService;
        if (dVar != null) {
            this.v = dVar.u2();
        }
        this.H = com.smartdigimkt.v0.p.e(this.v);
        this.y = com.smartdigimkt.c3.a.a().a(this.v);
        this.c = false;
        n();
    }

    private void c(boolean z) {
        com.smartdigimkt.p6.o oVarB;
        this.y = com.smartdigimkt.c3.a.a().a(this.v);
        File file = new File(this.y);
        if (file.length() > 0) {
            this.w = file.length();
        } else {
            this.w = 0L;
        }
        if (this.u != 0 || (oVarB = com.smartdigimkt.p6.p.c().b(this.v)) == null) {
            return;
        }
        this.u = oVarB.d();
    }

    public void d(boolean z) {
        if (!z) {
            this.c = false;
        }
        this.G = z;
    }

    public void e(boolean z) {
        this.A = z;
    }

    public void f(String str) {
        p();
        this.h = 4;
    }

    public void w() {
        Message messageObtain = Message.obtain();
        this.h = 5;
        messageObtain.what = 4;
        this.M.sendMessage(messageObtain);
    }

    public void b(int i) {
        this.b = i;
    }

    public void e(String str) {
        com.smartdigimkt.e3.c cVar = this.C;
        if (cVar != null) {
            cVar.a(str, this.v);
        }
        com.smartdigimkt.e3.c cVar2 = this.D;
        if (cVar2 != null) {
            cVar2.a(str, this.v);
        }
        this.h = 4;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        this.M.sendMessage(messageObtain);
    }

    public void b(com.smartdigimkt.e3.c cVar) {
        this.D = cVar;
    }

    public void d(int i) {
        this.E = i;
    }

    public void b(f fVar) {
        this.j = fVar;
    }

    public void d(String str) {
        this.e = str;
    }

    public void b(boolean z) {
        if (z) {
            if (this.c) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = Z;
            messageObtain.obj = a(z);
            this.M.sendMessage(messageObtain);
            this.c = true;
            return;
        }
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = Z;
        messageObtain2.obj = a(z);
        this.M.sendMessage(messageObtain2);
    }

    public void a(int i) {
        this.d = i;
    }

    public double a(double d, double d2, int i) throws IllegalAccessException {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(d2)), i, 4).doubleValue();
        }
        throw new IllegalAccessException("Accuracy cannot be less than 0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        this.x++;
        try {
            Context context = this.t;
            if (context != null) {
                Object systemService = context.getSystemService("connectivity");
                ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                if (connectivityManager != null && connectivityManager.getActiveNetworkInfo() != null) {
                    if (!connectivityManager.getActiveNetworkInfo().isAvailable()) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.x <= 1) {
            this.M.sendEmptyMessageDelayed(5, 2000L);
        } else {
            p();
            e(str);
        }
    }

    public String e() {
        if (this.b == 3) {
            return "";
        }
        File file = new File(this.y);
        try {
            if (file.length() > 0) {
                if (file.canRead()) {
                    return file.length() > 0 ? "" : "file length is 0 ";
                }
                return "file can not read ";
            }
            return "file is not exist ";
        } catch (Throwable th) {
            String message = th.getMessage();
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
            }
            return message;
        }
    }

    public void a(int i, int i2) {
        this.h = i;
    }

    public void a(com.smartdigimkt.x.d dVar) {
        this.q = dVar;
    }

    public void a(com.smartdigimkt.e3.c cVar) {
        this.C = cVar;
    }

    public void a(f fVar) {
        CopyOnWriteArrayList<f> copyOnWriteArrayList = this.i;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, int i) {
        this.w = j;
        p pVar = this.l;
        if (pVar != null) {
            pVar.a(j, i);
        }
        int i2 = this.E;
        if (100 * j >= ((long) i2) * this.u && !this.F && i != 4) {
            if (i2 == 100 && i != 5) {
                this.h = 5;
                return;
            }
            s();
        }
        if (this.s) {
            CopyOnWriteArrayList<f> copyOnWriteArrayList = this.i;
            if (copyOnWriteArrayList != null) {
                for (f fVar : copyOnWriteArrayList) {
                    if (fVar != null) {
                        fVar.a(j, i);
                    }
                }
            }
            if (this.j != null) {
                if (this.h == 5 || this.h == 4 || this.h == 2 || this.h == 6) {
                    this.j.a(j, i);
                    this.j = null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        a(com.smartdigimkt.u.a.f().d(), str, this.r);
    }

    public void c(int i) {
        this.N = i;
    }

    private String a(boolean z) {
        if (this.q != null && !TextUtils.isEmpty(this.r) && !TextUtils.isEmpty(this.q.N1()) && !TextUtils.isEmpty(this.q.u2())) {
            StringBuilder sb = new StringBuilder();
            sb.append("key=");
            sb.append(O);
            sb.append("&");
            sb.append("unit_id=");
            sb.append(this.r);
            sb.append("&");
            sb.append("request_id=");
            sb.append(this.q.N1());
            sb.append("&");
            sb.append("request_id_notice=");
            sb.append(this.q.O1());
            sb.append("&");
            sb.append("package_name=");
            sb.append(com.smartdigimkt.u.a.f().g());
            sb.append("&");
            sb.append("app_id=");
            sb.append(com.smartdigimkt.u.a.f().a());
            sb.append("&");
            sb.append("video_url=");
            sb.append(URLEncoder.encode(this.q.u2()));
            sb.append("&");
            sb.append("process_size=");
            sb.append(z ? this.u : this.w);
            sb.append("&");
            sb.append("file_size=");
            sb.append(this.u);
            sb.append("&");
            sb.append("ready_rate=");
            sb.append(this.E);
            sb.append("&");
            sb.append("cd_rate=");
            sb.append(this.d);
            sb.append("&");
            sb.append("cid=");
            sb.append(this.q.j());
            sb.append("&");
            sb.append("type=");
            sb.append(this.h);
            return sb.toString();
        }
        return "";
    }
}
