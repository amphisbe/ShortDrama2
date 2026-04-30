package com.bytedance.sdk.component.adexpress.dynamic.gq;

import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq {
    public String ax;
    public List<gb> gb;
    public String gq;
    public String pFY;

    public static class gb {
        public int gb;
        public JSONObject pFY;
    }

    public static gq gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        gq gqVar = new gq();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    gb gbVar = new gb();
                    gbVar.gb = jSONObjectOptJSONObject.optInt("id");
                    gbVar.pFY = PangleNetworkBridge.jsonObjectInit(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(gbVar);
                }
            }
        } catch (JSONException unused) {
        }
        gqVar.gb = arrayList;
        gqVar.pFY = jSONObject.optString("diff_data");
        gqVar.ax = jSONObject.optString("style_diff");
        gqVar.gq = jSONObject.optString("tag_diff");
        return gqVar;
    }
}
