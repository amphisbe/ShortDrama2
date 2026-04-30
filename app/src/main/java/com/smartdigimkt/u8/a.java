package com.smartdigimkt.u8;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.smartdigimkt.n8.s;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.y4.d;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a extends com.smartdigimkt.s8.c {

    /* JADX INFO: renamed from: com.smartdigimkt.u8.a$a, reason: collision with other inner class name */
    public class C0896a implements com.smartdigimkt.f5.c {
        final /* synthetic */ com.smartdigimkt.y4.c a;
        final /* synthetic */ com.smartdigimkt.s8.b b;

        @Override // com.smartdigimkt.f5.c
        public void a() {
            if (!this.a.m()) {
                this.b.a(com.smartdigimkt.v7.b.a("20001", "load fill but ad not ready."));
                a.this.d(this.b);
                return;
            }
            com.smartdigimkt.s8.d dVar = new com.smartdigimkt.s8.d();
            dVar.a(this.a);
            this.b.a(dVar);
            s.a(this.b.d(), this.b, this.a);
            com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(2, this.b.d());
            if (!this.b.t()) {
                com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(12, this.b.d());
            }
            a.this.e(this.b);
        }

        @Override // com.smartdigimkt.f5.c
        public void b() {
        }

        public C0896a(com.smartdigimkt.y4.c cVar, com.smartdigimkt.s8.b bVar) {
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
            a.this.d(this.b);
        }
    }

    private com.smartdigimkt.y4.d a(Context context, int i, Map<String, Object> map, SDMAdRequest sDMAdRequest, com.smartdigimkt.v6.a aVar) {
        int i2;
        int iJ;
        Object obj;
        int iC;
        if (map == null || map.isEmpty()) {
            return null;
        }
        int i3 = 0;
        i3 = 0;
        i3 = 0;
        if (i == 0) {
            int iA = com.smartdigimkt.n8.h.a(map, "close_button", 0);
            int iA2 = com.smartdigimkt.n8.h.a(map, "v_m", 0);
            String strA = com.smartdigimkt.n8.h.a(map, "video_autoplay", "1");
            boolean zEquals = TextUtils.equals("1", com.smartdigimkt.n8.h.e(map, MBridgeConstans.PROPERTIES_LAYOUT_TYPE));
            JSONArray jSONArrayA = zEquals ? com.smartdigimkt.k3.c.d().a(map) : null;
            if (zEquals) {
                i3 = iA2;
            } else if (sDMAdRequest != null && !TextUtils.isEmpty(sDMAdRequest.getNativeVideoAutoPlay())) {
                strA = sDMAdRequest.getNativeVideoAutoPlay();
            }
            int adHeight = -2;
            if (sDMAdRequest != null) {
                adWidth = sDMAdRequest.getAdWidth() != 0 ? sDMAdRequest.getAdWidth() : -1;
                if (sDMAdRequest.getAdHeight() != 0) {
                    adHeight = sDMAdRequest.getAdHeight();
                }
            }
            if (adWidth > 0 && adWidth > (iJ = com.smartdigimkt.n8.c.j(context))) {
                adWidth = iJ;
            }
            if (adHeight > 0 && adHeight > (i2 = com.smartdigimkt.n8.c.i(context))) {
                adHeight = i2;
            }
            return new d.a().g(iA).d(adWidth).c(adHeight).c(strA).a(jSONArrayA).e(i3).a();
        }
        if (i == 1) {
            return new d.a().e(com.smartdigimkt.n8.h.a(map, "v_m", 0)).h(com.smartdigimkt.n8.h.a(map, "s_c_t", -1)).a();
        }
        char c = 2;
        if (i == 2) {
            d.a aVarA = new d.a().g(com.smartdigimkt.n8.h.a(map, "close_button", 0)).a(com.smartdigimkt.n8.h.a(map, "size", "320x50"));
            if (sDMAdRequest != null) {
                aVarA.d(sDMAdRequest.getAdWidth()).c(sDMAdRequest.getAdHeight());
            }
            return aVarA.a();
        }
        if (i != 3) {
            if (i != 4) {
                return null;
            }
            return new d.a().f(com.smartdigimkt.n8.h.a(map, "orientation", 1)).b(com.smartdigimkt.n8.h.a(map, com.smartdigimkt.o1.b.l3, 5) * 1000).a((map.containsKey("allows_skip") && (iC = com.smartdigimkt.n8.h.c(map, "allows_skip")) != 0 && iC == 1) ? 0 : 1).i(com.smartdigimkt.n8.h.a(map, "end_cls", 1)).a();
        }
        d.a aVarH = new d.a().b(com.smartdigimkt.n8.h.a(map, "inter_type", "1")).e(com.smartdigimkt.n8.h.a(map, "v_m", 0)).h(com.smartdigimkt.n8.h.a(map, "s_c_t", -1));
        if (aVar == null || aVar.j != 67) {
            c = 0;
        } else if (map.containsKey("unit_type") && (obj = map.get("unit_type")) != null && Integer.parseInt(obj.toString()) != 0) {
            c = 1;
        }
        if (c > 0) {
            aVarH.a(c == 1);
        }
        return aVarH.a();
    }

    private String f(com.smartdigimkt.s8.b bVar) {
        return bVar == null ? "load context is null" : bVar.f() == null ? "bidding result is null" : bVar.m() == null ? "place strategy is null" : bVar.q() == null ? "unit group info is null" : bVar.e() == null ? "ad request info is null" : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0173  */
    @Override // com.smartdigimkt.s8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(com.smartdigimkt.s8.b r15) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u8.a.b(com.smartdigimkt.s8.b):boolean");
    }

    private void a(com.smartdigimkt.v6.a aVar, int i, Map<String, Object> map, SDMAdRequest sDMAdRequest) {
        if (aVar != null) {
            if (i == 0) {
                aVar.w = TextUtils.equals("1", com.smartdigimkt.n8.h.e(map, MBridgeConstans.PROPERTIES_LAYOUT_TYPE));
                com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                if (aVarB != null) {
                    aVar.v = aVarB.L0();
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            int iA = com.smartdigimkt.n8.h.a(map, "orientation", 1);
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("orientation", Integer.valueOf(iA));
            if (sDMAdRequest != null) {
                map2.put("key_width", Integer.valueOf(sDMAdRequest.getAdWidth()));
                map2.put("key_height", Integer.valueOf(sDMAdRequest.getAdHeight()));
            }
            aVar.u = map2;
        }
    }
}
