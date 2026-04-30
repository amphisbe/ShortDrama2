package com.smartdigimkt.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.smartdigimkt.expressad.advanced.view.ATNativeAdvancedView;
import com.smartdigimkt.expressad.advanced.view.ATNativeAdvancedWebview;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v0.z;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class b {
    private static final int A = 1;
    private static final int B = 2;
    private static final int C = 3;
    private static final int D = 4;
    private static final int E = 5;
    private static String z = "NativeAdvancedLoadManager";
    private String a;
    private String b;
    private long c;
    private com.smartdigimkt.f.b d;
    private ATNativeAdvancedView f;
    private com.smartdigimkt.n1.c g;
    private List<com.smartdigimkt.x.d> h;
    private com.smartdigimkt.x.d i;
    private int j;
    private int k;
    private int l;
    private int m;
    private String n;
    private int o;
    private boolean p;
    private volatile boolean q;
    private com.smartdigimkt.e3.c r;
    private i.e s;
    private i.e t;
    private String u;
    private int v;
    private String w = "";
    private Handler x = new HandlerC0730b(Looper.getMainLooper());
    private Runnable y = new c();
    private Context e = com.smartdigimkt.m6.b.p().k();

    public class a implements com.smartdigimkt.e3.c {
        final /* synthetic */ com.smartdigimkt.x.d a;

        @Override // com.smartdigimkt.e3.c
        public void a(String str) {
            String unused = b.z;
            Message messageObtain = Message.obtain();
            messageObtain.obj = this.a;
            messageObtain.what = 5;
            b.this.x.sendMessage(messageObtain);
        }

        public a(com.smartdigimkt.x.d dVar) {
            this.a = dVar;
        }

        @Override // com.smartdigimkt.e3.c
        public void a(String str, String str2) {
            String unused = b.z;
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 1);
            messageObtain.obj = bundle;
            messageObtain.what = 2;
            b.this.x.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.e.b$b, reason: collision with other inner class name */
    public class HandlerC0730b extends Handler {
        public HandlerC0730b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i;
            Object obj;
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5 && (obj = message.obj) != null && (obj instanceof com.smartdigimkt.x.d)) {
                                if (b.this.f != null) {
                                    b.this.f.setVideoReady(true);
                                }
                                b bVar = b.this;
                                bVar.i((com.smartdigimkt.x.d) obj, bVar.o);
                                return;
                            }
                            return;
                        }
                        Object obj2 = message.obj;
                        if (obj2 != null && (obj2 instanceof com.smartdigimkt.x.d)) {
                            if (b.this.f != null) {
                                b.this.f.setEndCardReady(true);
                            }
                            b bVar2 = b.this;
                            bVar2.i((com.smartdigimkt.x.d) obj2, bVar2.o);
                            return;
                        }
                        return;
                    }
                    Object obj3 = message.obj;
                    if (obj3 != null && (obj3 instanceof com.smartdigimkt.x.d)) {
                        b bVar3 = b.this;
                        bVar3.i((com.smartdigimkt.x.d) obj3, bVar3.o);
                        return;
                    }
                    return;
                }
                Object obj4 = message.obj;
                try {
                    if (obj4 instanceof Bundle) {
                        int i3 = ((Bundle) obj4).getInt("type");
                        if (i3 == 1) {
                            i = com.smartdigimkt.y.b.e;
                        } else if (i3 == 2) {
                            i = com.smartdigimkt.y.b.h;
                        } else if (i3 == 3) {
                            i = com.smartdigimkt.y.b.g;
                        } else {
                            i = com.smartdigimkt.y.b.x;
                        }
                        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(i);
                        String string = ((Bundle) obj4).getString("msg");
                        com.smartdigimkt.x.d dVar = (com.smartdigimkt.x.d) ((Bundle) obj4).getSerializable("campaignex");
                        cVar.f(string);
                        cVar.a(dVar);
                        b bVar4 = b.this;
                        bVar4.a(cVar, bVar4.n, b.this.o, dVar);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    com.smartdigimkt.y.c cVar2 = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.a);
                    cVar2.a((Throwable) e);
                    b bVar5 = b.this;
                    bVar5.a(cVar2, bVar5.n, b.this.o, (com.smartdigimkt.x.d) null);
                    return;
                }
            }
            Object obj5 = message.obj;
            int i4 = message.arg1;
            if (obj5 != null && (obj5 instanceof com.smartdigimkt.x.d)) {
                com.smartdigimkt.x.d dVar2 = (com.smartdigimkt.x.d) obj5;
                b.this.a(com.smartdigimkt.c3.i.a().c(dVar2.U()), dVar2, i4);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.k);
            b bVar = b.this;
            bVar.a(cVar, bVar.n, b.this.o, (com.smartdigimkt.x.d) null);
        }
    }

    public class d implements com.smartdigimkt.f0.c {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                b.this.i(dVar.a, dVar.b);
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.e.b$d$b, reason: collision with other inner class name */
        public class RunnableC0731b implements Runnable {
            public RunnableC0731b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                b.this.i(dVar.a, dVar.b);
            }
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            String unused = b.z;
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }

        public d(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            String unused = b.z;
            if (b.this.x != null) {
                b.this.x.post(new RunnableC0731b());
            }
        }
    }

    public class e implements i.e {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public e(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            String unused = b.z;
            if (b.this.x != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = this.a;
                messageObtain.arg1 = this.b;
                b.this.x.sendMessage(messageObtain);
            }
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            String unused = b.z;
            if (b.this.f != null) {
                b.this.f.setEndCardReady(false);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 2);
            messageObtain.obj = bundle;
            b.this.x.sendMessage(messageObtain);
        }
    }

    public class f implements com.smartdigimkt.f0.c {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                b.this.i(fVar.a, fVar.b);
            }
        }

        /* JADX INFO: renamed from: com.smartdigimkt.e.b$f$b, reason: collision with other inner class name */
        public class RunnableC0732b implements Runnable {
            public RunnableC0732b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                b.this.i(fVar.a, fVar.b);
            }
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            String unused = b.z;
            if (b.this.x != null) {
                b.this.x.post(new a());
            }
        }

        public f(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            String unused = b.z;
            if (b.this.x != null) {
                b.this.x.post(new RunnableC0732b());
            }
        }
    }

    public class g implements Runnable {
        final /* synthetic */ com.smartdigimkt.x.d X;
        final /* synthetic */ int Y;

        public class a implements Runnable {
            final /* synthetic */ File X;

            public a(File file) {
                this.X = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                String str = "file:////" + this.X.getAbsolutePath();
                g gVar = g.this;
                bVar.a(str, gVar.X, gVar.Y);
            }
        }

        public g(com.smartdigimkt.x.d dVar, int i) {
            this.X = dVar;
            this.Y = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00fa A[Catch: Exception -> 0x00fe, TryCatch #1 {Exception -> 0x00fe, blocks: (B:48:0x00fa, B:49:0x00fd, B:34:0x00ab, B:36:0x00b0, B:38:0x00b6, B:40:0x00bc, B:42:0x00c2, B:43:0x00db), top: B:54:0x0004 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.e.b.g.run():void");
        }
    }

    public class h implements i.e {
        final /* synthetic */ com.smartdigimkt.x.d a;
        final /* synthetic */ int b;

        public h(com.smartdigimkt.x.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            String unused = b.z;
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.a;
            messageObtain.arg1 = this.b;
            b.this.x.sendMessage(messageObtain);
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            String unused = b.z;
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("campaignex", this.a);
            bundle.putString("msg", str);
            bundle.putInt("type", 3);
            messageObtain.obj = bundle;
            b.this.x.sendMessage(messageObtain);
        }
    }

    public class i extends com.smartdigimkt.k.b {
        final /* synthetic */ com.smartdigimkt.x.d b;
        final /* synthetic */ int c;

        public i(com.smartdigimkt.x.d dVar, int i) {
            this.b = dVar;
            this.c = i;
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!this.b.I2()) {
                b.this.f.setH5Ready(true);
                com.smartdigimkt.c.a.a(this.b.N1(), true);
                b.this.h(this.b, this.c);
            }
            NativeAdvancedJsUtils.fireOnJSBridgeConnected(webView);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            b.this.a(this.b, str, this.c);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            sslError.getPrimaryError();
            b.this.a(this.b, "onReceivedSslError:" + sslError.getUrl(), this.c);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            if (i != 1) {
                b.this.a(this.b, "readyState 2", this.c);
                return;
            }
            b.this.f.setH5Ready(true);
            com.smartdigimkt.c.a.a(this.b.N1(), true);
            b.this.h(this.b, this.c);
        }
    }

    public class j implements Runnable {
        final /* synthetic */ ATNativeAdvancedWebview X;
        final /* synthetic */ String Y;

        public j(ATNativeAdvancedWebview aTNativeAdvancedWebview, String str) {
            this.X = aTNativeAdvancedWebview;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.X.loadUrl(z.d(this.Y));
        }
    }

    private void a(com.smartdigimkt.x.d dVar) {
    }

    private void b(com.smartdigimkt.x.d dVar, String str, int i2) {
    }

    private void h() {
        this.v = 0;
    }

    private void i() {
        try {
            int i2 = this.v + 1;
            this.v = i2;
            com.smartdigimkt.n1.c cVar = this.g;
            if (cVar != null && i2 <= cVar.A()) {
                return;
            }
            this.v = 0;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public com.smartdigimkt.x.d e() {
        return this.i;
    }

    public String f() {
        return this.w;
    }

    public void g() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.r != null) {
            this.r = null;
        }
        if (this.s != null) {
            this.s = null;
        }
    }

    private void e(com.smartdigimkt.x.d dVar, int i2) {
        ATNativeAdvancedView aTNativeAdvancedView = this.f;
        if (aTNativeAdvancedView != null) {
            aTNativeAdvancedView.clearResState();
        }
        if (!TextUtils.isEmpty(dVar.U())) {
            dVar.U();
            g(dVar, i2);
        }
        if (!TextUtils.isEmpty(dVar.Q())) {
            dVar.Q();
            d(dVar, i2);
        }
        if (!TextUtils.isEmpty(dVar.u2())) {
            dVar.u2();
            f(dVar, i2);
        }
        if (!TextUtils.isEmpty(dVar.k())) {
            dVar.k();
            c(dVar, i2);
        }
        if (!TextUtils.isEmpty(dVar.B2())) {
            dVar.B2();
            a(dVar, i2);
        }
        if (TextUtils.isEmpty(dVar.F0())) {
            return;
        }
        dVar.F0();
        b(dVar, i2);
    }

    private void f(com.smartdigimkt.x.d dVar, int i2) {
        this.r = new a(dVar);
        CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(dVar);
        com.smartdigimkt.c3.e.a().a(this.e, this.a, copyOnWriteArrayList, com.smartdigimkt.b0.a.b1, this.r);
        if (!com.smartdigimkt.c3.e.a().b(com.smartdigimkt.b0.a.b1, this.a, dVar.D2())) {
            com.smartdigimkt.c3.e.a().f(this.a);
        } else {
            this.f.setVideoReady(true);
            i(dVar, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(com.smartdigimkt.x.d dVar, int i2) {
        if (this.f.isH5Ready()) {
            i(dVar, i2);
            b(dVar, "", 1);
        }
    }

    private void j(com.smartdigimkt.x.d dVar, int i2) {
        this.i = dVar;
        if (com.smartdigimkt.e.d.a(this.f, dVar, this.b, this.a)) {
            i(dVar, i2);
        } else {
            e(dVar, i2);
        }
    }

    public int c() {
        return this.k;
    }

    public String d() {
        return l.a(this.h);
    }

    public b(String str, String str2, long j2) {
        this.b = str;
        this.a = str2;
    }

    private void c(com.smartdigimkt.x.d dVar, int i2) {
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(dVar.k(), new f(dVar, i2));
    }

    private void d(com.smartdigimkt.x.d dVar, int i2) {
        com.smartdigimkt.l7.b.a().g(new g(dVar, i2));
    }

    public void b(int i2) {
        this.k = i2;
    }

    private List<com.smartdigimkt.x.d> b(com.smartdigimkt.x.e eVar) {
        if (eVar == null || eVar.f() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.x.d dVar = eVar.f().get(0);
        dVar.G(this.a);
        a(dVar);
        this.u = eVar.A();
        if (dVar.w1() != 99 && (!TextUtils.isEmpty(dVar.U()) || !TextUtils.isEmpty(dVar.Q()))) {
            if (v.b(dVar)) {
                dVar.h0(v.a(this.e, dVar.n()) ? 1 : 2);
            }
            if (l.a(this.e, dVar)) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(com.smartdigimkt.x.d dVar, int i2) {
        if (!com.smartdigimkt.e.d.a(this.f, dVar, this.b, this.a) || this.q) {
            return;
        }
        b();
        this.q = true;
        com.smartdigimkt.f.b bVar = this.d;
        if (bVar != null) {
            bVar.a(dVar, i2);
        }
    }

    private void g(com.smartdigimkt.x.d dVar, int i2) {
        String strU;
        this.s = new h(dVar, i2);
        com.smartdigimkt.q0.e eVar = new com.smartdigimkt.q0.e();
        eVar.a(dVar);
        if (dVar != null) {
            i = dVar.O() != null ? dVar.O().a : 0;
            strU = dVar.U();
        } else {
            strU = "";
        }
        eVar.c(i);
        eVar.b(2);
        com.smartdigimkt.c3.i.a().b(strU, (i.b) this.s);
    }

    public void a(com.smartdigimkt.n1.c cVar) {
        this.g = cVar;
    }

    public void a(ATNativeAdvancedView aTNativeAdvancedView) {
        this.f = aTNativeAdvancedView;
    }

    public void a(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3) {
        this.m = i2;
        this.l = i3;
    }

    private void a(long j2) {
        this.x.postDelayed(this.y, j2);
    }

    public void a(com.smartdigimkt.x.e eVar) {
        List<com.smartdigimkt.x.d> listB = b(eVar);
        if (listB != null && listB.size() > 0) {
            i();
            listB.size();
            com.smartdigimkt.x.d dVar = listB.get(0);
            if (TextUtils.isEmpty(dVar.U()) && (TextUtils.isEmpty(dVar.Q()) || !dVar.Q().contains("<MBTPLMARK>"))) {
                dVar.h(false);
                dVar.k(true);
            } else {
                dVar.h(true);
                dVar.k(false);
            }
            j(dVar, 2);
            return;
        }
        a(new com.smartdigimkt.y.c(com.smartdigimkt.y.b.G), "", 2, (eVar == null || eVar.f() == null || eVar.f().size() == 0) ? null : eVar.f().get(0));
    }

    private void b() {
        this.x.removeCallbacks(this.y);
    }

    private void b(com.smartdigimkt.x.d dVar, int i2) {
        com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(dVar.F0(), new d(dVar, i2));
    }

    public void a(com.smartdigimkt.f.b bVar) {
        this.d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.y.c cVar, String str, int i2, com.smartdigimkt.x.d dVar) {
        if (cVar != null) {
            cVar.a(dVar);
        }
        a(cVar, i2, dVar);
    }

    private void a(com.smartdigimkt.y.c cVar, int i2, com.smartdigimkt.x.d dVar) {
        if (this.q) {
            return;
        }
        b();
        if (cVar != null) {
            cVar.j();
        }
        this.q = true;
        com.smartdigimkt.f.b bVar = this.d;
        if (bVar != null) {
            bVar.a(cVar, i2);
        }
    }

    private void a(com.smartdigimkt.x.d dVar, int i2) {
        String strB2;
        this.t = new e(dVar, i2);
        if (dVar != null) {
            i = dVar.O() != null ? dVar.O().a : 0;
            strB2 = dVar.B2();
        } else {
            strB2 = "";
        }
        com.smartdigimkt.q0.e eVar = new com.smartdigimkt.q0.e();
        eVar.a(dVar);
        eVar.c(i);
        com.smartdigimkt.c3.i.a().b(strB2, (i.b) this.t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.smartdigimkt.x.d dVar, int i2) {
        ATNativeAdvancedView aTNativeAdvancedView = this.f;
        if (aTNativeAdvancedView == null || aTNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl = new NativeAdvancedJSBridgeImpl(this.f.getContext(), this.b, this.a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar);
        nativeAdvancedJSBridgeImpl.setCampaignList(arrayList);
        nativeAdvancedJSBridgeImpl.setAllowSkip(this.j);
        nativeAdvancedJSBridgeImpl.setCountdownS(this.k);
        this.f.setAdvancedNativeJSBridgeImpl(nativeAdvancedJSBridgeImpl);
        System.currentTimeMillis();
        ATNativeAdvancedWebview advancedNativeWebview = this.f.getAdvancedNativeWebview();
        if (advancedNativeWebview == null) {
            a(dVar, "webview is null", i2);
            return;
        }
        if (advancedNativeWebview.isDestroyed()) {
            a(dVar, "webview is destroyed", i2);
            return;
        }
        advancedNativeWebview.setWebViewListener(new i(dVar, i2));
        if (!advancedNativeWebview.isDestroyed()) {
            Handler handler = this.x;
            if (handler != null) {
                handler.post(new j(advancedNativeWebview, str));
                return;
            }
            return;
        }
        a(new com.smartdigimkt.y.c(com.smartdigimkt.y.b.E), this.n, i2, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.x.d dVar, String str, int i2) {
        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(com.smartdigimkt.y.b.j);
        cVar.f(str);
        a(cVar, this.n, i2, dVar);
        b(dVar, str, 2);
    }

    public String a(String str) {
        if (this.i != null) {
            try {
                com.smartdigimkt.c3.c cVarA = com.smartdigimkt.c3.e.a().a(this.a, this.i.j() + this.i.u2() + this.i.e0());
                if (cVarA != null && cVarA.h() == 5) {
                    String strJ = cVarA.j();
                    if (new File(strJ).exists()) {
                        return strJ;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return str;
        }
        return "";
    }
}
