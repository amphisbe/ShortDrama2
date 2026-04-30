package com.smartdigimkt.o3;

import com.smartdigimkt.m3.g;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class b implements g.d {
    g.d a;
    boolean b = false;
    boolean c = false;
    boolean d = false;
    private final AtomicBoolean e;
    private boolean f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.d dVar = b.this.a;
            if (dVar != null) {
                dVar.clickStartUI();
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.o3.b$b, reason: collision with other inner class name */
    public class RunnableC0826b implements Runnable {
        public RunnableC0826b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.d dVar = b.this.a;
            if (dVar != null) {
                dVar.clickEndUI();
            }
        }
    }

    public void a(g.d dVar) {
        this.a = dVar;
    }

    public void c() {
        this.b = false;
        this.c = false;
        this.d = false;
    }

    public void a() {
        this.a = null;
        this.e.set(false);
        this.f = true;
    }

    public boolean b() {
        return this.e.get();
    }

    @Override // com.smartdigimkt.m3.g.d
    public void clickCallback() {
        if (this.f || this.b) {
            return;
        }
        this.b = true;
        g.d dVar = this.a;
        if (dVar != null) {
            dVar.clickCallback();
        }
    }

    @Override // com.smartdigimkt.m3.g.d
    public void clickEndUI() {
        this.e.set(false);
        if (this.f || this.d) {
            return;
        }
        this.d = true;
        com.smartdigimkt.l7.b.a().e(new RunnableC0826b());
    }

    @Override // com.smartdigimkt.m3.g.d
    public void clickStartUI() {
        if (this.f || this.c) {
            return;
        }
        this.c = true;
        com.smartdigimkt.l7.b.a().e(new a());
    }

    public void d() {
        this.e.set(true);
        c();
    }

    @Override // com.smartdigimkt.m3.g.d
    public void deeplinkCallback(boolean z) {
        g.d dVar;
        if (this.f || (dVar = this.a) == null) {
            return;
        }
        dVar.deeplinkCallback(z);
    }

    @Override // com.smartdigimkt.m3.g.d
    public boolean openInternalWebView(String str, IOfferClickHandler iOfferClickHandler) {
        g.d dVar = this.a;
        if (dVar != null) {
            return dVar.openInternalWebView(str, iOfferClickHandler);
        }
        return false;
    }

    public b() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = false;
        atomicBoolean.set(false);
        this.f = false;
        c();
    }
}
