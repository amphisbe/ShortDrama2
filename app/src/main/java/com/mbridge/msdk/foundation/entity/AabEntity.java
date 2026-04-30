package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.system.NoProGuard;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AabEntity implements Serializable, NoProGuard {
    private static final String TAG = "AabEntity";
    public int h3c;
    public int hlp;

    public int getH3c() {
        return this.h3c;
    }

    public int getHlp() {
        return this.hlp;
    }

    public void setH3c(int i) {
        this.h3c = i;
    }

    public void setHlp(int i) {
        this.hlp = i;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("hlp", this.hlp);
            jSONObject.put(com.smartdigimkt.q0.b.w0, this.h3c);
            return jSONObject;
        } catch (JSONException e) {
            p0.b(TAG, e.getMessage());
            return jSONObject;
        }
    }

    public static AabEntity parser(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = MintegralNetworkBridge.jsonObjectInit(str);
            AabEntity aabEntity = new AabEntity();
            if (jSONObjectJsonObjectInit.has("hlp")) {
                aabEntity.setHlp(jSONObjectJsonObjectInit.optInt("hlp"));
            }
            if (jSONObjectJsonObjectInit.has(com.smartdigimkt.q0.b.w0)) {
                aabEntity.setH3c(jSONObjectJsonObjectInit.optInt(com.smartdigimkt.q0.b.w0));
            }
            return aabEntity;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return null;
        }
    }
}
