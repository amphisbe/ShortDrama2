package com.bytedance.sdk.openadsdk.mediation.pFY.gq;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class gq {
    private static JSONArray gb;

    public static void gb(final Context context, final List<cHk> list, final int i, final int i2) {
        gb(new Czi() { // from class: com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Czi
            public void gb() {
                com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(context, list, i, i2);
            }
        });
    }

    public static void pFY(final Context context, final List<PAGMPreloadRequestInfo> list, final int i, final int i2) {
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new Ofk() { // from class: com.bytedance.sdk.openadsdk.mediation.pFY.gq.gq.2
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
            public void gb() {
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(context, list, i, i2);
            }
        });
    }

    public static JSONArray ax() {
        return gb;
    }

    public static void gb(Czi czi) {
        com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(czi);
    }

    public static String pFY() {
        return BuildConfig.VERSION_NAME;
    }

    public static void gb() {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.cHk.pFY.gb();
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().nU();
        com.bytedance.sdk.openadsdk.mediation.id.pFY.gq();
        com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().vA();
    }

    public static void gb(Context context) {
        try {
            String string = context.getSharedPreferences("tt_mediation_rits", 0).getString("rits", "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            gb = new JSONArray(string);
        } catch (Throwable unused) {
        }
    }

    public static void gb(JSONArray jSONArray) {
        gb = jSONArray;
    }
}
