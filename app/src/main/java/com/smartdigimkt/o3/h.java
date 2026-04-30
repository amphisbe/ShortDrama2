package com.smartdigimkt.o3;

import android.text.TextUtils;
import com.smartdigimkt.o3.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class h extends a {
    @Override // com.smartdigimkt.o3.a, com.smartdigimkt.o3.m
    public n a() {
        k kVar = this.e;
        if (kVar == null) {
            return n.a(false, "JumpUrlClickAction empty mOfferClickReportNotify");
        }
        com.smartdigimkt.v3.l lVarA = kVar.a();
        if (lVarA == null) {
            return n.a(false, "JumpUrlClickAction empty mOfferClickReportNotify");
        }
        lVarA.k = new com.smartdigimkt.v3.b();
        com.smartdigimkt.v3.g gVarB = b();
        lVarA.k.a = gVarB != null ? gVarB.c : "";
        if (!TextUtils.isEmpty(this.c.A())) {
            String strA = this.c.A();
            String str = this.d.f;
            String strReplaceAll = strA.replaceAll("\\{req_id\\}", str != null ? str : "");
            if (com.smartdigimkt.q3.d.b(this.b, strReplaceAll, this.c, this.d)) {
                com.smartdigimkt.v3.a aVar = lVarA.i;
                if (aVar != null) {
                    aVar.i = true;
                }
                k kVar2 = this.e;
                if (kVar2 != null) {
                    kVar2.b();
                }
                com.smartdigimkt.i7.d.a(this.d, this.c, strReplaceAll, "1", 1, 0);
                b bVar = this.f;
                if (bVar != null) {
                    bVar.clickStartUI();
                    this.f.clickCallback();
                    this.f.deeplinkCallback(true);
                    this.f.clickEndUI();
                }
                return n.a(true, "JumpUrlClickAction execute success");
            }
            com.smartdigimkt.i7.d.a(this.d, this.c, strReplaceAll, "0", 1, 0);
        }
        return n.a(false, "JumpUrlClickAction execute fail");
    }

    public h(a.C0825a c0825a) {
        super(c0825a);
    }
}
