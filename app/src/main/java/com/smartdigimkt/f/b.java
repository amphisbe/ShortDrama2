package com.smartdigimkt.f;

import android.text.TextUtils;
import com.smartdigimkt.f1.p;
import com.smartdigimkt.x.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b implements com.smartdigimkt.d.a {
    private p a;
    private c b;

    public void a(String str) {
    }

    public void a(p pVar) {
        this.a = pVar;
    }

    public b(c cVar) {
        this.b = cVar;
    }

    @Override // com.smartdigimkt.d.a
    public void a(com.smartdigimkt.x.d dVar, int i) {
        c cVar;
        c cVar2 = this.b;
        if (cVar2 == null || !cVar2.h() || dVar == null) {
            return;
        }
        p pVar = this.a;
        if (pVar != null && this.b != null) {
            pVar.onLoadSuccessed();
        }
        this.b.a(false);
        new ArrayList().add(dVar);
        if (i != 2 || (cVar = this.b) == null) {
            return;
        }
        cVar.a(dVar, true);
    }

    public void a(h hVar, int i, com.smartdigimkt.x.d dVar) {
        c cVar = this.b;
        if (cVar == null || !cVar.h()) {
            return;
        }
        p pVar = this.a;
        if (pVar != null) {
            pVar.onLoadFailed(hVar != null ? hVar.f() : "");
        }
        this.b.a(false);
    }

    @Override // com.smartdigimkt.d.a
    public void a(com.smartdigimkt.y.c cVar, int i) {
        c cVar2 = this.b;
        if (cVar2 == null || !cVar2.h()) {
            return;
        }
        String str = "";
        if (cVar != null) {
            String strJ = cVar.j();
            if (!TextUtils.isEmpty(strJ)) {
                str = strJ;
            }
        }
        p pVar = this.a;
        if (pVar != null) {
            pVar.onLoadFailed(str);
        }
        this.b.a(false);
    }

    public void a() {
        if (this.a != null) {
            this.a = null;
        }
        if (this.b != null) {
            this.b = null;
        }
    }
}
