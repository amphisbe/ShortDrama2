package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.gb.pFY.pFY;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.jK;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.act.gb;
import com.bytedance.sdk.openadsdk.core.ax;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.multipro.gq.gq;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.MW;
import com.bytedance.sdk.openadsdk.utils.lw;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    public static void initAnimationScale(Context context) {
        try {
            float f = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f;
            if (f <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    private static void gb() {
        ax.gb().gb("uuid", lw.gb());
    }

    public static void initAPM() {
        if (!jK.gb()) {
            try {
                String strGq = id.pFY().gq();
                if (!TextUtils.isEmpty(strGq)) {
                    ApmHelper.initApm(ZMn.gb(), new PAGConfig.Builder().appId(strGq).build());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void initMemoryData() {
        ZMn.gq();
        gq.gb("ttopenadsdk", "a", 0);
        gq.gb("sp_global_file", "a", 0);
        gq.gb("sp_global_privacy", "a", 0);
        gq.gb("sp_global_app_id", "a", 0);
        gq.gb("sp_global_icon_id", "a", 0);
        gq.gb("tpl_fetch_model", "a", 0);
        gq.gb("tt_sp", "a", 0);
        gq.gb("tt_sdk_event_net_ad", "a", 0);
        gq.gb("tt_sdk_event_net_state", "a", 0);
        gq.gb("tt_sdk_event_net_trail", "a", 0);
        gq.gb("tt_sdk_event_db_ad", "a", 0);
        gq.gb("tt_sdk_event_db_state", "a", 0);
        gq.gb("tt_sdk_event_db_trail", "a", 0);
        gq.gb("pag_sp_bad_par", "did");
        gq.gb("pag_sp_bad_par", "gaid");
    }

    public static void maybeAsyncInitTask(Context context) {
        gb.gb(context);
        MW.gb();
        Lb.gb(context);
        gb();
        ZMn.jK();
        String strGb = Rct.gb(context);
        com.bytedance.sdk.openadsdk.core.LQ.ax.pFY(strGb);
        com.bytedance.sdk.openadsdk.gq.gb.gq.gb(strGb, true);
        pFY.gb();
        com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().pFY();
        initAnimationScale(context);
    }
}
