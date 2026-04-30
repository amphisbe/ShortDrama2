package com.bytedance.sdk.component.adexpress.dynamic.jK;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.jK.pFY;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Is {
    private static final Set<String> gb = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String pFY;

    /* JADX WARN: Removed duplicated region for block: B:226:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x046b A[Catch: Exception -> 0x047e, TryCatch #0 {Exception -> 0x047e, blocks: (B:227:0x045f, B:229:0x046b, B:234:0x0477), top: B:282:0x045f }] */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.bytedance.sdk.component.adexpress.dynamic.jK.pFY$ax, float] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.jK.pFY.ax gb(java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, int r31, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk r32, double r33, int r35, double r36, java.lang.String r38, com.bytedance.sdk.component.adexpress.pFY.Db r39) {
        /*
            Method dump skipped, instruction units count: 1329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.jK.Is.gb(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.pFY.Db):com.bytedance.sdk.component.adexpress.dynamic.jK.pFY$ax");
    }

    public static double pFY(String str) {
        try {
            return Double.parseDouble(PangleNetworkBridge.jsonObjectInit(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] pFY(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.gq.gb());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean pFY() {
        return !TextUtils.isEmpty(pFY);
    }

    public static String gb(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static pFY.ax gb(pFY.ax axVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            axVar.gb = 0.0f;
            axVar.pFY = 0.0f;
            return axVar;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = gb(str);
        }
        if (TextUtils.isEmpty(str3)) {
            axVar.gb = 0.0f;
            axVar.pFY = 0.0f;
            return axVar;
        }
        return gb(str3, str2);
    }

    public static pFY.ax gb(String str, String str2) {
        return gb(str, str2, false);
    }

    public static pFY.ax gb(String str, String str2, boolean z) {
        pFY.ax axVar = new pFY.ax();
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str2);
            int[] iArrGb = gb(str, (float) pFY(str2), z);
            axVar.gb = iArrGb[0];
            axVar.pFY = iArrGb[1];
            if (jSONObjectJsonObjectInit.optDouble("lineHeight", 1.0d) == 0.0d) {
                axVar.pFY = 0.0f;
            }
        } catch (Exception unused) {
        }
        return axVar;
    }

    public static int[] gb(String str, float f, boolean z) {
        int[] iArrPFY = pFY(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), iArrPFY[0]), com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), iArrPFY[1])};
    }

    public static String gb() {
        return pFY;
    }
}
