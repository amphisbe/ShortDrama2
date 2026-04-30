package com.bytedance.sdk.component.gb;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class kf {
    private final Map<String, Object> gb = new ConcurrentHashMap();

    public static kf gb() {
        return new kf();
    }

    public kf gb(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.gb.put(str, obj);
        }
        return this;
    }

    public String pFY() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.gb.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    private kf() {
    }
}
