package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    private static final SparseArray<WeakReference<bwT>> gb = new SparseArray<>();

    public static void gb(gb gbVar, Intent intent, Bundle bundle) {
        gb(intent, gbVar);
        gb(bundle, gbVar);
    }

    public static bwT gb(Intent intent, Bundle bundle, com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            com.bytedance.sdk.openadsdk.core.model.gb gbVarPFY = ixo.gb().pFY(ixo.gb(intent));
            bwtIs = gbVarPFY != null ? gbVarPFY.Is() : null;
            if (pfy != null) {
                pfy.gb(bundle);
            }
            ixo.gb().jK();
        } else if (intent != null) {
            try {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_AD_INFO);
                if (stringExtra != null) {
                    bwtIs = com.bytedance.sdk.openadsdk.core.model.gb.pFY(PangleNetworkBridge.jsonObjectInit(stringExtra)).Is();
                }
            } catch (Exception e) {
                CJb.gb("TTAD.RFDM", "", e);
            }
        }
        if (bundle != null) {
            try {
                WeakReference<bwT> weakReference = gb.get(bundle.getInt("meta_tmp"));
                if (weakReference != null) {
                    bwtIs = weakReference.get();
                }
            } catch (Throwable th) {
                CJb.gb("TTAD.RFDM", "", th);
            }
        }
        if (bwtIs != null) {
            bwtIs.gb(bwtIs.jtD(), 7);
        }
        return bwtIs;
    }

    public static void gb(Intent intent, gb gbVar) {
        if (intent == null) {
            return;
        }
        gbVar.bwT.ax(intent.getBooleanExtra("video_is_cached", false));
        gbVar.we = intent.getStringExtra("multi_process_listener_key");
        gbVar.tR = intent.getIntExtra("orientation_angle", 0) == 3;
    }

    public static void gb(Bundle bundle, gb gbVar) {
        if (bundle == null) {
            return;
        }
        gbVar.we = bundle.getString("multi_process_listener_key");
        gbVar.bwT.ax(bundle.getBoolean("video_is_cached", false));
        gbVar.td = bundle.getBoolean("is_mute");
        if (bundle.getLong("video_current") > 0) {
            gbVar.bwT.pFY(bundle.getLong("video_current", 0L));
        }
        gbVar.gb(bundle.getBoolean("has_show_skip_btn"));
    }

    public static void gb(gb gbVar, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            bwT bwt = gbVar.pFY;
            gb.append(bwt.hashCode(), new WeakReference<>(bwt));
            bundle.putInt("meta_tmp", bwt.hashCode());
            bundle.putString("multi_process_listener_key", gbVar.we);
            bundle.putBoolean("video_is_cached", gbVar.bwT.oD());
            bundle.putLong("video_current", gbVar.bwT.Rct());
            bundle.putBoolean("is_mute", gbVar.td);
            bundle.putBoolean("has_show_skip_btn", gbVar.sNp);
        } catch (Throwable th) {
            CJb.gb("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    public static void gb(bwT bwt, Intent intent, Bundle bundle) {
        if (bundle == null || bwt == null) {
            return;
        }
        try {
            gb.append(bwt.hashCode(), new WeakReference<>(bwt));
            bundle.putInt("meta_tmp", bwt.hashCode());
            if (intent != null) {
                bundle.putString("multi_process_listener_key", intent.getStringExtra("multi_process_listener_key"));
                bundle.putBoolean("video_is_cached", intent.getBooleanExtra("video_is_cached", false));
            }
        } catch (Throwable th) {
            CJb.gb("TTAD.RFDM", "onSaveInstanceState: ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void gb(android.content.Intent r2, android.app.Activity r3, boolean r4, com.bytedance.sdk.openadsdk.core.model.gb r5, java.lang.String r6) {
        /*
            if (r3 != 0) goto L8
            r3 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r3)
            goto L1d
        L8:
            android.view.WindowManager r3 = r3.getWindowManager()     // Catch: java.lang.Exception -> L15
            android.view.Display r3 = r3.getDefaultDisplay()     // Catch: java.lang.Exception -> L15
            int r3 = r3.getRotation()     // Catch: java.lang.Exception -> L15
            goto L1e
        L15:
            r3 = move-exception
            java.lang.String r0 = "TTAD.RFDM"
            java.lang.String r1 = ""
            com.bytedance.sdk.component.utils.CJb.gb(r0, r1, r3)
        L1d:
            r3 = 0
        L1e:
            java.lang.String r0 = "orientation_angle"
            r2.putExtra(r0, r3)
            java.lang.String r3 = "video_is_cached"
            r2.putExtra(r3, r4)
            boolean r3 = com.bytedance.sdk.openadsdk.multipro.pFY.ax()
            if (r3 == 0) goto L44
            org.json.JSONObject r3 = r5.Db()
            if (r3 != 0) goto L35
            return
        L35:
            java.lang.String r4 = "multi_process_ad_info"
            java.lang.String r3 = r3.toString()
            r2.putExtra(r4, r3)
            java.lang.String r3 = "multi_process_listener_key"
            r2.putExtra(r3, r6)
            return
        L44:
            com.bytedance.sdk.openadsdk.core.ixo r3 = com.bytedance.sdk.openadsdk.core.ixo.gb()
            r3.jK()
            com.bytedance.sdk.openadsdk.core.ixo r3 = com.bytedance.sdk.openadsdk.core.ixo.gb()
            int r3 = r3.gb(r5)
            java.lang.String r4 = "meta_index"
            r2.putExtra(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(android.content.Intent, android.app.Activity, boolean, com.bytedance.sdk.openadsdk.core.model.gb, java.lang.String):void");
    }
}
