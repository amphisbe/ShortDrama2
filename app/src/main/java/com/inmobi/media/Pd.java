package com.inmobi.media;

import com.facebook.internal.ServerProtocol;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Pd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Pd implements InterfaceC2454va, Db, N2 {
    public static final Pd a;
    public static final String b;
    public static final List c;
    public static final AtomicBoolean d;
    public static volatile TelemetryConfig e;
    public static C2416t4 f;
    public static volatile C2136be g;
    public static final Od h;
    public static Xd i;

    public static final void b(final String eventType, final Map keyValueMap, final Td telemetryEventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        Intrinsics.checkNotNullParameter(telemetryEventType, "telemetryEventType");
        Uc.a(new Runnable() { // from class: i丨l.li丨lI丨1
            @Override // java.lang.Runnable
            public final void run() {
                Pd.c(eventType, keyValueMap, telemetryEventType);
            }
        });
    }

    public static final void c() {
        if (d.getAndSet(true)) {
            return;
        }
        Pd pd = a;
        if (T1.a(Nc.e(), null, null, 63) > 0) {
            pd.b();
        }
        Uc.f().a(new int[]{2, 1, 150, 152, 151}, h);
        i = new Xd(e);
    }

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof TelemetryConfig) {
            TelemetryConfig telemetryConfig = (TelemetryConfig) config;
            e = telemetryConfig;
            g = new C2136be(new Sd(telemetryConfig.getEnabled(), telemetryConfig.getAssetReporting().isImageEnabled(), telemetryConfig.getAssetReporting().isGifEnabled(), telemetryConfig.getAssetReporting().isVideoEnabled(), telemetryConfig.getDisableAllGeneralEvents(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), CollectionsKt.toList(c));
            Xd xd = i;
            if (xd != null) {
                Intrinsics.checkNotNullParameter(telemetryConfig, "telemetryConfig");
                xd.a = telemetryConfig;
            }
        }
    }

    static {
        Pd pd = new Pd();
        a = pd;
        String simpleName = Pd.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        b = simpleName;
        List listMutableListOf = CollectionsKt.mutableListOf("AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed", "ImmersiveNotSupported", "AdNotReady", "IAPFetchFailed", "BillingClientConnectionError", "BillingClientNotCompatible", "PingFailed", "PingStarted", "PingSuccess", "CompanionWebViewLoadCalled", "CompanionWebViewLoadFailed", "CompanionFireAdReady", "CompanionFireAdFailed", "CompanionWebViewPageStarted", "CompanionWebViewLoadFinished");
        c = listMutableListOf;
        d = new AtomicBoolean(false);
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("telemetry", Uc.b(), pd);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        e = (TelemetryConfig) configA;
        TelemetryConfig telemetryConfig = e;
        g = new C2136be(new Sd(telemetryConfig.getEnabled(), telemetryConfig.getAssetReporting().isImageEnabled(), telemetryConfig.getAssetReporting().isGifEnabled(), telemetryConfig.getAssetReporting().isVideoEnabled(), telemetryConfig.getDisableAllGeneralEvents(), telemetryConfig.getPriorityEventsList(), telemetryConfig.getSamplingFactor()), CollectionsKt.toList(listMutableListOf));
        h = Od.a;
    }

    public final void b() {
        if (d.get()) {
            C2369q4 eventConfig = e.getEventConfig();
            eventConfig.k = e.getTelemetryUrl();
            C2416t4 c2416t4 = f;
            if (c2416t4 == null) {
                f = new C2416t4(Nc.e(), this, eventConfig, this);
            } else {
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                c2416t4.i = eventConfig;
            }
            C2416t4 c2416t42 = f;
            if (c2416t42 != null) {
                C2369q4 c2369q4 = c2416t42.i;
                if (c2416t42.f.get() || c2369q4 == null) {
                    return;
                }
                c2416t42.a(c2369q4.c, true);
            }
        }
    }

    public static final void c(String eventType, Map keyValueMap, Td telemetryEventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "$eventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "$keyValueMap");
        Intrinsics.checkNotNullParameter(telemetryEventType, "$telemetryEventType");
        Objects.toString(keyValueMap);
        try {
            if (g == null) {
                return;
            }
            Pd pd = a;
            if (a(eventType, keyValueMap, telemetryEventType)) {
                return;
            }
            C2136be c2136be = g;
            if (c2136be == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTelemetryValidator");
                c2136be = null;
            }
            int iA = c2136be.a(telemetryEventType, eventType);
            if (iA != 0) {
                if (iA != 1) {
                    return;
                }
                if (keyValueMap.get("samplingRate") == null) {
                    keyValueMap.put("samplingRate", 100);
                }
            } else if (keyValueMap.get("samplingRate") == null) {
                keyValueMap.put("samplingRate", Integer.valueOf(MathKt.roundToInt((((double) 1) - e.getSamplingFactor()) * ((double) 100))));
            }
            int iOrdinal = telemetryEventType.ordinal();
            if (iOrdinal == 0) {
                str = ServerProtocol.DIALOG_PARAM_SDK_VERSION;
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "template";
            }
            Wd wd = new Wd(eventType, null, str);
            keyValueMap.put("eventType", wd.a);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            keyValueMap.put("eventId", string);
            keyValueMap.put("isTemplateEvent", Boolean.valueOf(telemetryEventType == Td.b));
            String payload = new JSONObject(keyValueMap).toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            Intrinsics.checkNotNullParameter(payload, "payload");
            wd.d = payload;
            int iA2 = (T1.a(Nc.e(), null, null, 63) + 1) - e.getMaxEventsToPersist();
            if (iA2 > 0) {
                Nc.e().a(iA2);
                int iA3 = Ud.a() + iA2;
                if (iA3 != -1) {
                    Ud.b = iA3;
                    C6 c6 = Ud.a;
                    if (c6 != null) {
                        C6.a(c6, "count", iA3, false, 4, (Object) null);
                    }
                }
            }
            Nc.e().a(wd);
            pd.b();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r5, java.util.Map r6, com.inmobi.media.Td r7) {
        /*
            com.inmobi.media.be r0 = com.inmobi.media.Pd.g
            if (r0 != 0) goto La
            java.lang.String r0 = "mTelemetryValidator"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            r0.getClass()
            java.lang.String r1 = "telemetryEventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            java.lang.String r1 = "keyValueMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.String r2 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            com.inmobi.media.Sd r3 = r0.a
            boolean r3 = r3.a
            r4 = 1
            if (r3 != 0) goto L25
            goto L9d
        L25:
            int r7 = r7.ordinal()
            if (r7 == 0) goto L35
            if (r7 != r4) goto L2f
            goto L9f
        L2f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L35:
            com.inmobi.media.Oc r7 = r0.b
            r7.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            com.inmobi.media.Sd r0 = r7.a
            boolean r1 = r0.e
            if (r1 == 0) goto L4f
            java.util.List r0 = r0.f
            boolean r0 = r0.contains(r5)
            if (r0 != 0) goto L4f
            goto L9d
        L4f:
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L9f
            java.lang.String r0 = "AssetDownloaded"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 == 0) goto L9f
            java.lang.String r5 = "assetType"
            boolean r0 = r6.containsKey(r5)
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r6.get(r5)
            java.lang.String r1 = "image"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
            com.inmobi.media.Sd r0 = r7.a
            boolean r0 = r0.b
            if (r0 != 0) goto L78
            goto L9d
        L78:
            java.lang.Object r0 = r6.get(r5)
            java.lang.String r1 = "gif"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            com.inmobi.media.Sd r0 = r7.a
            boolean r0 = r0.c
            if (r0 != 0) goto L8b
            goto L9d
        L8b:
            java.lang.Object r5 = r6.get(r5)
            java.lang.String r6 = "video"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r5)
            if (r5 == 0) goto L9f
            com.inmobi.media.Sd r5 = r7.a
            boolean r5 = r5.d
            if (r5 != 0) goto L9f
        L9d:
            r5 = 0
            goto La0
        L9f:
            r5 = r4
        La0:
            r5 = r5 ^ r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pd.a(java.lang.String, java.util.Map, com.inmobi.media.Td):boolean");
    }

    @Override // com.inmobi.media.InterfaceC2454va
    public final C2400s4 a() {
        int iA;
        char c2;
        char c3;
        String string;
        if (L3.a.p() == 1) {
            iA = e.getWifiConfig().a();
        } else {
            iA = e.getMobileConfig().a();
        }
        List<Wd> mutableList = CollectionsKt.toMutableList((Collection) Nc.e().b(iA));
        if (a("DatabaseMaxLimitReachedV2", MapsKt.emptyMap(), Td.a) || mutableList.size() >= iA || Ud.a() <= 0) {
            c2 = 4;
            c3 = 3;
        } else {
            int iA2 = Ud.a();
            Wd wd = new Wd("DatabaseMaxLimitReachedV2", null, ServerProtocol.DIALOG_PARAM_SDK_VERSION);
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            c2 = 4;
            c3 = 3;
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("eventId", string2), TuplesKt.to("eventType", "DatabaseMaxLimitReachedV2"), TuplesKt.to("samplingRate", 100), TuplesKt.to("isTemplateEvent", Boolean.FALSE), TuplesKt.to("eventLostCount", Integer.valueOf(iA2)));
            Intrinsics.checkNotNull(mapHashMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            String payload = new JSONObject(mapHashMapOf).toString();
            Intrinsics.checkNotNullExpressionValue(payload, "toString(...)");
            Intrinsics.checkNotNullParameter(payload, "payload");
            wd.d = payload;
            Ud.c = Integer.valueOf(wd.c);
            mutableList.add(wd);
        }
        if (mutableList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Wd) it.next()).c));
        }
        try {
            String strB = Uc.b();
            if (strB == null) {
                strB = "";
            }
            Pair pair = TuplesKt.to("im-accid", strB);
            Pair pair2 = TuplesKt.to("version", "4.0.0");
            Pair pair3 = TuplesKt.to("mk-version", Vc.a());
            Pair pair4 = TuplesKt.to("u-appbid", C2174e1.a);
            Pair pair5 = TuplesKt.to("tp", Vc.d());
            Pair[] pairArr = new Pair[5];
            pairArr[0] = pair;
            pairArr[1] = pair2;
            pairArr[2] = pair3;
            pairArr[c3] = pair4;
            pairArr[c2] = pair5;
            Map mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
            String strF = Vc.f();
            if (strF != null) {
                mapMutableMapOf.put("tp-v", strF);
            }
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObject = new JSONObject(mapMutableMapOf);
            JSONArray jSONArray = new JSONArray();
            for (Wd wd2 : mutableList) {
                if (StringsKt.trim((CharSequence) wd2.a()).toString().length() > 0) {
                    jSONArray.put(new JSONObject(wd2.a()));
                }
            }
            jSONObject.put("payload", jSONArray);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            return new C2400s4(arrayList, string);
        }
        return null;
    }
}
