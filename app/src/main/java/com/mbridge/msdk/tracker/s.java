package com.mbridge.msdk.tracker;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class s {
    private final c a;
    private final int b;
    private final int c;
    private final int d;
    private final k e;
    private Handler i;
    private final AtomicInteger f = new AtomicInteger(0);
    private final AtomicInteger g = new AtomicInteger(0);
    private final Object h = new Object();
    private boolean j = true;
    private long k = 0;
    private volatile boolean l = false;
    private volatile boolean m = false;

    public static final class b extends Handler {
        private final s a;

        private void a(String str) {
            this.a.e.v();
            this.a.g.addAndGet(0);
            this.a.a.b();
        }

        private void b() {
            try {
                removeMessages(1);
                removeMessages(6);
                removeMessages(2);
                removeMessages(3);
            } catch (Exception unused) {
                if (com.mbridge.msdk.tracker.a.a) {
                    this.a.e.v();
                }
            }
            if (this.a.g()) {
                return;
            }
            try {
                sendMessageDelayed(Message.obtain(this, 1), y.a(this.a.f.get(), this.a.k, this.a.c));
            } catch (Exception unused2) {
                if (com.mbridge.msdk.tracker.a.a) {
                    this.a.e.v();
                }
            }
        }

        private synchronized void a() {
            try {
                this.a.h();
            } catch (Exception unused) {
                if (com.mbridge.msdk.tracker.a.a) {
                    this.a.e.v();
                }
            }
        }

        public b(Looper looper, s sVar) {
            super(looper);
            this.a = sVar;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            e eVar;
            super.dispatchMessage(message);
            int i = message.what;
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            b();
                            if (com.mbridge.msdk.tracker.a.a) {
                                a("触发上报（timer）当前 Event 数量：");
                            }
                            a();
                            return;
                        }
                        this.a.k();
                        b();
                        if (com.mbridge.msdk.tracker.a.a) {
                            a("触发上报（flush）当前 Event 数量：");
                        }
                        a();
                        return;
                    }
                    Object obj = message.obj;
                    if (obj instanceof e) {
                        eVar = (e) obj;
                    } else {
                        eVar = null;
                    }
                    if (com.mbridge.msdk.tracker.a.a && !y.b(eVar)) {
                        a(String.format("收到 Event( %s )，当前 Event 数量：", eVar.b()));
                    }
                    if (!y.a(eVar) && !this.a.f()) {
                        return;
                    }
                    b();
                    if (com.mbridge.msdk.tracker.a.a) {
                        a("触发上报（notice check）当前 Event 数量：");
                    }
                    a();
                    return;
                }
                if (com.mbridge.msdk.tracker.a.a) {
                    a("触发删除 当前 Event 数量：");
                }
                this.a.a();
                sendMessageDelayed(Message.obtain(this, 5), 120000L);
                return;
            }
            b();
            if (com.mbridge.msdk.tracker.a.a) {
                a("触发上报（report result）当前 Event 数量：");
            }
            a();
        }
    }

    public static final class a implements r {
        private final Handler a;
        private final s b;

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar) {
            this.b.b(tVar.a());
            this.b.i();
            this.b.k = 0L;
            if (this.b.f()) {
                Handler handler = this.a;
                handler.sendMessage(Message.obtain(handler, 2));
            }
            if (com.mbridge.msdk.tracker.a.a) {
                this.b.e.v();
                tVar.a().size();
                this.b.g.addAndGet(0);
                this.b.a.b();
            }
        }

        public a(Handler handler, s sVar) {
            this.a = handler;
            this.b = sVar;
        }

        @Override // com.mbridge.msdk.tracker.r
        public void a(t tVar, int i, String str) {
            this.b.a(tVar.a(), str);
            this.b.k = System.currentTimeMillis();
            int iD = this.b.d();
            if (iD <= 10) {
                this.a.removeMessages(3);
                Handler handler = this.a;
                handler.sendMessageDelayed(Message.obtain(handler, 3), ((long) iD) * 1000);
            }
            if (com.mbridge.msdk.tracker.a.a) {
                this.b.e.v();
                tVar.a().size();
                this.b.g.addAndGet(0);
                this.b.a.b();
            }
        }
    }

    private List<i> c() {
        return this.a.a(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        return this.f.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        List<i> listC = c();
        if (y.b((List<?>) listC)) {
            if (com.mbridge.msdk.tracker.a.a) {
                this.e.v();
                return;
            }
            return;
        }
        a(listC);
        this.g.addAndGet(-listC.size());
        boolean zA = false;
        if (com.mbridge.msdk.tracker.a.a) {
            this.e.v();
            this.g.addAndGet(0);
            this.a.b();
        }
        try {
            zA = this.e.a();
        } catch (IllegalStateException unused) {
            if (com.mbridge.msdk.tracker.a.a) {
                this.e.v();
            }
        }
        if (!zA) {
            if (com.mbridge.msdk.tracker.a.a) {
                this.e.v();
                return;
            }
            return;
        }
        o oVarM = this.e.m();
        oVarM.a(new a(this.i, this));
        Map<String, String> map = new HashMap<>();
        try {
            map = this.e.f().a(this.e.u(), listC, this.e.o());
        } catch (Exception unused2) {
            if (com.mbridge.msdk.tracker.a.a) {
                this.e.v();
            }
        }
        oVarM.b(new t(listC), map, y.a(listC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f.set(0);
    }

    private void l() {
        this.a.c();
    }

    public void b() {
        this.i.removeMessages(1);
        Handler handler = this.i;
        handler.sendMessage(Message.obtain(handler, 7));
    }

    public void e() {
        this.g.incrementAndGet();
    }

    public boolean f() {
        return this.g.addAndGet(0) >= this.b;
    }

    public boolean g() {
        return this.j;
    }

    public void j() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper(), this);
        this.i = bVar;
        bVar.sendMessageDelayed(Message.obtain(bVar, 5), 5000L);
        Handler handler = this.i;
        handler.sendMessageDelayed(Message.obtain(handler, 1), this.c);
        this.j = false;
    }

    public void k() {
        synchronized (this.h) {
            try {
                if (!this.l) {
                    this.l = true;
                    l();
                }
                if (!this.m) {
                    this.m = true;
                    this.g.addAndGet(this.a.b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public s(k kVar) {
        this.a = kVar.d();
        this.b = kVar.i();
        this.c = kVar.l();
        this.d = kVar.j();
        this.e = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(List<i> list) {
        if (y.b((List<?>) list)) {
            return;
        }
        this.a.c(list);
    }

    public void a(e eVar) {
        if (this.i.hasMessages(6)) {
            return;
        }
        long jA = y.a(this.f.get(), this.k, this.c);
        if (jA > this.c) {
            Handler handler = this.i;
            handler.sendMessageDelayed(Message.obtain(handler, 6, eVar), (long) (jA * 0.1f));
        } else {
            Handler handler2 = this.i;
            handler2.sendMessage(Message.obtain(handler2, 6, eVar));
        }
    }

    private void a(List<i> list) {
        this.a.b(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (com.mbridge.msdk.tracker.a.a) {
            return;
        }
        this.a.a();
        if (com.mbridge.msdk.tracker.a.a) {
            this.e.v();
            this.g.addAndGet(0);
            this.a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<i> list, String str) {
        if (y.b((List<?>) list)) {
            return;
        }
        int i = 0;
        for (i iVar : list) {
            if (!y.b(iVar)) {
                boolean z = !iVar.g() && iVar.c() >= this.d;
                boolean z2 = !iVar.h() && iVar.b() < System.currentTimeMillis();
                if (!z && !z2) {
                    iVar.a(iVar.c() + 1);
                    iVar.b(3);
                    iVar.a(str);
                    i++;
                } else {
                    iVar.b(-1);
                }
            }
        }
        this.a.a(list);
        this.g.addAndGet(i);
    }
}
