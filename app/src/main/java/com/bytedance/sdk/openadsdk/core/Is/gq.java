package com.bytedance.sdk.openadsdk.core.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.Rct;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.google.android.gms.common.internal.ImagesContract;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq {
    private static String gb = "";

    public static boolean gb(int i) {
        return i == 10 || i == 9;
    }

    public static boolean pFY(bwT bwt) {
        return bwt != null && bwt.KiD() == 10;
    }

    private static JSONArray ax(bwT bwt) {
        try {
            bwT.gb gbVarPeT = bwt.PeT();
            if (gbVarPeT == null) {
                return null;
            }
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(gbVarPeT.id());
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("original_price", Double.valueOf(jSONObjectJsonObjectInit.optDouble("original_price", 0.0d)));
            jSONObject.putOpt("price_unit", jSONObjectJsonObjectInit.optString("price_unit"));
            jSONObject.putOpt("discount", Double.valueOf(jSONObjectJsonObjectInit.optDouble("discount", 0.0d)));
            jSONObject.putOpt("product_name", jSONObjectJsonObjectInit.optString("dpa_product_name"));
            jSONObject.putOpt("description", jSONObjectJsonObjectInit.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject.putOpt("brand_name", jSONObjectJsonObjectInit.optString("dpa_brand_name"));
            jSONObject.putOpt("sale_price_i18n", Integer.valueOf(jSONObjectJsonObjectInit.optInt("sale_price_i18n")));
            jSONObject.putOpt("real_price", Double.valueOf(jSONObjectJsonObjectInit.optDouble("real_price", 0.0d)));
            jSONObject.put("button_text", bwt.Joy());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObjectJsonObjectInit.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject);
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject2.put("button_text", bwt.Joy());
                        jSONArray.put(jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static JSONObject gb(bwT bwt, String str) {
        JSONObject jSONObjectPp = bwt.pp();
        try {
            jSONObjectPp.put("show_dislike", bwt.EIm());
            jSONObjectPp.put("language", Rct.pFY());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strId = id.pFY().id();
                int iLQ = id.pFY().LQ();
                jSONObject.put("app_name", strId);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iLQ)));
                jSONObjectPp.put("open_app_info", jSONObject);
            }
            jSONObjectPp.put("os", "Android");
            JSONArray jSONArrayAx = ax(bwt);
            if (jSONArrayAx != null) {
                jSONObjectPp.put("dpa_data", jSONArrayAx);
                return jSONObjectPp;
            }
        } catch (Throwable th) {
            CJb.ax("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return jSONObjectPp;
    }

    public static boolean gb(bwT bwt) {
        return bwt != null && bwt.KiD() == 7;
    }

    public static String gb() {
        return gb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static JSONObject gb(bwT bwt, com.bytedance.sdk.openadsdk.core.Is.Czi.ax axVar) {
        axVar.gb("ad");
        String strKf = "";
        gb = "";
        ?? r4 = 0;
        try {
            bwT.gb gbVarPeT = bwt.PeT();
            if (gbVarPeT != null) {
                strKf = gbVarPeT.kf();
                if (TextUtils.isEmpty(strKf) && !TextUtils.isEmpty(gbVarPeT.pn()) && !TextUtils.isEmpty(gbVarPeT.gq())) {
                    strKf = com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb("ad", gbVarPeT.gq(), gbVarPeT.pn());
                }
            }
            try {
                if (!TextUtils.isEmpty(strKf)) {
                    try {
                        JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strKf);
                        try {
                            gb = "getTemplate success";
                            axVar.pFY(ImagesContract.LOCAL);
                            return jSONObjectJsonObjectInit;
                        } catch (JSONException unused) {
                            String strConcat = "parse json exception data is ".concat(String.valueOf(strKf));
                            gb = strConcat;
                            axVar.gb(2, strConcat, ImagesContract.LOCAL);
                            return null;
                        }
                    } catch (JSONException unused2) {
                    }
                } else {
                    String str = "local data is null id is " + gbVarPeT.gq() + " md5 is " + gbVarPeT.pn();
                    gb = str;
                    axVar.gb(3, str, "net");
                    return null;
                }
            } catch (Throwable th) {
                r4 = gbVarPeT;
                th = th;
                String str2 = "get template error " + th.getMessage();
                gb = str2;
                axVar.gb(2, str2, ImagesContract.LOCAL);
                return r4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
