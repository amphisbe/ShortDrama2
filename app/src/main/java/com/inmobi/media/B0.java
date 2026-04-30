package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class B0 {
    public final S0 a;
    public final S0 b;
    public final Z c;
    public final String d;
    public long e;
    public InterfaceC2513z5 f;
    public final A0 g;
    public final C2508z0 h;

    public final C2492y0 a(T mRequest, Integer num) {
        V adNetworkResponse;
        P9 p9B;
        Intrinsics.checkNotNullParameter(mRequest, "networkRequest");
        if (num != null && SystemClock.elapsedRealtime() - this.e < num.intValue() * 1000) {
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), (short) 2009);
        }
        if (mRequest != null) {
            Map map = mRequest.D;
            if (map == null) {
                map = new HashMap();
            }
            mRequest.D = map;
        }
        this.e = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(mRequest, "mAdNetworkRequest");
        String TAG = S.class.getSimpleName();
        try {
            Intrinsics.checkNotNullParameter(mRequest, "mRequest");
            p9B = mRequest.b();
            adNetworkResponse = new V(p9B);
        } catch (Exception unused) {
            adNetworkResponse = null;
        }
        try {
            if (p9B.b()) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            }
        } catch (Exception unused2) {
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        }
        I9 i9 = adNetworkResponse != null ? adNetworkResponse.a.d : null;
        if (adNetworkResponse == null) {
            a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2108)));
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
        if (i9 != null) {
            a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", i9.a.toString())));
            InMobiAdRequestStatus inMobiAdRequestStatus = adNetworkResponse.b;
            if (inMobiAdRequestStatus == null) {
                return null;
            }
            throw new K(inMobiAdRequestStatus, (short) 0);
        }
        Intrinsics.checkNotNullParameter(adNetworkResponse, "adNetworkResponse");
        this.a.g0();
        try {
            return a(new JSONObject(adNetworkResponse.a.a()));
        } catch (JSONException e) {
            a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2113)));
            InterfaceC2513z5 interfaceC2513z5 = this.f;
            if (interfaceC2513z5 != null) {
                String TAG2 = this.d;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                ((A5) interfaceC2513z5).a(TAG2, "Error while parsing ad response.", e);
            }
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
        }
    }

    public B0(S0 mAdStoreListener, S0 mTelemetryListener, Z mAdPlacement) {
        Intrinsics.checkNotNullParameter(mAdStoreListener, "mAdStoreListener");
        Intrinsics.checkNotNullParameter(mTelemetryListener, "mTelemetryListener");
        Intrinsics.checkNotNullParameter(mAdPlacement, "mAdPlacement");
        this.a = mAdStoreListener;
        this.b = mTelemetryListener;
        this.c = mAdPlacement;
        this.d = B0.class.getSimpleName();
        this.g = new A0(this);
        this.h = new C2508z0(this);
    }

    public static String a() throws JSONException {
        String strB = Uc.b();
        if (strB == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        LinkedHashMap linkedHashMap = O2.a;
        jSONObject.put("root", M2.a("root", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("ads", M2.a("ads", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("telemetry", M2.a("telemetry", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("crashReporting", M2.a("crashReporting", strB, null).getLastUpdateTimeStamp());
        jSONObject.put("signals", M2.a("signals", strB, null).getLastUpdateTimeStamp());
        return jSONObject.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e7 A[Catch: JSONException -> 0x030f, TryCatch #5 {JSONException -> 0x030f, blocks: (B:128:0x02e0, B:131:0x02e7, B:133:0x02f8, B:136:0x0311, B:138:0x0315), top: B:213:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x033c A[Catch: JSONException -> 0x0349, TryCatch #2 {JSONException -> 0x0349, blocks: (B:147:0x0338, B:149:0x033c, B:152:0x034c, B:154:0x035a, B:156:0x035e, B:157:0x036a, B:159:0x0372, B:163:0x03a1, B:165:0x03a5, B:166:0x03b1, B:167:0x03d7, B:168:0x03d8, B:170:0x03dc, B:171:0x03f2, B:173:0x0437, B:174:0x043c, B:176:0x0444, B:177:0x0449, B:178:0x045d), top: B:209:0x0338 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x035a A[Catch: JSONException -> 0x0349, TryCatch #2 {JSONException -> 0x0349, blocks: (B:147:0x0338, B:149:0x033c, B:152:0x034c, B:154:0x035a, B:156:0x035e, B:157:0x036a, B:159:0x0372, B:163:0x03a1, B:165:0x03a5, B:166:0x03b1, B:167:0x03d7, B:168:0x03d8, B:170:0x03dc, B:171:0x03f2, B:173:0x0437, B:174:0x043c, B:176:0x0444, B:177:0x0449, B:178:0x045d), top: B:209:0x0338 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03d8 A[Catch: JSONException -> 0x0349, TryCatch #2 {JSONException -> 0x0349, blocks: (B:147:0x0338, B:149:0x033c, B:152:0x034c, B:154:0x035a, B:156:0x035e, B:157:0x036a, B:159:0x0372, B:163:0x03a1, B:165:0x03a5, B:166:0x03b1, B:167:0x03d7, B:168:0x03d8, B:170:0x03dc, B:171:0x03f2, B:173:0x0437, B:174:0x043c, B:176:0x0444, B:177:0x0449, B:178:0x045d), top: B:209:0x0338 }] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.inmobi.media.C2492y0 a(org.json.JSONObject r30) {
        /*
            Method dump skipped, instruction units count: 1301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.B0.a(org.json.JSONObject):com.inmobi.media.y0");
    }

    public final void a(Boolean bool) {
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), TuplesKt.to("networkType", L3.q()), TuplesKt.to("plId", Long.valueOf(this.c.l())));
        String strM = this.c.m();
        if (strM != null) {
            mapMutableMapOf.put("plType", strM);
        }
        if (bool != null) {
            mapMutableMapOf.put("isRewarded", bool);
        }
        String strB = this.c.b();
        if (strB != null) {
            mapMutableMapOf.put("adType", strB);
        }
        this.b.b("ServerFill", mapMutableMapOf);
    }

    public final void a(Map payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        payload.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e));
        String strB = this.c.b();
        if (strB != null) {
            payload.put("adType", strB);
        }
        payload.put("networkType", L3.q());
        payload.put("plId", Long.valueOf(this.c.l()));
        String strM = this.c.m();
        if (strM != null) {
            payload.put("plType", strM);
        }
        this.b.b("ServerError", (Map<String, Object>) payload);
    }
}
