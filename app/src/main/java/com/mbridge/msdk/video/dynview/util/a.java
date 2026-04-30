package com.mbridge.msdk.video.dynview.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.l0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    public static int a(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 1;
        }
        return campaignEx.getRewardTemplateMode().b();
    }

    public static int b(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 100;
        }
        int iF = campaignEx.getRewardTemplateMode().f();
        if (iF == 302 || iF == 802 || iF == 902) {
            return -3;
        }
        if (iF != 904) {
            return 100;
        }
        return !a(campaignEx.getRewardTemplateMode().e()) ? -1 : -3;
    }

    public static boolean a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static String a(long j, Context context) {
        String strP = l0.p(context);
        if (strP.startsWith(com.smartdigimkt.d2.a.S)) {
            if (!strP.contains(com.smartdigimkt.d2.a.a0) && !strP.contains(com.smartdigimkt.d2.a.b0)) {
                return j + " 秒后自动播放";
            }
            return j + " 秒後自動播放";
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.T)) {
            return j + " 秒後自動的に再生 ";
        }
        if (strP.startsWith("de")) {
            return com.smartdigimkt.d2.a.I + j + " Sekunden";
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.V)) {
            return j + com.smartdigimkt.d2.a.J;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.W)) {
            return com.smartdigimkt.d2.a.K + j + " secondes";
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.X)) {
            return " ثوان" + j + com.smartdigimkt.d2.a.L;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.Y)) {
            return com.smartdigimkt.d2.a.M + j + " секунд";
        }
        return com.smartdigimkt.d2.a.H + j + " s";
    }

    public static String a(Context context, int i) {
        String str;
        if (i == 1) {
            str = com.smartdigimkt.d2.a.Q;
        } else {
            str = com.smartdigimkt.d2.a.R;
        }
        String strP = l0.p(context);
        if (strP.startsWith(com.smartdigimkt.d2.a.S)) {
            if (!strP.contains(com.smartdigimkt.d2.a.a0) && !strP.contains(com.smartdigimkt.d2.a.b0)) {
                return "mbridge_reward_two_title_zh";
            }
            return "mbridge_reward_two_title_zh_trad";
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.T)) {
            return "mbridge_reward_two_title_japan" + str;
        }
        if (strP.startsWith("de")) {
            return "mbridge_reward_two_title_germany" + str;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.V)) {
            return "mbridge_reward_two_title_korea" + str;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.W)) {
            return "mbridge_reward_two_title_france" + str;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.X)) {
            return "mbridge_reward_two_title_arabia" + str;
        }
        if (strP.startsWith(com.smartdigimkt.d2.a.Y)) {
            return "mbridge_reward_two_title_russian" + str;
        }
        return "mbridge_reward_two_title_en" + str;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("alecfc");
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (queryParameter.equals("1")) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            return "";
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }
}
