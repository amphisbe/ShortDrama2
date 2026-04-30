package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class LQ {
    private String gb;
    private List<String> pFY;

    public String gb() {
        return this.gb;
    }

    private static final HashMap<String, Object> gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value"));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public List<String> pFY() {
        return this.pFY;
    }

    public LQ(String str) {
        HashMap<String, Object> mapGb;
        this.gb = "";
        this.pFY = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            mapGb = new HashMap<>();
        } else {
            mapGb = gb(str);
        }
        try {
            this.gb = (String) mapGb.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) mapGb.get("auto_test_hosts"));
            this.pFY = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.pFY.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("AutoTestModel", e.getMessage());
        }
    }
}
