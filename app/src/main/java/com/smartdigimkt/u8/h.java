package com.smartdigimkt.u8;

import android.text.TextUtils;
import com.smartdigimkt.k8.c;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.n8.n;
import com.smartdigimkt.n8.s;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.u7.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class h extends com.smartdigimkt.s8.c {

    public class a implements c.a {
        final /* synthetic */ com.smartdigimkt.s8.b a;
        final /* synthetic */ com.smartdigimkt.l8.e b;
        final /* synthetic */ com.smartdigimkt.a7.a c;

        @Override // com.smartdigimkt.k8.c.a
        public void a() {
        }

        @Override // com.smartdigimkt.k8.c.a
        public void b() {
        }

        public a(com.smartdigimkt.s8.b bVar, com.smartdigimkt.l8.e eVar, com.smartdigimkt.a7.a aVar) {
            this.a = bVar;
            this.b = eVar;
            this.c = aVar;
        }

        @Override // com.smartdigimkt.k8.c.a
        public void a(com.smartdigimkt.l8.e eVar) {
        }

        @Override // com.smartdigimkt.k8.c.a
        public void b(com.smartdigimkt.l8.e eVar) {
            com.smartdigimkt.v7.a aVarA = h.this.a(this.a, eVar);
            if (aVarA != null) {
                this.a.a(aVarA);
                h.this.a(this.a);
                return;
            }
            this.a.g(System.currentTimeMillis());
            com.smartdigimkt.a7.a aVarD = this.a.d();
            if (aVarD != null) {
                if (eVar == this.b) {
                    aVarD.j(1);
                } else {
                    aVarD.j(2);
                }
            }
            s.a(aVarD, eVar);
            com.smartdigimkt.i7.c.a(this.a.g()).a(10, aVarD);
            h.this.a(this.a);
        }

        @Override // com.smartdigimkt.k8.c.a
        public void a(AdError adError) {
            if (adError != null) {
                n.a(a.r.o, this.a.n(), com.smartdigimkt.n8.f.a(String.valueOf(this.a.i())), adError.getErrorInfo());
                this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.f, adError.getErrorInfo()));
            } else {
                this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.f));
            }
            this.a.g(System.currentTimeMillis());
            s.a(this.a.d(), this.b);
            com.smartdigimkt.i7.c.a(this.a.g()).a(10, this.c);
            h.this.a(this.a);
        }
    }

    @Override // com.smartdigimkt.s8.c
    public boolean b(com.smartdigimkt.s8.b bVar) {
        if (bVar.t()) {
            return true;
        }
        com.smartdigimkt.k8.a.e().i();
        bVar.a(com.smartdigimkt.n8.f.a(bVar.g()));
        bVar.a(System.currentTimeMillis());
        String strN = bVar.n();
        com.smartdigimkt.l8.e eVarA = com.smartdigimkt.k8.c.a().a(strN);
        com.smartdigimkt.a7.a aVarA = s.a(bVar);
        s.a(aVarA, eVarA);
        bVar.a(aVarA);
        com.smartdigimkt.k8.c.a().a(new a.b(strN).a(eVarA).a(new a(bVar, eVarA, aVarA)).a());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.smartdigimkt.v7.a a(com.smartdigimkt.s8.b bVar, com.smartdigimkt.l8.e eVar) {
        String str;
        int i;
        int iV;
        if (eVar == null) {
            return com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.f, "The placeStrategy is null.");
        }
        com.smartdigimkt.l8.f fVarJ = eVar.j();
        if (fVarJ == null) {
            str = "The placeStrategy does not has ADX ad source.";
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str) && (i = bVar.i()) != (iV = eVar.v())) {
            str = "Format corresponding to API: " + com.smartdigimkt.n8.f.a(String.valueOf(i)) + ", Format corresponding to placement strategy: " + com.smartdigimkt.n8.f.a(String.valueOf(iV));
        }
        if (TextUtils.isEmpty(str) && !eVar.U()) {
            str = "Placement Ads switch is close.";
        }
        bVar.a(fVarJ);
        bVar.a(eVar);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.f, str);
    }
}
