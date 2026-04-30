package com.smartdigimkt.o3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.sdk.api.IOfferClickHandler;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class a implements m {
    final String a = d.class.getSimpleName();
    Context b;
    com.smartdigimkt.w6.f c;
    com.smartdigimkt.v6.a d;
    k e;
    b f;
    public IOfferClickHandler g;

    /* JADX INFO: renamed from: com.smartdigimkt.o3.a$a, reason: collision with other inner class name */
    public static class C0825a {
        public Context a;
        public com.smartdigimkt.w6.f b;
        public com.smartdigimkt.v6.a c;
        public k d;
        public b e;
        public IOfferClickHandler f;
    }

    @Override // com.smartdigimkt.o3.m
    public n a() {
        return n.a(false, "not support");
    }

    @Override // com.smartdigimkt.o3.m
    public void destroy() {
    }

    @Override // com.smartdigimkt.o3.m
    public n a(String str, e eVar) {
        return n.a(false, "not support");
    }

    public com.smartdigimkt.v3.g b() {
        if (this.c == null) {
            return null;
        }
        return com.smartdigimkt.m3.h.a().a(this.c.O(), this.c.L());
    }

    public a(C0825a c0825a) {
        if (c0825a != null) {
            this.b = c0825a.a;
            this.c = c0825a.b;
            this.d = c0825a.c;
            this.e = c0825a.d;
            this.f = c0825a.e;
            this.g = c0825a.f;
        }
    }

    public n a(com.smartdigimkt.v3.l lVar) {
        com.smartdigimkt.w6.f fVar = this.c;
        if (fVar != null && !TextUtils.isEmpty(fVar.X())) {
            boolean zA = com.smartdigimkt.q3.d.a(this.b, this.c.X());
            if (lVar != null) {
                lVar.k = new com.smartdigimkt.v3.b();
                com.smartdigimkt.v3.g gVarB = b();
                lVar.k.a = gVarB != null ? gVarB.c : "";
                com.smartdigimkt.v3.a aVar = lVar.i;
                if (aVar != null) {
                    aVar.j = zA ? 5 : aVar.j;
                }
            }
            if (zA) {
                k kVar = this.e;
                if (kVar != null) {
                    kVar.b();
                }
                com.smartdigimkt.m3.f.a(25, this.c, lVar);
                b bVar = this.f;
                if (bVar != null) {
                    bVar.clickEndUI();
                }
                return n.a(true, "ClickUrlClickAction execute success with openApp");
            }
            com.smartdigimkt.m3.f.a(26, this.c, lVar);
        }
        return null;
    }
}
