package com.thinkup.core.n.o0;

import android.os.SystemClock;
import android.text.TextUtils;
import com.smartdigimkt.r8.c;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.api.TUBiddingNotice;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.mo;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.omm;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.oo0m;
import com.thinkup.core.common.oo0.oo;
import com.thinkup.core.common.ooo.m0n;
import com.thinkup.core.mg.api.MgAdInfo;
import com.thinkup.core.mg.api.MgComparedResult;
import com.thinkup.core.oo.o0;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class n {
    public static final String m = "${AUCTION_PRICE}";
    public static final String m0 = "${SECOND_PRICE}";
    public static final String m00 = "100";
    public static final String m0m = "103";
    public static final String m0n = "103";
    public static final String m0o = "102";
    public static final String mm = "${AUCTION_LOSS_BD}";
    public static final String mn = "{__TS__}";
    public static final String mo = "{__BIDDER__}";
    public static final String mo0 = "2";
    public static final String moo = "1";
    public static final String n = "${AUCTION_PRICE_INT}";
    public static final String n0 = "__ADN_TYPE__";
    public static final String nm = "__AD_N__";
    public static final String nn = "__AD_TI__";
    public static final String no = "__ADN_NAME__";
    static final String o = "n";
    public static final String o0 = "${AUCTION_LOSS}";
    public static final String o00 = "__AD_REQID__";
    public static final String o0m = "__IS_C__";
    public static final String o0n = "__AD_ECPM__";
    public static final String o0o = "__IS_S__";
    public static final String om = "${AUCTION_BID_TO_WIN}";
    public static final int om0 = 4;
    public static final int omm = 6;
    public static final int omn = 7;
    public static final int omo = 5;
    public static final String on = "${AUCTION_CURRENCY}";
    public static final int on0 = 8;
    public static final int onm = 10;
    public static final int onn = 11;
    public static final int ono = 9;
    public static final String oo = "${AUCTION_SEAT_ID}";
    public static final String oo0 = "${WIN_PRICE}";
    public static final int oom = 2;
    public static final int oon = 3;
    public static final int ooo = 1;

    public static class m {
        public static final int m = 2;
        public static final int m0 = 24;
        public static final int mm = 26;
        public static final int mn = 27;
        public static final int mo = 25;
        public static final int n = 3;
        public static final int n0 = 28;
        public static final int nm = 30;
        public static final int nn = 31;
        public static final int no = 29;
        public static final int o = 1;
        public static final int o0 = 4;
        public static final int o00 = 32;
        public static final int o0m = 34;
        public static final int o0n = 35;
        public static final int o0o = 33;
        public static final int om = 22;
        public static final int on = 23;
        public static final int oo = 21;
        public static final int oo0 = 36;

        public static boolean o(int i) {
            return i == 34 || i == 35;
        }
    }

    public static class o {
        public static final int m = 2;
        public static final int o = 1;
    }

    public static void o(com.thinkup.core.common.on.o oVar, boolean z, int i) {
        try {
            o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
            n0 n0VarMo = oVar.mo();
            on0 on0VarN0n = unitGroupInfo.n0n();
            if (on0VarN0n != null) {
                o(on0VarN0n, new mnn(z ? 2 : 1, unitGroupInfo, n0VarMo), true, i);
            }
        } catch (Throwable unused) {
        }
    }

    private static o0mm m(on0 on0Var) {
        if (on0Var != null) {
            return on0Var.om();
        }
        return null;
    }

    public static void o(com.thinkup.core.common.on.o oVar) {
        o(oVar, false, 25);
    }

    public static void o(com.thinkup.core.common.on.o oVar, int i) {
        try {
            o0mm unitGroupInfo = oVar.oo().getUnitGroupInfo();
            n0 n0VarMo = oVar.mo();
            on0 on0VarN0n = unitGroupInfo.n0n();
            if (on0VarN0n != null) {
                mnn mnnVar = new mnn(i, unitGroupInfo, n0VarMo);
                int i2 = i == 2 ? 34 : i == 11 ? 36 : 30;
                unitGroupInfo.on0();
                o(on0VarN0n, mnnVar, true, i2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void o(final n0 n0Var, final List<o0mm> list, final long j, final long j2, final int i, final int i2) {
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.n.o0.n.1
            @Override // java.lang.Runnable
            public final void run() {
                if (n0Var == null) {
                    oo.m("BiddingUtil#sendFinishHBTracking", "placementTrackingInfo is null.", o0n.m().o0m());
                    return;
                }
                String str = n.m;
                JSONArray jSONArray = new JSONArray();
                n0Var.ooo(j);
                n0Var.oon(j2);
                n0Var.oom(System.currentTimeMillis());
                n0Var.om0(SystemClock.elapsedRealtime());
                n0Var.oo0 = i;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    o0mm o0mmVar = (o0mm) list.get(i3);
                    if (i3 == 0) {
                        n0Var.oo0(o0mmVar.m0o0());
                    }
                    if (o0mmVar.om0() != 7 && o0mmVar.oom()) {
                        try {
                            int iOmn = o0mmVar.omn();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sorttype", iOmn);
                            jSONObject.put("unit_id", o0mmVar.m0o());
                            jSONObject.put("bidresult", o0mmVar.nom());
                            jSONObject.put("bid_token_succ_t", o0mmVar.o());
                            jSONObject.put("bid_token_succ_ts", o0mmVar.m());
                            jSONObject.put("bid_start_t", o0mmVar.n());
                            jSONObject.put("bidprice", o0mmVar.n0m() ? String.valueOf(o0mmVar.moo()) : "0");
                            jSONObject.put("bidprice_cny", o0mmVar.n0m() ? String.valueOf(o0mmVar.mm()) : "0");
                            jSONObject.put("s_pty", o0mmVar.n0m() ? String.valueOf(o0mmVar.o0nm()) : "0");
                            jSONObject.put("nw_firm_id", String.valueOf(o0mmVar.nm()));
                            jSONObject.put("tp_bid_id", o0mmVar.n0n() != null ? o0mmVar.n0n().on : null);
                            jSONObject.put("rl_bid_status", o0mmVar.noo());
                            jSONObject.put("errormsg", o0mmVar.mon());
                            int iNnn = o0mmVar.nnn();
                            String strValueOf = String.valueOf(i2);
                            if (!strValueOf.equals("0")) {
                                if (iNnn == -1) {
                                    try {
                                        iNnn = Integer.parseInt(strValueOf);
                                    } catch (Exception unused) {
                                    }
                                }
                                jSONObject.put("ad_type", iNnn);
                            }
                            jSONObject.put("ads_list_type", o0mmVar.mn());
                            jSONObject.put("unit_type", o0mmVar.om0o());
                            on0 on0VarN0n = o0mmVar.n0n();
                            jSONObject.put("dd_ori_price", on0VarN0n != null ? String.valueOf(on0VarN0n.originPrice) : "0");
                            jSONObject.put("dd_dis_rate", o0mmVar.omoo());
                            jSONObject.put("dy_bidfloor_sw", o0mmVar.omon());
                            jSONObject.put("bid_floor", o0mmVar.o0n0());
                            jSONObject.put("en_p", on0VarN0n != null ? on0VarN0n.getExtra() : "");
                            if (on0VarN0n != null && on0VarN0n.o0n() != 0) {
                                jSONObject.put("deal_id", on0VarN0n.ooo());
                                jSONObject.put("deal_type", on0VarN0n.oo0());
                                n0Var.on0(on0VarN0n.oo0());
                                n0Var.ono(on0VarN0n.ooo());
                            }
                            jSONObject.put("bid_req_delay_t", o0mmVar.onnn());
                            jSONObject.put("p_coef", o0mmVar.onnm());
                            jSONObject.put("network_pl_id", m0n.o(o0mmVar, (TUBaseAdAdapter) null));
                            jSONObject.put("nw_ver", o0mmVar.omn);
                            jSONArray.put(jSONObject);
                        } catch (Exception unused2) {
                        }
                        try {
                            com.thinkup.core.oo.m mVarM = o0.o(o0n.m().on()).m(o0n.m().o00());
                            if (mVarM != null && mVarM.n() != null) {
                                String strValueOf2 = String.valueOf(o0mmVar.nm());
                                if (mVarM.n().contains(Integer.valueOf(o0mmVar.nm()))) {
                                    oo.o(n0Var, strValueOf2, com.thinkup.core.common.ooo.n0.o(strValueOf2), o0mmVar.m0o());
                                }
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                }
                n0Var.mom(String.valueOf(i2));
                n0Var.om0(jSONArray.toString());
                com.thinkup.core.common.oo0.n.o(o0n.m().on()).o(11, n0Var);
            }
        });
    }

    public static void o(on0 on0Var, boolean z, double d, boolean z2, boolean z3) {
        if (on0Var == null) {
            return;
        }
        double d2 = on0Var.n0;
        String str = on0Var.mm;
        int i = on0Var.o0;
        if (d2 > 0.0d) {
            d *= d2;
        }
        if (z) {
            if (TextUtils.isEmpty(str)) {
                str = on0Var.displayNoticeUrl;
            }
            if (!TextUtils.isEmpty(str)) {
                o(str.replace(c.a, com.thinkup.core.n.o0.o.o(on0Var, d)), (o0o) null);
            }
        } else {
            String str2 = on0Var.displayNoticeUrl;
            if (!TextUtils.isEmpty(str2)) {
                o(str2.replace(c.a, com.thinkup.core.n.o0.o.o(on0Var, d)).replace("${AUCTION_LOSS}", com.thinkup.core.n.o0.o.o(z2, 2, i, z3)), (o0o) null);
            }
        }
        synchronized (on0Var) {
            try {
                TUBiddingNotice tUBiddingNotice = on0Var.biddingNotice;
                if (tUBiddingNotice != null) {
                    tUBiddingNotice.notifyBidDisplay(z, d);
                    if (z) {
                        on0Var.oo();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static o0mm o(on0 on0Var) {
        if (on0Var != null) {
            return on0Var.on();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0174  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(final com.thinkup.core.common.on.on0 r36, final com.thinkup.core.common.on.mnn r37, boolean r38, int r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.o0.n.o(com.thinkup.core.common.on.on0, com.thinkup.core.common.on.mnn, boolean, int):void");
    }

    private static void o(String str, o0o o0oVar) {
        mo.m(str).o(0, o0oVar);
    }

    private static void o(String str, oo0m oo0mVar) {
        if (oo0mVar == null) {
            return;
        }
        mo.o(str, oo0mVar).o(0, (o0o) null);
    }

    public static void o(oo0m oo0mVar) {
        n0 n0VarOmo = oo0mVar.omo();
        n0VarOmo.o(omm.o(oo0mVar));
        com.thinkup.core.common.oo0.n.o(o0n.m().on()).o(24, n0VarOmo);
        oo.o(oo0mVar);
    }

    public static void o(TUBaseAdAdapter tUBaseAdAdapter, o0mm o0mmVar, n0 n0Var, BaseAd... baseAdArr) {
        on0 on0VarN0n;
        Map<String, Object> internalNetworkInfoMap;
        BaseAd baseAd;
        if (tUBaseAdAdapter == null || o0mmVar == null || (on0VarN0n = o0mmVar.n0n()) == null) {
            return;
        }
        if (baseAdArr != null && baseAdArr.length > 0 && (baseAd = baseAdArr[0]) != null) {
            internalNetworkInfoMap = baseAd.getNetworkInfoMap();
        } else {
            internalNetworkInfoMap = tUBaseAdAdapter.getInternalNetworkInfoMap();
        }
        oo0m oo0mVar = new oo0m();
        n0 n0VarNmm = n0Var.nmm();
        oo0mVar.o(n0VarNmm);
        oo0mVar.o(internalNetworkInfoMap);
        oo0mVar.o(o0mmVar);
        if (oo0mVar.o0() != 0) {
            o0mmVar.mo0(oo0mVar.o0());
        }
        on0VarN0n.oom = oo0mVar;
        if (n0Var.n0n() == 66 && n0VarNmm.nno()) {
            on0VarN0n.o(new com.thinkup.core.basead.o.oo(on0VarN0n, o0mmVar, n0VarNmm));
        }
    }

    private static double o(on0 on0Var, double d) {
        double d2 = on0Var.n0;
        return d2 > 0.0d ? d * d2 : d;
    }

    private static double o(int i, double d, double d2) {
        if (i == 2) {
            return d2 + 0.01d;
        }
        if (i == 3) {
            return d;
        }
        if (i == 4) {
            return 0.0d;
        }
        if (i == 5) {
            return -1.0d;
        }
        double d3 = 0.01d + d2;
        return d3 + (((d2 * 1.3d) - d3) * new Random(System.currentTimeMillis()).nextDouble());
    }

    private static double o(MgComparedResult mgComparedResult) {
        MgAdInfo mgAdInfo = mgComparedResult != null ? mgComparedResult.getMgAdInfo() : null;
        if (mgAdInfo != null) {
            return mgAdInfo.getUSDEcpm();
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(com.thinkup.core.common.on.on0 r16, com.thinkup.core.common.on.o0mm r17, int r18) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.n.o0.n.o(com.thinkup.core.common.on.on0, com.thinkup.core.common.on.o0mm, int):void");
    }
}
