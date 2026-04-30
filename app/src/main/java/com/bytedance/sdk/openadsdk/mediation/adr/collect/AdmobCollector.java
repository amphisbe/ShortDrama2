package com.bytedance.sdk.openadsdk.mediation.adr.collect;

import android.text.TextUtils;
import android.util.JsonReader;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.jK;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.pFY;
import java.io.Reader;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Keep
public class AdmobCollector {
    private static final String TAG = "Admob";

    private static boolean enable() {
        return gb.gb("admob");
    }

    public static JsonReader jsonReader_init(Reader reader) {
        jK.gb();
        if (!enable()) {
            return new JsonReader(reader);
        }
        return new JsonReader(new pFY(reader).gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.collect.AdmobCollector.1
            @Override // com.bytedance.sdk.openadsdk.mediation.adr.utils.pFY.gb
            public void onString(String str) {
                if (!TextUtils.isEmpty(str)) {
                    ax.gb("admob", str);
                }
            }
        }));
    }

    public static void returnJson(JSONObject jSONObject) {
        jK.gb();
        if (enable() && jSONObject != null && jSONObject.has("adResponseBody")) {
            String string = JSON.getString(jSONObject, "adResponseBody");
            if (!TextUtils.isEmpty(string)) {
                ax.gb("admob", string);
            }
        }
    }
}
