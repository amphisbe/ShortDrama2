package com.smartdigimkt.h1;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.smartdigimkt.c3.j;
import com.smartdigimkt.c3.n;
import com.smartdigimkt.v0.p;
import com.smartdigimkt.v0.x;
import com.smartdigimkt.v0.y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a implements com.smartdigimkt.c5.b {
    private static final String U0 = "RewardVideoController";
    private static final int V0 = 25;
    public static final int W0 = 1;
    public static final int X0 = 8;
    public static final int Y0 = 9;
    public static final int Z0 = 16;
    public static final int a1 = 18;
    public static final int b1 = 17;
    public static final int c1 = 1001001;
    public static final int d1 = 1001002;
    public static String e1 = null;
    public static String f1 = "";
    private static ConcurrentHashMap<String, Integer> g1 = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, e> h1 = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f29295i1 = new ConcurrentHashMap<>();
    c C0;
    private Queue<Integer> D0;
    private String E0;
    private CopyOnWriteArrayList<com.smartdigimkt.x.d> N0;
    private List<com.smartdigimkt.x.d> O0;
    private Context X;
    private com.smartdigimkt.g1.d Y;
    private com.smartdigimkt.f3.d Z;
    private com.smartdigimkt.f3.a e0;
    private volatile com.smartdigimkt.e3.a f0;
    private volatile d g0;
    private String h0;
    private String i0;
    private volatile String j0;
    private String k0;
    private String l0;
    private int p0;
    private int q0;
    private int r0;
    private boolean w0;
    private int m0 = 0;
    private int o0 = 2;
    private boolean s0 = false;
    private boolean t0 = false;
    private boolean u0 = false;
    private boolean v0 = false;
    private boolean x0 = false;
    private ArrayList<Integer> y0 = new ArrayList<>(7);
    private boolean z0 = false;
    public volatile boolean A0 = false;
    private final Object B0 = new Object();
    private com.smartdigimkt.v.c F0 = null;
    private volatile boolean G0 = true;
    private volatile boolean H0 = false;
    private volatile boolean I0 = false;
    private volatile boolean J0 = false;
    private volatile boolean K0 = false;
    private volatile boolean L0 = false;
    private volatile boolean M0 = false;
    volatile boolean P0 = false;
    volatile boolean Q0 = false;
    volatile boolean R0 = false;
    volatile boolean S0 = false;
    volatile boolean T0 = false;
    private Handler n0 = new com.smartdigimkt.h1.b(this);

    public class b implements Runnable {
        private com.smartdigimkt.g1.d X;
        private int Y;
        private boolean Z;
        private boolean e0 = false;

        public void b() {
            this.e0 = true;
        }

        public b(com.smartdigimkt.g1.d dVar, int i, boolean z) {
            this.X = dVar;
            this.Y = i;
            this.Z = z;
            if (dVar != null) {
                dVar.c(false);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e0) {
                return;
            }
            com.smartdigimkt.g1.d dVar = this.X;
            if (dVar != null) {
                dVar.c(true);
            }
            a.this.b("v3 is timeout");
        }
    }

    public class c implements com.smartdigimkt.g1.b {
        private com.smartdigimkt.g1.d a;
        private boolean b;
        private b c;

        public Runnable a() {
            return this.c;
        }

        public c(com.smartdigimkt.g1.d dVar, boolean z) {
            this.a = dVar;
            this.b = z;
        }

        public void a(b bVar) {
            this.c = bVar;
        }

        @Override // com.smartdigimkt.g1.b
        public void a(String str) {
            b bVar = this.c;
            if (bVar != null) {
                bVar.b();
                a.this.n0.removeCallbacks(this.c);
            }
            if (a.this.g0 != null) {
                a.this.g0.a(a.this.j0, a.this.i0);
            }
        }

        @Override // com.smartdigimkt.g1.b
        public void a(List<com.smartdigimkt.x.d> list) {
            if (this.c != null) {
                a.this.n0.removeCallbacks(this.c);
            }
            if (a.this.g0 != null) {
                a.this.g0.c(a.this.j0, a.this.i0);
            }
        }

        @Override // com.smartdigimkt.g1.b
        public void a(List<com.smartdigimkt.x.d> list, com.smartdigimkt.y.c cVar) {
            b bVar = this.c;
            if (bVar != null) {
                bVar.b();
                a.this.n0.removeCallbacks(this.c);
            }
            com.smartdigimkt.g1.d dVar = this.a;
            if (dVar != null) {
                dVar.a((com.smartdigimkt.g1.b) null);
                this.a = null;
            }
            if (a.this.g0 != null) {
                a.this.g0.a(cVar != null ? cVar.j() : "unknown reason");
            }
        }
    }

    public final class d {
        private static final String h = "RewardVideoController_Listener";
        private static final int i = 0;
        private static final int j = 1;
        private static final int k = 2;
        private static final int l = 3;
        private WeakReference<com.smartdigimkt.e3.a> a;
        private volatile AtomicInteger b;
        private Handler c;
        private String d;
        private List<com.smartdigimkt.x.d> e;
        private boolean f;

        private void b(String str, String str2) {
            this.b.get();
            boolean unused = a.this.I0;
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            com.smartdigimkt.e3.a aVar = weakReference != null ? weakReference.get() : null;
            if (this.c != null) {
                if (a.this.I0) {
                    this.b.get();
                    boolean unused2 = a.this.I0;
                    return;
                }
                this.b.get();
                boolean unused3 = a.this.I0;
                a.this.I0 = true;
                if (aVar != null) {
                    Message messageObtain = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putString(com.smartdigimkt.b.b.z, str);
                    bundle.putString("unit_id", str2);
                    bundle.putBoolean("is_cached_campaign", true);
                    messageObtain.setData(bundle);
                    messageObtain.obj = str2;
                    messageObtain.what = 17;
                    this.c.sendMessage(messageObtain);
                }
            }
        }

        public void c(String str, String str2) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(a.d1);
            }
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            com.smartdigimkt.e3.a aVar = weakReference != null ? weakReference.get() : null;
            this.b.get();
            boolean unused = a.this.J0;
            if (this.b.get() == 2 || this.c == null) {
                return;
            }
            this.b.set(2);
            if (a.this.J0) {
                this.b.get();
                boolean unused2 = a.this.J0;
                return;
            }
            this.b.get();
            boolean unused3 = a.this.J0;
            a.this.J0 = true;
            if (aVar != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(com.smartdigimkt.b.b.z, str);
                bundle.putString("unit_id", str2);
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.c.sendMessage(messageObtain);
            }
        }

        public void d(String str, String str2) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(a.d1);
            }
            this.b.get();
            boolean unused = a.this.J0;
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            com.smartdigimkt.e3.a aVar = weakReference != null ? weakReference.get() : null;
            if (this.b.get() == 2 || this.c == null) {
                return;
            }
            if (this.b.get() == 1) {
                this.b.set(3);
            }
            if (a.this.J0) {
                this.b.get();
                boolean unused2 = a.this.J0;
                return;
            }
            this.b.get();
            boolean unused3 = a.this.J0;
            a.this.J0 = true;
            if (aVar != null) {
                Message messageObtain = Message.obtain();
                Bundle bundle = new Bundle();
                bundle.putString(com.smartdigimkt.b.b.z, str);
                bundle.putString("unit_id", str2);
                messageObtain.setData(bundle);
                messageObtain.obj = str2;
                messageObtain.what = 9;
                this.c.sendMessage(messageObtain);
            }
            if (a.this.K0) {
                this.b.set(2);
            }
        }

        private d(com.smartdigimkt.e3.a aVar, Handler handler, String str) {
            this.a = new WeakReference<>(aVar);
            this.b = new AtomicInteger(0);
            this.c = handler;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a() {
            return this.b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i2) {
            this.b.set(i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2) {
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            com.smartdigimkt.e3.a aVar = weakReference != null ? weakReference.get() : null;
            this.b.get();
            boolean unused = a.this.I0;
            if ((this.b.get() == 1 || this.b.get() == 3) && this.c != null) {
                if (!a.this.I0) {
                    this.b.get();
                    boolean unused2 = a.this.I0;
                    a.this.I0 = true;
                    if (aVar != null) {
                        Message messageObtain = Message.obtain();
                        Bundle bundle = new Bundle();
                        bundle.putString(com.smartdigimkt.b.b.z, str);
                        bundle.putString("unit_id", str2);
                        bundle.putBoolean("is_cached_campaign", false);
                        messageObtain.setData(bundle);
                        messageObtain.obj = str2;
                        messageObtain.what = 17;
                        this.c.sendMessage(messageObtain);
                        return;
                    }
                    return;
                }
                this.b.get();
                boolean unused3 = a.this.I0;
            }
        }

        private void b(String str) {
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            com.smartdigimkt.e3.a aVar = weakReference != null ? weakReference.get() : null;
            this.b.get();
            boolean unused = a.this.L0;
            if (this.b.get() == 2 || this.c == null) {
                return;
            }
            a.this.L0 = true;
            if (str.contains("resource load timeout")) {
                a.this.K0 = true;
            }
            if (a.this.L0 && a.this.K0 && !a.this.J0) {
                this.b.set(2);
                if (aVar != null) {
                    this.b.get();
                    boolean unused2 = a.this.L0;
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = str;
                    messageObtain.what = 16;
                    this.c.sendMessage(messageObtain);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(String str) {
            this.b.set(2);
            d(str);
        }

        private void d(String str) {
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            if (weakReference != null) {
                weakReference.get();
            }
            if (this.c != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = str;
                messageObtain.what = 18;
                this.c.sendMessage(messageObtain);
            }
        }

        public void a(String str) {
            Handler handler = this.c;
            if (handler != null) {
                handler.removeMessages(a.d1);
            }
            this.b.get();
            boolean unused = a.this.K0;
            WeakReference<com.smartdigimkt.e3.a> weakReference = this.a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            if ((this.b.get() == 1 || this.b.get() == 3) && this.c != null) {
                a.this.K0 = true;
                if (!a.this.M0 || str.contains("resource load timeout")) {
                    a.this.L0 = true;
                }
                if (a.this.J0) {
                    this.b.set(2);
                }
                if (a.this.K0 && a.this.L0 && !a.this.J0) {
                    this.b.set(2);
                    this.b.get();
                    boolean unused2 = a.this.K0;
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = str;
                    messageObtain.what = 16;
                    this.c.sendMessage(messageObtain);
                    return;
                }
                this.b.get();
                boolean unused3 = a.this.K0;
            }
        }

        public void a(boolean z) {
            this.f = z;
        }
    }

    public final class e extends com.smartdigimkt.b2.c {
        private a d;
        private Handler e;
        private int f;

        public void a() {
            a.this.y0.clear();
            this.d = null;
        }

        private e(a aVar, Handler handler) {
            this.f = 0;
            this.d = aVar;
            this.e = handler;
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onAdCloseWithIVReward(boolean z, int i) {
            try {
                a aVar = this.d;
                if (aVar == null || aVar.f0 == null) {
                    return;
                }
                this.d.z0 = false;
                try {
                    this.d.f0.onAdCloseWithIVReward(z, i);
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onAdShow() {
            a.this.A0 = false;
            try {
                a aVar = this.d;
                if (aVar != null) {
                    aVar.z0 = true;
                    if (this.d.Y != null) {
                        this.d.Y.D = "";
                    }
                    this.a = true;
                    if (this.d.f0 != null) {
                        if (a.this.t0) {
                            a.this.a();
                        }
                        this.d.f0.onAdShow();
                        this.f = 2;
                    }
                }
            } catch (Throwable th) {
                if (com.smartdigimkt.b.b.a) {
                    th.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onEndcardShow() {
            try {
                a aVar = this.d;
                if (aVar == null || aVar.f0 == null) {
                    return;
                }
                try {
                    this.d.f0.onEndcardShow();
                    com.smartdigimkt.z.b.b().a("_2", 2);
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                }
                this.f = 6;
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onShowFail(String str) {
            a.this.A0 = false;
            try {
                if (this.d != null) {
                    if (a.this.t0) {
                        a.this.a();
                    }
                    this.d.z0 = false;
                    this.b = true;
                    if (this.d.f0 != null) {
                        try {
                            if (a.this.N0 != null) {
                                a.this.N0.size();
                            }
                        } catch (Exception unused) {
                        }
                        try {
                            this.d.f0.onShowFail(str);
                        } catch (Exception e) {
                            if (com.smartdigimkt.b.b.a) {
                                e.printStackTrace();
                            }
                        }
                        this.f = 4;
                    }
                }
            } catch (Exception e2) {
                this.f = 0;
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onVideoAdClicked(com.smartdigimkt.x.d dVar) {
            try {
                a aVar = this.d;
                if (aVar == null || aVar.f0 == null) {
                    return;
                }
                try {
                    if (a.this.t0) {
                        a.this.a();
                    }
                    this.d.f0.onVideoAdClicked(dVar);
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void onVideoComplete() {
            try {
                a aVar = this.d;
                if (aVar == null || aVar.f0 == null) {
                    return;
                }
                try {
                    this.d.f0.onVideoComplete();
                } catch (Exception e) {
                    if (com.smartdigimkt.b.b.a) {
                        e.printStackTrace();
                    }
                }
                this.f = 5;
            } catch (Exception e2) {
                if (com.smartdigimkt.b.b.a) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
        public void a(boolean z, com.smartdigimkt.d3.c cVar) {
            try {
                a aVar = this.d;
                if (aVar == null || aVar.f0 == null) {
                    return;
                }
                if (cVar == null) {
                    cVar = com.smartdigimkt.d3.c.a(this.d.l0);
                }
                if (a.this.t0) {
                    a.this.a();
                    a.this.s();
                }
                this.d.f0.onAdClose(z, cVar.c(), cVar.a());
                this.f = 7;
                this.d.z0 = false;
                a();
            } catch (Exception e) {
                if (com.smartdigimkt.b.b.a) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void a() {
    }

    public List<com.smartdigimkt.x.d> f() {
        return this.O0;
    }

    public CopyOnWriteArrayList<com.smartdigimkt.x.d> g() {
        return this.N0;
    }

    public String h() {
        return "";
    }

    public d i() {
        return this.g0;
    }

    public String j() {
        return this.j0;
    }

    public String k() {
        com.smartdigimkt.g1.d dVar = this.Y;
        return dVar != null ? dVar.a(this.z0) : "";
    }

    public com.smartdigimkt.g1.d l() {
        return this.Y;
    }

    public com.smartdigimkt.f3.d m() {
        return this.Z;
    }

    public com.smartdigimkt.e3.a n() {
        return this.f0;
    }

    public String o() {
        return this.i0;
    }

    public boolean p() {
        return this.t0;
    }

    public boolean q() {
        return this.w0;
    }

    public boolean r() {
        return this.s0;
    }

    public void s() {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (!this.z0 || (concurrentHashMap = f29295i1) == null || concurrentHashMap.containsKey(k())) {
            return;
        }
        f29295i1.remove(k());
    }

    private void e() {
        com.smartdigimkt.g1.d dVar = new com.smartdigimkt.g1.d(this.X, this.j0, this.i0);
        this.Y = dVar;
        dVar.d(this.s0);
        this.Y.e(this.t0);
        if (this.s0) {
            this.Y.a(this.p0, this.q0, this.r0);
        }
        this.Y.a(this.Z);
    }

    public void b(boolean z) {
        this.t0 = z;
    }

    public void c(boolean z) {
        this.x0 = z;
    }

    public void d() {
        p.b();
    }

    @Override // com.smartdigimkt.c5.b
    public boolean isReady() {
        try {
            if (!b() && !this.t0) {
                return c();
            }
            return false;
        } catch (Throwable th) {
            if (com.smartdigimkt.b.b.a) {
                th.printStackTrace();
                return false;
            }
            return false;
        }
    }

    private boolean c() {
        if (this.Y == null) {
            e();
        }
        com.smartdigimkt.g1.d dVar = this.Y;
        if (dVar != null) {
            return dVar.isReady();
        }
        return false;
    }

    public void b(int i) {
        this.o0 = i;
    }

    public void a(boolean z) {
        this.s0 = z;
    }

    public void b(String str, String str2) {
        try {
            this.X = com.smartdigimkt.m6.b.p().k();
            this.i0 = str2;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            this.j0 = str;
            this.e0 = com.smartdigimkt.f3.c.b().c();
            p.a();
            n.b().a();
            j.b().a();
            com.smartdigimkt.f3.c.b().a(this.i0, this.s0);
            p.a();
            if (this.F0 == null) {
                this.F0 = com.smartdigimkt.v.c.a(com.smartdigimkt.m6.b.p().k());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void a(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str)) {
            x.d(this.X, "Anythink_ConfirmTitle" + this.i0, str.trim());
        }
        if (!TextUtils.isEmpty(str2)) {
            x.d(this.X, "Anythink_ConfirmContent" + this.i0, str2.trim());
        }
        if (!TextUtils.isEmpty(str4)) {
            x.d(this.X, "Anythink_CancelText" + this.i0, str4.trim());
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        x.d(this.X, "Anythink_ConfirmText" + this.i0, str3.trim());
    }

    public void a(int i, int i2, int i3) {
        this.p0 = i;
        this.q0 = i2;
        if (i2 == com.smartdigimkt.b0.a.y2) {
            this.r0 = i3 < 0 ? 5 : i3;
        }
        if (i2 == com.smartdigimkt.b0.a.x2) {
            this.r0 = i3 < 0 ? 80 : i3;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ivRewardEnable", 1);
            jSONObject.put("ivRewardMode", i == com.smartdigimkt.b0.a.v2 ? 0 : 1);
            jSONObject.put("ivRewardPlayValueMode", i2 == com.smartdigimkt.b0.a.x2 ? 0 : 1);
            jSONObject.put("ivRewardPlayValue", i3);
            com.smartdigimkt.n1.b.b().g(this.i0, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void b(com.smartdigimkt.x.e eVar) {
        try {
            a(eVar, 25);
        } catch (Exception e2) {
            try {
                b("load mv api error:" + e2.getMessage());
            } catch (Exception e3) {
                b(com.smartdigimkt.d0.b.b);
                if (com.smartdigimkt.b.b.a) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        if (this.g0 != null) {
            this.L0 = true;
            this.g0.a(str);
        }
    }

    private boolean b() {
        try {
            if (this.F0 == null) {
                this.F0 = com.smartdigimkt.v.c.a(com.smartdigimkt.m6.b.p().k());
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static void a(String str, int i) {
        try {
            if (g1 == null || !y.b(str)) {
                return;
            }
            g1.put(str, Integer.valueOf(i));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int a(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        try {
            if (!y.b(str) || (concurrentHashMap = g1) == null || !concurrentHashMap.containsKey(str) || (num = g1.get(str)) == null) {
                return 0;
            }
            return num.intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void a(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (concurrentHashMap = f29295i1) == null || concurrentHashMap.containsKey(str)) {
            return;
        }
        f29295i1.put(str, str2);
    }

    public void a(com.smartdigimkt.e3.a aVar) {
        this.f0 = aVar;
        this.g0 = new d(aVar, this.n0, this.i0);
    }

    public void a(com.smartdigimkt.x.e eVar) {
        if (eVar == null) {
            this.g0.c(com.smartdigimkt.d0.b.f);
            return;
        }
        if (this.g0 != null && this.g0.a() == 3) {
            this.G0 = false;
        } else {
            this.G0 = true;
            this.g0.a(1);
        }
        this.w0 = true;
        this.n0.removeMessages(c1);
        this.J0 = false;
        this.I0 = false;
        this.K0 = false;
        this.L0 = false;
        com.smartdigimkt.g1.c.b().c();
        try {
            this.Z = com.smartdigimkt.f3.c.b().a(com.smartdigimkt.u.a.f().a(), this.i0, this.s0);
            if (!TextUtils.isEmpty(this.j0)) {
                this.Z.f(this.j0);
            }
            int iW = this.Z.w() * 1000;
            if (this.n0 != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = d1;
                this.n0.sendMessageDelayed(messageObtain, iW);
            }
            this.D0 = this.Z.O();
            b(eVar);
        } catch (Exception e2) {
            if (this.g0 != null) {
                this.g0.a("load exception");
            }
            if (com.smartdigimkt.b.b.a) {
                e2.printStackTrace();
            }
        }
    }

    private List<com.smartdigimkt.x.d> a(String str, List<com.smartdigimkt.x.d> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            for (com.smartdigimkt.x.d dVar : list) {
                if (dVar != null && str.equals(dVar.e0())) {
                    arrayList.add(dVar);
                }
            }
        }
        return arrayList;
    }

    private void a(com.smartdigimkt.x.e eVar, int i) {
        try {
            com.smartdigimkt.g1.d dVar = this.Y;
            if (dVar == null || !this.i0.equals(dVar.k())) {
                com.smartdigimkt.g1.d dVar2 = new com.smartdigimkt.g1.d(this.X, this.j0, this.i0);
                this.Y = dVar2;
                dVar2.d(this.s0);
                this.Y.e(this.t0);
            }
            if (this.s0) {
                this.Y.a(this.p0, this.q0, this.r0);
            }
            this.Y.a(this.o0);
            this.Y.a(this.Z);
            b bVar = new b(this.Y, 1, true);
            c cVar = new c(this.Y, true);
            this.C0 = cVar;
            cVar.a(bVar);
            this.Y.a(this.C0);
            this.Y.a(eVar, i);
        } catch (Exception e2) {
            b(e2.getMessage());
        }
    }

    public com.smartdigimkt.d3.b a(int i) {
        com.smartdigimkt.f3.d dVar = this.Z;
        com.smartdigimkt.d3.b bVar = null;
        if (dVar != null) {
            int size = dVar.c().size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.Z.c().get(i2).a() == i) {
                    bVar = this.Z.c().get(i2);
                }
            }
        }
        return bVar;
    }

    private void a(Activity activity, String str, com.smartdigimkt.v6.a aVar) {
        try {
            if (this.Y == null) {
                e();
            }
            com.smartdigimkt.g1.d dVar = this.Y;
            if (dVar != null && dVar.isReady()) {
                e eVar = new e(this, this.n0);
                h1.put(this.i0, eVar);
                this.Y.a(activity, eVar, str, this.h0, this.o0, this.k0, aVar);
                this.A0 = false;
                return;
            }
            this.A0 = false;
            if (this.f0 != null) {
                try {
                    this.f0.onShowFail("can't show because load is failed");
                } catch (Exception e2) {
                    if (com.smartdigimkt.b.b.a) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            if (com.smartdigimkt.b.b.a) {
                e3.getLocalizedMessage();
            }
            if (this.f0 != null) {
                try {
                    this.f0.onShowFail("show exception");
                } catch (Exception unused) {
                    if (com.smartdigimkt.b.b.a) {
                        e3.printStackTrace();
                    }
                }
            }
            this.A0 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.app.Activity r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, com.smartdigimkt.v6.a r9) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.h1.a.a(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, com.smartdigimkt.v6.a):void");
    }

    public static void a(boolean z, boolean z2) {
        try {
            ConcurrentHashMap<String, e> concurrentHashMap = h1;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            if (z) {
                if (z2) {
                    com.smartdigimkt.a3.a.a(287);
                } else {
                    com.smartdigimkt.a3.a.b(287);
                }
            } else if (z2) {
                com.smartdigimkt.a3.a.a(94);
            } else {
                com.smartdigimkt.a3.a.b(94);
            }
            com.smartdigimkt.a3.a.a();
            com.smartdigimkt.a3.a.b();
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z, boolean z2, String str) {
        try {
            ConcurrentHashMap<String, e> concurrentHashMap = h1;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            if (z) {
                if (z2) {
                    com.smartdigimkt.a3.a.a(287);
                } else {
                    com.smartdigimkt.a3.a.b(287);
                }
            } else if (z2) {
                com.smartdigimkt.a3.a.a(94);
            } else {
                com.smartdigimkt.a3.a.b(94);
            }
            com.smartdigimkt.a3.a.a(str);
            com.smartdigimkt.a3.a.b();
        } catch (Throwable unused) {
        }
    }
}
