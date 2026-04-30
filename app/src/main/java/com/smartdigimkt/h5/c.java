package com.smartdigimkt.h5;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.r3.c;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.v3.i;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class c implements com.smartdigimkt.h5.a {
    public static final String h = "extra_scenario";
    public String a = getClass().getSimpleName();
    protected Context b;
    protected com.smartdigimkt.v6.a c;
    protected String d;
    protected boolean e;
    protected com.smartdigimkt.z6.a f;
    private Map<String, Object> g;

    public class a implements c.h {
        final /* synthetic */ com.smartdigimkt.f5.c a;

        @Override // com.smartdigimkt.r3.c.h
        public void a() {
            com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
            if (cVarB != null && cVarB.a()) {
                c cVar = c.this;
                cVarB.fillDataFetchStatus(cVar.b, cVar.f, cVar.c);
            }
            com.smartdigimkt.f5.c cVar2 = this.a;
            if (cVar2 != null) {
                cVar2.a();
            }
        }

        public a(com.smartdigimkt.f5.c cVar) {
            this.a = cVar;
        }

        @Override // com.smartdigimkt.r3.c.h
        public void a(h hVar) {
            com.smartdigimkt.f5.c cVar = this.a;
            if (cVar != null) {
                cVar.a(hVar);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ com.smartdigimkt.f5.c X;

        public b(com.smartdigimkt.f5.c cVar) {
            this.X = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.isReady()) {
                com.smartdigimkt.f5.c cVar = this.X;
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            }
            com.smartdigimkt.f5.c cVar2 = this.X;
            if (cVar2 != null) {
                cVar2.a(i.a("30001", "No fill, offer = null!"));
            }
        }
    }

    public void a(Map<String, Object> map) {
        this.g = map;
    }

    public void c() {
    }

    private h b() {
        if (TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.c.a)) {
            return i.a("30001", "offerid、placementid can not be null!");
        }
        com.smartdigimkt.z6.a aVarA = com.smartdigimkt.i5.a.a(this.b).a(this.c.a, this.d);
        this.f = aVarA;
        if (aVarA == null) {
            return i.a("30001", "No fill, offer = null!");
        }
        if (this.c.t == null) {
            return i.a("30002", "No fill, setting = null!");
        }
        return null;
    }

    @Override // com.smartdigimkt.h5.a
    public void a(com.smartdigimkt.f5.c cVar) {
        try {
            h hVarB = b();
            if (hVarB != null) {
                if (cVar != null) {
                    cVar.a(hVarB);
                    return;
                }
                return;
            }
            Map<String, Object> map = this.g;
            int iA = 0;
            if (map != null && !map.isEmpty()) {
                iA = com.smartdigimkt.n8.h.a(this.g, SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 0);
            }
            if (iA == 1) {
                com.smartdigimkt.l7.b.a().g(new b(cVar));
                return;
            }
            com.smartdigimkt.i5.a aVarA = com.smartdigimkt.i5.a.a(this.b);
            com.smartdigimkt.v6.a aVar = this.c;
            aVarA.a(aVar.a, this.f, aVar, new a(cVar));
        } catch (Exception e) {
            e.printStackTrace();
            if (cVar != null) {
                cVar.a(i.a("-9999", e.getMessage()));
            }
        }
    }

    public Map<String, Object> d() {
        return this.g;
    }

    public com.smartdigimkt.v6.a e() {
        return this.c;
    }

    public com.smartdigimkt.z6.a f() {
        return this.f;
    }

    public int g() {
        return com.smartdigimkt.m3.i.a(this.f, this.c);
    }

    public c(Context context, com.smartdigimkt.v6.a aVar, String str, boolean z) {
        this.b = context.getApplicationContext();
        this.c = aVar;
        this.d = str;
        this.e = z;
    }

    @Override // com.smartdigimkt.h5.a
    public boolean isReady() {
        try {
            if (a()) {
                return com.smartdigimkt.i5.a.a(this.b).a(this.f, this.c, this.e);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean a() {
        if (this.b == null || TextUtils.isEmpty(this.c.a) || TextUtils.isEmpty(this.d)) {
            return false;
        }
        if (this.f != null) {
            return true;
        }
        com.smartdigimkt.z6.a aVarA = com.smartdigimkt.i5.a.a(this.b).a(this.c.a, this.d);
        this.f = aVarA;
        return aVarA != null;
    }
}
