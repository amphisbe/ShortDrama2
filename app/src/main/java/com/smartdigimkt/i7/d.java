package com.smartdigimkt.i7;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.text.TextUtils;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.n8.r;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.SDMAdxSetting;
import com.smartdigimkt.sdk.api.format.SDMLossInfo;
import com.smartdigimkt.sdk.api.format.SDMWinInfo;
import com.smartdigimkt.w6.k;
import com.smartdigimkt.w6.l;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class d {
    private static final String a = "d";
    private static final String b = "3000008";
    public static final int c = 0;
    public static final int d = 1;
    private static String e = "";
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 0;

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.a7.c X;

        public a(com.smartdigimkt.a7.c cVar) {
            this.X = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zB;
            try {
                if (TextUtils.isEmpty(this.X.d)) {
                    this.X.d = com.smartdigimkt.m6.b.p().q();
                }
                if (!TextUtils.isEmpty(this.X.c)) {
                    this.X.e = com.smartdigimkt.m6.b.p().d(this.X.c);
                    d.b(this.X);
                    if (SDMAdxSetting.getInstance().isAdxNetworkMode(this.X.c)) {
                        this.X.V = 1;
                    }
                }
                this.X.h = String.valueOf(System.currentTimeMillis());
                com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                if (aVarB == null) {
                    zB = false;
                } else {
                    if (d.c(aVarB, this.X)) {
                        return;
                    }
                    if (d.d(aVarB, this.X)) {
                        f.a(com.smartdigimkt.m6.b.p().k()).a(this.X, true);
                        return;
                    }
                    zB = d.b(this.X, aVarB);
                }
                e.a().a(this.X, zB);
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ Context Z;

        public b(String str, String str2, Context context) {
            this.X = str;
            this.Y = str2;
            this.Z = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            intent.setAction(this.X + "_log_agent");
            intent.putExtra(this.X + "_log_agent_data", this.Y);
            intent.addFlags(8);
            com.smartdigimkt.s6.b.a(this.Z).a(intent);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ com.smartdigimkt.v6.a Z;
        final /* synthetic */ String e0;
        final /* synthetic */ int f0;
        final /* synthetic */ int g0;
        final /* synthetic */ String h0;
        final /* synthetic */ String i0;
        final /* synthetic */ boolean j0;
        final /* synthetic */ String k0;
        final /* synthetic */ long l0;

        public c(String str, String str2, com.smartdigimkt.v6.a aVar, String str3, int i, int i2, String str4, String str5, boolean z, String str6, long j) {
            this.X = str;
            this.Y = str2;
            this.Z = aVar;
            this.e0 = str3;
            this.f0 = i;
            this.g0 = i2;
            this.h0 = str4;
            this.i0 = str5;
            this.j0 = z;
            this.k0 = str6;
            this.l0 = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zIsScreenOn;
            com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(this.X, this.Y);
            cVar.a = "1004687";
            com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
            if (aVarB == null || !d.c(aVarB, cVar)) {
                cVar.a(this.Z);
                cVar.n = this.e0;
                cVar.o = String.valueOf(this.f0);
                cVar.p = String.valueOf(this.g0);
                try {
                    zIsScreenOn = ((PowerManager) com.smartdigimkt.m6.b.p().k().getSystemService("power")).isScreenOn();
                } catch (Throwable unused) {
                    zIsScreenOn = true;
                }
                boolean zInKeyguardRestrictedInputMode = false;
                try {
                    KeyguardManager keyguardManager = (KeyguardManager) com.smartdigimkt.m6.b.p().k().getSystemService("keyguard");
                    if (keyguardManager != null) {
                        zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
                    }
                } catch (Throwable unused2) {
                }
                cVar.q = (zInKeyguardRestrictedInputMode || !zIsScreenOn) ? (zInKeyguardRestrictedInputMode || zIsScreenOn) ? (zInKeyguardRestrictedInputMode && zIsScreenOn) ? "2" : "3" : "1" : "0";
                String str = com.smartdigimkt.n8.h.h(com.smartdigimkt.m6.b.p().k()) ? "1" : "0";
                cVar.r = str;
                cVar.s = this.h0;
                cVar.t = this.i0;
                cVar.u = this.j0 ? "1" : "2";
                if (TextUtils.isEmpty(d.e)) {
                    try {
                        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                        long blockSize = statFs.getBlockSize();
                        String unused3 = d.e = ((statFs.getAvailableBlocks() * blockSize) / 1048576) + "MB";
                        cVar.v = d.e;
                    } catch (Throwable unused4) {
                    }
                } else {
                    cVar.v = d.e;
                }
                cVar.w = this.k0;
                cVar.x = String.valueOf(this.l0);
                d.c(cVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(com.smartdigimkt.l8.a aVar, com.smartdigimkt.a7.c cVar) {
        if (com.smartdigimkt.m6.b.p().C()) {
            return true;
        }
        String strF = aVar.F();
        if (!TextUtils.isEmpty(strF)) {
            String str = cVar.O;
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(strF);
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        if (TextUtils.equals(str, jSONArray.optString(i2))) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        Map<String, String> mapG = aVar.G();
        if (mapG == null) {
            return false;
        }
        if (TextUtils.isEmpty(cVar.N)) {
            return mapG.containsKey(cVar.a);
        }
        if (mapG.containsKey(cVar.a)) {
            String str2 = mapG.get(cVar.a);
            if (!TextUtils.isEmpty(str2) && str2.contains(cVar.N)) {
                return true;
            }
        }
        return false;
    }

    private static void d(com.smartdigimkt.a7.c cVar) {
        Context contextA;
        if (TextUtils.isEmpty("")) {
            return;
        }
        String strA = r.a("");
        if (cVar == null || (contextA = com.smartdigimkt.m7.a.b().a()) == null) {
            return;
        }
        String str = cVar.a;
        str.getClass();
        if (str.equals("3000012")) {
            cVar.u = "1";
            com.smartdigimkt.l7.b.a().e(new b(strA, cVar.a().toString(), contextA));
        }
    }

    public static void b(com.smartdigimkt.a7.c cVar) {
        com.smartdigimkt.l8.e eVarA = com.smartdigimkt.k8.c.a().a(cVar.c);
        if (eVarA != null) {
            cVar.R = eVarA.G();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(com.smartdigimkt.a7.c r4, com.smartdigimkt.l8.a r5) {
        /*
            java.lang.String r0 = r4.a
            java.lang.String r1 = "3000008"
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 == 0) goto Lc
            return r1
        Lc:
            java.lang.String r0 = r4.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r0 != 0) goto L6a
            java.lang.String r0 = r4.O
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6a
            java.lang.String r0 = r4.N
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L26
            goto L6a
        L26:
            java.lang.String r0 = r4.a
            java.util.Map r5 = r5.a(r0)
            if (r5 == 0) goto L6a
            java.lang.String r0 = "0"
            boolean r3 = r5.containsKey(r0)
            if (r3 == 0) goto L4b
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L6a
            java.lang.String r4 = r4.N
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L6a
            goto L69
        L4b:
            java.lang.String r0 = r4.O
            boolean r0 = r5.containsKey(r0)
            if (r0 == 0) goto L6a
            java.lang.String r0 = r4.O
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L6a
            java.lang.String r4 = r4.N
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L6a
        L69:
            return r1
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.i7.d.b(com.smartdigimkt.a7.c, com.smartdigimkt.l8.a):boolean");
    }

    private static void a(Runnable runnable) {
        com.smartdigimkt.l7.b.a().b(runnable, 13);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004616";
        cVar.c = str5;
        cVar.n = str;
        cVar.o = str2;
        cVar.p = str3;
        cVar.q = str4;
        cVar.r = str6;
        cVar.s = str7;
        cVar.t = String.valueOf(com.smartdigimkt.n8.h.h(com.smartdigimkt.m6.b.p().k()) ? 1 : 0);
        cVar.u = String.valueOf(com.smartdigimkt.k8.a.e().b().T());
        c(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(com.smartdigimkt.l8.a aVar, com.smartdigimkt.a7.c cVar) {
        Map<String, String> mapH = aVar.H();
        if (mapH == null) {
            return false;
        }
        if (TextUtils.isEmpty(cVar.N)) {
            return mapH.containsKey(cVar.a);
        }
        if (!mapH.containsKey(cVar.a)) {
            return false;
        }
        String str = mapH.get(cVar.a);
        return !TextUtils.isEmpty(str) && str.contains(cVar.N);
    }

    public static void b(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.smartdigimkt.a7.c cVarA = com.smartdigimkt.a7.c.a(str);
        cVarA.a(aVar);
        c(cVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(com.smartdigimkt.a7.c cVar) {
        if (cVar == null) {
            return;
        }
        if (com.smartdigimkt.m6.b.p().k() != null && com.smartdigimkt.m6.b.p().E()) {
            com.smartdigimkt.l7.b.a().b((Runnable) new a(cVar), 8);
        } else if (com.smartdigimkt.n8.c.R()) {
            d(cVar);
        }
    }

    public static void b(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004749";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        cVar.p = fVar.q();
        cVar.q = String.valueOf(i2);
        c(cVar);
    }

    public static void c(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004768";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.o = dVar.I0();
            cVar.p = String.valueOf(dVar.Q0());
        }
        cVar.q = String.valueOf(i2);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar) {
        if (fVar == null || aVar == null || !(fVar instanceof l)) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004697";
        cVar.a(aVar);
        cVar.n = fVar.L();
        cVar.o = fVar.m();
        cVar.p = ((l) fVar).I0();
        c(cVar);
    }

    public static void b(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i2, long j2, long j3, long j4, long j5) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004707";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.j);
        cVar.o = aVar.e;
        cVar.p = String.valueOf(aVar.b);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.q = dVar.I0();
            cVar.r = dVar.L();
        }
        cVar.s = String.valueOf(i2);
        cVar.t = String.valueOf(j2);
        cVar.u = String.format("%.2f", Double.valueOf((j3 / 1024.0d) / 1024.0d));
        cVar.v = String.valueOf(j4);
        cVar.w = String.format("%.2f", Double.valueOf((j5 / 1024.0d) / 1024.0d));
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i2, String str) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004706";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.j);
        cVar.o = aVar.e;
        cVar.p = String.valueOf(aVar.b);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.q = dVar.I0();
            cVar.r = dVar.L();
        }
        cVar.s = String.valueOf(i2);
        cVar.t = str;
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, boolean z, int i2, int i3, int i4, boolean z2, boolean z3) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), "66");
        cVar.a = "1004736";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.b);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
            cVar.p = fVar.L();
        }
        cVar.q = 1 == ((l) fVar).B0() ? "2" : "1";
        com.smartdigimkt.w6.g gVar = aVar.t;
        if (gVar != null) {
            cVar.r = gVar.l1() == 1 ? "1" : "2";
        }
        cVar.s = i2 == 1 ? "2" : "1";
        cVar.t = i3 == 1 ? "2" : "1";
        cVar.u = String.valueOf(i4);
        cVar.v = z2 ? "1" : "2";
        cVar.w = z3 ? "1" : "2";
        c(cVar);
    }

    public static void b(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i2, String str) {
        try {
            com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
            cVar.a = "1004679";
            cVar.a(aVar);
            if (fVar instanceof com.smartdigimkt.w6.d) {
                cVar.n = ((com.smartdigimkt.w6.d) fVar).I0();
            }
            cVar.o = aVar.e;
            cVar.p = fVar.L();
            cVar.q = String.valueOf(fVar.O());
            cVar.r = fVar.o0();
            cVar.s = fVar.n0();
            cVar.t = String.valueOf(i2);
            c(cVar);
        } catch (Throwable unused) {
        }
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), "66");
        cVar.a = "1004737";
        cVar.a(aVar);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.n = String.valueOf(dVar.I0());
            cVar.o = String.valueOf(dVar.L());
        }
        cVar.p = fVar.z();
        cVar.q = fVar.y();
        cVar.r = fVar.x();
        cVar.s = str;
        cVar.t = String.valueOf(aVar.b);
        c(cVar);
    }

    public static void b(com.smartdigimkt.r8.d dVar) {
        try {
            SDMWinInfo sDMWinInfoF = dVar.f();
            com.smartdigimkt.y4.c cVarD = dVar.d();
            com.smartdigimkt.y6.b bVarI = cVarD.i();
            com.smartdigimkt.v6.a aVarH = cVarD.h();
            com.smartdigimkt.w6.f fVarG = cVarD.g();
            com.smartdigimkt.l8.f fVarL = cVarD.l();
            String strValueOf = String.valueOf(aVarH.j);
            com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVarH.b), strValueOf);
            cVar.a = "3000005";
            cVar.a(cVarD.f());
            cVar.n = strValueOf;
            cVar.o = aVarH.e;
            cVar.p = dVar.g();
            cVar.q = String.valueOf(bVarI.f());
            double secondPrice = sDMWinInfoF.getSecondPrice();
            SDMAdConst.CURRENCY currency = sDMWinInfoF.getCurrency();
            cVar.r = String.valueOf(secondPrice);
            if (currency != null) {
                cVar.s = currency.toString();
            }
            cVar.t = String.valueOf(fVarL.d());
            cVar.u = String.valueOf(bVarI.E);
            cVar.v = String.valueOf(bVarI.J);
            cVar.w = dVar.a();
            cVar.x = dVar.b();
            String strE = com.smartdigimkt.n8.h.e(sDMWinInfoF.getExtraMap(), "bidding_name");
            if (!TextUtils.isEmpty(strE)) {
                cVar.y = strE;
            }
            cVar.z = "1";
            if (fVarG instanceof com.smartdigimkt.w6.d) {
                cVar.A = ((com.smartdigimkt.w6.d) fVarG).I0();
            }
            cVar.B = fVarG != null ? fVarG.L() : "";
            cVar.C = aVarH.l;
            c(cVar);
        } catch (Throwable unused) {
        }
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, long j2, long j3) {
        a(fVar, aVar, true, j2, 0, "", j3);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, boolean z, long j2, int i2, String str, long j3) {
        String str2;
        String str3;
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004761";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        cVar.p = z ? "1" : "2";
        cVar.q = String.valueOf(j2);
        cVar.r = fVar.v();
        String str4 = "";
        if (fVar.i() != null) {
            str2 = fVar.i().a0() + "";
        } else {
            str2 = "";
        }
        cVar.s = str2;
        if (fVar.i() != null) {
            str3 = fVar.i().b0() + "";
        } else {
            str3 = "";
        }
        cVar.t = str3;
        if (fVar.i() != null) {
            str4 = fVar.i().f0() + "";
        }
        cVar.u = str4;
        if (!z) {
            cVar.v = String.valueOf(i2);
            cVar.w = str;
        }
        if (j3 > 0) {
            cVar.x = String.valueOf(j3);
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2, long j2, String str, long j3, long j4, long j5, long j6, long j7) {
        String str2;
        String str3;
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004762";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        cVar.p = String.valueOf(i2);
        cVar.q = String.valueOf(j2);
        cVar.r = fVar.v();
        String str4 = "";
        if (fVar.i() != null) {
            str2 = fVar.i().a0() + "";
        } else {
            str2 = "";
        }
        cVar.s = str2;
        if (fVar.i() != null) {
            str3 = fVar.i().b0() + "";
        } else {
            str3 = "";
        }
        cVar.t = str3;
        if (fVar.i() != null) {
            str4 = fVar.i().f0() + "";
        }
        cVar.u = str4;
        cVar.v = str;
        cVar.w = String.valueOf(j3);
        cVar.x = String.valueOf(j4);
        cVar.y = String.valueOf(j5);
        cVar.z = String.valueOf(j6);
        cVar.A = String.valueOf(j7);
        c(cVar);
    }

    public static void b(String str, String str2, String str3, String str4) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "3000010";
        cVar.d = str3;
        cVar.n = str2;
        cVar.o = str;
        cVar.p = str4;
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2, int i3) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004747";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        cVar.p = String.valueOf(i2);
        if (i3 > 0) {
            cVar.q = String.valueOf(i3);
        }
        cVar.r = String.valueOf(fVar.j());
        cVar.s = fVar.q();
        cVar.t = fVar.k();
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2, boolean z, int i3, String str) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004748";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        if (TextUtils.isEmpty(str)) {
            cVar.p = fVar.q();
        } else {
            cVar.p = str;
        }
        cVar.q = fVar.k();
        cVar.r = String.valueOf(i2);
        if (i2 != 1 && z) {
            cVar.s = z ? "1" : "2";
        }
        if (i2 == 3 && i3 > 0) {
            cVar.t = String.valueOf(i3);
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i2, boolean z) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004698";
        cVar.a(aVar);
        cVar.n = fVar.L();
        cVar.o = fVar.m();
        cVar.p = fVar instanceof com.smartdigimkt.w6.d ? ((com.smartdigimkt.w6.d) fVar).I0() : "";
        cVar.q = String.valueOf(aVar.b);
        cVar.r = String.valueOf(aVar.i);
        cVar.s = String.valueOf(i2);
        cVar.t = String.valueOf(aVar.l);
        if (i2 != 5) {
            cVar.u = z ? "1" : "2";
        }
        c(cVar);
    }

    public static void a(String str, com.smartdigimkt.v6.a aVar, String str2, String str3, String str4, int i2, int i3, String str5, String str6, boolean z, long j2) {
        if (com.smartdigimkt.m6.b.p().k() == null) {
            return;
        }
        a(new c(str3, str4, aVar, str2, i2, i3, str6, str5, z, str, j2));
    }

    public static void a(com.smartdigimkt.v6.a aVar, String str, String str2, String str3, String str4, int i2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, String.valueOf(66));
        cVar.a = "1004735";
        cVar.a(aVar);
        cVar.n = str;
        cVar.o = str2;
        cVar.p = str3;
        cVar.q = str4;
        cVar.r = String.valueOf(i2);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, int i2, String str, Map<String, JSONArray> map, int i3, int i4, int i5, String str2, int i6, int i7, long j2, String str3, int i8, boolean z) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004675";
        cVar.a(aVar);
        cVar.n = str;
        cVar.o = String.valueOf(i2);
        cVar.q = String.valueOf(i3);
        cVar.r = String.valueOf(i4);
        cVar.s = String.valueOf(i5);
        cVar.t = str2;
        cVar.u = String.valueOf(i6);
        if (i7 >= 0) {
            cVar.v = String.valueOf(i7);
        }
        if (j2 > 0) {
            cVar.w = String.valueOf(j2);
        }
        if (!TextUtils.isEmpty(str3)) {
            cVar.x = str3;
        }
        if (i8 > 0) {
            cVar.y = String.valueOf(i8);
        }
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, JSONArray> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                cVar.z = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        if (z) {
            cVar.A = "1";
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2) {
        a(fVar, aVar, i2, false, 0, "", 0, fVar.i() != null ? fVar.i().V() : 1);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, int i2, boolean z, int i3, String str, int i4, int i5) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004719";
        cVar.a(aVar);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.n = dVar.I0();
            cVar.o = dVar.L();
        }
        cVar.p = z ? "2" : "1";
        if (i3 > 0) {
            cVar.q = String.valueOf(i3);
            if (!TextUtils.isEmpty(str)) {
                cVar.r = str;
            }
            if (i4 > 0) {
                cVar.s = String.valueOf(i4);
            }
        } else {
            cVar.q = "1";
        }
        cVar.t = String.valueOf(aVar.b);
        if (fVar != null && fVar.i() != null) {
            cVar.u = fVar.i().q0();
        }
        cVar.v = String.valueOf(i2);
        cVar.w = String.valueOf(i5);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, int i2, com.smartdigimkt.w6.f fVar, long j2, long j3) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(i2), null);
        cVar.a = "1004721";
        cVar.a(aVar);
        cVar.n = String.valueOf(j2);
        cVar.o = String.valueOf(j3);
        if (fVar != null) {
            if (!TextUtils.isEmpty(fVar.p())) {
                cVar.p = fVar.p();
            }
            cVar.q = fVar.q();
            cVar.r = fVar.L();
            if (fVar instanceof com.smartdigimkt.w6.d) {
                cVar.s = ((com.smartdigimkt.w6.d) fVar).I0();
            }
        }
        cVar.t = String.valueOf(i2);
        c(cVar);
    }

    public static void a(String str, String str2, String str3, int i2, String str4, long j2, long j3, com.smartdigimkt.w6.f fVar) {
        a(str, str2, str3, i2, str4, j2, j3, fVar, 0, 0L);
    }

    public static void a(String str, String str2, String str3, int i2, String str4, long j2, long j3, com.smartdigimkt.w6.f fVar, int i3, long j4) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004642";
        cVar.b = str;
        if (fVar != null) {
            cVar.X = fVar.p0();
            cVar.Y = fVar.V();
            cVar.w = fVar.X();
            cVar.y = fVar.q();
            if (fVar instanceof com.smartdigimkt.w6.d) {
                cVar.x = ((com.smartdigimkt.w6.d) fVar).I0();
            }
        }
        cVar.n = str2;
        cVar.o = str3;
        cVar.p = String.valueOf(i2);
        if (i2 == 3 || i2 == 10) {
            cVar.q = str4;
        } else if (i2 == 2) {
            cVar.r = String.valueOf(j2);
            cVar.s = String.valueOf(j3 / 1024.0f);
        }
        if (i2 == 11) {
            cVar.t = "" + i3;
        }
        if (i2 == 13) {
            if (fVar != null && TextUtils.isEmpty(fVar.X()) && TextUtils.isEmpty(fVar.q())) {
                cVar.u = "1";
            } else {
                cVar.u = "0";
            }
        }
        if (i2 == 6 || i2 == 9 || i2 == 12) {
            cVar.v = String.valueOf(System.currentTimeMillis() - j4);
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, List<String> list, List<String> list2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004771";
        if (fVar != null) {
            cVar.b = fVar.d0();
            cVar.X = fVar.p0();
            cVar.Y = fVar.V();
            cVar.n = fVar.L();
            cVar.o = fVar.X();
            if (fVar instanceof com.smartdigimkt.w6.d) {
                cVar.p = ((com.smartdigimkt.w6.d) fVar).I0();
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray((Collection) list);
                    JSONArray jSONArray2 = new JSONArray((Collection) list2);
                    jSONObject.put("success", jSONArray);
                    jSONObject.put(a.r.o, jSONArray2);
                    cVar.q = jSONObject.toString();
                } catch (Throwable unused) {
                }
            }
        }
        c(cVar);
    }

    public static void a(String str, String str2, long j2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10, int i3, long j3, long j4, String str11, String str12) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, str3);
        cVar.a = "1004711";
        cVar.b = str;
        cVar.X = str11;
        cVar.Y = str12;
        cVar.c = str2;
        cVar.h = String.valueOf(j2);
        cVar.n = str3;
        cVar.o = str4;
        cVar.p = str5;
        cVar.q = str6;
        if (!TextUtils.isEmpty(str7)) {
            cVar.r = String.valueOf(str7.contains("data/data") ? 1 : 2);
        }
        cVar.s = str8;
        cVar.t = String.valueOf(i2);
        cVar.u = str9;
        if (!"1".equals(str9)) {
            cVar.v = str10;
        }
        cVar.w = String.valueOf(i3);
        cVar.x = String.valueOf(j3 / 1024.0f);
        cVar.y = String.valueOf(j4);
        c(cVar);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, str3);
        cVar.a = "1004712";
        cVar.b = str;
        cVar.X = str8;
        cVar.Y = str9;
        cVar.c = str2;
        cVar.h = String.valueOf(System.currentTimeMillis());
        cVar.n = str3;
        cVar.o = str4;
        cVar.p = str5;
        cVar.q = str6;
        cVar.r = str7;
        cVar.s = String.valueOf(i2);
        c(cVar);
    }

    public static void a(int i2, long j2, long j3, String str) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004644";
        cVar.d = str;
        cVar.n = String.valueOf(i2);
        cVar.o = String.valueOf(j2);
        cVar.p = String.valueOf(j3);
        cVar.q = String.valueOf(j3 - j2);
        c(cVar);
    }

    public static void a(int i2, long j2, long j3, String str, String str2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004651";
        cVar.d = str;
        cVar.n = String.valueOf(i2);
        cVar.o = String.valueOf(j3 - j2);
        cVar.p = str2;
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, boolean z, int i2, int i3, long j2, long j3) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004699";
        cVar.a(aVar);
        cVar.n = z ? "2" : "1";
        cVar.o = String.valueOf(i2);
        cVar.p = String.valueOf(j2);
        cVar.q = String.valueOf(j3);
        cVar.r = String.valueOf(aVar.b);
        cVar.s = String.valueOf(i3);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.t = String.valueOf(dVar.I0());
            cVar.u = String.valueOf(dVar.L());
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, int i2, String str, JSONArray jSONArray, String str2, int i3) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004700";
        cVar.a(aVar);
        cVar.n = str;
        cVar.o = String.valueOf(i2);
        cVar.p = jSONArray != null ? jSONArray.toString() : "";
        cVar.q = str2;
        cVar.r = String.valueOf(i3);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, int i2, long j2, long j3, long j4, long j5) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004708";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.j);
        cVar.o = aVar.e;
        cVar.p = String.valueOf(aVar.b);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.q = dVar.I0();
            cVar.r = dVar.L();
        }
        cVar.s = String.valueOf(i2);
        cVar.t = String.valueOf(j2);
        cVar.u = String.format("%.2f", Double.valueOf((j3 / 1024.0d) / 1024.0d));
        cVar.v = String.valueOf(j4);
        cVar.w = String.format("%.2f", Double.valueOf((j5 / 1024.0d) / 1024.0d));
        com.smartdigimkt.w6.g gVar = aVar.t;
        if (gVar != null && gVar.I() > 0) {
            cVar.x = String.valueOf(aVar.t.I());
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.a7.a aVar, String str, String str2, int i2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004709";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.W());
        cVar.o = aVar.d0();
        cVar.p = aVar.I();
        cVar.q = str;
        cVar.r = str2;
        cVar.s = String.valueOf(i2);
        cVar.t = "1";
        c(cVar);
    }

    public static void a(com.smartdigimkt.a7.a aVar, String str, String str2, boolean z) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004710";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.W());
        cVar.o = aVar.d0();
        cVar.p = str;
        cVar.q = str2;
        cVar.r = z ? "1" : "2";
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, long j2, boolean z, long j3, int i2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), "66");
        cVar.a = "1004733";
        cVar.a(aVar);
        com.smartdigimkt.w6.g gVar = aVar.t;
        if (gVar != null) {
            cVar.n = gVar.m0() == 2 ? "1" : "2";
            cVar.s = String.valueOf(aVar.t.k0());
            cVar.t = String.valueOf(aVar.t.l0());
            cVar.v = String.valueOf(aVar.t.j0());
            cVar.w = String.valueOf(aVar.t.I0());
        }
        cVar.o = String.valueOf(j2);
        cVar.p = String.valueOf(System.currentTimeMillis() - j2);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.q = ((com.smartdigimkt.w6.d) fVar).I0();
            cVar.r = fVar.L();
        }
        cVar.u = z ? "1" : "2";
        cVar.x = String.valueOf(j3);
        cVar.y = String.valueOf(i2);
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, String str, String str2) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004652";
        cVar.a(aVar);
        cVar.n = String.valueOf(aVar.j);
        cVar.o = aVar.e;
        if (fVar instanceof com.smartdigimkt.z6.a) {
            cVar.p = "1";
        } else if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.p = "2";
        }
        cVar.q = str;
        cVar.r = str2;
        cVar.s = fVar.L();
        cVar.t = fVar.m();
        cVar.u = fVar.X();
        cVar.v = fVar.g0();
        cVar.w = fVar.r();
        cVar.x = fVar.w();
        cVar.y = fVar.s();
        cVar.z = fVar.k0();
        try {
            if (fVar instanceof l) {
                StringBuilder sb = new StringBuilder();
                String strO0 = ((l) fVar).O0();
                if (!TextUtils.isEmpty(strO0)) {
                    JSONArray jSONArray = new JSONArray(strO0);
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        sb.append(jSONArray.optString(i2));
                        sb.append(",");
                    }
                    if (sb.length() > 1) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    cVar.A = sb.toString();
                }
            }
        } catch (Throwable unused) {
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2, String str3, String str4) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004648";
        cVar.a(aVar);
        cVar.n = fVar.L();
        cVar.o = String.valueOf(fVar.O());
        cVar.p = str;
        cVar.q = str2;
        cVar.r = str3;
        cVar.s = str4;
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, String str, String str2, List<Boolean> list, int i2, boolean z) {
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004756";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        cVar.p = str;
        cVar.q = str2;
        cVar.r = String.valueOf(aVar.b);
        cVar.t = String.valueOf(i2);
        if (list != null && list.size() == 5) {
            Boolean bool = list.get(0);
            Boolean bool2 = list.get(1);
            Boolean bool3 = list.get(2);
            Boolean bool4 = list.get(3);
            Boolean bool5 = list.get(4);
            if (bool != null) {
                cVar.u = bool.booleanValue() ? "1" : "2";
            }
            if (bool2 != null) {
                cVar.v = bool2.booleanValue() ? "1" : "2";
            }
            if (bool3 != null) {
                cVar.w = bool3.booleanValue() ? "1" : "2";
            }
            if (bool4 != null) {
                cVar.x = bool4.booleanValue() ? "1" : "2";
            }
            if (bool5 != null) {
                cVar.y = bool5.booleanValue() ? "1" : "2";
            }
        }
        cVar.z = z ? "1" : "2";
        cVar.A = fVar.t0() ? "1" : "2";
        c(cVar);
    }

    public static void a(int i2, int i3, int i4, long j2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004758";
        cVar.n = String.valueOf(i2);
        cVar.o = String.valueOf(i3);
        cVar.p = String.valueOf(i4);
        cVar.q = String.valueOf(j2);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2, int i2, int i3) {
        a(aVar, fVar, str, str2, i2, i3, "");
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2, int i2, int i3, String str3) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004650";
        cVar.a(aVar);
        cVar.n = fVar.L();
        cVar.o = String.valueOf(fVar.O());
        cVar.p = str;
        cVar.q = str2;
        cVar.r = String.valueOf(i2);
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.t = String.valueOf(((com.smartdigimkt.w6.d) fVar).I0());
        }
        cVar.u = String.valueOf(aVar.b);
        if (i3 > 0) {
            cVar.v = String.valueOf(i3);
        }
        cVar.w = str3;
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2, int i2) {
        if (aVar == null || fVar == null) {
            return;
        }
        boolean z = i2 == 0;
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "1004728";
        cVar.a(aVar);
        cVar.n = fVar.L();
        cVar.o = String.valueOf(aVar.t.O());
        cVar.p = String.valueOf(z ? 1 : 2);
        cVar.q = str;
        cVar.r = str2;
        if (!z) {
            cVar.s = String.valueOf(i2);
        }
        c(cVar);
    }

    public static void a(String str, String str2, com.smartdigimkt.v6.a aVar, String str3, String str4, int i2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, boolean z, boolean z2, String str18, String str19, String str20) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, String.valueOf(66));
        cVar.a = "1004731";
        cVar.b = str;
        cVar.c = str2;
        cVar.a(aVar);
        cVar.n = str3;
        cVar.o = str4;
        cVar.p = str6;
        cVar.q = str7;
        cVar.r = str8;
        cVar.s = str9;
        cVar.t = str10;
        cVar.u = str11;
        cVar.v = str12;
        cVar.w = str5;
        cVar.x = String.valueOf(i2);
        cVar.y = str13;
        cVar.z = str14;
        cVar.A = str15;
        cVar.B = str16;
        cVar.C = str17;
        cVar.D = z ? "2" : "1";
        cVar.E = z2 ? "1" : "2";
        cVar.F = str18;
        cVar.G = str19;
        cVar.H = str20;
        c(cVar);
    }

    public static void a(int i2, String str, String str2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c("", "");
        cVar.a = "1004765";
        cVar.n = String.valueOf(i2);
        cVar.o = str;
        cVar.p = str2;
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, String str, String str2, String str3, String str4, long j2, String str5, String str6, String str7, String str8, String str9, String str10) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004715";
        cVar.a(aVar);
        cVar.n = str;
        cVar.o = str2;
        cVar.p = str3;
        cVar.q = str4;
        cVar.r = "" + j2;
        cVar.s = str5;
        cVar.t = str6;
        cVar.u = str7;
        cVar.v = str8;
        cVar.w = str9;
        cVar.x = str10;
        c(cVar);
    }

    public static void a(String str, int i2, int i3, int i4) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004717";
        cVar.n = str;
        cVar.o = String.valueOf(i2);
        cVar.p = String.valueOf(i3);
        cVar.q = String.valueOf(i4);
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, String str) {
        a(fVar, aVar, false, str, 0.0d, 0.0d, 0L, 0L, 0L, 0);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, double d2, double d3, long j2) {
        a(fVar, aVar, true, "", d2, d3, j2, 0L, 0L, 0);
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, boolean z, String str, double d2, double d3, long j2, long j3, long j4, int i2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004764";
        cVar.a(aVar);
        if (fVar != null) {
            cVar.n = String.valueOf(fVar.O());
            if (fVar instanceof com.smartdigimkt.w6.d) {
                cVar.p = ((com.smartdigimkt.w6.d) fVar).I0();
                cVar.q = fVar.L();
            }
            cVar.r = fVar.k0();
        }
        if (aVar != null) {
            cVar.o = String.valueOf(aVar.b);
            com.smartdigimkt.w6.g gVar = aVar.t;
            if (gVar != null) {
                cVar.w = String.valueOf(gVar.F0());
            }
        }
        cVar.s = z ? "1" : "2";
        if (!TextUtils.isEmpty(str)) {
            cVar.t = str;
        }
        if (d2 > 0.0d) {
            cVar.u = String.valueOf(Math.round(d2 / 1024.0d));
        }
        if (d3 > 0.0d) {
            cVar.v = String.valueOf(Math.round(d3 / 1024.0d));
        }
        if (j2 > 0) {
            cVar.x = String.valueOf(j2);
        }
        if (j3 > 0) {
            cVar.y = String.valueOf(j3);
        }
        if (j4 > 0) {
            cVar.z = String.valueOf(j4);
        }
        if (i2 > 0) {
            cVar.A = String.valueOf(i2);
        }
        c(cVar);
    }

    public static void a(com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar, String str, k kVar, boolean z, int i2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(66));
        cVar.a = "1004704";
        cVar.a(aVar);
        cVar.n = dVar != null ? dVar.L() : "";
        cVar.o = "2";
        cVar.p = String.valueOf(aVar.b);
        if (!TextUtils.isEmpty(str)) {
            cVar.q = str;
        }
        cVar.r = String.valueOf(kVar.c());
        cVar.s = String.valueOf(kVar.a());
        if (dVar != null) {
            cVar.t = dVar.Y0() == 1 ? "1" : "0";
        } else {
            cVar.t = "0";
        }
        cVar.u = String.valueOf(kVar.b());
        cVar.v = aVar.v ? "1" : "0";
        cVar.w = String.valueOf(kVar.d());
        cVar.x = z ? "1" : "0";
        if (kVar.f > 0 && kVar.g > 0) {
            cVar.y = String.valueOf(kVar.e());
        }
        cVar.z = String.valueOf(i2);
        c(cVar);
    }

    public static void a(String str, String str2) {
        boolean zIsEmpty = str.isEmpty();
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004729";
        cVar.n = Build.MANUFACTURER;
        cVar.o = !zIsEmpty ? "1" : "2";
        if (!zIsEmpty) {
            cVar.p = str;
        } else {
            cVar.q = str2;
        }
        c(cVar);
    }

    public static void a(int i2, int i3, String str, long j2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004769";
        try {
            cVar.n = Build.MANUFACTURER;
        } catch (Throwable unused) {
        }
        cVar.o = String.valueOf(i2);
        cVar.p = String.valueOf(i3);
        if (!TextUtils.isEmpty(str)) {
            cVar.q = str;
        }
        cVar.r = String.valueOf(j2);
        c(cVar);
    }

    public static void a(String str, com.smartdigimkt.v6.a aVar, String str2, String str3, String str4, String str5, String str6, String str7, long j2, int i2, int i3) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "1004713";
        cVar.b = str;
        cVar.c = str2;
        cVar.a(aVar);
        cVar.n = str3;
        cVar.o = str4;
        cVar.p = str5;
        cVar.q = str6;
        cVar.r = str7;
        cVar.s = String.valueOf(j2);
        cVar.t = String.valueOf(i2);
        cVar.u = String.valueOf(i3);
        c(cVar);
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2) {
        a(aVar, fVar, str, str2, true, "", "");
    }

    public static void a(com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, String str, String str2, boolean z, String str3, String str4) {
        if (aVar == null || fVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(66));
        cVar.a = "1004743";
        cVar.b = aVar.f;
        cVar.c = aVar.a;
        cVar.a(aVar);
        cVar.n = str;
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            cVar.o = String.valueOf(dVar.I0());
            cVar.p = String.valueOf(dVar.L());
        }
        cVar.q = String.valueOf(aVar.b);
        cVar.r = str2;
        cVar.s = z ? "1" : "2";
        cVar.t = str3;
        cVar.u = str4;
        c(cVar);
    }

    public static void a(com.smartdigimkt.a7.a aVar, AdError adError) {
        try {
            com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c("", null);
            cVar.a = "3000001";
            if (aVar != null) {
                cVar.a(aVar);
                com.smartdigimkt.l8.e eVarA = com.smartdigimkt.k8.c.a().a(aVar.Y());
                cVar.i = eVarA != null ? eVarA.l() : "";
            }
            if (adError != null) {
                cVar.n = adError.getErrorInfo();
                cVar.o = adError.getCode();
            }
            c(cVar);
        } catch (Throwable unused) {
        }
    }

    public static void a(com.smartdigimkt.y4.c cVar, AdError adError) {
        if (cVar == null) {
            return;
        }
        try {
            com.smartdigimkt.a7.c cVar2 = new com.smartdigimkt.a7.c("", null);
            cVar2.a = "3000002";
            com.smartdigimkt.a7.a aVarF = cVar.f();
            if (aVarF != null) {
                cVar2.a(aVarF);
                com.smartdigimkt.l8.e eVarA = com.smartdigimkt.k8.c.a().a(aVarF.Y());
                cVar2.i = eVarA != null ? eVarA.l() : "";
            }
            cVar2.n = adError != null ? adError.getCode() : "";
            cVar2.o = adError != null ? adError.getMessage() : "";
            com.smartdigimkt.w6.f fVarG = cVar.g();
            cVar2.p = fVarG != null ? fVarG.L() : "";
            if (fVarG instanceof com.smartdigimkt.w6.d) {
                cVar2.q = ((com.smartdigimkt.w6.d) fVarG).I0();
            }
            c(cVar2);
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z, String str, com.smartdigimkt.y4.c cVar, long j2, int i2) {
        com.smartdigimkt.a7.c cVar2 = new com.smartdigimkt.a7.c("", null);
        cVar2.a = "3000003";
        if (cVar != null) {
            com.smartdigimkt.a7.a aVarF = cVar.f();
            if (aVarF != null) {
                cVar2.a(aVarF);
            }
            com.smartdigimkt.w6.f fVarG = cVar.g();
            if (fVarG instanceof com.smartdigimkt.w6.d) {
                cVar2.q = ((com.smartdigimkt.w6.d) fVarG).I0();
            }
            cVar2.r = fVarG != null ? fVarG.L() : "";
        }
        cVar2.n = z ? "1" : "0";
        cVar2.o = String.valueOf(i2);
        cVar2.p = String.valueOf(j2);
        cVar2.c = str;
        c(cVar2);
    }

    public static void a(String str, String str2, String str3, String str4) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "3000004";
        cVar.c = str;
        cVar.n = str2;
        cVar.o = str3;
        cVar.p = str4;
        c(cVar);
    }

    public static void a(com.smartdigimkt.r8.d dVar) {
        try {
            SDMLossInfo sDMLossInfoE = dVar.e();
            com.smartdigimkt.y4.c cVarD = dVar.d();
            com.smartdigimkt.v6.a aVarH = cVarD.h();
            com.smartdigimkt.w6.f fVarG = cVarD.g();
            com.smartdigimkt.l8.f fVarL = cVarD.l();
            com.smartdigimkt.y6.b bVarI = cVarD.i();
            String strValueOf = String.valueOf(aVarH.j);
            com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVarH.b), strValueOf);
            cVar.a = "3000006";
            cVar.a(cVarD.f());
            cVar.n = strValueOf;
            cVar.o = aVarH.e;
            cVar.p = dVar.h();
            SDMLossInfo.LOSS_REASON lossReason = sDMLossInfoE.getLossReason();
            if (lossReason != null) {
                cVar.q = String.valueOf(lossReason.getCode());
            }
            cVar.r = String.valueOf(bVarI.f());
            cVar.s = String.valueOf(sDMLossInfoE.getWinPrice());
            cVar.t = String.valueOf(sDMLossInfoE.getCurrency());
            cVar.u = String.valueOf(fVarL.c());
            cVar.v = String.valueOf(bVarI.E);
            cVar.w = String.valueOf(bVarI.J);
            cVar.x = dVar.a();
            cVar.y = dVar.b();
            String strE = com.smartdigimkt.n8.h.e(sDMLossInfoE.getExtraMap(), "bidding_name");
            if (!TextUtils.isEmpty(strE)) {
                cVar.z = strE;
            }
            cVar.A = "1";
            if (fVarG instanceof com.smartdigimkt.w6.d) {
                cVar.B = ((com.smartdigimkt.w6.d) fVarG).I0();
            }
            cVar.C = fVarG != null ? fVarG.L() : "";
            cVar.D = aVarH.l;
            c(cVar);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "3000007";
        if (!TextUtils.isEmpty(str)) {
            cVar.c = str;
        }
        cVar.n = str2;
        cVar.o = str3;
        cVar.p = str4;
        cVar.q = str5;
        c(cVar);
    }

    public static void a(long j2, long j3, long j4) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c("", "");
        cVar.a = b;
        cVar.n = String.valueOf(j2);
        cVar.o = String.valueOf(j3);
        cVar.p = String.valueOf(j4);
        c(cVar);
    }

    public static void a(String str, String str2, long j2, long j3, SDMAdRequest sDMAdRequest) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "3000009";
        if (!TextUtils.isEmpty(str2)) {
            cVar.c = str2;
        }
        cVar.n = str;
        cVar.o = String.valueOf(j2);
        cVar.p = String.valueOf(j3);
        cVar.q = String.valueOf(j3 - j2);
        c(cVar);
    }

    public static void a(String str, String str2, String str3) {
        b(str, str2, str3, "");
    }

    public static void a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, boolean z, boolean z2) {
        String string;
        if (fVar == null || aVar == null) {
            return;
        }
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(String.valueOf(aVar.b), String.valueOf(aVar.j));
        cVar.a = "3000011";
        cVar.a(aVar);
        cVar.n = fVar.L();
        if (fVar instanceof com.smartdigimkt.w6.d) {
            cVar.o = ((com.smartdigimkt.w6.d) fVar).I0();
        }
        com.smartdigimkt.w6.g gVar = aVar.t;
        if (gVar != null) {
            cVar.p = String.valueOf(gVar.D());
            cVar.s = String.valueOf(aVar.t.m1());
            if (aVar.t.m1() == 2) {
                string = String.valueOf(aVar.t.i1());
            } else if (aVar.t.b1() != null) {
                string = aVar.t.b1().toString();
            } else {
                string = "";
            }
            cVar.t = string;
            cVar.u = String.valueOf(aVar.t.f1());
        }
        cVar.q = z ? "1" : "2";
        cVar.r = z2 ? "1" : "2";
        c(cVar);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, String str6, long j2) {
        com.smartdigimkt.a7.c cVar = new com.smartdigimkt.a7.c(null, null);
        cVar.a = "3000012";
        cVar.n = str;
        cVar.o = str2;
        cVar.p = str3;
        cVar.q = str4;
        cVar.r = str5;
        cVar.t = String.valueOf(SystemClock.elapsedRealtime() - j2);
        c(cVar);
    }
}
