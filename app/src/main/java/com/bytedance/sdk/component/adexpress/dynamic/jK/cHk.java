package com.bytedance.sdk.component.adexpress.dynamic.jK;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.jK.jK;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.d2.a;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk {
    private static HashMap<String, String> Czi;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.ax ax;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.gq cHk;
    private JSONObject gb;
    private gb gq;
    private ax jK;
    private JSONObject pFY;

    public static class gb {
        boolean ax;
        float gb;
        float pFY;

        public static gb gb(JSONObject jSONObject) {
            gb gbVar = new gb();
            if (jSONObject != null) {
                gbVar.gb = (float) jSONObject.optDouble("width");
                gbVar.pFY = (float) jSONObject.optDouble("height");
                gbVar.ax = jSONObject.optBoolean("isLandscape");
            }
            return gbVar;
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk gb(double d, int i, double d2, String str, Db db) {
        JSONObject jSONObjectJsonObjectInit;
        this.ax.gb();
        try {
            jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(this.cHk.pFY);
        } catch (JSONException unused) {
            jSONObjectJsonObjectInit = null;
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkGb = gb(gq.gb(this.gb, jSONObjectJsonObjectInit), (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk) null);
        gb(ofkGb);
        jK jKVar = new jK(d, i, d2, str, db);
        jK.gb gbVar = new jK.gb();
        gb gbVar2 = this.gq;
        gbVar.gb = gbVar2.gb;
        gbVar.pFY = gbVar2.pFY;
        gbVar.ax = 0.0f;
        jKVar.gb(gbVar);
        jKVar.gb(ofkGb, 0.0f, 0.0f);
        jKVar.gb();
        com.bytedance.sdk.component.adexpress.dynamic.gq.pFY pfy = jKVar.gb;
        if (pfy.gq == 65536.0f) {
            return null;
        }
        return pfy.cHk;
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        Czi = map;
        map.put(MediaTrack.ROLE_SUBTITLE, "description");
        Czi.put(ShareConstants.FEED_SOURCE_PARAM, "source|app.app_name");
        Czi.put("screenshot", "dynamic_creative.screenshot");
    }

    private void pFY(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        com.bytedance.sdk.component.adexpress.dynamic.gq.ax axVar;
        Object objGb;
        Object objGb2;
        Object objGb3;
        Object objGb4;
        if (ofk == null || (axVar = this.ax) == null || (objGb = axVar.gb("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objGb);
        if (TextUtils.isEmpty(strValueOf) || (objGb2 = this.ax.gb("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objGb2);
        if (TextUtils.isEmpty(strValueOf2) || (objGb3 = this.ax.gb("description")) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objGb3);
        if (TextUtils.isEmpty(strValueOf3) || (objGb4 = this.ax.gb("icon")) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objGb4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objGb5 = this.ax.gb("app.app_name");
        Object objGb6 = this.ax.gb(ShareConstants.FEED_SOURCE_PARAM);
        if (objGb5 == null && objGb6 == null) {
            return;
        }
        if (objGb5 == null) {
            objGb5 = objGb6;
        }
        String strValueOf5 = String.valueOf(objGb5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        ofk.gb("imageUrl", strValueOf);
        ofk.gb("title", strValueOf2);
        ofk.gb("description", strValueOf3);
        ofk.gb("icon", strValueOf4);
        ofk.gb("app_name", strValueOf5);
        ofk.gb(true);
    }

    public cHk(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.gb = jSONObject;
        this.pFY = jSONObject2;
        this.ax = new com.bytedance.sdk.component.adexpress.dynamic.gq.ax(jSONObject2);
        this.gq = gb.gb(jSONObject3);
        this.cHk = com.bytedance.sdk.component.adexpress.dynamic.gq.gq.gb(jSONObject4);
    }

    private void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        int iGb;
        if (ofk == null) {
            return;
        }
        if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
            iGb = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().kf();
        } else {
            iGb = com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb());
        }
        int iPFY = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), iGb);
        gb gbVar = this.gq;
        float fMin = gbVar.ax ? gbVar.gb : Math.min(gbVar.gb, iPFY);
        if (this.gq.pFY == 0.0f) {
            ofk.jK(fMin);
            ofk.LQ().jK().LQ("auto");
            ofk.cHk(0.0f);
        } else {
            ofk.jK(fMin);
            int iPFY2 = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb()));
            gb gbVar2 = this.gq;
            ofk.cHk(gbVar2.ax ? gbVar2.pFY : Math.min(gbVar2.pFY, iPFY2));
            ofk.LQ().jK().LQ("fixed");
        }
    }

    public com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk gb(JSONObject jSONObject, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.cHk != null) {
                ax axVar = new ax();
                this.jK = axVar;
                JSONObject jSONObjectGb = axVar.gb(this.cHk.gb, iOptInt, jSONObject);
                if (jSONObjectGb != null) {
                    jSONObject = jSONObjectGb;
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkGb = gb(jSONObject);
        ofkGb.gb(ofk);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            ofkGb.gb((List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>) null);
            return ofkGb;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(strOptString, "tag-group")) {
                    length = ofkGb.LQ().jK().Kj();
                } else {
                    length = jSONArrayOptJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkGb2 = gb(jSONArrayOptJSONArray2.optJSONObject(i2), ofkGb);
                    if (com.bytedance.sdk.component.adexpress.gq.pFY() && "skip-with-time".equals(ofkGb.LQ().pFY()) && !TJAdUnitConstants.String.TRANSPARENT.equals(ofkGb.bwT()) && !TextUtils.isEmpty(ofkGb.bwT())) {
                        ofkGb2.ax(ofkGb.bwT());
                    }
                    arrayList.add(ofkGb2);
                    arrayList3.add(ofkGb2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            ofkGb.gb(arrayList);
        }
        if (arrayList2.size() > 0) {
            ofkGb.pFY(arrayList2);
        }
        return ofkGb;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk gb(JSONObject jSONObject) {
        String strGb;
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        id.gb(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectGb = id.gb(strOptString, id.gb(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = new com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk();
        if (TextUtils.isEmpty(strOptString2)) {
            ofk.pFY(String.valueOf(ofk.hashCode()));
        } else {
            ofk.pFY(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            pFY(ofk);
            ofk.ax((float) jSONObjectOptJSONObject.optDouble("x"));
            ofk.gq((float) jSONObjectOptJSONObject.optDouble("y"));
            ofk.jK((float) jSONObjectOptJSONObject.optDouble("width"));
            ofk.cHk((float) jSONObjectOptJSONObject.optDouble("height"));
            ofk.Czi(jSONObjectOptJSONObject.optInt("remainWidth"));
            com.bytedance.sdk.component.adexpress.dynamic.gq.jK jKVar = new com.bytedance.sdk.component.adexpress.dynamic.gq.jK();
            jKVar.gb(strOptString);
            jKVar.pFY(jSONObjectOptJSONObject.optString("data"));
            jKVar.ax(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkGb = com.bytedance.sdk.component.adexpress.dynamic.gq.cHk.gb(jSONObjectOptJSONObject);
            jKVar.gb(chkGb);
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkGb2 = com.bytedance.sdk.component.adexpress.dynamic.gq.cHk.gb(jSONObjectGb);
            if (chkGb2 == null) {
                jKVar.pFY(chkGb);
            } else {
                jKVar.pFY(chkGb2);
            }
            gb(chkGb);
            gb(chkGb2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.pFY) != null) {
                gb(jKVar, jSONObject2.optInt("image_mode"));
            }
            String strPFY = jKVar.pFY();
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = jKVar.jK();
            if (Czi.containsKey(strPFY) && !chkJK.HMo()) {
                chkJK.CJb(Czi.get(strPFY));
            }
            if (chkJK.HMo()) {
                strGb = jKVar.ax();
            } else {
                strGb = gb(jKVar.ax());
            }
            if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                if (TextUtils.equals(strPFY, "star") || TextUtils.equals(strPFY, "text_star")) {
                    strGb = gb("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(strPFY, "score-count") || TextUtils.equals(strPFY, "score-count-type-1") || TextUtils.equals(strPFY, "score-count-type-2")) {
                    strGb = gb("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(strPFY) && chkGb.BbD()) {
                    strGb = gb("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(gb()) && (TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                jKVar.pFY(strGb + "adx:" + gb());
            } else {
                jKVar.pFY(strGb);
            }
            ofk.gb(jKVar);
        }
        return ofk;
    }

    private void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.jK jKVar, int i) {
        int iLastIndexOf;
        if (i != 5 && i != 15 && i != 50 && i != 154) {
            jKVar.gb("image");
            String strGb = id.gb("image");
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = jKVar.jK();
            chkJK.CJb(strGb);
            jKVar.Czi().CJb(strGb);
            String strGb2 = id.gb("image", "clickArea");
            if (!TextUtils.isEmpty(strGb2)) {
                chkJK.kf(strGb2);
                jKVar.Czi().kf(strGb2);
            }
            JSONObject jSONObjectZC = chkJK.zC();
            if (jSONObjectZC != null) {
                chkJK.bwT(jSONObjectZC.optString("imageLottieTosPath"));
                chkJK.Rct(jSONObjectZC.optBoolean("animationsLoop"));
                chkJK.lK(jSONObjectZC.optInt("lottieAppNameMaxLength"));
                chkJK.ixo(jSONObjectZC.optInt("lottieAdDescMaxLength"));
                chkJK.rpe(jSONObjectZC.optInt("lottieAdTitleMaxLength"));
            }
            jKVar.pFY(strGb);
            if (strGb != null && (iLastIndexOf = strGb.lastIndexOf(mo.ono)) > 0) {
                String strSubstring = strGb.substring(0, iLastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", gb(strSubstring + ".width"));
                    jSONObject.put("height", gb(strSubstring + ".height"));
                } catch (JSONException unused) {
                }
                jKVar.ax(jSONObject.toString());
            }
            chkJK.sS();
            return;
        }
        jKVar.gb("video");
        String strGb3 = id.gb("video");
        jKVar.jK().CJb(strGb3);
        String strGb4 = id.gb("video", "clickArea");
        if (!TextUtils.isEmpty(strGb4)) {
            jKVar.jK().kf(strGb4);
            jKVar.Czi().kf(strGb4);
        }
        jKVar.Czi().CJb(strGb3);
        jKVar.pFY(strGb3);
        jKVar.jK().Qyb();
    }

    private String gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.ax.pFY(str2)) {
                String strValueOf = String.valueOf(this.ax.gb(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private String gb() {
        Object objGb;
        com.bytedance.sdk.component.adexpress.dynamic.gq.ax axVar = this.ax;
        return (axVar == null || (objGb = axVar.gb("adx_name")) == null) ? "" : String.valueOf(objGb);
    }

    private void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chk) {
        if (chk == null) {
            return;
        }
        String strOR = chk.OR();
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            String strAx = com.bytedance.sdk.component.adexpress.gq.Czi.ax(com.bytedance.sdk.component.adexpress.gq.gb());
            if (a.S.equals(strAx)) {
                strAx = "cn";
            }
            if (!TextUtils.isEmpty(strAx) && chk.cHk() != null) {
                String strOptString = chk.cHk().optString(strAx);
                if (!TextUtils.isEmpty(strOptString)) {
                    strOR = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strOR)) {
            return;
        }
        int iIndexOf = strOR.indexOf("{{");
        int iIndexOf2 = strOR.indexOf("}}");
        if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 >= iIndexOf) {
            String strGb = gb(strOR.substring(iIndexOf + 2, iIndexOf2));
            StringBuilder sb = new StringBuilder(strOR.substring(0, iIndexOf));
            if (!TextUtils.isEmpty(strGb)) {
                sb.append(strGb);
            }
            sb.append(strOR.substring(iIndexOf2 + 2));
            chk.Rct(sb.toString());
            return;
        }
        chk.Rct(strOR);
    }
}
