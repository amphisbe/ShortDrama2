package com.inmobi.media;

import androidx.annotation.VisibleForTesting;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.core.Trackers;
import com.inmobi.ads.core.TrackingInfo;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C2220h {

    @NotNull
    public static final String CLICK_BEACON = "click";

    @NotNull
    public static final C2188f Companion = new C2188f();
    private static final boolean DEFAULT_ALLOW_AUTO_REDIRECTION = false;

    @NotNull
    public static final String IMPRESSION_BEACON = "impression";
    private static final long INVALID_AD_EXPIRY = -1;

    @NotNull
    public static final String LOAD_AD_TOKEN_URL = "load_ad_token_url";

    @NotNull
    public static final String LOAD_AD_TOKEN_URL_FAILURE = "load_ad_token_url_failure";
    private static final String TAG = "h";

    @NotNull
    public static final String WIN_BEACON = "win_beacon";

    @Nullable
    private final String adAuctionMeta;

    @Nullable
    private JSONObject adContent;

    @NotNull
    private final Lazy adMetaInfo$delegate;

    @Nullable
    private AdQualityControl adQualityControl;

    @Nullable
    private String adType;
    private final boolean allowAutoRedirection;

    @Nullable
    private JSONArray assetUrls;

    @Nullable
    private final JSONObject contextData;

    @Z4
    @Nullable
    private C2380r0 features;

    @NotNull
    private final String impressionId;
    private boolean isPreloadWebView;

    @Nullable
    private JSONArray landingPageParams;
    private long mExpiryDurationInMillis;
    private long mInsertionTimestampInMillis;

    @NotNull
    private String markupType;

    @Nullable
    private final JSONObject metaInfo;

    @NotNull
    private String pubContent;

    @Nullable
    private String sf;

    @Nullable
    private final JSONArray trackers;

    @NotNull
    private final List<TrackingInfo> trackingInfo;

    @NotNull
    private final JSONObject transaction;

    @NotNull
    private String webVast;

    public C2220h() {
        this.webVast = "";
        this.impressionId = "";
        this.trackingInfo = CollectionsKt.emptyList();
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = LazyKt.lazy(new C2204g(this));
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
    }

    @VisibleForTesting
    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void g() {
    }

    @VisibleForTesting
    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void v() {
    }

    public final void a(@Nullable JSONArray jSONArray) {
        this.assetUrls = jSONArray;
    }

    @Nullable
    public final String b() {
        return this.adAuctionMeta;
    }

    @Nullable
    public final JSONObject c() {
        return this.adContent;
    }

    public final void d(@Nullable String str) {
        this.sf = str;
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.webVast = str;
    }

    @Nullable
    public final String f() {
        return this.adType;
    }

    @Nullable
    public final String A() {
        return this.sf;
    }

    @Nullable
    public final Boolean C() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Boolean.valueOf(jSONObject.optBoolean(TJAdUnitConstants.String.ENABLED));
        }
        return null;
    }

    @Nullable
    public final JSONArray D() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optJSONArray("trackingEvents");
        }
        return null;
    }

    @NotNull
    public final JSONObject E() {
        return this.transaction;
    }

    @NotNull
    public final String F() {
        return this.webVast;
    }

    public final boolean G() {
        return this.isPreloadWebView;
    }

    public final void a(boolean z) {
        this.isPreloadWebView = z;
    }

    public final void b(@Nullable String str) {
        try {
            this.transaction.put(C2492y0.CTX_HASH_KEY, str);
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (JSONException e) {
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
    }

    @Nullable
    public final List<String> c(@NotNull String type) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(type, "type");
        JSONArray jSONArray = this.trackers;
        if (jSONArray != null && jSONArray.length() != 0) {
            LinkedList linkedList = new LinkedList();
            int length = this.trackers.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = this.trackers.getJSONObject(i);
                    if (Intrinsics.areEqual(type, jSONObject.optString("type")) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("url")) != null) {
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            linkedList.add(jSONArrayOptJSONArray.getString(i2));
                        }
                    }
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (!linkedList.isEmpty()) {
                return linkedList;
            }
        } else if (!this.trackingInfo.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (TrackingInfo trackingInfo : this.trackingInfo) {
                for (Trackers trackers : trackingInfo.getTrackers()) {
                    try {
                        if (Intrinsics.areEqual(type, trackers.getType())) {
                            arrayList.addAll(trackers.getUrl());
                            List<String> imExts = trackers.getImExts();
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(imExts, 10));
                            Iterator<T> it = imExts.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(trackingInfo.getImBaseUrl() + ((String) it.next()));
                            }
                            arrayList.addAll(arrayList2);
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
        return null;
    }

    @NotNull
    public final AdMetaInfo d() {
        return (AdMetaInfo) this.adMetaInfo$delegate.getValue();
    }

    @Nullable
    public final AdQualityControl e() {
        return this.adQualityControl;
    }

    public final void f(@NotNull String pubContent) throws JSONException {
        Intrinsics.checkNotNullParameter(pubContent, "pubContent");
        if (Intrinsics.areEqual("inmobiJson", this.markupType)) {
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("pubContent", new JSONObject(pubContent));
            }
        } else {
            JSONObject jSONObject2 = this.adContent;
            if (jSONObject2 != null) {
                jSONObject2.put("pubContent", pubContent);
            }
        }
        this.pubContent = pubContent;
    }

    @Nullable
    public final String h() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optString(com.safedk.android.analytics.brandsafety.creatives.discoveries.g.c, null);
        }
        return null;
    }

    public final boolean i() {
        return this.allowAutoRedirection;
    }

    @Nullable
    public final Long j() {
        try {
            JSONObject jSONObject = this.adContent;
            if (jSONObject == null || !jSONObject.has("asPlcId")) {
                return null;
            }
            return Long.valueOf(jSONObject.getLong("asPlcId"));
        } catch (JSONException e) {
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        return null;
    }

    @Nullable
    public final JSONArray k() {
        return this.assetUrls;
    }

    @Nullable
    public final String l() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optString("baseEventUrl", null);
        }
        return null;
    }

    @Nullable
    public final Long m() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Long.valueOf(jSONObject.optLong("bidderId"));
        }
        return null;
    }

    public final int n() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optInt("casAdTypeId", -1);
        }
        return -1;
    }

    @NotNull
    public final String o() {
        JSONObject jSONObject = this.adContent;
        String strOptString = jSONObject != null ? jSONObject.optString("creativeId") : null;
        return strOptString == null ? "" : strOptString;
    }

    @Nullable
    public final String p() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject != null) {
            return jSONObject.optString("creativeType", null);
        }
        return null;
    }

    @Nullable
    public final C2380r0 q() {
        return this.features;
    }

    @NotNull
    public final String s() {
        return this.impressionId;
    }

    @NotNull
    public final String t() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("landingPageParams");
            this.landingPageParams = jSONArrayOptJSONArray;
            if (jSONArrayOptJSONArray != null) {
                Object objOpt = jSONArrayOptJSONArray.opt(0);
                JSONObject jSONObject2 = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("openMode", "DEFAULT");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    return strOptString;
                }
            }
        }
        return "DEFAULT";
    }

    @NotNull
    public final String u() {
        return this.markupType;
    }

    @NotNull
    public final String w() {
        JSONObject jSONObject = this.adContent;
        String strOptString = jSONObject != null ? jSONObject.optString("telemetryMetadataBlob") : null;
        return strOptString == null ? "" : strOptString;
    }

    @NotNull
    public final String x() {
        return this.pubContent;
    }

    @NotNull
    public final Set<C2487xb> y() {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = this.assetUrls;
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                    byte b = (byte) jSONObject.getInt("type");
                    String strOptString = jSONObject.optString("url");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        hashSet.add(new C2487xb(b, strOptString));
                    }
                }
            }
        } catch (JSONException e) {
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        return hashSet;
    }

    @Nullable
    public final Map<String, String> z() {
        try {
            JSONObject jSONObject = this.adContent;
            JSONObject pubContent = jSONObject != null ? jSONObject.getJSONObject("pubContent") : null;
            if (pubContent != null) {
                Companion.getClass();
                Intrinsics.checkNotNullParameter(pubContent, "pubContent");
                if (!pubContent.has("rewards")) {
                    return null;
                }
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = pubContent.optJSONObject("rewards");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObjectOptJSONObject.getString(next);
                        Intrinsics.checkNotNull(next);
                        Intrinsics.checkNotNull(string);
                        map.put(next, string);
                    }
                }
                return map;
            }
        } catch (JSONException e) {
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
        return null;
    }

    public final void a(@Nullable C2380r0 c2380r0) {
        this.features = c2380r0;
    }

    public final void a() throws IllegalStateException {
        if (!Intrinsics.areEqual(this.markupType, "unknown")) {
            if (this.impressionId.length() != 0) {
                return;
            }
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            AbstractC2228h7.a((byte) 1, TAG2, "Impression Id is Null");
            throw new IllegalArgumentException("Invalid Ad");
        }
        String TAG3 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        AbstractC2228h7.a((byte) 1, TAG3, "UnKnown MarkUp Type");
        throw new IllegalArgumentException("Invalid Ad");
    }

    public C2220h(@NotNull C2220h ad, @Nullable JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.webVast = "";
        this.impressionId = "";
        this.trackingInfo = CollectionsKt.emptyList();
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = LazyKt.lazy(new C2204g(this));
        C2355p6.b(ad, this);
        this.assetUrls = jSONArray;
    }

    public final void a(@Nullable JSONObject jSONObject, @Nullable String str, long j) {
        this.adContent = jSONObject;
        this.adType = str;
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
        this.mExpiryDurationInMillis = j;
        String str2 = this.sf;
        if (str2 != null) {
            if (!B2.a(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                this.features = new C2380r0(str2);
            }
        }
    }

    public final boolean a(long j) {
        long jCurrentTimeMillis;
        long j2 = this.mExpiryDurationInMillis;
        if ((j2 == -1 ? -1L : this.mInsertionTimestampInMillis + j2) == -1) {
            jCurrentTimeMillis = (TimeUnit.SECONDS.toMillis(j) + this.mInsertionTimestampInMillis) - System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = (j2 != -1 ? this.mInsertionTimestampInMillis + j2 : -1L) - System.currentTimeMillis();
        }
        return jCurrentTimeMillis < 0;
    }

    public final void a(@NotNull String buyerPrice) {
        Intrinsics.checkNotNullParameter(buyerPrice, "buyerPrice");
        try {
            this.transaction.put(C2492y0.BUYER_PRICE, Double.parseDouble(buyerPrice));
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    public final void a(@Nullable JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str = this.pubContent;
                Intrinsics.checkNotNull(next);
                String string = jSONObject.getString(next);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.pubContent = StringsKt.replace$default(str, next, string, false, 4, (Object) null);
            }
        }
        f(this.pubContent);
    }
}
