package com.bytedance.adsdk.gb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class cHk implements Ofk {
    @Override // com.bytedance.adsdk.gb.Ofk
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public String gb(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String strValueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strValueOf);
            String strValueOf2 = String.valueOf(objArr[1]);
            if (TextUtils.isEmpty(strValueOf2)) {
                return null;
            }
            Object objGb = com.bytedance.adsdk.gb.pFY.gb.gb(strValueOf2).gb(jSONObject2);
            if (!TextUtils.isEmpty(String.valueOf(objGb))) {
                return String.valueOf(objGb);
            }
            if (objArr.length >= 3) {
                return String.valueOf(objArr[2]);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
