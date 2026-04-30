package com.thinkup.core.n;

import android.text.TextUtils;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0om;
import com.thinkup.core.common.on.om0;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.ooo.ono;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class o {
    protected boolean m;
    protected o0om o;
    protected long o0;
    private final String oo = getClass().getSimpleName() + ":";
    protected AtomicBoolean n = new AtomicBoolean(false);

    public static JSONArray m(List<JSONObject> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (JSONObject jSONObject : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("network_firm_id", 67);
                if (jSONObject.has("unit_ids")) {
                    jSONObject2.put("unit_ids", jSONObject.get("unit_ids"));
                }
                jSONArray.put(jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    public abstract void m();

    public abstract void o(o0mm o0mmVar, om0 om0Var, long j);

    public abstract void o(com.thinkup.core.n.m.m mVar);

    public void o(boolean z) {
        this.m = z;
    }

    public final boolean o() {
        return this.n.get();
    }

    public o(o0om o0omVar) {
        this.o = o0omVar;
    }

    public static JSONArray o(List<o0mm> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (o0mm o0mmVar : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("network_firm_id", o0mmVar.nm());
                jSONObject.put("ad_source_id", o0mmVar.m0o());
                jSONObject.put("content", o0mmVar.o0m());
                if (!TextUtils.isEmpty(o0mmVar.mon())) {
                    jSONObject.put("error", o0mmVar.mon());
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    private void m(on0 on0Var, o0mm o0mmVar) throws Throwable {
        mnn mnnVar = new mnn(9, o0mmVar, this.o.o0n, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.n.o0.n.o(on0Var, mnnVar, true, 33);
    }

    public static void o(o0mm o0mmVar, String str, long j, int i) {
        o0mmVar.oo(j);
        o0mmVar.m(0.0d);
        o0mmVar.oo(0.0d);
        o0mmVar.mn(i);
        o0mmVar.no();
        if (TextUtils.isEmpty(str)) {
            o0mmVar.m0("bid error");
        } else {
            o0mmVar.m0(str);
        }
    }

    public static boolean o(boolean z, o0mm o0mmVar, om0 om0Var) {
        double dO0n0 = o0mmVar.o0n0();
        boolean z2 = false;
        if (z && dO0n0 > 0.0d) {
            om0Var.getPrice();
            if (om0Var.getPrice() < dO0n0) {
                z2 = true;
            }
        }
        if (z2) {
            o0mmVar.nmn(1);
        }
        return z2;
    }

    private void o(on0 on0Var, o0mm o0mmVar) throws Throwable {
        mnn mnnVar = new mnn(6, o0mmVar, this.o.o0n, on0Var.getSortPrice());
        o(mnnVar, o0mmVar);
        com.thinkup.core.n.o0.n.o(on0Var, mnnVar, true, 23);
    }

    private static void o(mnn mnnVar, o0mm o0mmVar) {
        if (o0mmVar != null) {
            int iM0oo = o0mmVar.m0oo();
            if (iM0oo == 1) {
                mnnVar.o0(o0mmVar.o0n0());
            } else if (iM0oo == 2) {
                mnnVar.m(o0mmVar.m0on());
                mnnVar.o0(o0mmVar.m0om());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.core.common.on.o0mm r13, com.thinkup.core.common.on.on0 r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.o.o(com.thinkup.core.common.on.o0mm, com.thinkup.core.common.on.on0):void");
    }

    public final boolean o(o0mm o0mmVar, String str, int i) {
        return o(o0mmVar, str, i, 0);
    }

    public final boolean o(o0mm o0mmVar, String str, int i, int i2) {
        if (ono.o(0, this.o.o0n, o0mmVar, (om0) null) != null) {
            return false;
        }
        on0 on0VarO = n.o().o(this.o.oo, o0mmVar);
        if (on0VarO != null && !on0VarO.o()) {
            o0mmVar.o(on0VarO, 0, i, i2);
            o0mmVar.m0(str);
            return true;
        }
        if (on0VarO != null) {
            try {
                n0 n0VarNmm = this.o.o0n.nmm();
                n0VarNmm.moo(on0VarO.n());
                n0VarNmm.onn(on0VarO.oon());
                n0VarNmm.mon(on0VarO.getOriginRequestId());
                com.thinkup.core.n.o0.n.o(on0VarO, new mnn(1, o0mmVar, n0VarNmm), true, 25);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r7, com.thinkup.core.common.on.om0 r8, double r9, boolean r11) {
        /*
            r6 = this;
            r0 = 28
            if (r7 == r0) goto L5
            goto L71
        L5:
            com.thinkup.core.common.on.o0om r0 = r6.o
            com.thinkup.core.common.on.oo00 r0 = r0.nm
            com.thinkup.core.oo.n0 r0 = r0.o()
            org.json.JSONObject r0 = r0.ono()
            if (r0 == 0) goto L28
            java.lang.String r7 = java.lang.String.valueOf(r7)
            double r0 = r0.optDouble(r7)
            r2 = 0
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 <= 0) goto L28
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L28
            goto L2d
        L28:
            r0 = 4606732058837280358(0x3fee666666666666, double:0.95)
        L2d:
            double r2 = r8.originPrice
            double r2 = r2 * r0
            com.thinkup.core.common.on.o0om r7 = r6.o
            com.thinkup.core.common.oom.mo r7 = r7.omo
            if (r7 == 0) goto L3b
            java.util.List r7 = r7.o()
            goto L3c
        L3b:
            r7 = 0
        L3c:
            if (r7 == 0) goto L5c
            java.util.Iterator r7 = r7.iterator()
        L42:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r7.next()
            com.thinkup.core.common.on.o0mm r0 = (com.thinkup.core.common.on.o0mm) r0
            double r0 = com.thinkup.core.common.ooo.nn.o(r0)
            double r4 = r8.originPrice
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L42
            double r2 = java.lang.Math.max(r2, r0)
        L5c:
            double r9 = java.lang.Math.max(r2, r9)
            double r0 = r8.originPrice
            double r0 = r0 - r9
            double r2 = java.lang.Math.random()
            double r2 = r2 * r0
            double r9 = r9 + r2
            r8.setPrice(r9)
            if (r11 == 0) goto L71
            r8.setSortPrice(r9)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.o.o(int, com.thinkup.core.common.on.om0, double, boolean):void");
    }

    public final double o(o0mm o0mmVar) {
        if (o0mmVar.o0mm() == null) {
            return 1.0d;
        }
        double dO = o(this.o.nm.o(), o0mmVar.o0mm());
        o0mmVar.nn();
        return dO;
    }

    private double o(double d, TUAdConst.CURRENCY currency) {
        if (currency == null) {
            return d;
        }
        double dO = o(this.o.nm.o(), currency);
        String.valueOf(d);
        String.valueOf(dO);
        double d2 = d * dO;
        String.valueOf(d2);
        return d2;
    }

    private static double o(com.thinkup.core.oo.n0 n0Var, TUAdConst.CURRENCY currency) {
        if (n0Var == null) {
            return 1.0d;
        }
        if (currency == TUAdConst.CURRENCY.RMB_CENT) {
            return (1.0d / n0Var.mom()) * 100.0d;
        }
        if (currency == TUAdConst.CURRENCY.RMB) {
            return 1.0d / n0Var.mom();
        }
        return 1.0d;
    }

    public final double o(double d, o0mm o0mmVar) {
        double dMom;
        if (o0mmVar.o0mm() != null) {
            com.thinkup.core.oo.n0 n0VarO = this.o.nm.o();
            if (o0mmVar.o0mm() == TUAdConst.CURRENCY.RMB) {
                dMom = n0VarO.mom();
            } else if (o0mmVar.o0mm() == TUAdConst.CURRENCY.RMB_CENT) {
                d /= 100.0d;
                dMom = n0VarO.mom();
            }
            return d * dMom;
        }
        return d;
    }

    public final void o(long j) {
        this.o0 = j;
    }
}
