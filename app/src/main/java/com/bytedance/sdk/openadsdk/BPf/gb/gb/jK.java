package com.bytedance.sdk.openadsdk.BPf.gb.gb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.kf;
import com.bytedance.sdk.openadsdk.core.model.Db;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.rpe;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.ED;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class jK implements cHk {
    public static Boolean gb;
    protected int ax;
    private final WeakReference<Context> gq;
    protected String pFY;

    private static boolean pFY() {
        return false;
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void gb(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public boolean gq(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc;
        if (bwt == null || (chkPqc = bwt.pqc()) == null) {
            return false;
        }
        return gb(gb(), bwt, chkPqc.gb(), chkPqc.ax());
    }

    public static boolean gb(Context context, String str, String str2, String str3, bwT bwt) {
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str3, "store_open", (JSONObject) null);
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(uri);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent3);
                        com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str3, "store_open", (JSONObject) null);
                        com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public boolean pFY(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.pFY, 1, null);
        Db dbFB = bwt.FB();
        if (dbFB == null) {
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.pFY, -1, null);
            return false;
        }
        HashMap map = new HashMap();
        gb(bwt, map);
        if (ax.gb(gb(), dbFB.gb(), bwt, iwK.pFY(bwt), map, true)) {
            return true;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.pFY, "open_fallback_url", map);
        return false;
    }

    public jK(Context context, String str) {
        this.gq = new WeakReference<>(context);
        this.pFY = str;
        "====tag===".concat(String.valueOf(str));
        if (ZMn.gb() == null) {
            ZMn.pFY(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void ax(bwT bwt) {
        if (gb() != null && bwt != null) {
            if (pFY(bwt)) {
                bwt.jK(true);
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                return;
            }
            if (gb(bwt)) {
                bwt.jK(true);
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                return;
            }
            if (gb(bwt, false)) {
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
                return;
            }
            if (gq(bwt)) {
                bwt.jK(true);
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
            } else if (bwt.pqc() == null && bwt.zC() != null) {
                UF.gb(gb(), bwt.zC(), bwt, iwK.gb(this.pFY), this.pFY, true);
                bwt.jK(true);
                com.bytedance.sdk.openadsdk.utils.jK.gb(bwt);
            }
        }
    }

    public static boolean pFY(bwT bwt, Context context, boolean z) {
        String strAx;
        IPMiBroadcastReceiver iPMiBroadcastReceiverGb;
        if (bwt != null && context != null) {
            try {
                rpe rpeVarRN = bwt.rN();
                if (rpeVarRN != null && !TextUtils.isEmpty(rpeVarRN.id())) {
                    if (rpeVarRN.Ofk() && gb(bwt, context, z)) {
                        return true;
                    }
                    if (rpeVarRN.Czi()) {
                        if (bwt.Db() == 1) {
                            strAx = rpeVarRN.gb();
                        } else {
                            strAx = (bwt.pqc() == null || TextUtils.isEmpty(bwt.pqc().ax())) ? null : bwt.pqc().ax();
                        }
                        if (!TextUtils.isEmpty(strAx) && (iPMiBroadcastReceiverGb = IPMiBroadcastReceiver.gb(context)) != null) {
                            iPMiBroadcastReceiverGb.gb(strAx, bwt);
                        }
                    }
                    final boolean zGb = ax.gb(context, rpeVarRN.id(), bwt, iwK.pFY(bwt), gb(bwt, z, rpeVarRN), true);
                    com.bytedance.sdk.openadsdk.utils.UF.pFY(new Ofk("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.BPf.gb.gb.jK.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (zGb) {
                                id.gb("oem_store", "1");
                            } else {
                                id.gb("oem_store", "-2");
                            }
                        }
                    });
                    return zGb;
                }
            } catch (Throwable th) {
                CJb.ax("GPDownLoader", th.getMessage());
            }
        }
        return false;
    }

    public static boolean gb(bwT bwt, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentGb;
        if (bwt != null && bwt.gWb() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentGb = iwK.gb(context, str)) == null) {
                return false;
            }
            intentGb.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentGb.addFlags(268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentGb);
            if (map == null) {
                map = new HashMap<>();
            }
            if (bwt != null && bwt.dk() == 0) {
                map.put("auto_click", Boolean.valueOf(!bwt.pn()));
            }
            map.put("can_query_install", Integer.valueOf(pFY() ? 1 : 0));
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void gb(int i) {
        this.ax = i;
    }

    public boolean gb(Context context, bwT bwt, String str, String str2) {
        return gb(context, str, str2, this.pFY, bwt);
    }

    public Context gb() {
        WeakReference<Context> weakReference = this.gq;
        return (weakReference == null || weakReference.get() == null) ? ZMn.gb() : this.gq.get();
    }

    private void gb(bwT bwt, Map<String, Object> map) {
        if (bwt != null && bwt.dk() == 0) {
            map.put("auto_click", Boolean.valueOf(!bwt.pn()));
        }
        if (bwt != null && bwt.dk() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.ax >= 11));
        }
        map.put("can_query_install", Integer.valueOf(pFY() ? 1 : 0));
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public boolean gb(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc;
        if (bwt == null || (chkPqc = bwt.pqc()) == null || bwt.gWb() == 0) {
            return false;
        }
        String strAx = chkPqc.ax();
        if (TextUtils.isEmpty(strAx)) {
            return false;
        }
        return gb(bwt, strAx, gb(), this.pFY, new HashMap());
    }

    public boolean gb(bwT bwt, boolean z) {
        return pFY(bwt, gb(), z);
    }

    private static void gb(JSONObject jSONObject, JSONObject jSONObject2, bwT bwt, String str, int i) {
        try {
            jSONObject.put("status", i);
            jSONObject2.put("pag_json_data", jSONObject.toString());
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str, "gp_mini_card_status", jSONObject2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean gb(bwT bwt, Context context, boolean z) {
        if (bwt != null && bwt.rN() != null && bwt.rN().Ofk() && !TextUtils.isEmpty(bwt.rN().id()) && context != null) {
            try {
                rpe rpeVarRN = bwt.rN();
                String strGb = iwK.gb(bwt);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectLQ = rpeVarRN.LQ();
                jSONObjectLQ.put("from_web", z ? 1 : 0);
                jSONObjectLQ.put("is_w2a", bwt.Db());
                jSONObjectLQ.put("status", 0);
                jSONObject.put("pag_json_data", jSONObjectLQ.toString());
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, strGb, "gp_mini_card_status", jSONObject);
                Intent intentGb = gb(context, rpeVarRN);
                if (intentGb == null) {
                    gb(jSONObjectLQ, jSONObject, bwt, strGb, -2);
                    return false;
                }
                if (context instanceof Activity) {
                    if (!ED.gb((Activity) context)) {
                        context = null;
                    }
                } else {
                    Activity activityPFY = kf.gb().jK().pFY();
                    if (activityPFY != null && ED.gb(activityPFY)) {
                        context = activityPFY;
                    }
                }
                if (!(context instanceof Activity)) {
                    gb(jSONObjectLQ, jSONObject, bwt, strGb, -5);
                    return false;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && intentGb.resolveActivity(packageManager) != null) {
                    try {
                        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221((Activity) context, intentGb, 0);
                        gb(jSONObjectLQ, jSONObject, bwt, strGb, 1);
                        return true;
                    } catch (Throwable unused) {
                        gb(jSONObjectLQ, jSONObject, bwt, strGb, -3);
                        return false;
                    }
                }
                gb(jSONObjectLQ, jSONObject, bwt, strGb, -4);
                return false;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    private static Intent gb(Context context, rpe rpeVar) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String strGq = rpeVar.gq();
            if (!TextUtils.isEmpty(strGq)) {
                intent.setPackage(strGq);
            } else {
                intent.setPackage("com.android.vending");
            }
            intent.setData(Uri.parse(rpeVar.id()));
            boolean z = true;
            if (rpeVar.pFY() != 1) {
                z = false;
            }
            intent.putExtra("overlay", z);
            if (TextUtils.isEmpty(rpeVar.ax())) {
                intent.putExtra("callerId", context.getPackageName());
            } else {
                intent.putExtra("callerId", rpeVar.ax());
            }
            rpeVar.gb(intent);
            return intent;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @NonNull
    private static Map<String, Object> gb(bwT bwt, boolean z, rpe rpeVar) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("oem_vendor_type", rpeVar.cHk());
            jSONObject.put("from_web", z ? 1 : 0);
            jSONObject.put("is_w2a", bwt.Db());
            map.put("pag_json_data", jSONObject.toString());
        } catch (Throwable unused) {
        }
        return map;
    }

    public static boolean gb(String str, bwT bwt) {
        String queryParameter;
        if (str != null && !str.isEmpty()) {
            try {
                Uri uri = Uri.parse(str);
                String scheme = uri.getScheme();
                String host = uri.getHost();
                if ("market".equals(scheme) && "details".equals(host)) {
                    return true;
                }
                if ((!"http".equals(scheme) && !"https".equals(scheme)) || (!"play.google.com".equals(host) && !"market.android.com".equals(host))) {
                    if ("market".equals(scheme) && "webstoreredirect".equals(host) && (queryParameter = uri.getQueryParameter(ShareConstants.MEDIA_URI)) != null) {
                        return gb(queryParameter, bwt);
                    }
                }
                return true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    public static boolean gb(bwT bwt, String str) {
        if (bwt == null || bwt.rN() == null) {
            return false;
        }
        String strJK = bwt.rN().jK();
        if (TextUtils.isEmpty(strJK)) {
            return false;
        }
        return Pattern.compile(strJK).matcher(str).matches();
    }
}
