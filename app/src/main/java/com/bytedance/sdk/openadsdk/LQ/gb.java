package com.bytedance.sdk.openadsdk.LQ;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi;
import com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb implements ax {
    private final Map<String, cHk> ax = new HashMap();
    private final bwT gb;
    private final pFY pFY;

    public static gb gb(pFY pfy, bwT bwt) {
        return new gb(pfy, bwt);
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.ax
    public void gb() {
        this.ax.clear();
    }

    private gb(pFY pfy, bwT bwt) {
        this.pFY = pfy;
        this.gb = bwt;
    }

    private bwT gb(JSONObject jSONObject, String str) {
        String strGb;
        if (jSONObject == null) {
            return null;
        }
        bwT bwt = new bwT();
        bwt.jK(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            bwt.lK(str);
        }
        if (this.gb != null) {
            String strGb2 = bwt.pqc() != null ? bwt.pqc().gb() : null;
            if (TextUtils.isEmpty(strGb2)) {
                return this.gb;
            }
            com.bytedance.sdk.openadsdk.core.model.cHk chkPqc = this.gb.pqc();
            if (chkPqc != null && strGb2.equals(chkPqc.gb())) {
                return this.gb;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (chkPqc != null) {
                try {
                    strGb = chkPqc.gb();
                } catch (JSONException unused) {
                }
            } else {
                strGb = AbstractJsonLexerKt.NULL;
            }
            jSONObject2.put("lu", strGb);
            jSONObject2.put("ju", strGb2);
            bwT bwt2 = this.gb;
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt2, iwK.gb(bwt2), -5, jSONObject2);
            if (chkPqc != null && strGb2.contains("play.google.com/store") && !strGb2.contains("referrer")) {
                bwt.pqc().gb(chkPqc.gb());
            }
        }
        return bwt;
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.ax
    public void gb(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        gb(context, gb(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z);
    }

    private void gb(Context context, bwT bwt, JSONObject jSONObject, int i, boolean z) {
        if (context == null || bwt == null || bwt.pqc() == null || jSONObject == null || this.pFY == null || this.ax.get(bwt.pqc().gb()) != null) {
            return;
        }
        String strPFY = iwK.pFY(i);
        if (TextUtils.isEmpty(strPFY)) {
            return;
        }
        this.ax.put(bwt.pqc().gb(), gb(context, strPFY));
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.ax
    public void gb(Context context, JSONObject jSONObject, String str) {
        if (context == null || this.gb == null) {
            return;
        }
        Czi.gb(context, str).ax(this.gb);
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.ax
    public void gb(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        gb(gb(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void gb(bwT bwt, JSONObject jSONObject) {
        if (this.pFY == null || bwt == null || bwt.pqc() == null) {
            return;
        }
        String strGb = bwt.pqc().gb();
        if (this.ax.containsKey(strGb)) {
            this.ax.remove(strGb);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.pFY.gb("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                CJb.ax("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private cHk gb(@NonNull Context context, @NonNull String str) {
        cHk chkGb = Czi.gb(context, str);
        chkGb.gb(true);
        return chkGb;
    }
}
