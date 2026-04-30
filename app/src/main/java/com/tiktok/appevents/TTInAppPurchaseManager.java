package com.tiktok.appevents;

import com.facebook.appevents.internal.Constants;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.math.BigDecimal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class TTInAppPurchaseManager {
    static final String TAG = "com.tiktok.appevents.TTInAppPurchaseManager";

    private static JSONObject getPurchaseProperties(String str, JSONObject jSONObject) throws JSONException {
        double dDoubleValue;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectPut = new JSONObject().put("content_id", str);
        if (jSONObject != null) {
            jSONObjectPut.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, safeJsonGetString(jSONObject, "type"));
            jSONObject2.put("currency", safeJsonGetString(jSONObject, Constants.GP_IAP_PRICE_CURRENCY_CODE_V2V4));
            jSONObjectPut.put("quantity", 1);
            try {
                dDoubleValue = new BigDecimal(jSONObject.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V2V4, 0L) / 1000000.0d).doubleValue();
            } catch (Exception unused) {
                dDoubleValue = 0.0d;
            }
            jSONObjectPut.put("price", dDoubleValue);
            jSONObject2.put("value", dDoubleValue);
        }
        jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, new JSONArray().put(jSONObjectPut));
        return jSONObject2;
    }

    public static JSONObject getPurchaseProps(TTPurchaseInfo tTPurchaseInfo) {
        try {
            JSONObject purchaseProperties = getPurchaseProperties(tTPurchaseInfo.getPurchase().getString("productId"), tTPurchaseInfo.getSkuDetails());
            if (tTPurchaseInfo.isAutoTrack() && purchaseProperties != null) {
                purchaseProperties.putOpt("type", "auto");
                purchaseProperties.putOpt(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, tTPurchaseInfo.getPurchase().optString("orderId"));
            }
            return purchaseProperties;
        } catch (JSONException e) {
            TTCrashHandler.handleCrash(TAG, e, 2);
            return null;
        }
    }

    private static String safeJsonGetString(JSONObject jSONObject, String str) {
        try {
            return jSONObject.get(str).toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
