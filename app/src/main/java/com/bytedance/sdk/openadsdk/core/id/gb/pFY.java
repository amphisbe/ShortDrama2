package com.bytedance.sdk.openadsdk.core.id.gb;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.Is.Czi.ax;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.BPf;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.core.model.oD;
import com.bytedance.sdk.openadsdk.core.nU;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.x.t;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY {
    public static String gb = "https://pag_open_icon_id/appicon.png";
    private static String pFY = "";

    public static boolean ax() {
        return true;
    }

    public static String gb() {
        return pFY;
    }

    public static JSONObject pFY() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("language", Rct.pFY());
            jSONObject.put("xSetting", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            nU.pFY(jSONObject3);
            jSONObject3.put("platform", "android");
            jSONObject.put("xAppInfo", jSONObject3);
            return jSONObject;
        } catch (Exception e) {
            CJb.ax("TemplateUtils", e.getMessage());
            return jSONObject;
        }
    }

    private static JSONObject ax(bwT bwt) {
        JSONObject jSONObject = new JSONObject();
        try {
            nU.gb(jSONObject, bwt);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject gb(float f, float f2, boolean z, @NonNull bwT bwt) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", "android");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f);
            jSONObject2.put("height", f2);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            jSONObject.put(t.o1, gb(false, bwt));
            jSONObject.put("template_Plugin", pFY(bwt.PeT()));
            jSONObject.put("diff_template_Plugin", gb(bwt.PeT()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String pFY(bwT.gb gbVar) {
        com.bytedance.sdk.component.adexpress.gb.ax.pFY pfyAx;
        if (gbVar != null) {
            String strCzi = gbVar.Czi();
            return (!TextUtils.isEmpty(strCzi) || (pfyAx = com.bytedance.sdk.component.adexpress.gb.pFY.pFY.ax(gbVar.gq())) == null) ? strCzi : pfyAx.jK();
        }
        return "";
    }

    public static JSONObject gb(bwT bwt) {
        JSONObject jSONObjectGb = null;
        if (bwt == null) {
            return null;
        }
        try {
            jSONObjectGb = gb(bwt, false);
            if (jSONObjectGb == null) {
                jSONObjectGb = new JSONObject();
            }
            JSONObject jSONObject = new JSONObject();
            nU.pFY(jSONObject);
            jSONObject.put("platform", "android");
            jSONObjectGb.put("xAppInfo", jSONObject);
            JSONObject jSONObjectPFY = nU.pFY(bwt);
            jSONObjectPFY.put("language", Rct.pFY());
            jSONObjectGb.put("xSetting", jSONObjectPFY);
            return jSONObjectGb;
        } catch (Throwable th) {
            th.getMessage();
            return jSONObjectGb;
        }
    }

    public static Map<String, String> pFY(bwT bwt) {
        HashMap map = null;
        if (bwt == null) {
            return null;
        }
        List<fw> listLbW = bwt.lbW();
        if (listLbW != null && listLbW.size() > 0) {
            map = new HashMap();
            for (fw fwVar : listLbW) {
                if (fwVar != null) {
                    map.put(fwVar.gb(), fwVar.Czi());
                }
            }
            fw fwVarSMs = bwt.SMs();
            if (fwVarSMs != null) {
                map.put(fwVarSMs.gb(), fwVarSMs.Czi());
            }
        }
        return map;
    }

    private static JSONObject gb(bwT bwt, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = null;
        if (bwt != null) {
            try {
                String strRRr = bwt.rRr();
                if (strRRr != null) {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strRRr);
                    JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("creatives");
                    if (z) {
                        JSONObject jSONObjectJsonObjectInit2 = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= bwt.pFY() || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(bwt.pFY())) == null) ? null : PangleNetworkBridge.jsonObjectInit(jSONObjectOptJSONObject.toString());
                        if (jSONObjectJsonObjectInit2 == null) {
                            return null;
                        }
                        jSONObject = jSONObjectJsonObjectInit2;
                    } else {
                        jSONObject = new JSONObject();
                    }
                    int iHMo = bwt.HMo();
                    if (iHMo != 43 && iHMo != 44 && iHMo != 41) {
                        if (z && jSONArrayOptJSONArray.length() > 0) {
                            jSONArrayOptJSONArray.remove(0);
                        }
                        jSONObject.put("xRestCreatives", jSONArrayOptJSONArray);
                    }
                    jSONObjectJsonObjectInit.remove("creatives");
                    jSONObject.put("xRestResponse", jSONObjectJsonObjectInit);
                }
            } catch (Throwable th) {
                CJb.gb("TemplateUtils", "filterTemplateInfo", th);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public static JSONObject gb(float f, float f2, boolean z, bwT bwt, String str, ax axVar) {
        pFY = "";
        JSONObject jSONObject = null;
        if (bwt == null) {
            return null;
        }
        try {
            JSONObject jSONObjectGb = gb(bwt, true);
            if (jSONObjectGb == null) {
                return null;
            }
            try {
                gb(jSONObjectGb, bwt, str);
                JSONObject jSONObjectPFY = nU.pFY(bwt);
                jSONObjectPFY.put("language", Rct.pFY());
                jSONObjectGb.put("xSetting", jSONObjectPFY);
                jSONObjectGb.put("xAdInfo", gb(str, ax(bwt), bwt));
                JSONObject jSONObject2 = new JSONObject();
                nU.pFY(jSONObject2);
                jSONObject2.put("platform", "android");
                jSONObjectGb.put("xAppInfo", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", f);
                jSONObject3.put("height", f2);
                if (z) {
                    jSONObject3.put("isLandscape", true);
                }
                jSONObjectGb.put("xSize", jSONObject3);
                if (axVar != null) {
                    axVar.gb("adv3");
                }
                oD oDVarXw = bwt.xw();
                if (oDVarXw != null) {
                    String strGq = oDVarXw.gq();
                    if (!TextUtils.isEmpty(strGq)) {
                        jSONObjectGb.put("xTemplate", PangleNetworkBridge.jsonObjectInit(strGq));
                        pFY = "getTemplate success by local data";
                        if (axVar != null) {
                            axVar.pFY(ImagesContract.LOCAL);
                            return jSONObjectGb;
                        }
                    } else {
                        String strGb = com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb("adv3", oDVarXw.gb(), oDVarXw.pFY());
                        if (!TextUtils.isEmpty(strGb)) {
                            jSONObjectGb.put("xTemplate", PangleNetworkBridge.jsonObjectInit(strGb));
                            pFY = "getTemplate success by db data";
                            if (axVar != null) {
                                axVar.pFY(ImagesContract.LOCAL);
                                return jSONObjectGb;
                            }
                        } else {
                            String str2 = "local db data is null id is " + oDVarXw.gb() + " md5 is " + oDVarXw.pFY();
                            pFY = str2;
                            if (axVar != null) {
                                axVar.gb(3, str2, "net");
                            }
                        }
                    }
                }
                return jSONObjectGb;
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObjectGb;
                String str3 = "load template exception " + e.getMessage();
                pFY = str3;
                if (axVar != null) {
                    axVar.gb(3, str3, "net");
                }
                return jSONObject;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void gb(JSONObject jSONObject, bwT bwt, String str) {
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ;
        if (bwt == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("h265_video")) {
                jSONObject.remove("h265_video");
            }
            if (!jSONObject.has("video") || (pfyHZZ = bwt.hZZ()) == null) {
                return;
            }
            JSONObject jSONObjectFw = pfyHZZ.fw();
            if (jSONObjectFw != null) {
                if ("open_ad".equals(str)) {
                    jSONObjectFw.put("video_duration", ZMn.gq().ED(String.valueOf(bwt.ItR())));
                } else {
                    jSONObjectFw.put("video_duration", pfyHZZ.cHk() * ((double) pfyHZZ.ED()));
                }
            }
            jSONObject.put("video", jSONObjectFw);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private static JSONObject gb(String str, JSONObject jSONObject, bwT bwt) {
        if (bwt != null) {
            try {
                if ("open_ad".equals(str)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("app_name", id.pFY().id());
                    int iLQ = id.pFY().LQ();
                    if (iLQ != 0) {
                        int iKiD = bwt.KiD();
                        if (9 == iKiD) {
                            jSONObject2.put("app_icon", gb);
                        } else if (10 == iKiD) {
                            jSONObject2.put("app_icon", "@".concat(String.valueOf(iLQ)));
                        }
                    }
                    jSONObject.put("open_app_info", jSONObject2);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("keys");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (jSONObject.has(strOptString)) {
                        jSONObject3.put(strOptString, jSONObject.opt(strOptString));
                    }
                }
                jSONObject3.put("xSetting", jSONObject.opt("xSetting"));
                jSONObject3.put("xAdInfo", jSONObject.opt("xAdInfo"));
                jSONObject3.put("xAppInfo", jSONObject.opt("xAppInfo"));
                jSONObject3.put("xSize", jSONObject.opt("xSize"));
                jSONObject3.put("dynamic_configs", jSONObject.opt("dynamic_configs"));
                jSONObject3.put("xTemplate", jSONObject.opt("xTemplate"));
                jSONObject3.put("xRestCreatives", jSONObject.opt("xRestCreatives"));
                jSONObject3.put("xRestResponse", jSONObject.opt("xRestResponse"));
                return jSONObject3;
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static String gb(bwT.gb gbVar) {
        if (gbVar != null) {
            return gbVar.Ofk();
        }
        return "";
    }

    public static JSONObject gb(boolean z, @NonNull bwT bwt) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", bwt.Joy());
            if (bwt.SMs() != null) {
                if (bwt.SMs() != null && !TextUtils.isEmpty(bwt.SMs().gb())) {
                    jSONObject.put("icon", bwt.SMs().gb());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (bwt.lbW() != null) {
                for (int i = 0; i < bwt.lbW().size(); i++) {
                    fw fwVar = bwt.lbW().get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", fwVar.ax());
                    jSONObject2.put("width", fwVar.pFY());
                    jSONObject2.put("url", fwVar.gb());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("image", jSONArray);
            jSONObject.put("image_mode", bwt.ZU());
            jSONObject.put("interaction_type", bwt.Kq());
            jSONObject.put("interaction_method", bwt.jtD());
            jSONObject.put("is_compliance_template", ax());
            jSONObject.put("title", bwt.Aqy());
            jSONObject.put("description", bwt.Iye());
            jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, bwt.Bt());
            JSONObject jSONObject3 = new JSONObject();
            BPf bPfEo = bwt.eo();
            if (bPfEo == null) {
                bPfEo = new BPf();
            }
            jSONObject3.put("ceiling_time", bPfEo.gq());
            jSONObject3.put("ceiling_ratio", bPfEo.jK());
            jSONObject3.put("expand_ratio", bPfEo.cHk());
            jSONObject.put("interaction_params", jSONObject3);
            if (bwt.pqc() != null) {
                jSONObject.put("comment_num", bwt.pqc().jK());
                jSONObject.put("score", bwt.pqc().gq());
                jSONObject.put("app_size", bwt.pqc().cHk());
                jSONObject.put("app", bwt.pqc().Ofk());
            }
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
            if (pfyHZZ != null) {
                JSONObject jSONObjectFw = pfyHZZ.fw();
                jSONObjectFw.put("video_duration", pfyHZZ.cHk() * ((double) pfyHZZ.ED()));
                jSONObject.put("video", jSONObjectFw);
            }
            if (bwt.PeT() != null) {
                jSONObject.put("dynamic_creative", bwt.PeT().id());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String gb(bwT bwt, String str) {
        List<fw> listLbW;
        if (bwt != null && (listLbW = bwt.lbW()) != null && listLbW.size() > 0) {
            for (fw fwVar : listLbW) {
                if (fwVar != null && TextUtils.equals(str, fwVar.gb())) {
                    return fwVar.Czi();
                }
            }
        }
        return null;
    }
}
