package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.internal.ServerProtocol;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJVerifierKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class s0 extends t0 {
    public final Integer i;
    public final e2 j = new e2();

    public final void a(TJAwardCurrencyListener tJAwardCurrencyListener, SharedPreferences sharedPreferences, JSONObject verifierObject) throws JSONException {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(verifierObject, "verifierObject");
        JSONObject jSONObjectA = a();
        try {
            q.a(jSONObjectA, "timestamp", Long.valueOf(verifierObject.getLong("timestamp")));
            JSONObject jSONObject = jSONObjectA.getJSONObject(ServerProtocol.DIALOG_PARAM_SDK_VERSION);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            q.a(jSONObject, TJVerifierKt.TJC_VERIFIER, verifierObject.getString(TJVerifierKt.TJC_VERIFIER));
            JSONObject jSONObject2 = jSONObjectA.getJSONObject("currency");
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            q.a(jSONObject2, TJVerifierKt.TJC_GUID, verifierObject.getString(TJVerifierKt.TJC_GUID));
        } catch (JSONException unused) {
        }
        e2 e2Var = this.j;
        String str = this.h + "managed_currency/award/v2";
        HashMap map = new HashMap();
        map.put("accept", "application/json");
        map.put("Content-Type", "application/json");
        String string = jSONObjectA.toString();
        e2Var.getClass();
        try {
            String str2 = e2.a(str, map, string).b;
            if (str2 == null) {
                str2 = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject3 = new JSONObject(str2);
            boolean zOptBoolean = jSONObject3.optBoolean("success");
            String strOptString = jSONObject3.optString("currency_name");
            int iOptInt = jSONObject3.optInt("balance");
            String strOptString2 = jSONObject3.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (zOptBoolean) {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJAwardCurrencyListener != null) {
                    tJAwardCurrencyListener.onAwardCurrencyResponse(strOptString, iOptInt);
                }
            } else if (tJAwardCurrencyListener != null) {
                if (strOptString2.length() == 0) {
                    strOptString2 = "Failed to award currency";
                }
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure(strOptString2);
            }
        } catch (Exception unused2) {
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Failed to award currency");
            }
        }
    }

    public s0(Integer num) {
        this.i = num;
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("amount", this.i);
        Unit unit = Unit.INSTANCE;
        jSONObjectA.put("currency", jSONObject);
        return jSONObjectA;
    }
}
