package io.adjoe.protection;

import android.content.Context;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import iLiIi.C1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.adjoe.protection.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class llL1ii {
    public static JSONObject I1I(Context context, String str, String str2, String str3, C3401LLlI1 c3401LLlI1, String str4, C1 c1, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("campaignType", str4);
        jSONObject.put(ClientData.KEY_CHALLENGE, c3401LLlI1.f30528IL1Iii);
        jSONObject.put(BidResponsed.KEY_TOKEN, c3401LLlI1.f30529ILil);
        jSONObject.put("token2", c3401LLlI1.f30527I1I);
        jSONObject.put("udsNames", c3401LLlI1.f15877IL);
        JSONObject jSONObjectM10734lLi1LL = DeviceUtils.m10734lLi1LL(context, str, str2, str3, z);
        JSONObject jSONObjectIlil = DeviceUtils.Ilil(context, c1);
        jSONObject.put("deviceId", jSONObjectM10734lLi1LL);
        jSONObject.put("deviceInfo", jSONObjectIlil);
        JSONArray jSONArrayM10732IL = DeviceUtils.m10732IL(context);
        if (jSONArrayM10732IL != null && jSONArrayM10732IL.length() > 0) {
            jSONObject.put("vpnUsage", jSONArrayM10732IL);
        }
        jSONObject.toString();
        return jSONObject;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static JSONObject m10762IL(Context context, String str, String str2, String str3, C3401LLlI1 c3401LLlI1, String str4, C1 c1, boolean z) throws JSONException {
        String string = context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid");
        JSONObject jSONObjectI1I = I1I(context, str, str2, str3, c3401LLlI1, str4, c1, z);
        jSONObjectI1I.put("uuid", string);
        return jSONObjectI1I;
    }

    public static JSONObject IL1Iii(Context context, String str, String str2, String str3, long j, String str4, long j2, boolean z) {
        JSONObject jSONObjectM10734lLi1LL = DeviceUtils.m10734lLi1LL(context, str, str2, str3, z);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uuid", context.getSharedPreferences("adjoe-protection", 0).getString("uuid", "uuid"));
        jSONObject.put("deviceId", jSONObjectM10734lLi1LL);
        jSONObject.put("cloudProjectNumber", j);
        jSONObject.put("integrityToken", str4);
        jSONObject.put("timestamp", j2);
        return jSONObject;
    }

    public static JSONObject ILil(Context context, String str, String str2, String str3, C3401LLlI1 c3401LLlI1, String str4, C1 c1, boolean z) {
        return I1I(context, str, str2, str3, c3401LLlI1, str4, c1, z);
    }
}
