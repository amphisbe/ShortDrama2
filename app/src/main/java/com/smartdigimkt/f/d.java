package com.smartdigimkt.f;

import com.smartdigimkt.f1.p;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d implements com.smartdigimkt.d.b {
    protected static final String e = "NativeAdvancedShowListenerImpl";
    protected p a;
    protected com.smartdigimkt.x.d b;
    private boolean c;
    protected c d;

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
    }

    @Override // com.smartdigimkt.d.b
    public void onShowFailed(String str) {
    }

    @Override // com.smartdigimkt.d.b
    public void closeFullScreen() {
        p pVar = this.a;
        if (pVar != null) {
            pVar.closeFullScreen();
        }
    }

    @Override // com.smartdigimkt.d.b
    public void onAdClicked(com.smartdigimkt.x.d dVar) {
        p pVar = this.a;
        if (pVar == null || this.c) {
            return;
        }
        pVar.onClick(dVar);
    }

    @Override // com.smartdigimkt.d.b
    public void onClose() {
        p pVar = this.a;
        if (pVar != null) {
            pVar.onClose();
            c cVar = this.d;
            if (cVar != null) {
                cVar.D0 = false;
            }
        }
    }

    @Override // com.smartdigimkt.d.b
    public void onLeaveApp() {
        p pVar = this.a;
        if (pVar != null) {
            pVar.onLeaveApp();
        }
    }

    @Override // com.smartdigimkt.d.b
    public void onShowSuccessed() {
        c cVar = this.d;
        if (cVar != null) {
            cVar.D0 = true;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("load_to=");
        stringBuffer.append("0");
        stringBuffer.append("&");
        stringBuffer.append("allow_skip=");
        stringBuffer.append(this.d.g());
        stringBuffer.append("&");
        p pVar = this.a;
        if (pVar == null || this.c) {
            return;
        }
        pVar.onLogImpression();
    }

    @Override // com.smartdigimkt.d.b
    public void showFullScreen() {
        p pVar = this.a;
        if (pVar != null) {
            pVar.showFullScreen();
        }
    }

    public d(c cVar, p pVar, double d, com.smartdigimkt.x.d dVar) {
        this.d = cVar;
        this.a = pVar;
        this.b = dVar;
        this.c = a(d, dVar);
    }

    private boolean a(double d, com.smartdigimkt.x.d dVar) {
        long jG0;
        long jF0;
        try {
            com.smartdigimkt.n1.a aVarA = com.smartdigimkt.n1.b.b().a();
            if (aVarA != null) {
                jG0 = aVarA.G0() * 1000;
                jF0 = aVarA.F0() * 1000;
            } else {
                jG0 = 0;
                jF0 = 0;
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
