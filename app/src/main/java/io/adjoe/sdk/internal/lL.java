package io.adjoe.sdk.internal;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p034Il.AbstractC1212i;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lL extends AbstractC1212i {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f16015ill;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨lL$IL1Iii */
    public static class IL1Iii extends AbstractC1212i {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final String f16016L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final boolean f16017LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f16018ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final String f16019;

        public final JSONObject IL1Iii() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("AppID", this.f16018ill);
            jSONObject.put("StartAt", this.f16019);
            jSONObject.put("StopAt", this.f16016L11);
            jSONObject.put("CampaignApp", this.f16017LlIl);
            return jSONObject;
        }

        public IL1Iii(String str, String str2, String str3, boolean z) {
            this.f16018ill = str;
            this.f16019 = str2;
            this.f16016L11 = str3;
            this.f16017LlIl = z;
        }
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f16015ill.iterator();
        while (it.hasNext()) {
            jSONArray.put(((IL1Iii) it.next()).IL1Iii());
        }
        jSONObject.put("UserAppUsages", jSONArray);
        return jSONObject;
    }

    public lL(List list) {
        this.f16015ill = list;
    }
}
