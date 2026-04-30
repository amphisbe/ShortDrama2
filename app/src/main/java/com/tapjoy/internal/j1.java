package com.tapjoy.internal;

import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJSpendCurrencyListener;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class j1 extends t0 {
    public final Integer i;
    public final e2 j = new e2();

    public final void a(TJSpendCurrencyListener tJSpendCurrencyListener, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        e2 e2Var = this.j;
        String str = this.h + "managed_currency/spend/v2";
        HashMap map = new HashMap();
        map.put("accept", "application/json");
        map.put("Content-Type", "application/json");
        String string = a().toString();
        e2Var.getClass();
        try {
            String str2 = e2.a(str, map, string).b;
            if (str2 == null) {
                str2 = JsonUtils.EMPTY_JSON;
            }
            JSONObject jSONObject = new JSONObject(str2);
            boolean zOptBoolean = jSONObject.optBoolean("success");
            String strOptString = jSONObject.optString("currency_name");
            int iOptInt = jSONObject.optInt("balance");
            String strOptString2 = jSONObject.optString("message");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            if (!zOptBoolean && Intrinsics.areEqual(strOptString2, "BalanceTooLowError")) {
                n.a.c();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure(strOptString2);
                    return;
                }
                return;
            }
            if (!zOptBoolean) {
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
                }
            } else {
                sharedPreferences.edit().putInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, iOptInt).apply();
                if (tJSpendCurrencyListener != null) {
                    tJSpendCurrencyListener.onSpendCurrencyResponse(strOptString, iOptInt);
                }
            }
        } catch (Exception unused) {
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Failed to spend currency");
            }
        }
    }

    public j1(Integer num) {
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
