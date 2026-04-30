package io.adjoe.sdk.internal;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p034Il.AbstractC1212i;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llL1ii extends AbstractC1212i {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f15985ill;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.ll丨L1ii$IL1Iii */
    public static class IL1Iii extends AbstractC1212i {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f15986L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f15987ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f15988;

        public final JSONObject IL1Iii() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("AppID", this.f15987ill);
            jSONObject.put("SecondsCum", this.f15988);
            jSONObject.put("IsSystemApp", this.f15986L11);
            return jSONObject;
        }

        public IL1Iii(String str, long j, boolean z) {
            this.f15987ill = str;
            this.f15988 = j;
            this.f15986L11 = z;
        }
    }

    public final JSONObject IL1Iii() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Platform", "android");
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f15985ill.iterator();
        while (it.hasNext()) {
            jSONArray.put(((IL1Iii) it.next()).IL1Iii());
        }
        jSONObject.put("userAppsUsageHistory", jSONArray);
        return jSONObject;
    }

    public llL1ii(List list) {
        this.f15985ill = list;
    }
}
