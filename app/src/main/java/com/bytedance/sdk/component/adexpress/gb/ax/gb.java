package com.bytedance.sdk.component.adexpress.gb.ax;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    private Map<String, gb> Czi = new ConcurrentHashMap();
    private String ax;
    private String cHk;
    private String gb;
    private List<C0217gb> gq;
    private pFY jK;
    private String pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.gb.ax.gb$gb, reason: collision with other inner class name */
    public static class C0217gb {
        private int ax;
        private String gb;
        private String pFY;

        public String gb() {
            return this.gb;
        }

        public String pFY() {
            return this.pFY;
        }

        public int ax() {
            return this.ax;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0217gb)) {
                return super.equals(obj);
            }
            String str2 = this.gb;
            if (str2 != null) {
                C0217gb c0217gb = (C0217gb) obj;
                if (str2.equals(c0217gb.gb()) && (str = this.pFY) != null && str.equals(c0217gb.pFY())) {
                    return true;
                }
            }
            return false;
        }

        public void gb(String str) {
            this.gb = str;
        }

        public void pFY(String str) {
            this.pFY = str;
        }

        public void gb(int i) {
            this.ax = i;
        }
    }

    public static class pFY {
        private List<Pair<String, String>> ax;
        private String gb;
        private String pFY;

        public String gb() {
            return this.gb;
        }

        public void pFY(String str) {
            this.pFY = str;
        }

        public void gb(String str) {
            this.gb = str;
        }

        public List<Pair<String, String>> pFY() {
            return this.ax;
        }

        public void gb(List<Pair<String, String>> list) {
            this.ax = list;
        }
    }

    public String ax() {
        return this.pFY;
    }

    public Map<String, gb> gb() {
        return this.Czi;
    }

    public String gq() {
        return this.ax;
    }

    public pFY jK() {
        return this.jK;
    }

    public String pFY() {
        return this.gb;
    }

    public static gb jK(String str) {
        if (str == null) {
            return null;
        }
        try {
            return gb(PangleNetworkBridge.jsonObjectInit(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public String Czi() {
        return this.cHk;
    }

    public void ax(String str) {
        this.ax = str;
    }

    public List<C0217gb> cHk() {
        if (this.gq == null) {
            this.gq = new ArrayList();
        }
        return this.gq;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void gq(String str) {
        this.cHk = str;
    }

    public JSONObject id() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", pFY());
            jSONObject.putOpt("version", ax());
            jSONObject.putOpt(MediaTrack.ROLE_MAIN, gq());
            if (!TextUtils.isEmpty(this.cHk)) {
                jSONObject.put("template_fetch_url", this.cHk);
            }
            JSONArray jSONArray = new JSONArray();
            if (cHk() != null) {
                for (C0217gb c0217gb : cHk()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0217gb.gb());
                    jSONObject2.putOpt("md5", c0217gb.pFY());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c0217gb.ax()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.Czi.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.Czi.keySet()) {
                    gb gbVar = this.Czi.get(str);
                    if (gbVar != null) {
                        jSONObject3.put(str, gbVar.id());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            pFY pfyJK = jK();
            if (pfyJK != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", pfyJK.gb);
                jSONObject4.put("md5", pfyJK.pFY);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listPFY = pfyJK.pFY();
                if (listPFY != null) {
                    for (Pair<String, String> pair : listPFY) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void pFY(String str) {
        this.pFY = str;
    }

    public String LQ() {
        JSONObject jSONObjectId;
        if (Ofk() && (jSONObjectId = id()) != null) {
            return jSONObjectId.toString();
        }
        return null;
    }

    public boolean Ofk() {
        if (!TextUtils.isEmpty(gq()) && !TextUtils.isEmpty(ax()) && !TextUtils.isEmpty(pFY())) {
            return true;
        }
        return false;
    }

    public void gb(pFY pfy) {
        this.jK = pfy;
    }

    public void gb(List<C0217gb> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.gq = list;
    }

    public static gb gb(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        gb gbVar = new gb();
        gbVar.gb(jSONObject.optString("name"));
        gbVar.pFY(jSONObject.optString("version"));
        gbVar.ax(jSONObject.optString(MediaTrack.ROLE_MAIN));
        gbVar.gq(jSONObject.optString("template_fetch_url", ""));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                C0217gb c0217gb = new C0217gb();
                c0217gb.gb(jSONObjectOptJSONObject2.optString("url"));
                c0217gb.pFY(jSONObjectOptJSONObject2.optString("md5"));
                c0217gb.gb(jSONObjectOptJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c0217gb);
            }
        }
        gbVar.gb(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    gb gbVarGb = gb(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (gbVarGb != null) {
                        gbVar.gb().put(next, gbVarGb);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            pFY pfy = new pFY();
            pfy.gb(jSONObjectOptJSONObject.optString("url"));
            pfy.pFY(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair<>(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                pfy.gb(arrayList2);
            }
            gbVar.gb(pfy);
        }
        if (gbVar.Ofk()) {
            return gbVar;
        }
        return null;
    }
}
