package com.tramini.plugin.o.m0;

import android.text.TextUtils;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.appsflyer.AppsFlyerLib;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.safedk.android.analytics.events.a;
import com.smartdigimkt.x.t;
import com.tramini.plugin.o.m.o;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class m {
    private static m o;

    public static m o() {
        if (o == null) {
            o = new m();
        }
        return o;
    }

    private static void m(String str, com.tramini.plugin.m.m mVar) {
        try {
            com.tramini.plugin.o.o0.m mVar2 = new com.tramini.plugin.o.o0.m();
            mVar2.n = AppsFlyerLib.getInstance().getSdkVersion();
            mVar2.o0 = 1;
            String strM = mo.m(com.tramini.plugin.o.m.n.o().m(), "appsflyer-data", "attributionId", "");
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            mVar2.oo = strM;
            JSONObject jSONObjectO = mVar2.o();
            String strM2 = mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, "");
            if (jSONObjectO == null || TextUtils.equals(strM2, strM)) {
                return;
            }
            mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, strM);
            com.tramini.plugin.o.on.o.o().o(str, mVar.n(), o0.o, jSONObjectO);
        } catch (Throwable unused) {
        }
    }

    private static /* synthetic */ void n(String str, com.tramini.plugin.m.m mVar) {
        try {
            com.tramini.plugin.o.o0.m mVar2 = new com.tramini.plugin.o.o0.m();
            mVar2.n = AppsFlyerLib.getInstance().getSdkVersion();
            mVar2.o0 = 1;
            String strM = mo.m(com.tramini.plugin.o.m.n.o().m(), "appsflyer-data", "attributionId", "");
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            mVar2.oo = strM;
            JSONObject jSONObjectO = mVar2.o();
            String strM2 = mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, "");
            if (jSONObjectO == null || TextUtils.equals(strM2, strM)) {
                return;
            }
            mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, strM);
            com.tramini.plugin.o.on.o.o().o(str, mVar.n(), o0.o, jSONObjectO);
        } catch (Throwable unused) {
        }
    }

    private static /* synthetic */ void o0(String str, com.tramini.plugin.m.m mVar) {
        try {
            com.tramini.plugin.o.o0.m mVar2 = new com.tramini.plugin.o.o0.m();
            mVar2.n = Adjust.getSdkVersion();
            mVar2.o0 = 2;
            AdjustAttribution attribution = Adjust.getAttribution();
            if (attribution != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adgroup", attribution.adgroup);
                jSONObject.put("adid", attribution.adid);
                jSONObject.put(MBInterstitialActivity.INTENT_CAMAPIGN, attribution.campaign);
                jSONObject.put("clickLabel", attribution.clickLabel);
                jSONObject.put(t.o1, attribution.creative);
                jSONObject.put(a.d, attribution.network);
                jSONObject.put("trackerName", attribution.trackerName);
                jSONObject.put("trackerToken", attribution.trackerToken);
                jSONObject.put("attr", attribution.toString());
                mVar2.oo = jSONObject.toString();
                JSONObject jSONObjectO = mVar2.o();
                if (TextUtils.equals(mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, ""), jSONObject.toString())) {
                    return;
                }
                mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, jSONObject.toString());
                com.tramini.plugin.o.on.o.o().o(str, mVar.n(), o0.o, jSONObjectO);
            }
        } catch (Throwable unused) {
        }
    }

    private m() {
    }

    public final void o(final com.tramini.plugin.m.m mVar) {
        com.tramini.plugin.o.m0.m.o.o().o(new Runnable() { // from class: com.tramini.plugin.o.m0.m.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (m.this) {
                    try {
                        if (mVar.m() != 1) {
                            return;
                        }
                        String strO = on.o(mVar);
                        com.tramini.plugin.m.m mVar2 = mVar;
                        try {
                            com.tramini.plugin.o.o0.m mVar3 = new com.tramini.plugin.o.o0.m();
                            mVar3.n = AppsFlyerLib.getInstance().getSdkVersion();
                            mVar3.o0 = 1;
                            String strM = mo.m(com.tramini.plugin.o.m.n.o().m(), "appsflyer-data", "attributionId", "");
                            if (!TextUtils.isEmpty(strM)) {
                                mVar3.oo = strM;
                                JSONObject jSONObjectO = mVar3.o();
                                String strM2 = mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, "");
                                if (jSONObjectO != null && !TextUtils.equals(strM2, strM)) {
                                    mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.o0, strM);
                                    com.tramini.plugin.o.on.o.o().o(strO, mVar2.n(), o0.o, jSONObjectO);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        com.tramini.plugin.m.m mVar4 = mVar;
                        com.tramini.plugin.o.o0.m mVar5 = new com.tramini.plugin.o.o0.m();
                        mVar5.n = Adjust.getSdkVersion();
                        mVar5.o0 = 2;
                        AdjustAttribution attribution = Adjust.getAttribution();
                        if (attribution != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("adgroup", attribution.adgroup);
                            jSONObject.put("adid", attribution.adid);
                            jSONObject.put(MBInterstitialActivity.INTENT_CAMAPIGN, attribution.campaign);
                            jSONObject.put("clickLabel", attribution.clickLabel);
                            jSONObject.put(t.o1, attribution.creative);
                            jSONObject.put(a.d, attribution.network);
                            jSONObject.put("trackerName", attribution.trackerName);
                            jSONObject.put("trackerToken", attribution.trackerToken);
                            jSONObject.put("attr", attribution.toString());
                            mVar5.oo = jSONObject.toString();
                            JSONObject jSONObjectO2 = mVar5.o();
                            if (!TextUtils.equals(mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, ""), jSONObject.toString())) {
                                mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, jSONObject.toString());
                                com.tramini.plugin.o.on.o.o().o(strO, mVar4.n(), o0.o, jSONObjectO2);
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    private static void o(String str, com.tramini.plugin.m.m mVar) {
        try {
            com.tramini.plugin.o.o0.m mVar2 = new com.tramini.plugin.o.o0.m();
            mVar2.n = Adjust.getSdkVersion();
            mVar2.o0 = 2;
            AdjustAttribution attribution = Adjust.getAttribution();
            if (attribution != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adgroup", attribution.adgroup);
                jSONObject.put("adid", attribution.adid);
                jSONObject.put(MBInterstitialActivity.INTENT_CAMAPIGN, attribution.campaign);
                jSONObject.put("clickLabel", attribution.clickLabel);
                jSONObject.put(t.o1, attribution.creative);
                jSONObject.put(a.d, attribution.network);
                jSONObject.put("trackerName", attribution.trackerName);
                jSONObject.put("trackerToken", attribution.trackerToken);
                jSONObject.put("attr", attribution.toString());
                mVar2.oo = jSONObject.toString();
                JSONObject jSONObjectO = mVar2.o();
                if (TextUtils.equals(mo.m(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, ""), jSONObject.toString())) {
                    return;
                }
                mo.o(com.tramini.plugin.o.m.n.o().m(), "tramini", o.o0.oo, jSONObject.toString());
                com.tramini.plugin.o.on.o.o().o(str, mVar.n(), o0.o, jSONObjectO);
            }
        } catch (Throwable unused) {
        }
    }
}
