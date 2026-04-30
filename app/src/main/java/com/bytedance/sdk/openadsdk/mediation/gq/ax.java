package com.bytedance.sdk.openadsdk.mediation.gq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.bytedance.sdk.openadsdk.mediation.Is.Rct;
import com.bytedance.sdk.openadsdk.mediation.Is.ixo;
import com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax {
    public static String ax() {
        return ixo.gb(Czi() + "/api/ad/union/mediation/exchange/");
    }

    public static String gq() {
        return ixo.gb(Czi() + "/api/ad/union/mediation/reward_video/reward/");
    }

    private static String Czi() {
        String strPFY = cHk().pFY("url_domain");
        if (TextUtils.isEmpty(strPFY)) {
            strPFY = "api16-access-ttp-b.tiktokpangle.us";
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("D_Utils", "sb or reward domain from server");
        }
        return d.u.concat(String.valueOf(strPFY));
    }

    public static ED cHk() {
        if (jK.gb().ax()) {
            return jK.gb().gq().ZMn();
        }
        return com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().pst();
    }

    public static String gb() {
        String strPFY = cHk().pFY("settings_domain");
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("D_Utils", "server  domain = ".concat(String.valueOf(strPFY)));
        if (TextUtils.isEmpty(strPFY)) {
            strPFY = Rct.gb();
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("D_Utils", "config domain from server");
        }
        return ixo.gb(d.u + strPFY + "/api/ad/union/mediation/config/");
    }

    public static void jK() {
        cHk().Czi("settings_domain");
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("D_Utils", "clear server config settings domain");
    }

    public static String pFY() {
        String strPFY = cHk().pFY("app_log_domain");
        if (TextUtils.isEmpty(strPFY)) {
            strPFY = "api16-access-ttp-b.tiktokpangle.us";
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY("D_Utils", "applog domain from server");
        }
        return ixo.gb(d.u + strPFY + "/service/2/app_log/");
    }
}
