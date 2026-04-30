package com.smartdigimkt.g1;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.smartdigimkt.a3.a;
import com.smartdigimkt.c3.i;
import com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.smartdigimkt.expressad.video.bt.module.AnythinkBTLayout;
import com.smartdigimkt.expressad.video.bt.module.AnythinkBTRootLayout;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.x.d;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class c {
    private static final String h = "RewardCampaignsResourceManager";
    private static Map<String, d> i = null;
    private static final int j = 100;
    private static final int k = 200;
    private static final int l = 101;
    private static final int m = 201;
    private static final int n = 102;
    private static final int o = 202;
    private static final int p = 103;
    private static final int q = 203;
    private static final int r = 104;
    private static final int s = 204;
    private static final int t = 105;
    private static final int u = 205;
    private static final int v = 106;
    private static final int w = 0;
    private static final int x = 1;
    private final k a;
    private ConcurrentHashMap<String, List<com.smartdigimkt.x.d>> b;
    private boolean c;
    private final String d;
    private final String e;
    private final String f;
    private volatile List<WindVaneWebView> g;

    public class a implements Runnable {
        final /* synthetic */ CopyOnWriteArrayList X;
        final /* synthetic */ Context Y;
        final /* synthetic */ String Z;
        final /* synthetic */ int e0;
        final /* synthetic */ String f0;
        final /* synthetic */ String g0;
        final /* synthetic */ l h0;

        public a(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i, String str2, String str3, l lVar) {
            this.X = copyOnWriteArrayList;
            this.Y = context;
            this.Z = str;
            this.e0 = i;
            this.f0 = str2;
            this.g0 = str3;
            this.h0 = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.f0.b bVarA;
            com.smartdigimkt.x.d dVar;
            List<String> list;
            CopyOnWriteArrayList copyOnWriteArrayList = this.X;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
                return;
            }
            try {
                com.smartdigimkt.c3.l.a().a(this.X);
                com.smartdigimkt.c3.e.a().a(this.Y, this.Z, this.X, this.e0, new i(c.this.a, this.f0, this.Z, this.g0));
                com.smartdigimkt.c3.e.a().f(this.Z);
            } catch (Exception e) {
                if (com.smartdigimkt.b.b.a) {
                    e.getLocalizedMessage();
                }
            }
            for (com.smartdigimkt.x.d dVar2 : this.X) {
                if (dVar2 != null) {
                    dVar2.g1();
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 106;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.Z);
                        bundle.putString(com.smartdigimkt.b.b.z, this.f0);
                        bundle.putString("request_id", this.g0);
                        messageObtain.setData(bundle);
                        c.this.a.sendMessage(messageObtain);
                    } catch (Exception unused) {
                    }
                    d.c cVarU1 = dVar2.U1();
                    if (cVarU1 != null && !dVar2.H2()) {
                        new HashMap();
                        String strF = cVarU1.f();
                        if (!TextUtils.isEmpty(strF) && !strF.contains("cmpt=1")) {
                            if (strF.contains(".zip")) {
                                try {
                                    com.smartdigimkt.c3.i.a().b(strF, (i.b) new j(this.Y, this.f0, this.Z, this.g0, dVar2, 859, c.this.a, this.h0, this.X));
                                } catch (Exception e2) {
                                    if (com.smartdigimkt.b.b.a) {
                                        e2.getLocalizedMessage();
                                    }
                                }
                            } else {
                                try {
                                    com.smartdigimkt.c3.i.a().b(strF, new g(859, this.f0, this.Z, this.g0, dVar2, this.h0, c.this.a, this.X));
                                } catch (Exception e3) {
                                    if (com.smartdigimkt.b.b.a) {
                                        e3.getLocalizedMessage();
                                    }
                                }
                            }
                        }
                    }
                    String strB2 = dVar2.B2();
                    boolean zH2 = dVar2.H2();
                    boolean zH = v.h(strB2);
                    if (!zH2 || zH) {
                        c.this.a(this.Y, this.f0, this.Z, this.g0, dVar2, strB2, this.h0, (CopyOnWriteArrayList<com.smartdigimkt.x.d>) this.X);
                    }
                    if (!TextUtils.isEmpty(dVar2.x0()) && !dVar2.H2()) {
                        com.smartdigimkt.c3.i.a().a(dVar2.x0());
                    }
                    String strI = dVar2.i();
                    if (!TextUtils.isEmpty(strI)) {
                        try {
                            bVarA = com.smartdigimkt.f0.b.a(this.Y);
                        } catch (Exception e4) {
                            e = e4;
                        }
                        try {
                            h hVar = new h(c.this.a, 0, this.f0, this.Z, this.g0, dVar2);
                            dVar2 = dVar2;
                            bVarA.a(strI, hVar);
                        } catch (Exception e5) {
                            e = e5;
                            dVar2 = dVar2;
                            if (com.smartdigimkt.b.b.a) {
                                e.getLocalizedMessage();
                            }
                        }
                    }
                    String strK = dVar2.k();
                    if (!TextUtils.isEmpty(strK)) {
                        try {
                            dVar = dVar2;
                        } catch (Exception e6) {
                            e = e6;
                        }
                        try {
                            dVar2 = dVar;
                            com.smartdigimkt.f0.b.a(this.Y).a(strK, new h(c.this.a, 0, this.f0, this.Z, this.g0, dVar));
                        } catch (Exception e7) {
                            e = e7;
                            dVar2 = dVar;
                            if (com.smartdigimkt.b.b.a) {
                                e.getLocalizedMessage();
                            }
                        }
                    }
                    if (cVarU1 != null) {
                        String strD = cVarU1.d();
                        if (!TextUtils.isEmpty(strD) && !dVar2.H2()) {
                            if (dVar2.O() != null) {
                                int i = dVar2.O().a;
                            }
                            if (strD.contains(".zip")) {
                                try {
                                    com.smartdigimkt.c3.i.a().b(strD, (i.b) new j(this.Y, this.f0, this.Z, this.g0, dVar2, 313, c.this.a, this.h0, this.X));
                                } catch (Exception e8) {
                                    if (com.smartdigimkt.b.b.a) {
                                        e8.getLocalizedMessage();
                                    }
                                }
                            } else {
                                try {
                                    com.smartdigimkt.c3.i.a().b(strD, new g(313, this.f0, this.Z, this.g0, dVar2, this.h0, c.this.a, this.X));
                                } catch (Exception e9) {
                                    if (com.smartdigimkt.b.b.a) {
                                        e9.getLocalizedMessage();
                                    }
                                }
                            }
                        }
                        List<d.c.a> listB = cVarU1.b();
                        if (listB != null && listB.size() > 0) {
                            for (d.c.a aVar : listB) {
                                if (aVar != null && (list = aVar.b) != null && list.size() > 0) {
                                    for (String str : aVar.b) {
                                        if (!TextUtils.isEmpty(str)) {
                                            try {
                                                com.smartdigimkt.x.d dVar3 = dVar2;
                                                try {
                                                    dVar2 = dVar3;
                                                    com.smartdigimkt.f0.b.a(this.Y).a(str, new h(c.this.a, 1, this.f0, this.Z, this.g0, dVar3));
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    dVar2 = dVar3;
                                                    if (com.smartdigimkt.b.b.a) {
                                                        e.getLocalizedMessage();
                                                    }
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public class b implements i.e {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ l d;

        public b(String str, String str2, String str3, l lVar) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = lVar;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            try {
                com.smartdigimkt.c3.l.a().d(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.a);
                bundle.putString(com.smartdigimkt.b.b.z, this.b);
                bundle.putString("request_id", this.c);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                c.this.a.sendMessage(messageObtain);
                l lVar = this.d;
                if (lVar != null) {
                    lVar.a(this.b, this.a, this.c, str);
                }
            } catch (Exception e) {
                com.smartdigimkt.c3.l.a().d(str, false);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 205;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.a);
                bundle2.putString(com.smartdigimkt.b.b.z, this.b);
                bundle2.putString("request_id", this.c);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                c.this.a.sendMessage(messageObtain2);
                l lVar2 = this.d;
                if (lVar2 != null) {
                    lVar2.a(str, this.c, c.b(com.smartdigimkt.y.b.f, "", e, null));
                }
            }
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            try {
                com.smartdigimkt.c3.l.a().d(str2, false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 205;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.a);
                bundle.putString(com.smartdigimkt.b.b.z, this.b);
                bundle.putString("request_id", this.c);
                bundle.putString("url", str2);
                bundle.putString("message", str);
                messageObtain.setData(bundle);
                c.this.a.sendMessage(messageObtain);
                l lVar = this.d;
                if (lVar != null) {
                    try {
                        lVar.a(str2, this.c, c.b(com.smartdigimkt.y.b.f, "", null, null));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            } catch (Exception e2) {
                com.smartdigimkt.c3.l.a().d(str2, false);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 105;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.a);
                bundle2.putString(com.smartdigimkt.b.b.z, this.b);
                bundle2.putString("request_id", this.c);
                bundle2.putString("url", str2);
                bundle2.putString("message", e2.getMessage());
                messageObtain2.setData(bundle2);
                c.this.a.sendMessage(messageObtain2);
                l lVar2 = this.d;
                if (lVar2 != null) {
                    try {
                        lVar2.a(str2, this.c, c.b(com.smartdigimkt.y.b.f, "", e2, null));
                    } catch (Exception e3) {
                        e3.getMessage();
                    }
                }
                if (com.smartdigimkt.b.b.a) {
                    e2.getLocalizedMessage();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.g1.c$c, reason: collision with other inner class name */
    public class RunnableC0753c implements Runnable {
        final /* synthetic */ boolean X;
        final /* synthetic */ WindVaneWebView Y;
        final /* synthetic */ com.smartdigimkt.x.d Z;
        final /* synthetic */ List e0;
        final /* synthetic */ String f0;
        final /* synthetic */ com.smartdigimkt.f3.d g0;
        final /* synthetic */ String h0;

        public RunnableC0753c(boolean z, WindVaneWebView windVaneWebView, com.smartdigimkt.x.d dVar, List list, String str, com.smartdigimkt.f3.d dVar2, String str2) {
            this.X = z;
            this.Y = windVaneWebView;
            this.Z = dVar;
            this.e0 = list;
            this.f0 = str;
            this.g0 = dVar2;
            this.h0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(this.X, this.Y, this.Z.U1().f(), 0, this.Z, (List<com.smartdigimkt.x.d>) this.e0, com.smartdigimkt.c3.i.a().c(this.Z.U1().f()), this.f0, this.g0, this.h0, c.this.c);
        }
    }

    public static class e extends com.smartdigimkt.k.a {
        private final Handler b;
        private final Runnable c;
        private final boolean d;
        private final boolean e;
        private int f;
        private String g;
        private String h;
        private String i;
        private String j;
        private a.C0696a k;
        private com.smartdigimkt.x.d l;
        private CopyOnWriteArrayList<com.smartdigimkt.x.d> m;
        private com.smartdigimkt.f3.d n;
        private final m o;
        private boolean p;
        private boolean q;
        private boolean r;
        private int s = 0;
        private boolean t;
        private long u;

        public e(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i, String str, String str2, String str3, String str4, a.C0696a c0696a, com.smartdigimkt.x.d dVar, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, com.smartdigimkt.f3.d dVar2, m mVar, boolean z4, long j) {
            this.b = handler;
            this.c = runnable;
            this.d = z2;
            this.e = z3;
            this.f = i;
            this.g = str;
            this.i = str2;
            this.h = str3;
            this.j = str4;
            this.k = c0696a;
            this.l = dVar;
            this.m = copyOnWriteArrayList;
            this.n = dVar2;
            this.o = mVar;
            this.p = z4;
            this.t = z;
            this.u = j;
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.n.c
        public void a(WebView webView, String str, String str2, int i, int i2) {
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.n.c
        public String a(WebView webView, String str, String str2) {
            return com.smartdigimkt.c3.i.a().c(str2);
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.u4.c
        public void onRenderProcessGone(WebView webView) {
            if (webView != null) {
                try {
                    com.smartdigimkt.z1.c.c().b(this.h, this.j);
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.n.c
        public void preloadSubPlayTemplateView(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.smartdigimkt.z1.c.c().b(obj, strOptString);
                    String strG = com.smartdigimkt.z1.c.c().g(strOptString);
                    com.smartdigimkt.x.d dVarD = com.smartdigimkt.z1.c.c().d(strOptString);
                    com.smartdigimkt.f3.d dVarE = com.smartdigimkt.z1.c.c().e(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(dVarD);
                    WindVaneWebView windVaneWebView = ((com.smartdigimkt.n.b) obj).a;
                    if (windVaneWebView != null) {
                        c.b().a(this.t, windVaneWebView, dVarD, copyOnWriteArrayList, dVarE, strG, strOptString, this.s == 0 ? 3 : 6);
                        this.s++;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            Runnable runnable;
            if (this.r) {
                return;
            }
            String str = this.h + "_" + this.g;
            if (i == 1) {
                if (this.p) {
                    com.smartdigimkt.a3.a.d(this.h + "_" + this.j);
                } else {
                    com.smartdigimkt.a3.a.c(this.h + "_" + this.j);
                }
                com.smartdigimkt.a3.a.a(this.h + "_" + this.j + "_" + this.g, this.k, true, this.p);
                Handler handler = this.b;
                if (handler != null && (runnable = this.c) != null) {
                    handler.removeCallbacks(runnable);
                }
                com.smartdigimkt.c3.l.a().b(this.h + "_" + this.j + "_" + this.g, true);
                a.C0696a c0696a = this.k;
                if (c0696a != null) {
                    c0696a.a(true);
                }
                m mVar = this.o;
                if (mVar != null) {
                    mVar.a(str, this.i, this.h, this.j, this.g, this.k);
                }
            } else {
                com.smartdigimkt.c3.l.a().b(this.h + "_" + this.j + "_" + this.g, false);
                a.C0696a c0696a2 = this.k;
                if (c0696a2 != null) {
                    c0696a2.a(false);
                }
                if (this.o != null) {
                    this.o.a(str, this.j, this.g, this.k, c.b(com.smartdigimkt.y.b.i, "readyState:" + i, null, this.l));
                }
            }
            this.r = true;
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            super.onPageFinished(webView, str);
            if (!this.q) {
                String str2 = this.h + "_" + this.g;
                if (!str.contains("wfr=1")) {
                    com.smartdigimkt.c3.l.a().b(this.h + "_" + this.j + "_" + this.g, true);
                    Handler handler = this.b;
                    if (handler != null && (runnable = this.c) != null) {
                        handler.removeCallbacks(runnable);
                    }
                    a.C0696a c0696a = this.k;
                    if (c0696a != null) {
                        c0696a.a(true);
                    }
                    m mVar = this.o;
                    if (mVar != null) {
                        mVar.a(str2, this.i, this.h, this.j, this.g, this.k);
                    }
                }
                com.smartdigimkt.n.h.a().a(webView);
                this.q = true;
            }
        }

        @Override // com.smartdigimkt.k.a, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            com.smartdigimkt.c3.l.a().b(this.h + "_" + this.j + "_" + this.g, false);
            if (this.o != null) {
                String str3 = this.h + "_" + this.g;
                a.C0696a c0696a = this.k;
                if (c0696a != null) {
                    c0696a.a(false);
                }
                this.o.a(str3, this.j, this.g, this.k, c.b(com.smartdigimkt.y.b.i, "onReceivedError： " + i + "  " + str, null, this.l));
            }
        }
    }

    public interface f {
        void a(String str, String str2, String str3, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList);

        void a(CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, com.smartdigimkt.y.c cVar);
    }

    public static final class g implements i.c {
        public static final int k = 497;
        public static final int l = 313;
        public static final int m = 859;
        private int b;
        private final String c;
        private final String d;
        private final String e;
        private com.smartdigimkt.x.d f;
        private l g;
        private Handler h;
        private List<com.smartdigimkt.x.d> i;
        private boolean a = false;
        private final long j = System.currentTimeMillis();

        public void a(boolean z) {
            this.a = z;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            com.smartdigimkt.c3.l.a().d(str, true);
            int i = this.b;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.d);
                bundle.putString(com.smartdigimkt.b.b.z, this.c);
                bundle.putString("request_id", this.e);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.d);
                bundle2.putString(com.smartdigimkt.b.b.z, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.d);
            bundle3.putString(com.smartdigimkt.b.b.z, this.c);
            bundle3.putString("request_id", this.e);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
            l lVar = this.g;
            if (lVar != null) {
                lVar.a(this.c, this.d, this.e, str);
            }
        }

        public g(int i, String str, String str2, String str3, com.smartdigimkt.x.d dVar, l lVar, Handler handler, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
            this.b = i;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = dVar;
            this.g = lVar;
            this.h = handler;
            this.i = copyOnWriteArrayList;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            com.smartdigimkt.c3.l.a().d(str, false);
            int i = this.b;
            if (i != 313) {
                if (i != 497) {
                    if (i == 859) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 205;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.d);
                        bundle.putString(com.smartdigimkt.b.b.z, this.c);
                        bundle.putString("request_id", this.e);
                        bundle.putString("message", str2);
                        messageObtain.setData(bundle);
                        this.h.sendMessage(messageObtain);
                        l lVar = this.g;
                        if (lVar != null) {
                            try {
                                lVar.a(str, this.e, c.b(com.smartdigimkt.y.b.g, str2, null, null));
                                return;
                            } catch (Exception e) {
                                e.getMessage();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.d);
                bundle2.putString(com.smartdigimkt.b.b.z, this.c);
                bundle2.putString("request_id", this.e);
                bundle2.putString("url", str);
                bundle2.putString("message", str2);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                if (this.a) {
                    System.currentTimeMillis();
                    return;
                }
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 201;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.d);
            bundle3.putString(com.smartdigimkt.b.b.z, this.c);
            bundle3.putString("request_id", this.e);
            bundle3.putString("url", str);
            bundle3.putString("message", str2);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
        }
    }

    public static final class j implements i.e {
        public static final int l = 497;
        public static final int m = 859;
        public static final int n = 313;
        public static final int o = 502;
        private Context b;
        private String c;
        private String d;
        private String e;
        private com.smartdigimkt.x.d f;
        private int g;
        private Handler h;
        private l i;
        private List<com.smartdigimkt.x.d> j;
        private boolean a = false;
        private long k = System.currentTimeMillis();

        public void a(boolean z) {
            this.a = z;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void a(String str, String str2, boolean z) {
            com.smartdigimkt.c3.l.a().d(str, true);
            System.currentTimeMillis();
            int i = this.g;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.c);
                bundle.putString(com.smartdigimkt.b.b.z, this.d);
                bundle.putString("request_id", this.e);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.h.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.c);
                bundle2.putString(com.smartdigimkt.b.b.z, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.c);
            bundle3.putString(com.smartdigimkt.b.b.z, this.d);
            bundle3.putString("request_id", this.e);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
            l lVar = this.i;
            if (lVar != null) {
                lVar.a(this.d, this.c, this.e, str);
            }
        }

        public j(Context context, String str, String str2, String str3, com.smartdigimkt.x.d dVar, int i, Handler handler, l lVar, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
            this.b = context;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = dVar;
            this.g = i;
            this.h = handler;
            this.i = lVar;
            this.j = copyOnWriteArrayList;
        }

        @Override // com.smartdigimkt.c3.i.b
        public void b(String str, String str2) {
            com.smartdigimkt.c3.l.a().d(str2, false);
            System.currentTimeMillis();
            int i = this.g;
            if (i != 313) {
                if (i != 497) {
                    if (i == 859) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 203;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", this.c);
                        bundle.putString(com.smartdigimkt.b.b.z, this.d);
                        bundle.putString("request_id", this.e);
                        bundle.putString("url", str2);
                        bundle.putString("message", str);
                        messageObtain.setData(bundle);
                        this.h.sendMessage(messageObtain);
                        l lVar = this.i;
                        if (lVar != null) {
                            try {
                                lVar.a(str2, this.e, c.b(com.smartdigimkt.y.b.g, "", null, null));
                                return;
                            } catch (Exception e) {
                                e.getMessage();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.c);
                bundle2.putString(com.smartdigimkt.b.b.z, this.d);
                bundle2.putString("request_id", this.e);
                bundle2.putString("url", str2);
                bundle2.putString("message", str);
                messageObtain2.setData(bundle2);
                this.h.sendMessage(messageObtain2);
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 101;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.c);
            bundle3.putString(com.smartdigimkt.b.b.z, this.d);
            bundle3.putString("request_id", this.e);
            bundle3.putString("url", str2);
            bundle3.putString("message", str);
            messageObtain3.setData(bundle3);
            this.h.sendMessage(messageObtain3);
        }
    }

    public static final class k extends Handler {
        private Context a;
        private f b;
        private ConcurrentHashMap<String, f> c;
        private ConcurrentHashMap<String, CopyOnWriteArrayList<com.smartdigimkt.x.d>> d;

        public void a(String str, String str2, String str3, f fVar) {
            this.c.put(str2 + "_" + str3, fVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:188:0x03bc, code lost:
        
            if (r18.V1().contains(3) == false) goto L199;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:165:0x0349 A[Catch: Exception -> 0x0313, TRY_LEAVE, TryCatch #7 {Exception -> 0x0313, blocks: (B:147:0x02fc, B:155:0x0321, B:165:0x0349, B:201:0x03f6), top: B:233:0x00b3 }] */
        /* JADX WARN: Type inference failed for: r2v0, types: [android.os.BaseBundle, android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v23, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v9, types: [int] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r30) {
            /*
                Method dump skipped, instruction units count: 1148
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g1.c.k.handleMessage(android.os.Message):void");
        }

        public void a(Context context) {
            this.a = context;
        }

        public k(Looper looper) {
            super(looper);
            this.c = new ConcurrentHashMap<>();
            this.d = new ConcurrentHashMap<>();
        }

        public void a(String str, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
            this.d.put(str, copyOnWriteArrayList);
        }
    }

    public interface l {
        void a(String str, String str2, com.smartdigimkt.y.c cVar);

        void a(String str, String str2, String str3, String str4);
    }

    public interface m {
        void a(String str, String str2, String str3, a.C0696a c0696a, com.smartdigimkt.y.c cVar);

        void a(String str, String str2, String str3, String str4, String str5, a.C0696a c0696a);
    }

    public static class o extends com.smartdigimkt.k.b {
        private String b;
        private final boolean c;
        private final WindVaneWebView d;
        private final String e;
        private final String f;
        private final a.C0696a g;
        private final com.smartdigimkt.x.d h;
        private boolean i;
        private String j;
        private boolean k;
        private boolean l;

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            if (this.k) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.d != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.b);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.smartdigimkt.n.h.a().a((WebView) this.d, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e) {
                        if (com.smartdigimkt.b.b.a) {
                            e.getLocalizedMessage();
                        }
                    }
                }
                com.smartdigimkt.c3.l.a().b(this.f + "_" + this.j + "_" + this.e, true);
                a.C0696a c0696a = this.g;
                if (c0696a != null) {
                    c0696a.a(true);
                }
                String str2 = this.f + "_" + this.h.j() + "_" + this.h.N1() + "_" + this.e;
                if (this.c) {
                    if (this.h.D2()) {
                        com.smartdigimkt.a3.a.a(287, this.h.O1(), this.g);
                    } else {
                        com.smartdigimkt.a3.a.a(str2, this.g, false, this.i);
                    }
                } else if (this.h.D2()) {
                    com.smartdigimkt.a3.a.a(94, this.h.O1(), this.g);
                } else {
                    com.smartdigimkt.a3.a.a(str2, this.g, false, this.i);
                }
            }
            com.smartdigimkt.n.h.a().a(webView);
            this.k = true;
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            if (this.l) {
                return;
            }
            if (this.d != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.smartdigimkt.n.h.a().a((WebView) this.d, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.getLocalizedMessage();
                    }
                }
            }
            String str = this.f + "_" + this.h.j() + "_" + this.h.N1() + "_" + this.e;
            if (i == 1) {
                com.smartdigimkt.c3.l.a().b(this.f + "_" + this.j + "_" + this.e, true);
                a.C0696a c0696a = this.g;
                if (c0696a != null) {
                    c0696a.a(true);
                }
                if (this.c) {
                    if (this.h.D2()) {
                        com.smartdigimkt.a3.a.a(str, this.g, false, this.i);
                    } else {
                        com.smartdigimkt.a3.a.a(str, this.g, false, this.i);
                    }
                } else if (this.h.D2()) {
                    com.smartdigimkt.a3.a.a(str, this.g, false, this.i);
                } else {
                    com.smartdigimkt.a3.a.a(str, this.g, false, this.i);
                }
            } else {
                com.smartdigimkt.c3.l.a().b(this.f + "_" + this.j + "_" + this.e, false);
                a.C0696a c0696a2 = this.g;
                if (c0696a2 != null) {
                    c0696a2.a(false);
                }
            }
            this.l = true;
        }

        public o(String str, boolean z, WindVaneWebView windVaneWebView, String str2, String str3, a.C0696a c0696a, com.smartdigimkt.x.d dVar, boolean z2, String str4) {
            this.c = z;
            this.d = windVaneWebView;
            this.e = str2;
            this.f = str3;
            this.g = c0696a;
            this.h = dVar;
            this.b = str;
            this.i = z2;
            this.j = str4;
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            com.smartdigimkt.c3.l.a().b(this.f + "_" + this.j + "_" + this.e, false);
            a.C0696a c0696a = this.g;
            if (c0696a != null) {
                c0696a.a(false);
            }
            if (this.d != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.smartdigimkt.n.h.a().a((WebView) this.d, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.getLocalizedMessage();
                    }
                }
            }
        }
    }

    public static final class p {
        private static final c a = new c(null);

        private p() {
        }
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    private static String c(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(int i2) {
        return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? com.smartdigimkt.y.b.x : com.smartdigimkt.y.b.f : com.smartdigimkt.y.b.g : com.smartdigimkt.y.b.h : com.smartdigimkt.y.b.e;
    }

    public static class d {
        boolean a;
        boolean b;
        int c;
        int d;
        String e;
        String f;
        int g;
        CopyOnWriteArrayList<com.smartdigimkt.x.d> h;
        CopyOnWriteArrayList<com.smartdigimkt.x.d> i;

        public d(boolean z, boolean z2, int i, int i2, String str, String str2, int i3, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
            this.a = z;
            this.b = z2;
            this.c = i;
            this.d = i2;
            this.e = str;
            this.f = str2;
            this.g = i3;
            this.h = copyOnWriteArrayList;
            this.i = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    public static final class h implements com.smartdigimkt.f0.c {
        public static final int g = 0;
        public static final int h = 1;
        private Handler a;
        private int b;
        private String c;
        private String d;
        private String e;
        private com.smartdigimkt.x.d f;

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            com.smartdigimkt.c3.l.a().a(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.b == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(com.smartdigimkt.b.b.z, this.d);
            bundle.putString("request_id", this.e);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }

        public h(Handler handler, int i, String str, String str2, String str3, com.smartdigimkt.x.d dVar) {
            this.a = handler;
            this.b = i;
            this.d = str;
            this.c = str2;
            this.e = str3;
            this.f = dVar;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.b == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.c);
            bundle.putString(com.smartdigimkt.b.b.z, this.d);
            bundle.putString("request_id", this.e);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }
    }

    public static final class i implements com.smartdigimkt.e3.c {
        private Handler a;
        private final String b;
        private final String c;
        private final String d;

        @Override // com.smartdigimkt.e3.c
        public void a(String str) {
            com.smartdigimkt.c3.l.a().c(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(com.smartdigimkt.b.b.z, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }

        public i(Handler handler, String str, String str2, String str3) {
            this.a = handler;
            this.c = str;
            this.b = str2;
            this.d = str3;
        }

        @Override // com.smartdigimkt.e3.c
        public void a(String str, String str2) {
            com.smartdigimkt.c3.l.a().c(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.b);
            bundle.putString(com.smartdigimkt.b.b.z, this.c);
            bundle.putString("request_id", this.d);
            bundle.putString("url", str2);
            bundle.putString("message", str);
            messageObtain.setData(bundle);
            this.a.sendMessage(messageObtain);
        }
    }

    public static class n extends com.smartdigimkt.k.b {
        private Handler b;
        private Runnable c;
        private final boolean d;
        private final boolean e;
        private String f;
        private final m g;
        private final WindVaneWebView h;
        private final String i;
        private final String j;
        private final String k;
        private final a.C0696a l;
        private final com.smartdigimkt.x.d m;
        private CopyOnWriteArrayList<com.smartdigimkt.x.d> n;
        private long o;
        private boolean p;
        private boolean q;
        private final Runnable r;
        private final Runnable s;

        public class a implements Runnable {
            final /* synthetic */ m X;
            final /* synthetic */ a.C0696a Y;
            final /* synthetic */ String Z;
            final /* synthetic */ String e0;
            final /* synthetic */ String f0;
            final /* synthetic */ String g0;

            public a(m mVar, a.C0696a c0696a, String str, String str2, String str3, String str4) {
                this.X = mVar;
                this.Y = c0696a;
                this.Z = str;
                this.e0 = str2;
                this.f0 = str3;
                this.g0 = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0696a c0696a;
                if (this.X != null && (c0696a = this.Y) != null) {
                    c0696a.a(true);
                    com.smartdigimkt.c3.l.a().b(this.Z + "_" + this.e0 + "_" + this.f0, true);
                    m mVar = this.X;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.Z);
                    sb.append("_");
                    sb.append(this.f0);
                    mVar.a(sb.toString(), this.g0, this.Z, this.e0, this.f0, this.Y);
                }
                a.C0696a c0696a2 = this.Y;
                if (c0696a2 == null || (windVaneWebViewB = c0696a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception unused) {
                }
            }
        }

        public class b implements Runnable {
            final /* synthetic */ m X;
            final /* synthetic */ a.C0696a Y;
            final /* synthetic */ String Z;
            final /* synthetic */ String e0;
            final /* synthetic */ String f0;
            final /* synthetic */ String g0;

            public b(m mVar, a.C0696a c0696a, String str, String str2, String str3, String str4) {
                this.X = mVar;
                this.Y = c0696a;
                this.Z = str;
                this.e0 = str2;
                this.f0 = str3;
                this.g0 = str4;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindVaneWebView windVaneWebViewB;
                a.C0696a c0696a;
                if (this.X != null && (c0696a = this.Y) != null) {
                    c0696a.a(true);
                    com.smartdigimkt.c3.l.a().b(this.Z + "_" + this.e0 + "_" + this.f0, true);
                    m mVar = this.X;
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.Z);
                    sb.append("_");
                    sb.append(this.f0);
                    mVar.a(sb.toString(), this.g0, this.Z, this.e0, this.f0, this.Y);
                }
                a.C0696a c0696a2 = this.Y;
                if (c0696a2 == null || (windVaneWebViewB = c0696a2.b()) == null) {
                    return;
                }
                try {
                    windVaneWebViewB.release();
                } catch (Exception unused) {
                }
            }
        }

        public n(Handler handler, Runnable runnable, boolean z, boolean z2, String str, m mVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, a.C0696a c0696a, com.smartdigimkt.x.d dVar, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, long j) {
            this.b = handler;
            this.c = runnable;
            this.d = z;
            this.e = z2;
            this.f = str;
            this.g = mVar;
            this.h = windVaneWebView;
            this.i = str2;
            this.j = str4;
            this.k = str3;
            this.l = c0696a;
            this.m = dVar;
            this.n = copyOnWriteArrayList;
            this.o = j;
            a aVar = new a(mVar, c0696a, str4, str, str2, str3);
            this.s = aVar;
            this.r = new b(mVar, c0696a, str4, str, str2, str3);
            if (handler != null) {
                handler.postDelayed(aVar, 5000L);
            }
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.onPageFinished(webView, str);
            Handler handler2 = this.b;
            if (handler2 != null && (runnable2 = this.s) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (!this.p) {
                if (!str.contains("wfr=1")) {
                    String str2 = this.j + "_" + this.i;
                    com.smartdigimkt.c3.l.a().b(this.j + "_" + this.f + "_" + this.i, true);
                    Runnable runnable3 = this.c;
                    if (runnable3 != null && (handler = this.b) != null) {
                        handler.removeCallbacks(runnable3);
                    }
                    a.C0696a c0696a = this.l;
                    if (c0696a != null) {
                        c0696a.a(true);
                    }
                    if (this.d) {
                        if (this.m.D2()) {
                            com.smartdigimkt.a3.a.a(287, this.m.O1(), this.l);
                        } else {
                            com.smartdigimkt.a3.a.b(287, this.m.O1(), this.l);
                        }
                    } else if (this.m.D2()) {
                        com.smartdigimkt.a3.a.a(94, this.m.O1(), this.l);
                    } else {
                        com.smartdigimkt.a3.a.b(94, this.m.O1(), this.l);
                    }
                    m mVar = this.g;
                    if (mVar != null) {
                        mVar.a(str2, this.k, this.j, this.f, this.i, this.l);
                    }
                } else {
                    Handler handler3 = this.b;
                    if (handler3 != null && (runnable = this.r) != null) {
                        handler3.postDelayed(runnable, 5000L);
                    }
                }
                com.smartdigimkt.n.h.a().a(webView);
                this.p = true;
            }
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            com.smartdigimkt.c3.l.a().b(this.j + "_" + this.f + "_" + this.i, false);
            Handler handler = this.b;
            if (handler != null) {
                if (this.r != null) {
                    handler.removeCallbacks(this.s);
                }
                Runnable runnable = this.r;
                if (runnable != null) {
                    this.b.removeCallbacks(runnable);
                }
            }
            try {
                String str3 = this.j + "_" + this.i;
                a.C0696a c0696a = this.l;
                if (c0696a != null) {
                    c0696a.a(false);
                }
                if (this.g != null) {
                    this.g.a(str3, this.f, str2, this.l, c.b(com.smartdigimkt.y.b.j, i + "#" + str, null, this.m));
                }
            } catch (Exception e) {
                if (com.smartdigimkt.b.b.a) {
                    e.getLocalizedMessage();
                }
            }
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            Object objValueOf;
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            Object objValueOf2 = "";
            if (sslError == null) {
                objValueOf = "";
            } else {
                objValueOf = Integer.valueOf(sslError.getPrimaryError());
            }
            objValueOf.toString();
            com.smartdigimkt.c3.l.a().b(this.j + "_" + this.f + "_" + this.i, false);
            Handler handler = this.b;
            if (handler != null) {
                if (this.r != null) {
                    handler.removeCallbacks(this.s);
                }
                Runnable runnable = this.r;
                if (runnable != null) {
                    this.b.removeCallbacks(runnable);
                }
            }
            try {
                String str = this.j + "_" + this.i;
                a.C0696a c0696a = this.l;
                if (c0696a != null) {
                    c0696a.a(false);
                }
                if (this.g != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("onReceivedSslError:");
                    if (sslError != null) {
                        objValueOf2 = Integer.valueOf(sslError.getPrimaryError());
                    }
                    sb.append(objValueOf2);
                    this.g.a(str, this.f, this.i, this.l, c.b(com.smartdigimkt.y.b.j, sb.toString(), null, this.m));
                }
            } catch (Exception e) {
                if (com.smartdigimkt.b.b.a) {
                    e.getLocalizedMessage();
                }
            }
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void readyState(WebView webView, int i) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.readyState(webView, i);
            Handler handler2 = this.b;
            if (handler2 != null && (runnable2 = this.r) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.b;
            if (handler3 != null && (runnable = this.s) != null) {
                handler3.removeCallbacks(runnable);
            }
            if (!this.q) {
                String str = this.j + "_" + this.i;
                if (i == 1) {
                    Runnable runnable3 = this.c;
                    if (runnable3 != null && (handler = this.b) != null) {
                        handler.removeCallbacks(runnable3);
                    }
                    com.smartdigimkt.c3.l.a().b(this.j + "_" + this.f + "_" + this.i, true);
                    a.C0696a c0696a = this.l;
                    if (c0696a != null) {
                        c0696a.a(true);
                    }
                    if (this.d) {
                        if (this.e) {
                            com.smartdigimkt.a3.a.a(287, this.m.O1(), this.l);
                        } else {
                            com.smartdigimkt.a3.a.b(287, this.m.O1(), this.l);
                        }
                    } else if (this.e) {
                        com.smartdigimkt.a3.a.a(94, this.m.O1(), this.l);
                    } else {
                        com.smartdigimkt.a3.a.b(94, this.m.O1(), this.l);
                    }
                    m mVar = this.g;
                    if (mVar != null) {
                        mVar.a(str, this.k, this.j, this.f, this.i, this.l);
                    }
                } else if (this.g != null) {
                    this.g.a(str, this.f, this.i, this.l, c.b(com.smartdigimkt.y.b.j, "readyState:" + i, null, this.m));
                }
                this.q = true;
            }
        }
    }

    private c() {
        this.d = "local_rid";
        this.e = "down_type";
        this.f = com.smartdigimkt.q0.b.w0;
        this.g = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        i = new HashMap();
        handlerThread.start();
        this.a = new k(handlerThread.getLooper());
        this.b = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String e(int i2) {
        return i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? "unknown" : "tpl" : "temp" : "zip/html" : "video";
    }

    public static c b() {
        return p.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.smartdigimkt.y.c b(int i2, String str, Throwable th, com.smartdigimkt.x.d dVar) {
        com.smartdigimkt.y.c cVar = new com.smartdigimkt.y.c(i2);
        cVar.a(th);
        cVar.f(str);
        cVar.a(dVar);
        return cVar;
    }

    public synchronized void c() {
    }

    public synchronized void a(Context context, boolean z, int i2, boolean z2, int i3, String str, String str2, String str3, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, f fVar, l lVar) {
        String str4 = str2 + "_" + str3;
        i.put(str4, new d(z, z2, i2, copyOnWriteArrayList.size(), str2, str3, i3, copyOnWriteArrayList));
        this.a.a(str, str2, str3, fVar);
        this.a.a(context);
        this.a.a(str4, copyOnWriteArrayList);
        this.a.post(new a(copyOnWriteArrayList, context, str2, i3, str, str3, lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2, String str3, com.smartdigimkt.x.d dVar, String str4, l lVar, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || dVar.K2()) {
            return;
        }
        if (str4.contains(".zip") && str4.contains("md5filename")) {
            boolean zIsEmpty = TextUtils.isEmpty(com.smartdigimkt.c3.i.a().c(str4));
            try {
                j jVar = new j(context, str, str2, str3, dVar, 497, this.a, lVar, copyOnWriteArrayList);
                jVar.a(zIsEmpty);
                com.smartdigimkt.c3.i.a().b(str4, (i.b) jVar);
                return;
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.getLocalizedMessage();
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(com.smartdigimkt.c3.j.b().a(str4));
        try {
            g gVar = new g(497, str, str2, str3, dVar, lVar, this.a, copyOnWriteArrayList);
            gVar.a(zIsEmpty2);
            com.smartdigimkt.c3.i.a().b(str4, gVar);
        } catch (Exception e3) {
            if (com.smartdigimkt.b.b.a) {
                e3.getLocalizedMessage();
            }
        }
    }

    public synchronized void a(Context context, com.smartdigimkt.x.d dVar, String str, String str2, String str3, l lVar) throws Throwable {
        Throwable th;
        try {
            try {
                this.a.a(context);
                if (dVar != null) {
                    try {
                        String strG0 = dVar.g0();
                        if (dVar.H2()) {
                            com.smartdigimkt.c3.l.a().d(strG0, true);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 105;
                            Bundle bundle = new Bundle();
                            bundle.putString("unit_id", str2);
                            bundle.putString(com.smartdigimkt.b.b.z, str);
                            bundle.putString("request_id", str3);
                            bundle.putString("url", strG0);
                            messageObtain.setData(bundle);
                            this.a.sendMessage(messageObtain);
                            if (lVar != null) {
                                lVar.a(str, str2, str3, strG0);
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (dVar != null && !TextUtils.isEmpty(dVar.g0())) {
                    try {
                        try {
                            com.smartdigimkt.c3.i.a().b(dVar.g0(), (i.b) new b(str2, str, str3, lVar));
                        } catch (Exception e2) {
                            e = e2;
                            Exception exc = e;
                            if (com.smartdigimkt.b.b.a) {
                                exc.getLocalizedMessage();
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0173 A[Catch: all -> 0x0034, TryCatch #3 {, blocks: (B:4:0x0009, B:5:0x0021, B:8:0x0029, B:17:0x0040, B:25:0x0079, B:28:0x007f, B:30:0x0085, B:35:0x0097, B:37:0x00c2, B:39:0x00c8, B:52:0x016f, B:54:0x0173, B:56:0x0178, B:34:0x0091, B:45:0x00e7, B:49:0x012c), top: B:64:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0178 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0009, B:5:0x0021, B:8:0x0029, B:17:0x0040, B:25:0x0079, B:28:0x007f, B:30:0x0085, B:35:0x0097, B:37:0x00c2, B:39:0x00c8, B:52:0x016f, B:54:0x0173, B:56:0x0178, B:34:0x0091, B:45:0x00e7, B:49:0x012c), top: B:64:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(boolean r20, android.os.Handler r21, boolean r22, boolean r23, com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView r24, java.lang.String r25, int r26, com.smartdigimkt.x.d r27, java.util.concurrent.CopyOnWriteArrayList<com.smartdigimkt.x.d> r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, com.smartdigimkt.f3.d r34, com.smartdigimkt.g1.c.m r35) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g1.c.a(boolean, android.os.Handler, boolean, boolean, com.smartdigimkt.expressad.atsignalcommon.windvane.WindVaneWebView, java.lang.String, int, com.smartdigimkt.x.d, java.util.concurrent.CopyOnWriteArrayList, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.smartdigimkt.f3.d, com.smartdigimkt.g1.c$m):void");
    }

    public synchronized void a(boolean z, Handler handler, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, int i2, com.smartdigimkt.x.d dVar, CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayList, String str6, String str7, com.smartdigimkt.f3.d dVar2, m mVar, boolean z4) {
        String str8;
        com.smartdigimkt.z2.j jVar;
        this.c = z4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str9 = str4 + "_" + str5;
        this.c = z4;
        if (v.e(str5)) {
            if (mVar != null) {
                mVar.a(str9, str3, str4, str, str5, null);
            }
            return;
        }
        try {
            a.C0696a c0696a = new a.C0696a();
            WindVaneWebView windVaneWebView = new WindVaneWebView(com.smartdigimkt.m6.b.p().k());
            if (dVar != null) {
                windVaneWebView.setLocalRequestId(dVar.g1());
            }
            windVaneWebView.setTempTypeForMetrics(1);
            c0696a.a(windVaneWebView);
            String strB = com.smartdigimkt.z1.c.c().b();
            String strB2 = com.smartdigimkt.z1.c.c().b();
            c0696a.a(strB2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayListC = com.smartdigimkt.c3.e.a().c(str4);
                if (copyOnWriteArrayListC != null && copyOnWriteArrayListC.size() > 0) {
                    for (int i3 = 0; i3 < copyOnWriteArrayList.size(); i3++) {
                        com.smartdigimkt.x.d dVar3 = copyOnWriteArrayList.get(i3);
                        for (com.smartdigimkt.x.d dVar4 : copyOnWriteArrayListC) {
                            if (dVar4.j().equals(dVar3.j()) && dVar4.N1().equals(dVar3.N1())) {
                                dVar3.l(true);
                                copyOnWriteArrayList.set(i3, dVar3);
                            }
                        }
                    }
                }
                jVar = new com.smartdigimkt.z2.j(null, dVar, copyOnWriteArrayList);
            } else {
                jVar = new com.smartdigimkt.z2.j(null, dVar);
            }
            jVar.g(i2);
            jVar.setUnitId(str7);
            jVar.c(strB2);
            jVar.d(strB);
            jVar.c(true);
            jVar.setRewardUnitSetting(dVar2);
            jVar.e(z);
            com.smartdigimkt.z2.j jVar2 = jVar;
            try {
                str8 = str;
                try {
                    windVaneWebView.setWebViewListener(new e(z, handler, null, z2, z3, i2, str5, str3, str4, str, c0696a, dVar, copyOnWriteArrayList, dVar2, mVar, z4, jCurrentTimeMillis));
                    windVaneWebView.setObject(jVar2);
                    windVaneWebView.loadUrl(str6);
                    windVaneWebView.setRid(str8);
                    AnythinkBTRootLayout anythinkBTRootLayout = new AnythinkBTRootLayout(com.smartdigimkt.m6.b.p().k());
                    anythinkBTRootLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    anythinkBTRootLayout.setInstanceId(strB);
                    anythinkBTRootLayout.setUnitId(str4);
                    AnythinkBTLayout anythinkBTLayout = new AnythinkBTLayout(com.smartdigimkt.m6.b.p().k());
                    anythinkBTLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    anythinkBTLayout.setInstanceId(strB2);
                    anythinkBTLayout.setUnitId(str4);
                    anythinkBTLayout.setWebView(windVaneWebView);
                    AbstractMap abstractMapA = com.smartdigimkt.z1.c.c().a(str4, str8);
                    abstractMapA.put(strB2, anythinkBTLayout);
                    abstractMapA.put(strB, anythinkBTRootLayout);
                    anythinkBTRootLayout.addView(anythinkBTLayout, new FrameLayout.LayoutParams(-1, -1));
                } catch (Exception e2) {
                    e = e2;
                    if (mVar != null) {
                        mVar.a(str9, str8, str5, null, b(com.smartdigimkt.y.b.i, "", e, dVar));
                    }
                    if (com.smartdigimkt.b.b.a) {
                        e.getLocalizedMessage();
                    }
                }
            } catch (Exception e3) {
                e = e3;
                str8 = str;
            }
        } catch (Exception e4) {
            e = e4;
            str8 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, com.smartdigimkt.x.d dVar, List<com.smartdigimkt.x.d> list, com.smartdigimkt.f3.d dVar2, String str, String str2, int i2) {
        if (windVaneWebView != null) {
            if (dVar != null && dVar2 != null && dVar.U1() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(dVar.U1().f())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.smartdigimkt.n.h.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e2) {
                        if (com.smartdigimkt.b.b.a) {
                            e2.getLocalizedMessage();
                            return;
                        }
                        return;
                    }
                }
                if (TextUtils.isEmpty(dVar.U1().f()) || !dVar.U1().f().contains("cmpt=1")) {
                    new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0753c(z, windVaneWebView, dVar, list, str, dVar2, str2), i2 * 1000);
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.smartdigimkt.n.h.a().a((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e3) {
                if (com.smartdigimkt.b.b.a) {
                    e3.getLocalizedMessage();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, WindVaneWebView windVaneWebView, String str, int i2, com.smartdigimkt.x.d dVar, List<com.smartdigimkt.x.d> list, String str2, String str3, com.smartdigimkt.f3.d dVar2, String str4, boolean z2) {
        com.smartdigimkt.z2.j jVar;
        String strN1;
        try {
            a.C0696a c0696a = new a.C0696a();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(com.smartdigimkt.m6.b.p().k());
            if (dVar != null) {
                windVaneWebView2.setLocalRequestId(dVar.g1());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c0696a.a(windVaneWebView2);
            String strN12 = "";
            if (list != null && list.size() > 0) {
                CopyOnWriteArrayList<com.smartdigimkt.x.d> copyOnWriteArrayListC = com.smartdigimkt.c3.e.a().c(str3);
                if (copyOnWriteArrayListC != null && copyOnWriteArrayListC.size() > 0) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        com.smartdigimkt.x.d dVar3 = list.get(i3);
                        for (com.smartdigimkt.x.d dVar4 : copyOnWriteArrayListC) {
                            if (dVar4.j().equals(dVar3.j()) && dVar4.N1().equals(dVar3.N1())) {
                                dVar3.l(true);
                                list.set(i3, dVar3);
                            }
                        }
                    }
                }
                com.smartdigimkt.z2.j jVar2 = new com.smartdigimkt.z2.j(null, dVar, list);
                strN1 = list.get(0).N1();
                jVar = jVar2;
            } else {
                com.smartdigimkt.z2.j jVar3 = new com.smartdigimkt.z2.j(null, dVar);
                if (dVar != null) {
                    strN12 = dVar.N1();
                }
                jVar = jVar3;
                strN1 = strN12;
            }
            jVar.g(i2);
            jVar.setUnitId(str3);
            jVar.c(str4);
            jVar.setRewardUnitSetting(dVar2);
            jVar.e(z);
            windVaneWebView2.setWebViewListener(new o(str4, false, windVaneWebView, str, str3, c0696a, dVar, z2, strN1));
            windVaneWebView2.setObject(jVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(strN1);
        } catch (Exception e2) {
            if (com.smartdigimkt.b.b.a) {
                e2.getLocalizedMessage();
            }
        }
    }

    private int a(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return 0;
        }
        try {
            if (dVar.O() != null) {
                return dVar.O().a;
            }
            return 0;
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }
}
