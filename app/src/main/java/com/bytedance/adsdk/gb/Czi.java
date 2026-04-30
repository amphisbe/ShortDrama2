package com.bytedance.adsdk.gb;

import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Czi implements Ofk {
    @Override // com.bytedance.adsdk.gb.Ofk
    /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
    public Boolean gb(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
