package com.bytedance.sdk.openadsdk.mediation.adr;

import android.content.Context;
import android.view.View;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adr.ax.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Keep
public final class AdQuality {
    public static void init(Context context, AdQualityConfig adQualityConfig) {
        gb.gb(context, adQualityConfig);
    }

    public static void onAdnCloseActivity(String str, ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.pFY(str, axVar);
    }

    public static void onAdnCloseView(String str, ax axVar, View view) {
        com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.pFY(str, axVar, view);
    }

    public static void onAdnShowActivity(String str, ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.gb(str, axVar);
    }

    public static void onAdnShowView(String str, ax axVar, View view) {
        com.bytedance.sdk.openadsdk.mediation.adr.gq.ax.gb(str, axVar, view);
    }
}
