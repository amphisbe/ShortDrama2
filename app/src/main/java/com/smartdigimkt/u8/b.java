package com.smartdigimkt.u8;

import com.smartdigimkt.k8.b;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.n8.n;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b extends com.smartdigimkt.s8.c {
    private final String e = getClass().getSimpleName();
    private final AtomicBoolean f = new AtomicBoolean(false);
    private d g;

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.s8.b X;

        public a(com.smartdigimkt.s8.b bVar) {
            this.X = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f.set(true);
            this.X.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.g));
            b.this.d(this.X);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.u8.b$b, reason: collision with other inner class name */
    public class C0897b implements ISDMAdManager.BidTokenCallBack {
        final /* synthetic */ com.smartdigimkt.s8.b a;
        final /* synthetic */ List b;
        final /* synthetic */ String c;
        final /* synthetic */ com.smartdigimkt.l8.e d;
        final /* synthetic */ com.smartdigimkt.l8.f e;

        /* JADX INFO: renamed from: com.smartdigimkt.u8.b$b$a */
        public class a implements b.a {
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.smartdigimkt.k8.b.a
            public void a(List<com.smartdigimkt.y6.b> list) {
                C0897b.this.a.f(System.currentTimeMillis());
                com.smartdigimkt.h7.e.b().a(b.this.g);
                if (b.this.f.get()) {
                    return;
                }
                if (list != null && !list.isEmpty()) {
                    com.smartdigimkt.y6.b bVar = list.get(0);
                    C0897b.this.a.a(bVar);
                    C0897b.this.e.a(bVar);
                    C0897b.this.e.a(bVar, 0, bVar.i() ? 1 : 0);
                    C0897b c0897b = C0897b.this;
                    C0897b.this.a.a(com.smartdigimkt.v6.a.a(c0897b.c, c0897b.d, c0897b.e));
                    C0897b c0897b2 = C0897b.this;
                    b.this.a(c0897b2.a, c0897b2.e);
                }
                C0897b c0897b3 = C0897b.this;
                b.this.a("success", c0897b3.a);
                C0897b c0897b4 = C0897b.this;
                b.this.a(c0897b4.a);
            }

            @Override // com.smartdigimkt.k8.b.a
            public void b() {
            }

            public a() {
            }

            @Override // com.smartdigimkt.k8.b.a
            public void a(com.smartdigimkt.v7.a aVar) {
                C0897b.this.a.f(System.currentTimeMillis());
                com.smartdigimkt.h7.e.b().a(b.this.g);
                if (b.this.f.get()) {
                    return;
                }
                if (aVar != null) {
                    C0897b.this.a.a(aVar);
                } else {
                    C0897b.this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h));
                }
                C0897b c0897b = C0897b.this;
                b.this.a(a.r.o, c0897b.a);
                C0897b c0897b2 = C0897b.this;
                b.this.a(c0897b2.a);
            }

            @Override // com.smartdigimkt.k8.b.a
            public void a() {
                C0897b.this.a.f(System.currentTimeMillis());
                com.smartdigimkt.h7.e.b().a(b.this.g);
                C0897b.this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "Bid request was canceled."));
                C0897b c0897b = C0897b.this;
                b.this.a(c0897b.a);
            }
        }

        public C0897b(com.smartdigimkt.s8.b bVar, List list, String str, com.smartdigimkt.l8.e eVar, com.smartdigimkt.l8.f fVar) {
            this.a = bVar;
            this.b = list;
            this.c = str;
            this.d = eVar;
            this.e = fVar;
        }

        @Override // com.smartdigimkt.sdk.api.ISDMAdManager.BidTokenCallBack
        public void onComplete(JSONObject jSONObject) {
            if (jSONObject == null) {
                this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "bid token is empty"));
                b.this.a(a.r.o, this.a);
                b.this.a(this.a);
                return;
            }
            try {
                jSONObject.put("get_offer", 2);
                this.a.d(System.currentTimeMillis());
                this.b.add(jSONObject);
                com.smartdigimkt.k8.b.b().a(new com.smartdigimkt.c8.e(this.c, this.d, this.b), new a());
            } catch (Throwable unused) {
                this.a.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "bid token handle fail"));
                b.this.a(a.r.o, this.a);
                b.this.a(this.a);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ com.smartdigimkt.s8.b X;
        final /* synthetic */ com.smartdigimkt.l8.f Y;

        public c(com.smartdigimkt.s8.b bVar, com.smartdigimkt.l8.f fVar) {
            this.X = bVar;
            this.Y = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.a7.a aVarA = this.X.d().a();
            String unused = b.this.e;
            JSONArray jSONArray = new JSONArray();
            com.smartdigimkt.t8.b bVarP = this.X.p();
            if (bVarP != null) {
                aVarA.k(bVarP.c());
            }
            aVarA.j(System.currentTimeMillis());
            aVarA.r(2);
            if (this.Y.t0() == 67 || !this.Y.m1() || this.Y.D() == null) {
                return;
            }
            try {
                int iT0 = this.Y.T0();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sorttype", iT0);
                jSONObject.put("unit_id", this.Y.h());
                jSONObject.put("bidresult", this.Y.D().i() ? "1" : "0");
                if (bVarP != null) {
                    jSONObject.put("bid_token_succ_t", bVarP.d());
                    jSONObject.put("bid_start_t", bVarP.c());
                }
                jSONObject.put("bidprice", this.Y.b() ? String.valueOf(this.Y.V()) : "0");
                jSONObject.put("bidprice_cny", this.Y.b() ? String.valueOf(this.Y.I0()) : "0");
                jSONObject.put("s_pty", this.Y.b() ? String.valueOf(this.Y.R0()) : "0");
                jSONObject.put("nw_firm_id", String.valueOf(this.Y.t0()));
                jSONObject.put("tp_bid_id", this.Y.D() != null ? this.Y.D().v : null);
                jSONObject.put("rl_bid_status", this.Y.C());
                jSONObject.put("errormsg", this.Y.Z());
                jSONObject.put("ad_type", -1);
                jSONObject.put("ads_list_type", this.Y.j());
                jSONObject.put("unit_type", this.Y.A());
                com.smartdigimkt.y6.b bVarD = this.Y.D();
                jSONObject.put("dd_ori_price", bVarD != null ? String.valueOf(bVarD.b) : "0");
                jSONObject.put("dd_dis_rate", this.Y.Q());
                jSONObject.put("dy_bidfloor_sw", this.Y.U());
                jSONObject.put("bid_floor", this.Y.q());
                jSONObject.put("en_p", bVarD != null ? bVarD.c() : "");
                if (bVarD != null && bVarD.q() != 0) {
                    jSONObject.put("deal_id", bVarD.o());
                    jSONObject.put("deal_type", bVarD.r());
                    aVarA.h(bVarD.r());
                    aVarA.g(bVarD.o());
                }
                jSONObject.put("bid_req_delay_t", this.Y.R());
                jSONObject.put("p_coef", this.Y.S0());
                jSONObject.put("network_pl_id", aVarA.Y());
                jSONArray.put(jSONObject);
            } catch (Exception unused2) {
            }
            aVarA.m(this.X.d().I());
            aVarA.r(jSONArray.toString());
            com.smartdigimkt.i7.c.a(com.smartdigimkt.m6.b.p().k()).a(11, aVarA);
        }
    }

    public static class d implements com.smartdigimkt.h7.b {
        Runnable X;

        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.X;
            if (runnable != null) {
                runnable.run();
            }
        }

        public d(Runnable runnable) {
            this.X = runnable;
        }
    }

    @Override // com.smartdigimkt.s8.c
    public boolean b(com.smartdigimkt.s8.b bVar) {
        a("start", bVar);
        if (bVar.t()) {
            a("success", bVar);
            return true;
        }
        bVar.e(System.currentTimeMillis());
        String strO = bVar.o();
        com.smartdigimkt.l8.e eVarM = bVar.m();
        if (eVarM == null) {
            bVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "The placeStrategy is null."));
            return false;
        }
        com.smartdigimkt.l8.f fVarQ = bVar.q();
        if (fVarQ == null) {
            bVar.a(com.smartdigimkt.v7.b.a(com.smartdigimkt.v7.b.h, "The placeStrategy does not has ADX ad source"));
            return false;
        }
        long jW = eVarM.w();
        if (jW < 0) {
            jW = 10000;
        }
        this.g = new d(new a(bVar));
        com.smartdigimkt.h7.e.b().a(this.g, jW);
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.n7.b.a().a(fVarQ.M(), com.smartdigimkt.v6.a.a(strO, eVarM, fVarQ), new C0897b(bVar, arrayList, strO, eVarM, fVarQ));
        return false;
    }

    public void a(com.smartdigimkt.s8.b bVar, com.smartdigimkt.l8.f fVar) {
        if (bVar == null) {
            return;
        }
        com.smartdigimkt.l7.b.a().g(new c(bVar, fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, com.smartdigimkt.s8.b bVar) {
        com.smartdigimkt.l8.f fVarQ = bVar.q();
        if (fVarQ != null && bVar.h() != null) {
            fVarQ.g(bVar.h().getErrorInfo());
        }
        n.a(str, bVar.n(), com.smartdigimkt.n8.f.a(String.valueOf(bVar.i())), bVar.q(), bVar.f());
    }
}
