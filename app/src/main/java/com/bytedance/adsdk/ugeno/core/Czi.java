package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.facebook.appevents.codeless.internal.Constants;
import com.safedk.android.analytics.events.CrashEvent;
import com.smartdigimkt.q0.b;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi {
    private boolean Czi;
    private float Ofk;
    private String ax;
    private JSONObject cHk;
    private JSONObject gb;
    private JSONObject gq;
    private float id;
    private String jK;
    private JSONObject pFY;

    public static class gb {
        private String Czi;
        private boolean LQ;
        private String Ofk;
        private JSONObject ax;
        private gb cHk;
        private String gb;
        private JSONObject gq;
        private boolean id;
        private LinkedList<gb> jK;
        private String pFY;

        public JSONObject cHk() {
            return this.gq;
        }

        public JSONObject gq() {
            return this.ax;
        }

        public List<gb> jK() {
            return this.jK;
        }

        public String toString() {
            return "UGNode{id='" + this.gb + "', name='" + this.pFY + '\'' + AbstractJsonLexerKt.END_OBJ;
        }

        public String ax() {
            return this.pFY;
        }

        public String pFY() {
            return this.Czi;
        }

        public String gb() {
            return this.gb;
        }

        public void pFY(boolean z) {
            this.LQ = z;
        }

        public void gb(String str) {
            this.pFY = str;
        }

        public void pFY(gb gbVar) {
            if (this.jK == null) {
                this.jK = new LinkedList<>();
            }
            this.jK.addLast(gbVar);
        }

        public void gb(boolean z) {
            this.id = z;
        }

        public void gb(gb gbVar) {
            if (this.jK == null) {
                this.jK = new LinkedList<>();
            }
            this.jK.add(gbVar);
        }

        public void gb(int i, gb gbVar) {
            if (this.jK == null) {
                this.jK = new LinkedList<>();
            }
            this.jK.add(i, gbVar);
        }
    }

    public Czi(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public List<gb> ax() {
        if (this.pFY == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.pFY.keys();
        while (itKeys.hasNext()) {
            gb gbVarGb = gb(this.pFY.optJSONObject(itKeys.next()), (gb) null);
            if (gbVarGb != null) {
                arrayList.add(gbVarGb);
            }
        }
        return arrayList;
    }

    public gb gb() {
        return jK();
    }

    public boolean gq() {
        return this.Czi;
    }

    public String pFY() {
        return this.ax;
    }

    public Czi(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.gb = jSONObject.optJSONObject("body");
            } else {
                this.gb = jSONObject.optJSONObject("main_template");
            }
            this.pFY = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has("meta") ? jSONObject.optJSONObject("meta") : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has("body")) {
                    this.Czi = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.ax = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.ax = "3.0";
                    }
                } else {
                    this.ax = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.jK = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.ax = "3.0";
                this.Czi = true;
            }
            this.gq = jSONObject2;
            this.cHk = jSONObject3;
        }
    }

    public static boolean gq(gb gbVar) {
        return (gbVar == null || gbVar.ax == null) ? false : true;
    }

    private gb jK() {
        if (!gq()) {
            return gb(this.gb, (gb) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put(TJAdUnitConstants.String.CLICKABLE, false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            float f = this.Ofk;
            if (f > 0.0f) {
                jSONObject.put("width", f);
            }
            float f2 = this.id;
            if (f2 > 0.0f) {
                jSONObject.put("height", f2);
            }
            String strOptString = this.gq.optString("xSize");
            if (!TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (jSONObject2.optInt("width") > 0) {
                    jSONObject.put("width", jSONObject2.optInt("width"));
                }
                if (jSONObject2.optInt("height") > 0) {
                    jSONObject.put("height", jSONObject2.optInt("height"));
                }
            }
        } catch (JSONException unused) {
        }
        gb gbVar = new gb();
        gbVar.pFY = "View";
        gbVar.gb = "virtualNode";
        gbVar.ax = jSONObject;
        gbVar.cHk = null;
        gbVar.Czi = this.ax;
        gbVar.Ofk = this.jK;
        gbVar.gb(gb(this.gb, gbVar));
        return gbVar;
    }

    public void gb(float f, float f2) {
        this.Ofk = f;
        this.id = f2;
    }

    public boolean pFY(gb gbVar) {
        JSONObject jSONObjectGq;
        if (gbVar == null || (jSONObjectGq = gbVar.gq()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectGq.optString("height"), "match_parent");
    }

    private gb gb(JSONObject jSONObject, gb gbVar) {
        String strOptString;
        String strOptString2;
        gb gbVarGb;
        if (jSONObject == null) {
            return null;
        }
        if (jSONObject.has("type")) {
            strOptString = jSONObject.optString("type");
        } else {
            strOptString = jSONObject.optString("name");
        }
        String strOptString3 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        gb gbVar2 = new gb();
        gbVar2.gb = strOptString3;
        if (!this.Czi || !TextUtils.equals("Video", strOptString)) {
            gbVar2.pFY = strOptString;
        } else {
            gbVar2.pFY = strOptString + "V3";
        }
        gbVar2.ax = jSONObject2;
        gbVar2.cHk = gbVar;
        gbVar2.Czi = this.ax;
        gbVar2.Ofk = this.jK;
        if (jSONObject2.has("i18n")) {
            gbVar2.gq = jSONObject2.optJSONObject("i18n");
        }
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            gb(jSONObject, gbVar2.ax);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject.has("type")) {
                    strOptString2 = jSONObject.optString("type");
                } else {
                    strOptString2 = jSONObject.optString("name");
                }
                String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectOptJSONObject.optString("id"), this.gq);
                if (TextUtils.equals(strOptString2, "Template")) {
                    JSONObject jSONObject3 = this.pFY;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strGb);
                        gbVarGb = gb(jSONObjectOptJSONObject, gbVar2);
                    } else {
                        gbVarGb = null;
                    }
                } else {
                    gbVarGb = gb(jSONObjectOptJSONObject, gbVar2);
                }
                if (gbVarGb != null) {
                    gbVarGb.pFY(pFY(gbVarGb));
                    gbVarGb.gb(gb(gbVarGb));
                }
                if (ax(gbVarGb)) {
                    i++;
                    gbVar2.pFY(gbVarGb);
                } else if (gbVarGb != null) {
                    gbVar2.gb(i2 - i, gbVarGb);
                }
            }
        }
        return gbVar2;
    }

    public boolean ax(gb gbVar) {
        JSONObject jSONObjectGq;
        if (gbVar == null || (jSONObjectGq = gbVar.gq()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectGq.optString(b.b0), Constants.PATH_TYPE_ABSOLUTE);
    }

    public boolean gb(gb gbVar) {
        JSONObject jSONObjectGq;
        if (gbVar == null || (jSONObjectGq = gbVar.gq()) == null) {
            return false;
        }
        return TextUtils.equals(jSONObjectGq.optString("width"), "match_parent");
    }

    private void gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.cHk == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.cHk.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (TextUtils.equals(next, CrashEvent.f) && jSONObject3.has(CrashEvent.f)) {
                        if (objOpt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.Czi.pFY.gb(jSONObject3.optJSONArray(CrashEvent.f), (JSONArray) objOpt);
                        }
                    } else {
                        jSONObject3.put(next, objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }
}
