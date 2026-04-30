package com.smartdigimkt.t1;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.expressad.splash.view.ATSplashView;
import com.smartdigimkt.q1.b;
import com.smartdigimkt.t1.g;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.v0.v;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e {
    private static String C = "SplashLoadManager";
    private static final int D = 1;
    private static final int E = 2;
    private static final int F = 3;
    com.smartdigimkt.x.d B;
    private String a;
    private String b;
    private long c;
    private long d;
    private com.smartdigimkt.u1.b e;
    private ATSplashView g;
    private com.smartdigimkt.n1.c h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private String m;
    private int n;
    private boolean o;
    private volatile boolean p;
    private com.smartdigimkt.e3.c q;
    private i.e r;
    private String s;
    private int t;
    private int v;
    private List<com.smartdigimkt.x.d> w;
    private String u = "";
    private String x = "";
    private Handler y = new a(Looper.getMainLooper());
    private Runnable z = new b();
    boolean A = false;
    private Context f = com.smartdigimkt.m6.b.p().k();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Object obj = message.obj;
                        if (obj instanceof com.smartdigimkt.x.d) {
                            e eVar = e.this;
                            eVar.h((com.smartdigimkt.x.d) obj, eVar.n);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Object obj2 = message.obj;
                try {
                    if (obj2 instanceof Bundle) {
                        int i3 = ((Bundle) obj2).getInt("type");
                        String string = ((Bundle) obj2).getString("msg");
                        com.smartdigimkt.x.d dVar = (com.smartdigimkt.x.d) ((Bundle) obj2).getSerializable("campaignex");
                        if (i3 == 1) {
                            i = com.smartdigimkt.y.b.e;
                        } else if (i3 == 2) {
                            i = com.smartdigimkt.y.b.g;
                        } else {
                            i = com.smartdigimkt.y.b.A;
                        }
                        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(i);
                        cVar.f(string);
                        e eVar2 = e.this;
                        eVar2.a(cVar, eVar2.m, e.this.n, dVar);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    com.smartdigimkt.y.c cVar2 = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.x);
                    cVar2.a((Throwable) e);
                    e eVar3 = e.this;
                    eVar3.a(cVar2, eVar3.m, e.this.n, (com.smartdigimkt.x.d) null);
                    return;
                }
            }
            Object obj3 = message.obj;
            int i4 = message.arg1;
            if (obj3 instanceof com.smartdigimkt.x.d) {
                com.smartdigimkt.x.d dVar2 = (com.smartdigimkt.x.d) obj3;
                e.this.a(i.a().c(dVar2.U()), dVar2, i4);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.k);
            e eVar = e.this;
            eVar.a(cVar, eVar.m, e.this.n, (com.smartdigimkt.x.d) null);
        }
    }

    public class c implements com.smartdigimkt.v1.a {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public c(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.v1.a
        public void a() {
            if (this.a.H2() && e.this.g != null) {
                e.this.g.setImageReady(true);
                e.this.f(this.a, this.b);
            }
            e.this.h(this.a, this.b);
        }

        @Override // com.smartdigimkt.v1.a
        public void b() {
            if (!this.a.H2() || e.this.g == null) {
                return;
            }
            e.this.g.setImageReady(false);
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.A);
            e eVar = e.this;
            eVar.a(cVar, eVar.m, this.b, this.a);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ com.smartdigimkt.x.d X;
        final /* synthetic */ int Y;

        public class a implements Runnable {
            final /* synthetic */ File X;

            public a(File file) {
                this.X = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                String str = "file:////" + this.X.getAbsolutePath();
                d dVar = d.this;
                eVar.a(str, dVar.X, dVar.Y);
            }
        }

        public d(com.smartdigimkt.x.d dVar, int i) {
            this.X = dVar;
            this.Y = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00f4 A[Catch: Exception -> 0x00f8, TryCatch #5 {Exception -> 0x00f8, blocks: (B:48:0x00f4, B:49:0x00f7, B:34:0x00ab, B:36:0x00b0, B:38:0x00b6, B:40:0x00bc, B:42:0x00c2, B:43:0x00d8), top: B:58:0x0004 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.t1.e.d.run():void");
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.t1.e$e, reason: collision with other inner class name */
    public class C0884e implements i.e {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public C0884e(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.g);
            e eVar = e.this;
            eVar.a(cVar, eVar.m, this.b, this.a);
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            e.this.y.sendMessage(messageObtain);
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.a;
            messageObtain.arg1 = this.b;
            e.this.y.sendMessage(messageObtain);
        }
    }

    public class f implements com.smartdigimkt.s1.a {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        @Override // com.smartdigimkt.s1.a
        public void a(View view) {
            if (e.this.g != null) {
                e.this.g.setDynamicView(true);
                e.this.g.setSplashNativeView(view);
                e.this.h(this.a, this.b);
            }
        }

        public f(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.s1.a
        public void a(String str) {
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.H);
            cVar.f(str);
            e eVar = e.this;
            eVar.a(cVar, eVar.m, this.b, this.a);
        }
    }

    public class g implements g.c {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        @Override // com.smartdigimkt.t1.g.c
        public void a() {
            if (this.a.I2()) {
                return;
            }
            e.this.g(this.a, this.b);
        }

        public g(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.t1.g.c
        public void a(String str) {
            e.this.a(str, this.b, this.a);
        }

        @Override // com.smartdigimkt.t1.g.c
        public void a(int i) {
            if (i == 1) {
                e.this.g(this.a, this.b);
            } else {
                e.this.a("readyState 2", this.b, this.a);
            }
        }
    }

    public class h implements com.smartdigimkt.e3.c {
        final /* synthetic */ com.smartdigimkt.x.d a;

        @Override // com.smartdigimkt.e3.c
        public void a(String str) {
            e.this.g.setVideoReady(true);
            String unused = e.C;
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.a;
            messageObtain.what = 3;
            e.this.y.sendMessage(messageObtain);
        }

        public h(com.smartdigimkt.x.d dVar) {
            this.a = dVar;
        }

        @Override // com.smartdigimkt.e3.c
        public void a(String str, String str2) {
            e.this.g.setVideoReady(false);
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.e);
            cVar.f(str);
            e eVar = e.this;
            eVar.a(cVar, eVar.m, e.this.n, this.a);
            String unused = e.C;
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            e.this.y.sendMessage(messageObtain);
        }
    }

    private void a(Context context, String str, int i) {
    }

    private void i() {
        this.t = 0;
    }

    public com.smartdigimkt.x.d e() {
        return this.B;
    }

    public String f() {
        return this.u;
    }

    public boolean g() {
        return this.i;
    }

    public void h() {
        if (this.e != null) {
            this.e = null;
        }
        if (this.q != null) {
            this.q = null;
        }
        if (this.r != null) {
            this.r = null;
        }
    }

    private void a(com.smartdigimkt.x.d dVar) {
    }

    private void e(com.smartdigimkt.x.d dVar, int i) {
        if (dVar.H2()) {
            return;
        }
        this.r = new C0884e(dVar, i);
        com.smartdigimkt.q0.e eVar = new com.smartdigimkt.q0.e();
        eVar.a(com.smartdigimkt.b0.a.Z0);
        eVar.b(2);
        eVar.a(dVar);
        eVar.c(dVar.O() != null ? dVar.O().a : 0);
        i.a().b(dVar.U(), (i.b) this.r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(com.smartdigimkt.x.d dVar, int i) {
        if (dVar.H2()) {
            b.a aVar = new b.a();
            aVar.c(this.a).b(this.b).a(this.i).a(dVar).c(this.j).f(this.v);
            try {
                if (!TextUtils.isEmpty(dVar.U())) {
                    Uri uri = Uri.parse(dVar.U());
                    String queryParameter = uri.getQueryParameter("hdbtn");
                    String queryParameter2 = uri.getQueryParameter("alecfc");
                    String queryParameter3 = uri.getQueryParameter("hdinfo");
                    String queryParameter4 = uri.getQueryParameter("shake_show");
                    String queryParameter5 = uri.getQueryParameter("shake_strength");
                    String queryParameter6 = uri.getQueryParameter("shake_time");
                    String queryParameter7 = uri.getQueryParameter("n_logo");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        aVar.b(Integer.parseInt(queryParameter));
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        aVar.e(Integer.parseInt(queryParameter2));
                    }
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        aVar.a(Integer.parseInt(queryParameter3));
                    }
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        aVar.g(Integer.parseInt(queryParameter4));
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        aVar.h(Integer.parseInt(queryParameter5));
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        aVar.i(Integer.parseInt(queryParameter6));
                    }
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        aVar.d(Integer.parseInt(queryParameter7) == 0 ? 0 : 1);
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            com.smartdigimkt.t1.c.a().a(this.g, aVar.a(), new f(dVar, i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(com.smartdigimkt.x.d dVar, int i) {
        if (this.g.isH5Ready()) {
            return;
        }
        this.g.setH5Ready(true);
        h(dVar, i);
    }

    private void i(com.smartdigimkt.x.d dVar, int i) {
        ATSplashView aTSplashView = this.g;
        if (aTSplashView != null) {
            aTSplashView.setDynamicView(false);
        }
        if (dVar.H2()) {
            c(dVar, i);
        } else {
            ATSplashView aTSplashView2 = this.g;
            if (aTSplashView2 != null) {
                aTSplashView2.setSplashWebview();
            }
        }
        if (com.smartdigimkt.t1.d.a(this.g, dVar)) {
            h(dVar, i);
        } else {
            a(dVar, i);
        }
    }

    private void j() {
        try {
            int i = this.t + 1;
            this.t = i;
            com.smartdigimkt.n1.c cVar = this.h;
            if (cVar != null && i <= cVar.A()) {
                return;
            }
            this.t = 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String d() {
        return l.a(this.w);
    }

    public e(String str, String str2, long j) {
        this.b = str;
        this.a = str2;
        this.d = j;
    }

    private void a(String str, int i, String str2) {
    }

    private void d(com.smartdigimkt.x.d dVar, int i) {
        com.smartdigimkt.l7.b.a().g(new d(dVar, i));
    }

    public void b(int i) {
        this.v = i;
    }

    public int c() {
        return this.j;
    }

    private void c(com.smartdigimkt.x.d dVar, int i) {
        com.smartdigimkt.t1.d.a(this.g, dVar, new c(dVar, i));
    }

    public void b(boolean z) {
        this.A = z;
    }

    private void b() {
        this.y.removeCallbacks(this.z);
    }

    private void b(com.smartdigimkt.x.d dVar, int i) {
        this.q = new h(dVar);
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(dVar);
        com.smartdigimkt.c3.e.a().a(this.f, this.a, copyOnWriteArrayList, com.smartdigimkt.b0.a.Z0, this.q);
        if (!com.smartdigimkt.c3.e.a().b(com.smartdigimkt.b0.a.Z0, this.a, dVar.D2())) {
            com.smartdigimkt.c3.e.a().f(this.a);
        } else {
            this.g.setVideoReady(true);
            h(dVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(com.smartdigimkt.x.d dVar, int i) {
        if (!com.smartdigimkt.t1.d.a(this.g, dVar) || this.p) {
            return;
        }
        b();
        this.B = dVar;
        this.p = true;
        com.smartdigimkt.u1.b bVar = this.e;
        if (bVar != null) {
            bVar.a(dVar, i);
        }
    }

    public void a(com.smartdigimkt.n1.c cVar) {
        this.h = cVar;
    }

    public void a(ATSplashView aTSplashView) {
        this.g = aTSplashView;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void a(int i) {
        this.j = i;
    }

    public void a(int i, int i2) {
        this.l = i;
        this.k = i2;
    }

    public void a(com.smartdigimkt.x.e eVar, int i) {
        this.p = false;
        this.m = "";
        this.n = i;
        a(eVar, i, this.a, "");
    }

    private void a(long j) {
        this.y.postDelayed(this.z, j);
    }

    private void a(com.smartdigimkt.x.e eVar, int i, String str, String str2) {
        com.smartdigimkt.y.c cVar;
        List<com.smartdigimkt.x.d> listA = a(eVar);
        if (listA != null && listA.size() > 0) {
            j();
            listA.size();
            com.smartdigimkt.x.d dVar = listA.get(0);
            if (TextUtils.isEmpty(dVar.U()) && (TextUtils.isEmpty(dVar.Q()) || !dVar.Q().contains("<MBTPLMARK>"))) {
                dVar.h(false);
                dVar.k(true);
            } else {
                dVar.h(true);
                dVar.k(false);
            }
            i(dVar, i);
            return;
        }
        if (this.x.contains("INSTALLED")) {
            cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.u, com.smartdigimkt.g1.d.U);
        } else {
            cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.d);
        }
        a(cVar, str2, i, (eVar == null || eVar.f() == null || eVar.f().size() == 0) ? null : eVar.f().get(0));
    }

    private List<com.smartdigimkt.x.d> a(com.smartdigimkt.x.e eVar) {
        if (eVar == null || eVar.f() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.x.d dVar = eVar.f().get(0);
        dVar.G(this.a);
        a(dVar);
        this.s = eVar.A();
        if (dVar.w1() != 99 && (!TextUtils.isEmpty(dVar.U()) || !TextUtils.isEmpty(dVar.Q()))) {
            if (v.b(dVar)) {
                dVar.h0(v.a(this.f, dVar.n()) ? 1 : 2);
            }
            if (l.a(this.f, dVar)) {
                arrayList.add(dVar);
                return arrayList;
            }
            this.x = com.smartdigimkt.g1.d.U;
        }
        return arrayList;
    }

    public void a(com.smartdigimkt.u1.b bVar) {
        this.e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.y.c cVar, String str, int i, com.smartdigimkt.x.d dVar) {
        if (this.o) {
            this.o = false;
        } else {
            a(cVar, i, dVar);
        }
    }

    private void a(com.smartdigimkt.y.c cVar, int i, com.smartdigimkt.x.d dVar) {
        if (this.p) {
            return;
        }
        b();
        this.p = true;
        if (cVar != null) {
            cVar.a(dVar);
        }
        com.smartdigimkt.u1.b bVar = this.e;
        if (bVar != null) {
            bVar.a(cVar, i);
        }
    }

    private void a(com.smartdigimkt.x.d dVar, int i) {
        this.g.clearResState();
        if (!TextUtils.isEmpty(dVar.U())) {
            e(dVar, i);
        }
        if (dVar.H2()) {
            return;
        }
        if (!TextUtils.isEmpty(dVar.Q())) {
            d(dVar, i);
        }
        if (!TextUtils.isEmpty(dVar.u2())) {
            b(dVar, i);
        }
        if (TextUtils.isEmpty(dVar.k())) {
            return;
        }
        c(dVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.smartdigimkt.x.d dVar, int i) {
        g.d dVar2 = new g.d();
        dVar2.c(this.a);
        dVar2.b(this.b);
        dVar2.a(dVar);
        dVar2.a(str);
        dVar2.a(this.i);
        dVar2.a(this.j);
        dVar2.b(this.A);
        com.smartdigimkt.t1.g.a().a(this.g, dVar2, new g(dVar, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i, com.smartdigimkt.x.d dVar) {
        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.j);
        cVar.f(str);
        a(cVar, this.m, i, dVar);
    }
}
