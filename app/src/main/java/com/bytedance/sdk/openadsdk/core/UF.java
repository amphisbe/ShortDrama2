package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.multipro.pFY.gb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.smartdigimkt.x.g;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class UF {
    private static boolean gb;

    public static void gb(boolean z) {
        gb = z;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    private static com.bytedance.sdk.openadsdk.kf.gb.pFY gb(int i, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        com.bytedance.sdk.openadsdk.kf.gb.pFY pfy = new com.bytedance.sdk.openadsdk.kf.gb.pFY();
        pfy.gb(pFY.gb.gb);
        pfy.gb(bwt);
        pfy.pFY(iwK.gb(bwt));
        pfy.gb(i);
        pfy.gb(false);
        pfy.pFY(bwt.Kq());
        return pfy;
    }

    public static boolean gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable com.bytedance.sdk.openadsdk.core.ax.gb gbVar, String str, @Nullable com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk, boolean z, int i2) {
        String strGb;
        com.bytedance.sdk.openadsdk.gq.ax.gb(gb(-1, bwt));
        if (context != null && bwt != null && i != -1) {
            com.bytedance.sdk.openadsdk.core.model.Db dbFB = bwt.FB();
            HashMap map = new HashMap();
            if (bwt.dk() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i2 >= 11));
            }
            if (i2 != 0 && bwt.QU()) {
                map.put("dsp_click_type", Integer.valueOf(i2));
            }
            if (dbFB != null && !TextUtils.isEmpty(dbFB.gb())) {
                if (gb(context, bwt, i, str, z, map)) {
                    com.bytedance.sdk.openadsdk.gq.ax.gb(gb(2, bwt));
                    com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                    return true;
                }
                if (dbFB.ax() != 2 || bwt.ZU() == 5 || bwt.ZU() == 15) {
                    if (dbFB.ax() == 1 && !TextUtils.isEmpty(dbFB.pFY())) {
                        strGb = dbFB.pFY();
                    } else {
                        strGb = gb(bwt);
                    }
                } else if (chk != null) {
                    if (!chk.gb(bwt)) {
                        if (chk.gq(bwt)) {
                            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.gq.ax.gb(gb(3, bwt));
                            com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                            return true;
                        }
                        strGb = gb(dbFB, bwt);
                        com.bytedance.sdk.openadsdk.gq.ax.gb(gb(3, bwt));
                    } else {
                        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.gq.ax.gb(gb(3, bwt));
                        com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                        return true;
                    }
                } else {
                    strGb = gb(dbFB, bwt);
                }
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_fallback_url", map);
            } else {
                strGb = gb(bwt);
            }
            String str2 = strGb;
            if (bwt.dk() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.gq.ax.gb(gb(4, bwt));
                boolean zGb = com.bytedance.sdk.openadsdk.BPf.gb.gb.gq.gb(context, str2, strSubstring, str, bwt);
                if (zGb) {
                    com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                }
                return zGb;
            }
            boolean zGb2 = gb(context, bwt, i, pAGNativeAd, gbVar, str, z, str2);
            if (zGb2) {
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
            }
            return zGb2;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(gb(1, bwt));
        return false;
    }

    private static String gb(com.bytedance.sdk.openadsdk.core.model.Db db, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (!TextUtils.isEmpty(db.pFY())) {
            return db.pFY();
        }
        return gb(bwt);
    }

    private static String gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (bwt.QU() && bwt.tEL() != null) {
            return bwt.tEL().id();
        }
        return bwt.zC();
    }

    public static boolean gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, String str, boolean z, Map<String, Object> map) {
        if (bwt == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.Db dbFB = bwt.FB();
        if (dbFB != null && !TextUtils.isEmpty(dbFB.gb())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String strGb = dbFB.gb();
            if (com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb()) {
                return com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb(context, strGb, bwt, i, map2, z);
            }
            Uri uri = Uri.parse(strGb);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (iwK.gq(context)) {
                iwK.pFY pfyGb = iwK.gb(context, intent);
                if (pfyGb.pFY > 0) {
                    if (ZMn.gq().Ofk()) {
                        iwK.gb(bwt, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(pfyGb.pFY));
                    map2.put("url", strGb);
                    ComponentName componentName = pfyGb.gb;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_url_app", map2);
                    try {
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                        com.bytedance.sdk.openadsdk.gq.Db.gb().gb(map2).gb(bwt, str);
                        com.bytedance.sdk.openadsdk.gq.ax.gb("dp_start_act_success", bwt, str, map2);
                        return true;
                    } catch (Exception e) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(g.A, e.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        gq.gb(bwt, str, -4, jSONObject);
                        if (!ZMn.gq().Ofk()) {
                            gb(context, bwt.zC(), bwt, i, str, z);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                gq.gb(bwt, str, -3, jSONObject2);
            } else {
                try {
                    if (ZMn.gq().Ofk()) {
                        iwK.gb(bwt, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str, "open_url_app", map2);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    com.bytedance.sdk.openadsdk.gq.Db.gb().gb(map2).gb(bwt, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        gq.gb(bwt, str, dbFB == null ? -1 : -2, dbFB != null ? dbFB.gq() : null);
        return false;
    }

    public static boolean gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.ax.gb gbVar, String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.ixo.pFY(bwt)) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(gb(5, bwt));
            return false;
        }
        int iKq = bwt.Kq();
        if (iKq != 2 && iKq != 8) {
            com.bytedance.sdk.component.utils.pFY.gb(context, gb(context, str2, bwt, i, pAGNativeAd, gbVar, str, z), null);
            gb = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.ED.gb(context, str2, bwt, pFY.gb.gb);
    }

    public static void gb(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, String str2, boolean z) {
        com.bytedance.sdk.component.utils.pFY.gb(context, gb(context, str, bwt, i, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.ax.gb) null, str2, z), null);
    }

    public static void gb(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, final String str2, boolean z, BPf bPf) {
        com.bytedance.sdk.component.utils.pFY.gb(context, gb(context, str, bwt, i, null, null, str2, z, true, bPf), new pFY.InterfaceC0231pFY() { // from class: com.bytedance.sdk.openadsdk.core.UF.1
            @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
            public void gb() {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, 3, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.component.utils.pFY.InterfaceC0231pFY
            public void gb(Throwable th) {
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, -2, (JSONObject) null);
            }
        });
    }

    private static Intent gb(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.ax.gb gbVar, String str2, boolean z) {
        return gb(context, str, bwt, i, pAGNativeAd, gbVar, str2, z, false, null);
    }

    public static boolean gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i2);
            com.bytedance.sdk.openadsdk.gq.ax.Ofk(bwt, str, jSONObject);
            Intent intentGb = gb(context, bwt, str, i);
            if (intentGb == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.pFY.gb(context, intentGb, null, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent gb(Context context, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, int i) {
        if (context == null || bwt == null || !com.bytedance.sdk.openadsdk.core.model.ixo.pFY(bwt)) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String strRct = com.bytedance.sdk.openadsdk.core.model.ixo.Rct(bwt);
        if (!TextUtils.isEmpty(strRct)) {
            if (strRct.contains("?")) {
                strRct = strRct + "&orientation=portrait";
            } else {
                strRct = strRct + "?orientation=portrait";
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            intent.putExtra("url", strRct);
            intent.putExtra("event_tag", str);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, i);
            intent.putExtra("gecko_id", bwt.GUg());
            intent.putExtra("web_title", bwt.Aqy());
            intent.putExtra("adid", bwt.yP());
            intent.putExtra("log_extra", bwt.Ii());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, bwt.pp().toString());
            return intent;
        }
        bwt.jK(strRct);
        bwt.cHk(str);
        bwt.pFY(i);
        intent.putExtra("meta_index", ixo.gb().gb(bwt));
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent gb(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.ax.gb gbVar, String str2, boolean z, boolean z2, BPf bPf) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.ixo.pFY(bwt) && (pAGNativeAd != 0 || gbVar != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            boolean zGb = gb(bwt, z);
            intent.putExtra("ad_pending_download", zGb);
            String strRct = com.bytedance.sdk.openadsdk.core.model.ixo.Rct(bwt);
            if (!TextUtils.isEmpty(strRct)) {
                if (strRct.contains("?")) {
                    str = strRct + "&orientation=portrait";
                } else {
                    str = strRct + "?orientation=portrait";
                }
            }
            bwt.pFY(zGb);
        } else if (!z2 && bwt.Kq() == 3 && ((bwt.HMo() == 2 || (bwt.HMo() == 1 && gb)) && !bwt.WwF())) {
            intent = new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTLandingPageActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            intent.putExtra("url", str);
            intent.putExtra("event_tag", str2);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, i);
            intent.putExtra("gecko_id", bwt.GUg());
            if (!z2 || bPf == null) {
                intent.putExtra("web_title", bwt.Aqy());
            } else {
                intent.putExtra("web_title", bPf.pFY());
                intent.putExtra("only_loading", bPf.gb());
            }
            intent.putExtra("adid", bwt.yP());
            intent.putExtra("log_extra", bwt.Ii());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, bwt.pp().toString());
        } else {
            if (z2 && bPf != null) {
                bwt.CJb(bPf.pFY());
                bwt.gb(bPf.gb());
            }
            bwt.jK(str);
            bwt.cHk(str2);
            bwt.pFY(i);
            intent.putExtra("meta_index", ixo.gb().gb(bwt));
        }
        if (bwt.ZU() == 5 || bwt.ZU() == 15 || bwt.ZU() == 50) {
            com.bytedance.sdk.openadsdk.multipro.pFY.gb gbVarAx = null;
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof gb.InterfaceC0349gb) {
                    gbVarAx = ((gb.InterfaceC0349gb) pAGNativeAd).cHk();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.gb.pFY.gb.pFY) {
                    gbVarAx = ((com.bytedance.sdk.openadsdk.gb.pFY.gb.pFY) pAGNativeAd).pFY();
                }
                if (gbVarAx != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, gbVarAx.gb().toString());
                }
            }
            if (gbVar != null && gbVar.pFY() && (gbVarAx = gbVar.ax()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, gbVarAx.gb().toString());
            }
            if (gbVarAx != null) {
                intent.putExtra("video_is_auto_play", gbVarAx.gq);
                if (com.bytedance.sdk.component.utils.kf.gq()) {
                    gbVarAx.gb().toString();
                }
            }
        }
        return intent;
    }

    private static boolean gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, boolean z) {
        if (z && bwt != null && bwt.Kq() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.ixo.pFY(bwt);
        }
        return false;
    }
}
