package com.smartdigimkt.q8;

import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class c {
    String a;
    WeakReference<e> b;
    com.smartdigimkt.h7.c c;
    private boolean e = false;
    private Runnable d = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.e = false;
            c.this.b();
        }
    }

    public synchronized void c() {
        try {
            com.smartdigimkt.h7.c cVar = this.c;
            if (cVar != null) {
                cVar.c();
            }
            this.c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        try {
            if (TextUtils.isEmpty(this.a)) {
                return;
            }
            com.smartdigimkt.l8.e eVarA = com.smartdigimkt.k8.c.a().a(this.a);
            if (this.c != null) {
                c();
            }
            if (eVarA != null && eVarA.m() == 1) {
                this.e = true;
                long jN = eVarA.n();
                if (jN <= 2000) {
                    jN = 2000;
                }
                com.smartdigimkt.h7.c cVar = new com.smartdigimkt.h7.c(jN, this.d, false);
                this.c = cVar;
                cVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        WeakReference<e> weakReference = this.b;
        e eVar = weakReference != null ? weakReference.get() : null;
        if (eVar != null) {
            eVar.timeUpRefreshView();
        } else {
            c();
        }
    }

    public c(e eVar) {
        this.b = new WeakReference<>(eVar);
    }

    public void a(String str) {
        this.a = str;
    }

    public boolean a() {
        return this.e;
    }
}
