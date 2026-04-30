package com.bytedance.adsdk.gb.pFY.pFY.gb;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ED implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    private final String gb;

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb;
        if (map == null || map.size() <= 0 || (objGb = gb(this.gb, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objGb;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        return this.gb;
    }

    public String toString() {
        return "VariableNode [literals=" + this.gb + "]";
    }

    public ED(String str) {
        this.gb = str;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.VARIABLE;
    }

    public Object gb(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return gb(str.split("\\."), 0, jSONObject);
    }

    private Object gb(String[] strArr, int i, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf <= iIndexOf2) {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i2 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i2) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                objOpt = jSONObject.opt(str);
            }
            if (i == strArr.length - 1) {
                return objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return gb(strArr, i + 1, new JSONObject((String) objOpt));
                } catch (JSONException unused2) {
                    return objOpt;
                }
            }
            if (objOpt instanceof JSONObject) {
                return gb(strArr, i + 1, (JSONObject) objOpt);
            }
        }
        return null;
    }
}
