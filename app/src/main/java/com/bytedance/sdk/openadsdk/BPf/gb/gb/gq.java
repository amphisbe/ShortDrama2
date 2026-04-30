package com.bytedance.sdk.openadsdk.BPf.gb.gb;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.rpe;
import com.bytedance.sdk.openadsdk.gq.Db;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.smartdigimkt.x.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gq implements cHk {
    protected String gb;
    protected int gq;
    private final WeakReference<Context> jK;
    protected boolean pFY = false;
    protected final AtomicBoolean ax = new AtomicBoolean(false);
    private boolean cHk = false;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public boolean gb(bwT bwt) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public boolean gq(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc = bwt.pqc();
        this.ax.set(true);
        return chkPqc != null && gb(gb(), bwt, chkPqc.gb(), chkPqc.ax());
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void gb(boolean z) {
        this.cHk = z;
    }

    public boolean pFY(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, 1, null);
        if (bwt.FB() == null) {
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, -1, null);
            return false;
        }
        String strGb = bwt.FB().gb();
        if (TextUtils.isEmpty(strGb)) {
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, -2, bwt.FB().gq());
        } else {
            Uri uri = Uri.parse(strGb);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            iwK.pFY pfyGb = iwK.gb(gb(), intent);
            if (pfyGb.pFY > 0) {
                if (!(gb() instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                try {
                    HashMap map = new HashMap();
                    gb(bwt, map);
                    map.put("matched_count", Integer.valueOf(pfyGb.pFY));
                    map.put("url", strGb);
                    ComponentName componentName = pfyGb.gb;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.gb, "open_url_app", map);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(gb(), intent);
                    Db.gb().gb(map).gb(bwt, this.gb);
                    com.bytedance.sdk.openadsdk.gq.ax.gb("dp_start_act_success", bwt, this.gb, map);
                    return true;
                } catch (Throwable th) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(g.A, th.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, -4, jSONObject);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, -3, jSONObject2);
            }
        }
        if (this.pFY && !this.ax.get()) {
            return false;
        }
        this.pFY = true;
        HashMap map2 = new HashMap();
        gb(bwt, map2);
        com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.gb, "open_fallback_url", map2);
        return false;
    }

    public gq(Context context, String str) {
        this.jK = new WeakReference<>(context);
        this.gb = str;
        "====tag===".concat(String.valueOf(str));
        if (ZMn.gb() == null) {
            ZMn.pFY(context);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void ax(bwT bwt) {
        if (gb() != null) {
            if (pFY(bwt)) {
                this.ax.set(true);
                bwt.jK(true);
                return;
            }
            if (gb(bwt)) {
                bwt.jK(true);
                return;
            }
            if (!gb(bwt, false)) {
                if (gq(bwt)) {
                    bwt.jK(true);
                } else if (bwt.pqc() == null && bwt.zC() != null) {
                    UF.gb(gb(), bwt.zC(), bwt, iwK.gb(this.gb), this.gb, true);
                    bwt.jK(true);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public void gb(int i) {
        this.gq = i;
    }

    public boolean gb(Context context, bwT bwt, String str, String str2) {
        return gb(context, str, str2, this.gb, bwt);
    }

    public static boolean gb(Context context, String str, String str2, String str3, bwT bwt) {
        if (ax.gb()) {
            return jK.gb(context, str, str2, str3, bwt);
        }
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

    public Context gb() {
        WeakReference<Context> weakReference = this.jK;
        return (weakReference == null || weakReference.get() == null) ? ZMn.gb() : this.jK.get();
    }

    private void gb(bwT bwt, Map<String, Object> map) {
        if (bwt != null && bwt.dk() == 0) {
            map.put("auto_click", Boolean.valueOf(!bwt.pn()));
        }
        if (bwt != null && bwt.dk() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.gq >= 11));
        }
        map.put("can_query_install", 1);
    }

    public boolean gb(bwT bwt, boolean z) {
        IPMiBroadcastReceiver iPMiBroadcastReceiverGb;
        if (bwt != null) {
            try {
                rpe rpeVarRN = bwt.rN();
                if (rpeVarRN != null && !TextUtils.isEmpty(rpeVarRN.id())) {
                    if (rpeVarRN.Czi() && bwt.pqc() != null && !TextUtils.isEmpty(bwt.pqc().ax()) && (iPMiBroadcastReceiverGb = IPMiBroadcastReceiver.gb(gb())) != null) {
                        iPMiBroadcastReceiverGb.gb(bwt.pqc().ax(), bwt);
                    }
                    final boolean zGb = pFY.gb(gb(), rpeVarRN.id(), bwt);
                    com.bytedance.sdk.openadsdk.utils.UF.pFY(new Ofk("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.BPf.gb.gb.gq.1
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
}
