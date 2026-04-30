package com.smartdigimkt.z4;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.c6.d;
import com.smartdigimkt.m3.j;
import com.smartdigimkt.p6.m;
import com.smartdigimkt.r3.c;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.w6.l;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    private static volatile a d;
    private Context a;
    ConcurrentHashMap<String, Boolean> b = new ConcurrentHashMap<>(3);
    ConcurrentHashMap<String, com.smartdigimkt.c5.b> c = new ConcurrentHashMap<>(2);

    /* JADX INFO: renamed from: com.smartdigimkt.z4.a$a, reason: collision with other inner class name */
    public class RunnableC0920a implements Runnable {
        final /* synthetic */ com.smartdigimkt.v6.a X;
        final /* synthetic */ com.smartdigimkt.y6.b Y;
        final /* synthetic */ com.smartdigimkt.y4.d Z;
        final /* synthetic */ g e0;

        public RunnableC0920a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.y6.b bVar, com.smartdigimkt.y4.d dVar, g gVar) {
            this.X = aVar;
            this.Y = bVar;
            this.Z = dVar;
            this.e0 = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b(this.X, this.Y, this.Z, this.e0);
        }
    }

    public class b implements com.smartdigimkt.w7.c {
        final /* synthetic */ com.smartdigimkt.v6.a a;
        final /* synthetic */ g b;
        final /* synthetic */ com.smartdigimkt.y4.d c;

        @Override // com.smartdigimkt.w7.c
        public void a(int i, Object obj) {
            com.smartdigimkt.w6.d dVarA;
            try {
                com.smartdigimkt.v6.a aVar = this.a;
                dVarA = com.smartdigimkt.p6.e.a(aVar.i, (JSONObject) obj, "", aVar.j);
            } catch (Exception unused) {
                dVarA = null;
            }
            if (dVarA == null) {
                g gVar = this.b;
                if (gVar != null) {
                    gVar.a((com.smartdigimkt.w6.d) null, i.a("30001", obj != null ? obj.toString() : "No Ad Return."));
                    return;
                }
                return;
            }
            dVarA.c(this.a.p);
            a.this.a(dVarA, this.a);
            com.smartdigimkt.p6.b bVarB = com.smartdigimkt.p6.b.b();
            Context context = a.this.a;
            com.smartdigimkt.v6.a aVar2 = this.a;
            bVarB.a(context, aVar2.a, aVar2.e, aVar2.i, obj.toString());
            g gVar2 = this.b;
            if (gVar2 != null) {
                gVar2.a(dVarA);
            }
            a.this.a(dVarA, this.a, this.c, this.b);
        }

        @Override // com.smartdigimkt.w7.c
        public void b(int i) {
        }

        public b(com.smartdigimkt.v6.a aVar, g gVar, com.smartdigimkt.y4.d dVar) {
            this.a = aVar;
            this.b = gVar;
            this.c = dVar;
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i, String str, AdError adError) {
            g gVar = this.b;
            if (gVar != null) {
                gVar.a((com.smartdigimkt.w6.d) null, i.a("30001", str));
            }
        }

        @Override // com.smartdigimkt.w7.c
        public void a(int i) {
            g gVar = this.b;
            if (gVar != null) {
                gVar.a((com.smartdigimkt.w6.d) null, i.a("30001", "Cancel Request."));
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ l X;
        final /* synthetic */ com.smartdigimkt.v6.a Y;
        final /* synthetic */ com.smartdigimkt.y4.d Z;
        final /* synthetic */ g e0;

        /* JADX INFO: renamed from: com.smartdigimkt.z4.a$c$a, reason: collision with other inner class name */
        public class C0921a implements d.e {
            @Override // com.smartdigimkt.c6.d.e
            public void a(String str, String str2) {
            }

            public C0921a() {
            }

            @Override // com.smartdigimkt.c6.d.e
            public void a(com.smartdigimkt.w6.d dVar) {
                g gVar = c.this.e0;
                if (gVar != null) {
                    gVar.a(dVar, (com.smartdigimkt.a5.d) null);
                }
            }
        }

        public c(l lVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.y4.d dVar, g gVar) {
            this.X = lVar;
            this.Y = aVar;
            this.Z = dVar;
            this.e0 = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = this.X;
            if (lVar == null || !(lVar instanceof com.smartdigimkt.w6.d)) {
                return;
            }
            if (!TextUtils.isEmpty(((com.smartdigimkt.w6.d) lVar).W0())) {
                if (com.smartdigimkt.c5.a.b()) {
                    com.smartdigimkt.c5.a.a().initExpressSDK((com.smartdigimkt.w6.d) this.X);
                    a.this.a((com.smartdigimkt.w6.d) this.X, this.Y, this.Z, this.e0, true);
                    return;
                }
                return;
            }
            if (this.X.a0() != 2 || this.X.x0()) {
                return;
            }
            String strB = com.smartdigimkt.p6.b.b().b(a.this.a, this.Y.i);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            new com.smartdigimkt.c6.d(a.this.a, (com.smartdigimkt.w6.d) this.X, this.Y).a(new C0921a(), strB);
        }
    }

    public class d implements d.e {
        final /* synthetic */ com.smartdigimkt.v6.a a;
        final /* synthetic */ g b;
        final /* synthetic */ com.smartdigimkt.w6.d c;

        @Override // com.smartdigimkt.c6.d.e
        public void a(com.smartdigimkt.w6.d dVar) {
            a.this.a(dVar, this.a, this.b);
        }

        public d(com.smartdigimkt.v6.a aVar, g gVar, com.smartdigimkt.w6.d dVar) {
            this.a = aVar;
            this.b = gVar;
            this.c = dVar;
        }

        @Override // com.smartdigimkt.c6.d.e
        public void a(String str, String str2) {
            this.b.a(this.c, i.a("30006", "[" + str + "," + str2 + "]"));
        }
    }

    public class e implements com.smartdigimkt.c5.c {
        final /* synthetic */ g a;
        final /* synthetic */ com.smartdigimkt.v6.a b;
        final /* synthetic */ com.smartdigimkt.w6.d c;

        @Override // com.smartdigimkt.c5.c
        public void a(com.smartdigimkt.c5.b bVar) {
            g gVar = this.a;
            if (gVar != null) {
                gVar.a(bVar);
            }
        }

        public e(g gVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.d dVar) {
            this.a = gVar;
            this.b = aVar;
            this.c = dVar;
        }

        @Override // com.smartdigimkt.c5.c
        public void b(com.smartdigimkt.c5.b bVar) {
            a.this.b.put(this.b.a + this.b.i, Boolean.FALSE);
            g gVar = this.a;
            if (gVar != null) {
                gVar.a(this.c, bVar);
            }
        }

        @Override // com.smartdigimkt.c5.c
        public void a(h hVar) {
            a.this.b.put(this.b.a + this.b.i, Boolean.FALSE);
            g gVar = this.a;
            if (gVar != null) {
                gVar.a(this.c, hVar);
            }
        }
    }

    public class f implements c.h {
        final /* synthetic */ com.smartdigimkt.v6.a a;
        final /* synthetic */ g b;
        final /* synthetic */ com.smartdigimkt.w6.d c;

        @Override // com.smartdigimkt.r3.c.h
        public void a() {
            a.this.b.put(this.a.a + this.a.i, Boolean.FALSE);
            g gVar = this.b;
            if (gVar != null) {
                gVar.a(this.c, (com.smartdigimkt.a5.d) null);
            }
        }

        public f(com.smartdigimkt.v6.a aVar, g gVar, com.smartdigimkt.w6.d dVar) {
            this.a = aVar;
            this.b = gVar;
            this.c = dVar;
        }

        @Override // com.smartdigimkt.r3.c.h
        public void a(h hVar) {
            a.this.b.put(this.a.a + this.a.i, Boolean.FALSE);
            g gVar = this.b;
            if (gVar != null) {
                gVar.a(this.c, hVar);
            }
        }
    }

    public interface g {
        void a(com.smartdigimkt.a5.d dVar);

        void a(com.smartdigimkt.w6.d dVar);

        void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.a5.d dVar2);

        void a(com.smartdigimkt.w6.d dVar, h hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.smartdigimkt.v6.a aVar, com.smartdigimkt.y6.b bVar, com.smartdigimkt.y4.d dVar, g gVar) {
        com.smartdigimkt.w6.d dVarA;
        if (bVar != null) {
            try {
                dVarA = a(aVar, bVar);
            } catch (Throwable unused) {
                dVarA = null;
            }
        } else {
            dVarA = null;
        }
        if (dVarA == null) {
            try {
                dVarA = a(aVar);
            } catch (Throwable unused2) {
            }
        }
        com.smartdigimkt.w6.d dVar2 = dVarA;
        if (dVar2 == null) {
            new com.smartdigimkt.b8.b(aVar).a(0, (com.smartdigimkt.w7.c) new b(aVar, gVar, dVar));
        } else {
            a(dVar2, aVar, dVar, gVar, false);
        }
    }

    private a(Context context) {
        this.a = context.getApplicationContext();
    }

    public static a a(Context context) {
        if (d == null) {
            synchronized (a.class) {
                try {
                    if (d == null) {
                        d = new a(context);
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.y6.b bVar, com.smartdigimkt.y4.d dVar, g gVar) {
        if (this.b.contains(aVar.a + aVar.i)) {
            if (this.b.get(aVar.a + aVar.i).booleanValue()) {
                if (gVar != null) {
                    gVar.a((com.smartdigimkt.w6.d) null, i.a("20005", "Offer data is loading."));
                    return;
                }
                return;
            }
        }
        this.b.put(aVar.a + aVar.i, Boolean.TRUE);
        com.smartdigimkt.l7.b.a().d(new RunnableC0920a(aVar, bVar, dVar, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.y4.d dVar2, g gVar, boolean z) {
        if (gVar != null) {
            gVar.a(dVar);
        }
        if (z) {
            if (com.smartdigimkt.c5.a.b() && com.smartdigimkt.c5.a.a().isLocalResourceReady(dVar, aVar)) {
                a(dVar, aVar, dVar2, gVar);
                return;
            }
            return;
        }
        a(dVar, aVar, dVar2, gVar);
    }

    public void a(l lVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.y4.d dVar, g gVar) {
        com.smartdigimkt.l7.b.a().d(new c(lVar, aVar, dVar, gVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.y4.d dVar2, g gVar) {
        com.smartdigimkt.e5.a.a(aVar, dVar, dVar2);
        if (TextUtils.isEmpty(dVar.W0()) && dVar.a0() == 2) {
            new com.smartdigimkt.c6.d(this.a, dVar, aVar).a(new d(aVar, gVar, dVar));
        } else {
            a(dVar, aVar, gVar);
        }
    }

    public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar, g gVar) {
        if (!TextUtils.isEmpty(dVar.W0())) {
            if (com.smartdigimkt.c5.a.b()) {
                com.smartdigimkt.c5.a.a().handleExpressAdResourceRequest(dVar, aVar, new e(gVar, aVar, dVar));
                return;
            } else {
                if (gVar != null) {
                    gVar.a(dVar, i.a("30007", "Express Offer is not supported."));
                    return;
                }
                return;
            }
        }
        j.a().a(aVar.a, dVar, aVar, new f(aVar, gVar, dVar));
    }

    public com.smartdigimkt.w6.d a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.y6.b bVar) {
        com.smartdigimkt.w6.d dVarA = null;
        if (bVar != null) {
            try {
                if (!TextUtils.isEmpty(bVar.B)) {
                    JSONObject jSONObject = bVar.V;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject(bVar.B);
                    }
                    dVarA = com.smartdigimkt.p6.e.a(aVar.i, jSONObject, bVar.B, aVar.j);
                    dVarA.c(aVar.p);
                }
            } catch (Throwable unused) {
            }
        }
        if (dVarA != null) {
            a(dVarA, aVar);
        }
        return dVarA;
    }

    public com.smartdigimkt.w6.d a(com.smartdigimkt.v6.a aVar) {
        m mVarA = com.smartdigimkt.p6.b.b().a(this.a, aVar.i);
        com.smartdigimkt.w6.d dVarA = null;
        if (mVarA != null && !TextUtils.isEmpty(mVarA.a())) {
            try {
                dVarA = com.smartdigimkt.p6.e.a(aVar.i, new JSONObject(mVarA.a()), mVarA.a(), aVar.j);
                dVarA.c(mVarA.b());
            } catch (Throwable unused) {
            }
            if (dVarA != null) {
                a(dVarA, aVar);
            }
        }
        return dVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar) {
        if (dVar == null || aVar == null) {
            return;
        }
        dVar.N(aVar.f);
        dVar.V(aVar.h);
        dVar.H(aVar.g);
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB != null && cVarB.a()) {
            cVarB.fillDataFetchStatus(this.a, dVar, aVar);
        } else {
            dVar.a(0);
        }
        com.smartdigimkt.e5.b.a(dVar);
        if (aVar.j == 67) {
            com.smartdigimkt.q6.c.a(this.a).a(dVar.L(), dVar.Q0());
            com.smartdigimkt.q6.b.a(this.a).a(dVar.m(), dVar.Q0());
        }
        com.smartdigimkt.j5.b.a().c();
        com.smartdigimkt.t3.a.a().b();
    }
}
