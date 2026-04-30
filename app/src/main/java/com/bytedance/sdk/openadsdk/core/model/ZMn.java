package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.smartdigimkt.b0.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn {
    private gb gb;

    public static boolean gb(bwT bwt) {
        ZMn zMnVA;
        gb gbVar;
        return (bwt == null || (zMnVA = bwt.VA()) == null || (gbVar = zMnVA.gb) == null || !gbVar.gb()) ? false : true;
    }

    public static gb pFY(bwT bwt) {
        ZMn zMnVA;
        if (bwt == null || (zMnVA = bwt.VA()) == null) {
            return null;
        }
        return zMnVA.gb;
    }

    public static class gb {
        C0273gb gb;
        C0273gb pFY;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.ZMn$gb$gb, reason: collision with other inner class name */
        public static class C0273gb {
            String gb;

            public boolean gb() {
                return !TextUtils.isEmpty(this.gb);
            }

            public C0273gb(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.gb = jSONObject.optString(a.n0);
            }
        }

        public boolean gb() {
            C0273gb c0273gb = this.pFY;
            if (c0273gb != null && c0273gb.gb()) {
                return true;
            }
            C0273gb c0273gb2 = this.gb;
            return c0273gb2 != null && c0273gb2.gb();
        }

        public gb(JSONObject jSONObject) {
            if (jSONObject != null) {
                if (jSONObject.has("vertical")) {
                    this.gb = new C0273gb(jSONObject.optJSONObject("vertical"));
                }
                if (jSONObject.has("horizontal")) {
                    this.pFY = new C0273gb(jSONObject.optJSONObject("horizontal"));
                }
            }
        }

        public String gb(boolean z) {
            if (z) {
                C0273gb c0273gb = this.gb;
                if (c0273gb != null) {
                    return c0273gb.gb;
                }
                return "";
            }
            C0273gb c0273gb2 = this.pFY;
            if (c0273gb2 != null) {
                return c0273gb2.gb;
            }
            return "";
        }
    }

    public ZMn(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable")) != null) {
            this.gb = new gb(jSONObjectOptJSONObject.optJSONObject("components"));
        }
    }
}
