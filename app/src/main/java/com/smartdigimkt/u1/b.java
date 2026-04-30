package com.smartdigimkt.u1;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b implements com.smartdigimkt.s1.c {
    private com.smartdigimkt.f1.d a;
    private c b;
    private String c;
    private String d;

    public void a(com.smartdigimkt.f1.d dVar) {
        this.a = dVar;
    }

    public void a(String str) {
        this.d = str;
    }

    public b(c cVar) {
        this.b = cVar;
    }

    @Override // com.smartdigimkt.s1.c
    public void a(com.smartdigimkt.x.d dVar, int i) {
        c cVar;
        c cVar2 = this.b;
        if (cVar2 == null || !cVar2.g() || dVar == null) {
            return;
        }
        com.smartdigimkt.f1.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.onLoadSuccessed(i);
            this.a.isSupportZoomOut(dVar.D0() == 1);
        }
        this.b.c(false);
        new ArrayList().add(dVar);
        if (i != 2 || (cVar = this.b) == null) {
            return;
        }
        cVar.b(dVar, 0, true);
    }

    @Override // com.smartdigimkt.s1.c
    public void a(com.smartdigimkt.y.c cVar, int i) {
        c cVar2 = this.b;
        if (cVar2 == null || !cVar2.g()) {
            return;
        }
        String str = "";
        if (cVar != null) {
            String strJ = cVar.j();
            if (!TextUtils.isEmpty(strJ)) {
                str = strJ;
            }
        }
        com.smartdigimkt.f1.d dVar = this.a;
        if (dVar != null) {
            dVar.onLoadFailed(str, i);
        }
        this.b.c(false);
    }

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
    }
}
