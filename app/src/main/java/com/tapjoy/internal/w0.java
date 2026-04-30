package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.internal.ServerProtocol;
import com.tapjoy.TJAppInfo;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrencyParametersKt;
import com.tapjoy.TJStore;
import com.tapjoy.TJUser;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyConstants;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import com.tapjoy.internal.w0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class w0 extends t0 {
    public final Integer i;
    public final e2 j = new e2();

    public final void a(final TJConnectListener connectListener) {
        String str;
        String strOptString;
        String strOptString2;
        Long lValueOf;
        String strOptString3;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(connectListener, "connectListener");
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.USER_ID);
        JSONObject jSONObjectOptJSONObject = null;
        if (connectFlagValue != null && connectFlagValue.length() != 0) {
            if (connectFlagValue.length() < 200) {
                this.g.a = connectFlagValue;
            } else {
                this.g.a = null;
            }
        }
        e2 e2Var = this.j;
        String str2 = this.h + "api/connect/v4";
        HashMap map = new HashMap();
        map.put("accept", "application/json");
        map.put("Content-Type", "application/json");
        String string = a().toString();
        e2Var.getClass();
        f2 f2VarA = e2.a(str2, map, string);
        if (f2VarA.a != 200 || (str = f2VarA.b) == null || str.length() == 0) {
            TapjoyConnectCore.getInstance().setConnected(false);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.L丨1丨1丨I
                @Override // java.lang.Runnable
                public final void run() {
                    w0.c(connectListener);
                }
            });
            p.b.notifyObservers(Boolean.FALSE);
            return;
        }
        String str3 = f2VarA.b;
        if (str3 == null) {
            str3 = JsonUtils.EMPTY_JSON;
        }
        JSONObject json = new JSONObject(str3);
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString4 = json.optString("managed_device_id");
        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("app");
        ArrayList arrayList = new ArrayList();
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObjectOptJSONObject2.optString("group_id");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("currencies");
            int length = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(i) : null;
                if (jSONObjectOptJSONObject3 != null) {
                    arrayList.add(new o0(jSONObjectOptJSONObject3));
                }
            }
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject4 = json.optJSONObject(ServerProtocol.DIALOG_PARAM_SDK_VERSION);
        ArrayList<r0> arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject4 != null) {
            strOptString2 = jSONObjectOptJSONObject4.optString("store");
            lValueOf = Long.valueOf(jSONObjectOptJSONObject4.optLong("placement_request_content_retry_timeout"));
            strOptString3 = jSONObjectOptJSONObject4.optString("logging_level");
            jSONObjectOptJSONObject4.optBoolean("error_enabled");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("assets");
            int length2 = jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.length() : 0;
            int i2 = 0;
            while (i2 < length2) {
                if (jSONArrayOptJSONArray3 != null) {
                    jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(i2);
                }
                if (jSONObjectOptJSONObject != null) {
                    arrayList2.add(new r0(jSONObjectOptJSONObject));
                }
                i2++;
                jSONObjectOptJSONObject = null;
            }
        } else {
            strOptString2 = null;
            lValueOf = null;
            strOptString3 = null;
        }
        TJAppInfo tJAppInfo = TJAppInfo.INSTANCE;
        tJAppInfo.setAppGroupId(strOptString);
        tJAppInfo.setManagedDeviceID(strOptString4);
        TJStore.INSTANCE.setStore(strOptString2);
        TapjoyAppSettings.INSTANCE.saveLoggingLevel(strOptString3);
        for (r0 r0Var : arrayList2) {
            if (TapjoyCache.getInstance() != null) {
                TapjoyCache tapjoyCache = TapjoyCache.getInstance();
                String str4 = r0Var.a;
                Long l = r0Var.b;
                tapjoyCache.cacheAssetFromURL(str4, null, l != null ? l.longValue() : 0L);
            }
        }
        if (lValueOf != null) {
            v1.c.a(Long.valueOf(lValueOf.longValue()));
        }
        o0 o0Var = (o0) CollectionsKt.getOrNull(arrayList, 0);
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null && (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            SharedPreferences.Editor editorPutBoolean = editorEdit.putBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, StringsKt.equals(o0Var != null ? o0Var.a : null, TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, true));
            if (editorPutBoolean != null) {
                SharedPreferences.Editor editorPutString = editorPutBoolean.putString(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS, (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("currencies")) == null) ? null : jSONArrayOptJSONArray.toString());
                if (editorPutString != null) {
                    editorPutString.apply();
                }
            }
        }
        if (connectFlagValue == null || connectFlagValue.length() == 0) {
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.I丨iL
                @Override // java.lang.Runnable
                public final void run() {
                    w0.b(connectListener);
                }
            });
        } else {
            TJUser.INSTANCE.setUserIdRequest(connectFlagValue, new v0(connectListener));
        }
        TapjoyConnectCore.getInstance().setConnected(true);
        p.a.notifyObservers();
        p.b.notifyObservers(Boolean.TRUE);
    }

    public static final void b(TJConnectListener connectListener) {
        Intrinsics.checkNotNullParameter(connectListener, "$connectListener");
        connectListener.onConnectSuccess();
    }

    public static final void c(TJConnectListener connectListener) {
        Intrinsics.checkNotNullParameter(connectListener, "$connectListener");
        connectListener.onConnectFailure(0, "Connect Failure");
    }

    public w0() {
        this.i = null;
        TJUser tJUser = TJUser.INSTANCE;
        tJUser.checkIfMaxLevelRequired();
        this.i = tJUser.getMaxLevelParam();
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        try {
            JSONObject jSONObject = jSONObjectA.getJSONObject("user");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            q.a(jSONObject, "max_level", this.i);
            return jSONObjectA;
        } catch (JSONException unused) {
            TapjoyLog.d("Failed to load JSON object from connect request.");
            return jSONObjectA;
        }
    }
}
