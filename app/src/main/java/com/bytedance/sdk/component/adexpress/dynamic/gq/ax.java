package com.bytedance.sdk.component.adexpress.dynamic.gq;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.thinkup.core.common.n.mo;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax {
    private HashMap<String, Object> gb = new HashMap<>();
    private JSONObject pFY;

    public Object gb(String str) {
        if (this.gb.containsKey(str)) {
            return this.gb.get(str);
        }
        return null;
    }

    public boolean pFY(String str) {
        return this.gb.containsKey(str);
    }

    public ax(JSONObject jSONObject) {
        this.pFY = jSONObject;
    }

    public void gb() {
        Iterator<String> itKeys = this.pFY.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = this.pFY.opt(next);
            int i = 0;
            if (TextUtils.equals("image", next)) {
                if (objOpt instanceof JSONArray) {
                    while (true) {
                        JSONArray jSONArray = (JSONArray) objOpt;
                        if (i < jSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                                    this.gb.put(next + mo.ono + i + mo.ono + next2, objOpt2);
                                }
                            }
                            i++;
                        }
                    }
                }
            } else if (TextUtils.equals("dynamic_creative", next)) {
                if (objOpt instanceof String) {
                    try {
                        JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit((String) objOpt);
                        Iterator<String> itKeys3 = jSONObjectJsonObjectInit.keys();
                        while (itKeys3.hasNext()) {
                            String next3 = itKeys3.next();
                            Object objOpt3 = jSONObjectJsonObjectInit.opt(next3);
                            if ((objOpt3 instanceof JSONArray) && !TextUtils.equals(next3, "short_phrase") && !TextUtils.equals(next3, "long_phrase")) {
                                for (int i2 = 0; i2 < ((JSONArray) objOpt3).length(); i2++) {
                                    this.gb.put(next + mo.ono + next3 + mo.ono + i2, ((JSONArray) objOpt3).opt(i2));
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "coupon")) {
                                Iterator<String> itKeys4 = ((JSONObject) objOpt3).keys();
                                while (itKeys4.hasNext()) {
                                    String next4 = itKeys4.next();
                                    Object objOpt4 = ((JSONObject) objOpt3).opt(next4);
                                    this.gb.put(next + mo.ono + next3 + mo.ono + next4, objOpt4);
                                }
                            } else if ((objOpt3 instanceof JSONObject) && TextUtils.equals(next3, "live_room_data")) {
                                gb(next, next3, objOpt3);
                            } else {
                                this.gb.put(next + mo.ono + next3, objOpt3);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            } else if (!(objOpt instanceof JSONObject)) {
                this.gb.put(next, objOpt);
                if (objOpt instanceof String) {
                    this.gb.put(next, objOpt);
                }
            } else if (objOpt != null) {
                JSONObject jSONObject = (JSONObject) objOpt;
                Iterator<String> itKeys5 = jSONObject.keys();
                while (itKeys5.hasNext()) {
                    String next5 = itKeys5.next();
                    Object objOpt5 = jSONObject.opt(next5);
                    this.gb.put(next + mo.ono + next5, objOpt5);
                }
            }
        }
    }

    private void gb(String str, String str2, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof JSONArray) && TextUtils.equals(next, "product_infos")) {
                int i = 0;
                while (true) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            Object objOpt2 = jSONObjectOptJSONObject.opt(next2);
                            this.gb.put(str + mo.ono + str2 + mo.ono + next + mo.ono + i + mo.ono + next2, objOpt2);
                        }
                        i++;
                    }
                }
            } else {
                this.gb.put(str + mo.ono + str2 + mo.ono + next, objOpt);
            }
        }
    }
}
