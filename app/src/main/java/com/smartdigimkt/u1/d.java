package com.smartdigimkt.u1;

import android.text.TextUtils;
import com.smartdigimkt.f1.e;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d implements com.smartdigimkt.s1.d {
    private static final String f = "SplashShowListenerImpl";
    private e a;
    private com.smartdigimkt.x.d b;
    private boolean c;
    private c d;
    private Runnable e = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.onShowFailed("show timeout!");
        }
    }

    public void a(int i, int i2, int i3) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.onZoomOutPlayStart();
        }
    }

    @Override // com.smartdigimkt.s1.d
    public void onDismiss(int i) {
        if (i != 1 && i != 2 && i != 6 && i != 11) {
            i = -999;
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.onDismiss(i);
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.z0 = false;
        }
    }

    @Override // com.smartdigimkt.s1.d
    public void onAdClicked(com.smartdigimkt.x.d dVar) {
        e eVar = this.a;
        if (eVar == null || this.c) {
            return;
        }
        eVar.onAdClicked(dVar);
    }

    @Override // com.smartdigimkt.s1.d
    public void onAdTick(long j) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.onAdTick(j);
        }
    }

    @Override // com.smartdigimkt.s1.d
    public void onShowFailed(String str) {
        c cVar = this.d;
        if (cVar != null) {
            cVar.z0 = false;
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.onShowFailed(str);
        }
    }

    @Override // com.smartdigimkt.s1.d
    public void onShowSuccessed() {
        if (this.e != null) {
            com.smartdigimkt.l7.b.a().a(this.e);
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.z0 = true;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("load_to=");
        stringBuffer.append(this.d.e());
        stringBuffer.append("&");
        stringBuffer.append("allow_skip=");
        stringBuffer.append(this.d.f() ? 1 : 0);
        stringBuffer.append("&");
        stringBuffer.append("countdown=");
        stringBuffer.append(this.d.d());
        stringBuffer.append("&");
        e eVar = this.a;
        if (eVar == null || this.c) {
            return;
        }
        eVar.onShowSuccessed();
    }

    public d(c cVar, e eVar, double d, com.smartdigimkt.x.d dVar) {
        this.d = cVar;
        this.a = eVar;
        this.b = dVar;
        this.c = a(d, dVar);
    }

    public void a(int i, int i2) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.onZoomOutPlayFinish();
        }
    }

    public void b() {
        com.smartdigimkt.l7.b.a().b(this.e, 10000L);
    }

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
    }

    private boolean a(double d, com.smartdigimkt.x.d dVar) {
        long jG0;
        long jF0;
        com.smartdigimkt.n1.a aVarC;
        try {
            String strA = com.smartdigimkt.u.a.f().a();
            if (TextUtils.isEmpty(strA) || (aVarC = com.smartdigimkt.n1.b.b().c(strA)) == null) {
                jG0 = 0;
                jF0 = 0;
            } else {
                jG0 = aVarC.G0() * 1000;
                jF0 = aVarC.F0() * 1000;
            }
            if (dVar != null) {
                if (dVar.a(jF0, jG0)) {
                    dVar.k0(1);
                    return true;
                }
                dVar.k0(0);
            }
        } catch (Exception unused) {
        }
        return (dVar == null || dVar.D2() || d == 1.0d || new Random().nextDouble() <= d) ? false : true;
    }
}
