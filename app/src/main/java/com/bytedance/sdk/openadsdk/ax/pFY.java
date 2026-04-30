package com.bytedance.sdk.openadsdk.ax;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    private static volatile pFY gb;
    private final ED<com.bytedance.sdk.openadsdk.gq.gb> pFY = ZMn.ax();

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private pFY() {
    }

    public void gb(@NonNull String str, List<FilterWord> list, String str2) {
        gb(str, list, null, null, str2);
    }

    public void gb(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
        this.pFY.gb(str, list, jSONObject, str2, str3);
    }
}
