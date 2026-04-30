package com.smartdigimkt.u8;

import android.text.TextUtils;
import com.smartdigimkt.s8.a;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class d extends com.smartdigimkt.s8.c {

    public class a implements com.smartdigimkt.f5.c {
        final /* synthetic */ com.smartdigimkt.h5.c a;
        final /* synthetic */ com.smartdigimkt.s8.b b;

        @Override // com.smartdigimkt.f5.c
        public void a() {
            if (!this.a.isReady()) {
                this.b.a(com.smartdigimkt.v7.b.a("20001", "load fill but ad not ready."));
                d.this.d(this.b);
            } else {
                com.smartdigimkt.s8.d dVar = new com.smartdigimkt.s8.d();
                dVar.a(this.a);
                this.b.a(dVar);
                d.this.e(this.b);
            }
        }

        @Override // com.smartdigimkt.f5.c
        public void b() {
        }

        public a(com.smartdigimkt.h5.c cVar, com.smartdigimkt.s8.b bVar) {
            this.a = cVar;
            this.b = bVar;
        }

        @Override // com.smartdigimkt.f5.c
        public void a(com.smartdigimkt.v3.h hVar) {
            if (hVar != null) {
                this.b.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.j, hVar.c()));
            } else {
                this.b.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.j, "The ad load failed."));
            }
            d.this.d(this.b);
        }
    }

    private String f(com.smartdigimkt.s8.b bVar) {
        return bVar == null ? "load context is null" : bVar.m() == null ? "place strategy is null" : bVar.q() == null ? "unit group info is null" : bVar.e() == null ? "ad request info is null" : "";
    }

    @Override // com.smartdigimkt.s8.c
    public boolean b(com.smartdigimkt.s8.b bVar) {
        SDMAdRequest sDMAdRequestC = bVar.c();
        int i = bVar.i();
        com.smartdigimkt.v6.a aVarE = bVar.e();
        String strF = f(bVar);
        if (!TextUtils.isEmpty(strF)) {
            bVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.j, "load fail:" + strF));
            return false;
        }
        aVarE.t = bVar.m().D();
        Map<String, Object> extraMap = sDMAdRequestC.getExtraMap();
        String strA = com.smartdigimkt.n8.h.a(extraMap, a.C0852a.e, "");
        boolean zA = com.smartdigimkt.n8.h.a(extraMap, "isDefaultOffer", false);
        if (TextUtils.isEmpty(strA)) {
            bVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.j, "load fail: offerId is null"));
            return false;
        }
        com.smartdigimkt.h5.c gVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new com.smartdigimkt.h5.g(bVar.g(), aVarE, strA, zA) : new com.smartdigimkt.h5.d(bVar.g(), aVarE, strA, zA) : new com.smartdigimkt.h5.b(bVar.g(), aVarE, strA, zA) : new com.smartdigimkt.h5.f(bVar.g(), aVarE, strA, zA) : new com.smartdigimkt.h5.e(bVar.g(), aVarE, strA, zA);
        if (gVar != null) {
            Map<String, Object> customEventMap = sDMAdRequestC.getCustomEventMap();
            if (customEventMap == null) {
                customEventMap = new HashMap<>();
            }
            gVar.a(customEventMap);
            gVar.a(new a(gVar, bVar));
        } else {
            bVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.j, "not support format:" + aVarE.b));
        }
        return false;
    }
}
