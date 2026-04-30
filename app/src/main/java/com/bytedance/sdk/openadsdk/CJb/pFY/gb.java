package com.bytedance.sdk.openadsdk.CJb.pFY;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    private List<C0235gb> ax;
    private String gb;
    private List<C0235gb> pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.CJb.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0235gb {
        private int ax;
        private String gb;
        private String pFY;

        public static C0235gb gb(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0235gb c0235gb = new C0235gb();
            c0235gb.gb = jSONObject.optString("url");
            c0235gb.pFY = jSONObject.optString("md5");
            c0235gb.ax = jSONObject.optInt("type");
            return c0235gb;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0235gb)) {
                return super.equals(obj);
            }
            String str2 = this.gb;
            if (str2 != null) {
                C0235gb c0235gb = (C0235gb) obj;
                if (str2.equals(c0235gb.gb) && (str = this.pFY) != null && str.equals(c0235gb.pFY)) {
                    return true;
                }
            }
            return false;
        }

        public String gb() {
            return this.gb;
        }
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void pFY(List<C0235gb> list) {
        this.ax = list;
    }

    public List<C0235gb> ax() {
        return this.ax;
    }

    public void gb(List<C0235gb> list) {
        this.pFY = list;
    }

    public List<C0235gb> pFY() {
        return this.pFY;
    }

    public static gb pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
            gb gbVar = new gb();
            gbVar.gb(jSONObjectJsonObjectInit.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0235gb c0235gbGb = C0235gb.gb(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0235gbGb != null) {
                        if (c0235gbGb.ax != 1) {
                            if (c0235gbGb.ax == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0235gbGb);
                            }
                        } else {
                            arrayList.add(c0235gbGb);
                        }
                    }
                }
            }
            gbVar.gb(arrayList);
            gbVar.pFY(arrayList2);
            return gbVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String gb() {
        return this.gb;
    }
}
