package com.bytedance.sdk.openadsdk.mediation.adr.ax;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.JSON;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public String gb;
    public boolean pFY = false;
    public final List<Integer> ax = new ArrayList();
    public boolean gq = false;
    public long jK = 2000;
    public float cHk = 0.5f;
    public float Czi = 0.5f;
    public boolean Ofk = false;

    public boolean gb(int i) {
        return this.ax.contains(Integer.valueOf(i));
    }

    public static gb gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        gb gbVar = new gb();
        gbVar.gb = JSON.getString(jSONObject, "name", "");
        gbVar.pFY = JSON.getBoolean(jSONObject, "enable", false);
        if (TextUtils.isEmpty(gbVar.gb) || !gbVar.pFY) {
            return null;
        }
        JSONArray jsonArray = JSON.getJsonArray(jSONObject, "ad_types");
        if (jsonArray != null) {
            int length = jsonArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    int iOptInt = jsonArray.optInt(i, -1);
                    if (iOptInt > 0) {
                        gbVar.ax.add(Integer.valueOf(iOptInt));
                    }
                } catch (Throwable unused) {
                }
            }
        }
        gbVar.gq = JSON.getBoolean(jSONObject, "record_image", false);
        gbVar.jK = JSON.getLong(jSONObject, "record_image_after_time", 2000L);
        gbVar.cHk = Double.valueOf(JSON.getDouble(jSONObject, "record_image_quality", 0.5d)).floatValue();
        gbVar.Czi = Double.valueOf(JSON.getDouble(jSONObject, "record_image_scaley", 0.5d)).floatValue();
        gbVar.Ofk = JSON.getBoolean(jSONObject, "drop_Invalid", false);
        return gbVar;
    }
}
