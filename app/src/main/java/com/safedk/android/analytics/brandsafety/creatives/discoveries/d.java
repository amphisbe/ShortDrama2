package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.b;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.c;
import com.safedk.android.analytics.brandsafety.creatives.f;
import com.safedk.android.analytics.brandsafety.creatives.h;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.brandsafety.v;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import com.safedk.android.utils.e;
import com.safedk.android.utils.n;
import java.io.BufferedReader;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class d implements AdNetworkDiscovery {
    public static final String A = "@!1:ad_fetch@!";
    public static final String B = "<title>Unity Ads WebView</title>";
    public static final long C = 1200000;
    public static final long D = 600000;
    protected static final String H = "extra_url";
    private static final String b = "BaseDiscovery";
    private static final String c = "Liftoff.init";
    private static final String d = "LiftoffOuterEnv.init";
    private static final String e = "privacyButtonClick";
    private static final int j = 30;
    public static final String r = "com.applovin.mediation.nativeAds.MaxNativeAdView";
    public static final String s = "onDataLoadedToWebView";
    public static final String t = "onResourceLoaded";
    public static final String u = "https://";
    public static final String v = "http://";
    protected static final String w = "mraid://tpat?event";
    protected static final String x = "checkpoint.0";
    protected static final String y = "checkpoint.100";
    protected static final String z = "video.close";
    protected b E;
    protected ConcurrentHashMap<com.safedk.android.analytics.brandsafety.creatives.i, CreativeInfo> F;
    protected Set<String> G;
    protected String I;
    protected Map<String, CreativeInfo> J;
    protected Map<String, List<CreativeInfo>> K;
    protected Map<Integer, CreativeInfo> L;
    protected Map<String, CreativeInfo> M;
    protected Map<String, String> N;
    protected final ScheduledExecutorService O;
    protected final Map<com.safedk.android.analytics.brandsafety.creatives.i, ScheduledFuture<?>> P;
    protected final Map<com.safedk.android.analytics.brandsafety.d, WeakReference<View>> Q;
    protected final Map<String, WeakReference<WebView>> R;
    protected final Map<Integer, CreativeInfo> S;
    protected Set<String> T;
    protected String U;
    private final Map<String, Set<String>> g;
    private v h;
    private v i;
    private String l;
    private static final Map<String, ArrayList<String>> f = new HashMap();
    private static final Map<String, WeakReference<WebView>> k = new LimitedConcurrentHashMap(30);

    protected abstract boolean B(String str);

    protected abstract String a(String str, CreativeInfo creativeInfo);

    protected abstract List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar, byte[] bArr) throws JSONException;

    protected abstract boolean b(String str, Bundle bundle);

    private void h() {
        b bVar = new b();
        this.E = bVar;
        bVar.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, false);
        this.E.b(AdNetworkConfiguration.SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST, true);
        this.E.b(AdNetworkConfiguration.SHOULD_UPDATE_CREATIVE_INFO_FROM_VAST, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, false);
        this.E.a(AdNetworkConfiguration.BITMAP_SCAN_TOP_MARGIN_PERCENT, 0.15f);
        this.E.a(AdNetworkConfiguration.BITMAP_SCAN_RIGHT_MARGIN_PERCENT, 0.15f);
        this.E.a(AdNetworkConfiguration.BITMAP_SCAN_LEFT_MARGIN_PERCENT, 0.15f);
        this.E.a(AdNetworkConfiguration.BITMAP_SCAN_BOTTOM_MARGIN_PERCENT, 0.15f);
        this.E.b(AdNetworkConfiguration.BITMAP_SCAN_SHOULD_CHECK_FOR_GREYSCALE, false);
        this.E.b(AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM_VAST_IN_VAST, false);
        this.E.b(AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_MRECS, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_BANNERS, false);
        this.E.b(AdNetworkConfiguration.AVOID_CLEANING_PENDING_CI_LIST_ON_AD_END, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, false);
        this.E.b(AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, false);
        this.E.b(AdNetworkConfiguration.AD_ID_EXTRACTED_FROM_BANNER_WEB_VIEW_IS_MAX_CREATIVE_ID, false);
        this.E.b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION, false);
        this.E.b(AdNetworkConfiguration.USE_INPUT_STREAM_EVENT_AS_RESOURCE_LOADED_INDICATION, false);
        this.E.b(AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, false);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_BANNER_MULTIPLE_WEBVIEWS, false);
        this.E.b(AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false);
        this.E.b(AdNetworkConfiguration.SDK_CUSTOM_VIEW_TYPE_NAME, (String) null);
        this.E.a(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, SafeDK.getInstance().H());
        String str = this.l;
        Logger.d(str, "SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE setting set for ", str, ", value = ", Float.valueOf(SafeDK.getInstance().H()));
        this.E.b(AdNetworkConfiguration.AD_NETWORK_INTERNAL_BROWSER_OPENS_IN_SAME_ACTIVITY, false);
        this.E.b(AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        this.E.a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, 1200000L);
        this.E.b(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_EXPIRATION, true);
        this.E.a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_THRESHOLD, SafeDK.getInstance().U());
        this.E.b(AdNetworkConfiguration.APP_OPEN_IMPRESSION_TRACKING_ENABLED, false);
        this.E.b(AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false);
        this.E.b(AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
        this.E.b(AdNetworkConfiguration.SHOULD_USE_EARLY_VAST_AD_TAG_URI_PARSING, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION_BY_MAX_EVENT, false);
        this.E.b(AdNetworkConfiguration.SHOULD_REPORT_AD_ID_ON_CI_CREATION, true);
        this.E.b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_NOT_YET_ATTACHED_TO_ACTIVITY, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, false);
        this.E.b(AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false);
        this.E.b(AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false);
        this.E.a(AdNetworkConfiguration.NUMBER_OF_VIEWS_REMOVED_IN_FULL_SCREEN_AD_THAT_INDICATES_EOV, 0L);
        this.E.b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, false);
        this.E.b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, (String) null);
        this.E.b(AdNetworkConfiguration.SHOULD_IGNORE_BANNER_MULTI_AD_DID_CLICK_EVENT, false);
        this.E.b(AdNetworkConfiguration.SET_AD_FORMAT_FROM_APPLOVIN_BUNDLE, false);
        this.E.a(AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 1200000L);
        this.E.a(AdNetworkConfiguration.BANNER_CI_MAX_AGE, 600000L);
        this.E.b(AdNetworkConfiguration.SHOULD_INJECT_JS_TO_WEBVIEWS_FOR_TEXT_EXTRACTION, true);
        this.E.b(AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "");
        this.E.b(AdNetworkConfiguration.DONT_REPORT_WEBVIEW_RESOURCE_LIST_IF_NO_CI, false);
        this.E.b(AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false);
        this.E.b(AdNetworkConfiguration.SHOULD_DECODE_AD_TAG_TWICE, false);
        this.E.b(AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false);
        this.E.b(AdNetworkConfiguration.NOTIFY_DISCOVERY_CLASS_ABOUT_FULL_SCREEN_MATCHING, false);
        this.E.b(AdNetworkConfiguration.SHOULD_DECODE_URLS_IN_CLICK_URL_RESOLUTION, true);
        this.E.b(AdNetworkConfiguration.AVOID_MATCHING_CI_FROM_BANNER_WEB_VIEW_BEFORE_SCANNING, false);
        this.E.b(AdNetworkConfiguration.MATCH_ON_BANNER_WEBVIEW_DETECTION, false);
        this.E.b(AdNetworkConfiguration.SHOULD_DELAY_BANNER_VIEWS_SCANNER, false);
        this.E.b(AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false);
        this.E.b(AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES, false);
        this.E.b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false);
        this.E.b(AdNetworkConfiguration.SHOULD_GET_HTML_TEXT_TRAVERSE_IFRAMES, false);
        this.E.b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true);
        this.E.b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_BANNERS, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_DIFFERENT_ADS_IN_CROSS_ORIGIN_IFRAMES, false);
        this.E.b(AdNetworkConfiguration.CLEAR_FULLSCREEN_PENDING_CANDIDATES_ON_DID_FAIL_DISPLAY, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MEDIA_PLAYER_RELEASE_EOV, false);
        this.E.b(AdNetworkConfiguration.STORE_DECODED_QUESTION_MARK_IN_VIV_URL_LIST, false);
        this.E.a(AdNetworkConfiguration.MREC_SCREENSHOT_TAKING_DELAY, 0L);
        this.E.b(AdNetworkConfiguration.VAST_URL_QUERY_PARAMS_TO_IGNORE, (String) null);
        this.E.b(AdNetworkConfiguration.DOWNLOAD_INNER_VAST_URL_IF_NOT_LOADED, false);
        this.E.b(AdNetworkConfiguration.SHOULD_CAPTURE_SURFACE_VIEW_WHEN_USING_PIXELCOPY, false);
        this.E.b(AdNetworkConfiguration.SHOULD_CALL_RESOURCE_LOADED_FROM_SHOULD_INTERCEPT_REQUEST, false);
        this.E.b(AdNetworkConfiguration.PRINT_WEB_VIEW_CONTENTS_ON_HTML_LOAD, true);
        this.E.b(AdNetworkConfiguration.SUPPORT_WEBVIEW_COMMENT_EXTRACTION, false);
        this.E.b(AdNetworkConfiguration.SHOULD_ADD_BYTE_ARRAY_AS_PARAM_ON_AD_FETCHED, false);
        this.E.b(AdNetworkConfiguration.SHOULD_DECODE_BASE64_PREFECT_RECEIVED_BY_APPLOVIN, false);
        this.E.b(AdNetworkConfiguration.INJECT_SCRIPTS_IF_URL_IS_NULL, false);
        this.E.b(AdNetworkConfiguration.SHOULD_REPORT_VAST_ID_AS_CREATIVE_ID, false);
        this.E.b(AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false);
        this.E.b(AdNetworkConfiguration.FULLSCREEN_NEXT_BUTTON_TAG, (String) null);
        this.E.b(AdNetworkConfiguration.FULL_SCREEN_MULTI_VIEW_TAG_AD_SPECIFIC, (String) null);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(CreativeInfo creativeInfo) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(String str, Bundle bundle) {
        String strA = n.A(str);
        E(str);
        boolean z2 = b(new com.safedk.android.analytics.brandsafety.creatives.i(strA)) || b(new com.safedk.android.analytics.brandsafety.creatives.i(str));
        boolean z3 = z2 || l.a(str) || b(str, bundle);
        if (z3) {
            Logger.d(this.l, "should follow input stream ? ", Boolean.valueOf(z3), ", vast? ", Boolean.valueOf(z2), ", url=", str);
        }
        return z3;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean g(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean b(String str, String str2) {
        E(str);
        boolean zContains = this.G.contains(str);
        boolean z2 = zContains || B(str);
        Logger.d(this.l, "should follow get url? ", Boolean.valueOf(z2), ", vast media? ", Boolean.valueOf(zContains), " url=", str, " webviewAddress=", str2);
        return z2;
    }

    protected void E(String str) {
        Set<String> setB = b(str, c());
        if (setB != null && setB.size() > 0) {
            str = a(str, setB);
            Logger.d(this.l, "trigger video completed event - event url without query params=", str);
        }
        if (this.T.remove(str)) {
            Logger.d(this.l, "Video completed event sdk=", this.U, ", source ", str);
            SafeDK safeDK = SafeDK.getInstance();
            if (safeDK != null && safeDK.z() != null) {
                safeDK.z().f(this.U, "url-event");
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(v vVar) {
        this.h = vVar;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(v vVar) {
        this.i = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> a(java.lang.String r16, java.lang.String r17, byte[] r18, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r19, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a r20) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.d.a(java.lang.String, java.lang.String, byte[], java.util.Map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a):java.util.List");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String f(String str) {
        if (this.i != null && A(str)) {
            Logger.d(this.l, "Calling event listener shouldOverridePrefetch for ", this.U);
            return this.i.a(this.U);
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean A(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void c(CreativeInfo creativeInfo) {
        HashSet<String> hashSetU = creativeInfo.u();
        Logger.printFullVerboseLog(this.l, "handle previously saved vast ad tag uri - ci VastAdTagUri list= ", hashSetU);
        if (hashSetU != null) {
            int size = hashSetU.size();
            for (String str : hashSetU) {
                String strRemove = this.N.remove(str);
                if (strRemove == null) {
                    strRemove = this.N.remove(J(str));
                }
                Logger.d(this.l, "handle previously saved vast ad tag uri - vastAdTagUriValue found?=", strRemove);
                if (strRemove != null) {
                    Logger.d(this.l, "handle previously saved vast ad tag uri - vastAdTagUriValue found, updating vast ci");
                    a(creativeInfo, str, strRemove, true);
                }
            }
            if (size < hashSetU.size()) {
                c(creativeInfo);
            }
        }
    }

    private CreativeInfo C(String str) {
        CreativeInfo creativeInfoRemove;
        com.safedk.android.analytics.brandsafety.creatives.i iVarC = c(new com.safedk.android.analytics.brandsafety.creatives.i(str));
        if (!this.F.containsKey(iVarC)) {
            return null;
        }
        Logger.d(this.l, "vasts redirect url found: ", str);
        synchronized (this.F) {
            creativeInfoRemove = this.F.remove(iVarC);
        }
        a(iVarC);
        ScheduledFuture<?> scheduledFutureRemove = this.P.remove(iVarC);
        if (scheduledFutureRemove != null) {
            Logger.d(this.l, "canceling vast ad url timer. url: ", iVarC);
            scheduledFutureRemove.cancel(true);
            return creativeInfoRemove;
        }
        return creativeInfoRemove;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> a(WeakReference<View> weakReference, String str, BrandSafetyUtils.AdType adType) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo a(Object obj) {
        CreativeInfo creativeInfoN;
        if ((obj instanceof String) && (creativeInfoN = N((String) obj)) != null) {
            return creativeInfoN;
        }
        return b(obj);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, WeakReference<WebView> weakReference) {
        return c(str, str2);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(String str, String str2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(Object obj, Object obj2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Pair<String, List<String>> a(Set<String> set) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public int i(String str) {
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void d(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(FileInputStream fileInputStream, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a() {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(Object obj, Object obj2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(FileInputStream fileInputStream, FileDescriptor fileDescriptor) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, byte[] bArr) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void c(View view) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void d(View view) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean e(View view) {
        if (!BannerFinder.c(view)) {
            return false;
        }
        Logger.d(this.l, "is ad view: ", view.getClass().getName(), " is an instance of a Max native ad view", ", isOnUiThread = ", Boolean.valueOf(n.c()));
        return true;
    }

    public static String F(String str) {
        String strA;
        String strA2 = null;
        try {
            if (str.contains(c) && (strA2 = a(com.safedk.android.utils.g.a("pinpoint_url\\\":\\\"([^\\\"]+)\""), str)) == null) {
                strA2 = a(com.safedk.android.utils.g.a("click_config\\\":\\{\\\"clickthrough_url\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\""), str);
            }
            if (str.contains(d) && (strA2 = a(com.safedk.android.utils.g.a("\\{\\\"clickURLs\\\":\\{\\\"clickthroughURL\\\":\\{\\\"url\\\":\\\"([^\\\"]+)\\\""), str)) != null) {
                Logger.d(b, d, " url found : ", strA2);
            }
            strA = n.z(strA2);
        } catch (Throwable th) {
            Logger.d(b, "Exception while getting click_url from dsp ad : ", th.getMessage(), th);
            strA = strA2;
        }
        if (strA == null || strA.isEmpty()) {
            strA = a(com.safedk.android.utils.g.a("OMG\\s+=\\s+.+\"clickUrl\".+?\"(.+?)\""), str);
        }
        return n.z(strA);
    }

    protected String G(String str) {
        if (!str.contains(c)) {
            return null;
        }
        String strA = a(com.safedk.android.utils.g.a("bidBundle\\\":\\\"([^\\\"]+)\\\""), str);
        Logger.d(this.l, "packageName updated : ", strA);
        return strA;
    }

    protected static String a(Pattern pattern, String str) {
        try {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                Logger.d(b, "extract substring via pattern found pattern=", pattern, " , value = ", matcher.group(1));
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th) {
            Logger.d(b, "Exception while extracting with regex : ", th.getMessage(), ", pattern : ", pattern, th);
            return null;
        }
    }

    protected boolean a(CreativeInfo creativeInfo, h.a aVar, String str) {
        return a(creativeInfo, aVar, str, (String) null);
    }

    protected boolean a(final CreativeInfo creativeInfo, final h.a aVar, String str, String str2) {
        if (aVar == null || creativeInfo == null) {
            return false;
        }
        Logger.printFullVerboseLog(this.l, "updating vast, url : ", str, ", CI: ", creativeInfo.aa(), ", vast ad info: ", aVar);
        if (str2 == null) {
            creativeInfo.a("vst", new m.a[0]);
        } else {
            creativeInfo.a("vst", new m.a("typ", str2));
        }
        creativeInfo.I(aVar.t());
        boolean z2 = !creativeInfo.z();
        creativeInfo.b(true);
        if (z2) {
            String strC = aVar.c();
            if (strC != null) {
                creativeInfo.l(strC);
                if (this.E.b(AdNetworkConfiguration.SHOULD_REPORT_VAST_ID_AS_CREATIVE_ID)) {
                    creativeInfo.k(strC);
                }
            }
            String strD = aVar.d();
            if (strD != null) {
                creativeInfo.o(strD);
            }
            List<String> listI = aVar.i();
            if (listI != null) {
                for (String str3 : listI) {
                    if (com.safedk.android.analytics.brandsafety.creatives.g.a(creativeInfo.Q(), str3)) {
                        Logger.d(this.l, "adding impression url to dsp domains : ", str3);
                        creativeInfo.x(str3);
                    }
                }
            } else {
                Logger.d(this.l, "impression list is empty");
            }
            List<String> listP = aVar.p();
            if (listP != null) {
                for (String str4 : listP) {
                    if (com.safedk.android.analytics.brandsafety.creatives.g.a(creativeInfo.Q(), str4)) {
                        Logger.d(this.l, "adding video tracking event url to dsp domains : ", str4);
                        creativeInfo.x(str4);
                    }
                    c(creativeInfo, str4);
                }
            } else {
                Logger.d(this.l, "No video tracking events");
            }
            List<String> listQ = aVar.q();
            if (listQ != null) {
                for (String str5 : listQ) {
                    if (com.safedk.android.analytics.brandsafety.creatives.g.a(creativeInfo.Q(), str5)) {
                        Logger.d(this.l, "adding click tracking url to dsp domains : ", str5);
                        creativeInfo.x(str5);
                    }
                }
            } else {
                Logger.d(this.l, "no click tracking urls");
            }
            List<String> listR = aVar.r();
            if (listR != null) {
                for (String str6 : listR) {
                    if (com.safedk.android.analytics.brandsafety.creatives.g.a(creativeInfo.Q(), str6)) {
                        Logger.d(this.l, "adding companion click tracking url to dsp domains : ", str6);
                        creativeInfo.x(str6);
                    }
                }
            } else {
                Logger.d(this.l, "no companion click tracking urls");
            }
        }
        String strE = aVar.e();
        if (strE != null) {
            String strReplace = strE.replace("+", "%2B");
            String strA = n.A(strE);
            String strA2 = n.A(strReplace);
            Logger.printFullVerboseLog(this.l, "following vast uri: ", strA);
            Logger.printFullVerboseLog(this.l, "following vast uri (replaced plus): ", strA2);
            f fVar = new f(strE);
            final f fVar2 = new f(strA);
            f fVar3 = new f(strA2);
            synchronized (this.F) {
                this.F.put(fVar, creativeInfo);
                this.F.put(fVar2, creativeInfo);
                this.F.put(fVar3, creativeInfo);
            }
            h.p.remove(fVar);
            h.p.remove(fVar2);
            h.p.remove(fVar3);
            a(str, (com.safedk.android.analytics.brandsafety.creatives.i) fVar);
            a(str, (com.safedk.android.analytics.brandsafety.creatives.i) fVar2);
            a(str, (com.safedk.android.analytics.brandsafety.creatives.i) fVar3);
            Logger.d(this.l, "adding vast ad url to list. url: ", fVar2, ", ci: ", creativeInfo.aa());
            creativeInfo.C(strE);
            if (!z2 && this.E.b(AdNetworkConfiguration.DOWNLOAD_INNER_VAST_URL_IF_NOT_LOADED)) {
                Logger.d(this.l, "adding vast ad url timer. url: ", fVar2);
                this.P.put(fVar2, this.O.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.d(d.this.l, "timeout of vast ad url timer. url: ", fVar2);
                        String strE2 = aVar.e();
                        String strM = d.this.M(strE2);
                        Logger.printFullVerboseLog(d.this.l, "get vast info - ad tag uri content: ", strM);
                        if (!TextUtils.isEmpty(strM)) {
                            d.this.a(creativeInfo, h.a(strM, true, d.this.U), strE2, "manual");
                        }
                    }
                }, 5L, TimeUnit.SECONDS));
            }
        } else {
            String strA3 = aVar.a();
            String strB = aVar.b();
            if (strA3 != null) {
                creativeInfo.a(strA3, true);
                Logger.d(this.l, "will update click url: ", strA3);
            } else {
                Logger.d(this.l, "click url is empty");
            }
            if (strB != null && !aVar.s()) {
                creativeInfo.p(strB);
                Logger.d(this.l, "will update video url : ", strB);
                if (n.i(strB)) {
                    String strJ = n.j(strB);
                    Logger.d(this.l, "google video added : ", strJ);
                    this.G.add(strJ);
                } else {
                    Logger.d(this.l, "video added : ", strB);
                    a(strB, creativeInfo);
                    this.G.add(strB);
                }
            } else {
                Logger.d(this.l, "video url is empty");
            }
            List<String> listJ = aVar.j();
            Logger.d(this.l, "vast prefetchResourceUrls : ", listJ);
            if (listJ != null) {
                for (String str7 : listJ) {
                    Logger.d(this.l, "vast prefetchResourceUrls item : ", listJ);
                    String strA4 = a(str7, creativeInfo);
                    if (strA4 != null) {
                        Logger.d(this.l, "will add follow url : ", strA4);
                        this.G.add(strA4);
                    }
                }
                creativeInfo.b(listJ);
            } else {
                Logger.d(this.l, "no prefetch resource urls");
            }
            List<String> listK = aVar.k();
            creativeInfo.c(listK);
            Logger.d(this.l, "added static resource : ", listK);
            List<String> listL = aVar.l();
            creativeInfo.c(listL);
            Logger.d(this.l, "added script resource : ", listL);
            List<String> listM = aVar.m();
            creativeInfo.c(listM);
            Logger.d(this.l, "added html resource : ", listM);
            a(creativeInfo, aVar.n());
            if (aVar.s()) {
                creativeInfo.ae();
                Logger.d(this.l, "set params ", aVar.f());
                creativeInfo.F(aVar.f());
            }
            List<String> listP2 = aVar.p();
            if (listP2 != null) {
                Iterator<String> it = listP2.iterator();
                while (it.hasNext()) {
                    c(creativeInfo, it.next());
                }
            }
            List<String> listH = aVar.h();
            if (listH != null) {
                Logger.d(this.l, "vast media list contains ", listH.toString());
                for (String str8 : listH) {
                    Logger.d(this.l, "vast media list item : ", str8);
                    String strA5 = a(str8, creativeInfo);
                    if (strA5 != null) {
                        Logger.d(this.l, "will add followUrl : ", strA5);
                        this.G.add(strA5);
                    }
                }
                creativeInfo.c(listH);
            } else {
                Logger.d(this.l, "no prefetch resource urls");
            }
            Logger.printFullVerboseLog(this.l, "updated vast CI = ", creativeInfo.aa());
        }
        return true;
    }

    protected void a(String str, com.safedk.android.analytics.brandsafety.creatives.i iVar) {
    }

    protected void a(com.safedk.android.analytics.brandsafety.creatives.i iVar) {
    }

    protected String a(String str, Set<String> set) {
        if (set != null && set.size() > 0) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                str = com.safedk.android.utils.k.f(str, it.next());
            }
        }
        return str;
    }

    private static String h(String str, String str2) {
        return str.replaceAll("([?&;]+)(" + str2 + "=.*?)(&|$|;)", "$1");
    }

    protected Set<String> b(String str, Set<String> set) {
        if (set == null || set.size() == 0) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        Map<String, String> mapA = com.safedk.android.utils.k.a(str, false);
        if (mapA != null) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                if (set.contains(entry.getValue())) {
                    Logger.d(this.l, "identified macro : ", entry.getValue());
                    hashSet.add(entry.getKey());
                }
            }
        }
        if (hashSet.size() > 0) {
            Logger.d(this.l, "query params to ignore are ", hashSet);
        }
        return hashSet;
    }

    protected h.a a(CreativeInfo creativeInfo, String str, String str2, boolean z2) {
        boolean zB = CreativeInfoManager.l ? true : CreativeInfoManager.k(creativeInfo.Q()).b(AdNetworkConfiguration.SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST);
        Logger.d(this.l, "sdk ", creativeInfo.Q(), " config item SHOULD_DECODE_EXTRACTED_EXPRESSIONS_FROM_VAST is ", Boolean.valueOf(zB));
        h.a aVarA = h.a(str2, zB, creativeInfo.Q());
        a(creativeInfo, aVarA, str);
        return aVarA;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> c() {
        return com.safedk.android.utils.a.b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public b d() {
        return this.E;
    }

    protected d(String str, String str2) {
        this.F = null;
        this.G = new HashSet();
        this.N = new HashMap();
        this.g = new HashMap();
        this.O = Executors.newScheduledThreadPool(1);
        this.P = new HashMap();
        this.Q = new HashMap();
        this.h = null;
        this.i = null;
        this.R = new LimitedConcurrentHashMap(30);
        this.S = new LimitedConcurrentHashMap(30);
        this.T = new HashSet();
        this.U = str;
        String sdkVersionByPackage = SdksMapping.getSdkVersionByPackage(str);
        Logger.d(this.l, "package version updated, package : ", str, ", version : ", sdkVersionByPackage);
        this.I = sdkVersionByPackage;
        this.l = str2;
        try {
            boolean zContains = SafeDK.getInstance().V().contains(str);
            Logger.d(this.l, "Discovery ctor started, packageName : ", str, ", Require data persistence = ", Boolean.valueOf(zContains));
            if (zContains) {
                PersistentConcurrentHashMap persistentConcurrentHashMap = new PersistentConcurrentHashMap(this.l + "_vastAdTagUriUrlsToFollow");
                this.F = persistentConcurrentHashMap;
                Logger.d(this.l, "vast ad tag uri to follow loaded, key set=", persistentConcurrentHashMap.keySet());
                PersistentConcurrentHashMap persistentConcurrentHashMap2 = new PersistentConcurrentHashMap(this.l + "_adIdToCreatives");
                this.J = persistentConcurrentHashMap2;
                Logger.d(this.l, "ad id to creatives loaded, key set=", persistentConcurrentHashMap2.keySet());
                PersistentConcurrentHashMap persistentConcurrentHashMap3 = new PersistentConcurrentHashMap(this.l + "_multiAdCreatives");
                this.K = persistentConcurrentHashMap3;
                Logger.d(this.l, "multi ad creatives loaded, key set=", persistentConcurrentHashMap3.keySet());
                PersistentConcurrentHashMap persistentConcurrentHashMap4 = new PersistentConcurrentHashMap(this.l + "_contentHashCodeToCreatives");
                this.L = persistentConcurrentHashMap4;
                Logger.d(this.l, "content hash code to creatives loaded, key set=", persistentConcurrentHashMap4.keySet());
                PersistentConcurrentHashMap persistentConcurrentHashMap5 = new PersistentConcurrentHashMap(this.l + "_webviewAddressToCreatives");
                this.M = persistentConcurrentHashMap5;
                Logger.d(this.l, "webview address to creatives loaded, key set=", persistentConcurrentHashMap5.keySet());
            } else {
                this.F = new ConcurrentHashMap<>();
                Logger.d(this.l, "vast ad tag uri to follow loaded (no persistence)");
                this.J = new ConcurrentHashMap();
                Logger.d(this.l, "ad id to creatives loaded (no persistence)");
                this.K = new ConcurrentHashMap();
                Logger.d(this.l, "multi ad creatives loaded (no persistence)");
                this.L = new ConcurrentHashMap();
                Logger.d(this.l, "content hash code to creatives loaded (no persistence)");
                this.M = new ConcurrentHashMap();
                Logger.d(this.l, "webview address to creatives loaded (no persistence)");
            }
        } catch (InvalidParameterException e2) {
            Logger.e(this.l, "error initializing caching will not be available", e2);
        }
        h();
    }

    private d() {
        this.F = null;
        this.G = new HashSet();
        this.N = new HashMap();
        this.g = new HashMap();
        this.O = Executors.newScheduledThreadPool(1);
        this.P = new HashMap();
        this.Q = new HashMap();
        this.h = null;
        this.i = null;
        this.R = new LimitedConcurrentHashMap(30);
        this.S = new LimitedConcurrentHashMap(30);
        this.T = new HashSet();
    }

    protected boolean H(String str) {
        String lowerCase = str.toLowerCase();
        return lowerCase.endsWith(".mp4") || lowerCase.endsWith(".webm") || lowerCase.endsWith(BrandSafetyUtils.a) || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".webp");
    }

    public static String I(String str) {
        return com.safedk.android.utils.k.g(n.z(str));
    }

    public static String J(String str) {
        return com.safedk.android.utils.k.g(n.A(str));
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(String str, String str2, String str3, String str4) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean j(String str) {
        if (b(new com.safedk.android.analytics.brandsafety.creatives.i(str))) {
            return true;
        }
        return b(new com.safedk.android.analytics.brandsafety.creatives.i(J(str)));
    }

    public boolean b(com.safedk.android.analytics.brandsafety.creatives.i iVar) {
        com.safedk.android.analytics.brandsafety.creatives.i iVarC = c(iVar);
        boolean z2 = this.F.containsKey(iVarC) || h.p.contains(iVarC);
        if (z2) {
            Logger.d(this.l, "is VIV Url result is true for url ", iVarC);
        }
        return z2;
    }

    private com.safedk.android.analytics.brandsafety.creatives.i c(com.safedk.android.analytics.brandsafety.creatives.i iVar) {
        String[] strArrE = CreativeInfoManager.e(this.U);
        if (strArrE != null && strArrE.length > 0) {
            String strA = com.safedk.android.utils.k.a(iVar.toString(), strArrE);
            if (!strA.equals(iVar.toString())) {
                Logger.printFullVerboseLog(this.l, "removeVastAdTagUriQueryParamsIfNecessary , query params removed (", Arrays.toString(strArrE), ") in url ", iVar.toString());
                return new com.safedk.android.analytics.brandsafety.creatives.i(strA);
            }
        }
        return iVar;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<String> e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(H);
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(Bundle bundle) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean k(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(View view, BrandSafetyUtils.AdType adType) {
        String strA = null;
        if (e(view)) {
            String name = view.getClass().getName();
            Logger.d(this.l, "get ad ID from view started, ad view: ", view);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList<String> arrayList = f.get(name);
            if (arrayList != null) {
                Logger.d(this.l, "get ad ID from view, found previous traversal path of ", name, ": ", arrayList);
                strA = a(adType, arrayList, view);
            }
            if (strA == null) {
                HashSet hashSet = new HashSet();
                ArrayList<String> arrayList2 = new ArrayList<>();
                String strA2 = a(adType, view, arrayList2, hashSet);
                if (strA2 != null) {
                    f.put(name, arrayList2);
                    Logger.printFullVerboseLog(this.l, "get ad ID from view, saving traversal path of ", name, " for later use: ", arrayList2);
                }
                strA = strA2;
            }
            Logger.d(this.l, "get ad ID from view - travel time ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), " ms");
        }
        if (strA != null) {
            Logger.d(this.l, Logger.FeatureTag.CI_MATCHING, "get ad ID from view - ad ID: ", strA);
        }
        return strA;
    }

    protected List<String> j() {
        return null;
    }

    protected String a(BrandSafetyUtils.AdType adType, Object obj, List<String> list, Set<Object> set) {
        List<String> listJ = j();
        if (listJ == null || listJ.size() == 0 || obj == null || set.contains(obj)) {
            return null;
        }
        set.add(obj);
        Class<?> superclass = obj.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        boolean zA = CreativeInfoManager.a(this.U, AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES, false);
        while (true) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
            superclass = superclass.getSuperclass();
            if (superclass == null || (!a(superclass.getName(), listJ) && !zA)) {
                break;
            }
        }
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj2 = field.get(obj);
                if (obj2 == null) {
                    continue;
                } else if (a(obj2.getClass().getName(), listJ)) {
                    list.add(field.getName());
                    String strA = a(adType, obj2, list, set);
                    if (strA == null) {
                        list.remove(list.size() - 1);
                    } else {
                        return strA;
                    }
                } else {
                    String strA2 = a(adType, obj2, field.getName());
                    if (strA2 != null) {
                        Logger.d(this.l, "extract ad info (base), adId =  ", strA2);
                        list.add(field.getName());
                        return strA2;
                    }
                    continue;
                }
            } catch (Throwable th) {
                Logger.d(this.l, "Exception in extract ad info : ", th.getClass().getName(), ", ", th.getMessage());
            }
        }
        return null;
    }

    private boolean a(String str, List<String> list) {
        if (list != null && list.size() > 0) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private String a(BrandSafetyUtils.AdType adType, ArrayList<String> arrayList, Object obj) {
        boolean zA;
        List<String> listJ;
        try {
            zA = CreativeInfoManager.a(this.U, AdNetworkConfiguration.SHOULD_ALLOW_REFLECTION_ON_OS_CLASSES, false);
            listJ = j();
        } catch (Throwable th) {
            Logger.e(this.l, "extract ad info exception: ", th.getMessage(), th);
        }
        if (listJ != null && listJ.size() != 0 && arrayList != null && obj != null) {
            Logger.d(this.l, "extract ad info using saved traversal path: ", arrayList);
            Field field = null;
            for (String str : arrayList) {
                if (obj == null) {
                    return null;
                }
                Class<?> superclass = obj.getClass();
                Field declaredField = null;
                while (true) {
                    try {
                        declaredField = superclass.getDeclaredField(str);
                    } catch (NoSuchFieldException e2) {
                        superclass = superclass.getSuperclass();
                    }
                    if (declaredField != null || superclass == null || (!a(superclass.getName(), listJ) && !zA)) {
                        break;
                    }
                }
                if (declaredField == null) {
                    Logger.d(this.l, "extract ad info using saved traversal path, field not found");
                    return null;
                }
                declaredField.setAccessible(true);
                obj = declaredField.get(obj);
                field = declaredField;
            }
            if (obj != null && field != null) {
                return a(adType, obj, field.getName());
            }
            return null;
        }
        return null;
    }

    protected String a(BrandSafetyUtils.AdType adType, Object obj, String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String f() {
        return this.l;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public WeakReference<WebView> a(List<WeakReference<WebView>> list, String str) {
        if (list != null && list.size() > 0) {
            return list.get(0);
        }
        return null;
    }

    public void i() {
        Logger.d(this.l, "base clear old CIs started");
        e.a(this.F, this.l + ":vastAdTagUriUrlsToFollow");
        e.a(this.J, this.l + ":adIdToCreatives");
        e.a(this.K, this.l + ":multiAdCreatives");
        e.a(this.L, this.l + ":contentHashCodeToCreatives");
        e.a(this.M, this.l + ":webviewAddressToCreatives");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(View view) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean b(View view) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(String str, String str2) {
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(String str) {
        return str.startsWith(w);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean b(String str) {
        return str.endsWith("checkpoint.0");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean c(String str) {
        return str.endsWith(y) || str.endsWith(z);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean d(String str) {
        return str.endsWith(e);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public RedirectDetails.RedirectType l(String str) {
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String m(String str) {
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(com.safedk.android.analytics.brandsafety.e eVar, List<String> list, String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public BrandSafetyUtils.AdType f(View view) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public long a(CreativeInfo creativeInfo) {
        return SafeDK.getInstance().D();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(String str, Object obj) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean n(String str) {
        return false;
    }

    public boolean a(String str, String str2, Map<String, WeakReference<WebView>> map, Map<String, CreativeInfo> map2, String str3) {
        try {
            Logger.printFullVerboseLog(this.l, "try reverse matching: source: ", str);
        } catch (Throwable th) {
            Logger.printFullVerboseLog(this.l, "try reverse matching encountered exception: ", th);
        }
        if (str != null && map.containsKey(str)) {
            WeakReference<WebView> weakReference = map.get(str);
            if (!n.a((Reference<?>) weakReference)) {
                Logger.d(this.l, "try reverse matching: webViewRef is null or points to null - webviewRef: ", weakReference);
                return false;
            }
            WebView webView = weakReference.get();
            if (map2.containsKey(str)) {
                CreativeInfo creativeInfo = map2.get(str);
                if (creativeInfo != null) {
                    String strL = creativeInfo.L();
                    if ((str3.equals(s) && c(webView, strL)) || (str3.equals(t) && !a(webView, strL).isEmpty())) {
                        Logger.d(this.l, Logger.FeatureTag.CI_MATCHING, "try reverse matching: found a match using reverse! adId=", strL);
                        return true;
                    }
                }
            } else {
                Logger.d(this.l, "try reverse matching: keyToCIsMap does not contain source");
            }
            return false;
        }
        Logger.d(this.l, "try reverse matching: source is null or not in sourceToWebviewRef");
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void o(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void p(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(ViewGroup viewGroup, List<WeakReference<View>> list) {
    }

    public boolean g(View view) {
        if (view == null || !view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        Logger.d(this.l, "native video player identified, view: ", view);
        return true;
    }

    public boolean h(View view) {
        if (view.getClass().getName().contains("exoplayer")) {
            return false;
        }
        if (!(view instanceof ViewGroup)) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean z2 = true;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            z2 = z2 && h(viewGroup.getChildAt(i));
        }
        return z2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(WebView webView, Object obj) {
    }

    protected WebView K(String str) {
        WeakReference<WebView> weakReferenceL = this.R.get(str);
        if (weakReferenceL == null && (weakReferenceL = L(str)) != null && weakReferenceL.get() != null) {
            this.R.put(str, weakReferenceL);
        }
        if (weakReferenceL != null && weakReferenceL.get() == null) {
            this.R.remove(str);
        }
        if (weakReferenceL != null) {
            return weakReferenceL.get();
        }
        return null;
    }

    public static void b(WebView webView, Object obj) {
        k.put(BrandSafetyUtils.a(obj), new WeakReference<>(webView));
    }

    public static WeakReference<WebView> L(String str) {
        return k.remove(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(Object obj, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public WeakReference<View> a(com.safedk.android.analytics.brandsafety.d dVar) {
        return this.Q.get(dVar);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(com.safedk.android.analytics.brandsafety.d dVar, List<WeakReference<View>> list) {
        for (WeakReference<View> weakReference : list) {
            if (weakReference != null && weakReference.get() != null && (weakReference.get() instanceof MaxNativeAdView)) {
                Logger.d(this.l, "save screenshot view - saving view= ", weakReference.get(), ", with key= ", dVar);
                this.Q.put(dVar, new WeakReference<>(weakReference.get()));
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(View view, int i, int i2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo c(Object obj, Object obj2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean q(String str) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(String str, String str2) {
        Set<String> hashSet = this.g.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.g.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> a(WebView webView, String str) {
        String strA = BrandSafetyUtils.a((Object) webView);
        List<CreativeInfo> listT = t(str);
        Logger.d(this.l, "adIdFoundOnResource - ad id: ", str, " ci: ", listT);
        if (this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_BANNER_MULTIPLE_WEBVIEWS)) {
            e(str, strA);
        }
        if (listT.isEmpty()) {
            Logger.d(this.l, "adIdFoundOnResource - ci list is empty, exiting");
            return listT;
        }
        for (CreativeInfo creativeInfo : listT) {
            Logger.printFullVerboseLog(this.l, "Ad identified, ci : ", creativeInfo.aa());
            BrandSafetyUtils.AdType adTypeK = creativeInfo.K();
            creativeInfo.a((Object) webView);
            if (adTypeK == BrandSafetyUtils.AdType.INTERSTITIAL || adTypeK == BrandSafetyUtils.AdType.BANNER || adTypeK == BrandSafetyUtils.AdType.MREC) {
                Logger.printFullVerboseLog(this.l, "Ad identified, setting creative in ad finder, adType=", adTypeK, ", click url=", creativeInfo.M());
                CreativeInfoManager.a(creativeInfo, CreativeInfo.l);
                creativeInfo.b(this.L);
            } else if (strA != null) {
                Logger.d(this.l, "Linking ad id ", str, " to web view ", strA);
                synchronized (this.M) {
                    this.M.put(strA, creativeInfo);
                }
            } else {
                continue;
            }
        }
        o(str);
        return listT;
    }

    protected boolean c(WebView webView, String str) {
        String strA = BrandSafetyUtils.a((Object) webView);
        List<CreativeInfo> listT = t(str);
        Logger.d(this.l, Logger.FeatureTag.CI_MATCHING, "ad ID found on data loaded - ad id: ", str, " ci: ", listT);
        if (listT.isEmpty()) {
            Logger.d(this.l, "ad ID found on data loaded - ci list is empty, exiting");
            return false;
        }
        for (CreativeInfo creativeInfo : listT) {
            if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                creativeInfo.b(this.L);
                creativeInfo.a((Object) webView);
                CreativeInfoManager.a(creativeInfo, CreativeInfo.l);
                if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                    SafeDKWebAppInterface.a(strA);
                }
            }
        }
        o(str);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(String str, com.safedk.android.analytics.brandsafety.e eVar) {
        if (eVar.x() != null) {
            Iterator<String> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                Set<String> set = this.g.get(it.next());
                if (set != null && set.contains(str)) {
                    Iterator<String> it2 = eVar.x().iterator();
                    while (it2.hasNext()) {
                        if (set.contains(it2.next())) {
                            Logger.d(this.l, "should verify matching multiple webViews: found multiple webview addresses for one banner. webViewAddresses: ", set, ", views hierarchy: ", eVar.x());
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> r(String str) {
        if (str != null) {
            Iterator<String> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                Set<String> set = this.g.get(it.next());
                if (set != null && set.contains(str)) {
                    Logger.d(this.l, "getAllWebViewsForBanner: found multiple webviews. webviewAddress= ", str, ", addresses= ", set);
                    return set;
                }
            }
        }
        return new HashSet();
    }

    private void e(CreativeInfo creativeInfo) {
        a(creativeInfo, creativeInfo.L());
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(CreativeInfo creativeInfo, String str) {
        List<CreativeInfo> arrayList = this.K.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            synchronized (this.K) {
                this.K.put(str, arrayList);
            }
        }
        Logger.d(this.l, "storing creative info to multi ad CI list: ", creativeInfo.aa());
        synchronized (arrayList) {
            arrayList.add(creativeInfo);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean d(CreativeInfo creativeInfo) {
        if (creativeInfo == null || creativeInfo.L() == null) {
            Logger.d(this.l, "store Creative Info creative info is null or CIs ID is null, cannot store it.");
            return false;
        }
        synchronized (this.J) {
            if (creativeInfo.an()) {
                e(creativeInfo);
                if (this.J.containsKey(creativeInfo.L())) {
                    return false;
                }
            }
            if (this.J.containsKey(creativeInfo.L())) {
                Logger.printFullVerboseLog(this.l, "store creative info, ad key exists : ", creativeInfo.L());
            }
            this.J.put(creativeInfo.L(), creativeInfo);
            Logger.printFullVerboseLog(this.l, "store creative info, CI stored, ID: ", creativeInfo.L());
            if (!creativeInfo.a(this.L)) {
                Logger.d(this.l, "store creative info, creative info content hashcode is null, cannot store it.");
            } else {
                Logger.d(this.l, "store creative info, storing creative info with hashcode: ", Integer.valueOf(creativeInfo.S()), ", CI: ", creativeInfo.aa());
            }
            return true;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> t(String str) {
        CreativeInfo creativeInfo;
        ArrayList arrayList = new ArrayList();
        synchronized (this.J) {
            Logger.printFullVerboseLog(this.l, "get CIs by ad id keys : ", this.J.keySet());
            creativeInfo = this.J.get(str);
        }
        if (creativeInfo != null) {
            if (this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                Logger.d(this.l, "get CIs by ad id, reset expiration time as network support prefetch reuse. ci id = ", creativeInfo.L());
                creativeInfo.ad();
            } else {
                Logger.d(this.l, "get CIs by ad id retrieved ci for ", str, ", ci : ", creativeInfo.aa());
            }
            Logger.d(this.l, "get CIs by ad id, ci: ", creativeInfo.aa(), ", is multiple ad: ", Boolean.valueOf(creativeInfo.an()));
            List<CreativeInfo> listU = u(str);
            if (listU == null || listU.isEmpty()) {
                arrayList.add(creativeInfo);
            } else {
                arrayList.addAll(listU);
                Iterator<CreativeInfo> it = listU.iterator();
                while (it.hasNext()) {
                    it.next().ao();
                }
            }
        }
        Logger.d(this.l, "get CIs by ad id, number of CIs: ", Integer.valueOf(arrayList.size()), ", ad id: ", str);
        return arrayList;
    }

    protected void b(CreativeInfo creativeInfo, String str) {
        Iterator<CreativeInfo> it = t(creativeInfo.L()).iterator();
        while (it.hasNext()) {
            it.next().t(str);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> u(String str) {
        return this.K.get(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> a(int i) {
        CreativeInfo creativeInfoRemove;
        List<CreativeInfo> listRemove;
        ArrayList arrayList = new ArrayList();
        synchronized (this.L) {
            creativeInfoRemove = this.L.remove(Integer.valueOf(i));
        }
        if (creativeInfoRemove != null) {
            arrayList.add(creativeInfoRemove);
            if (creativeInfoRemove.an()) {
                synchronized (this.K) {
                    listRemove = this.K.remove(creativeInfoRemove.L());
                }
                if (listRemove != null) {
                    arrayList.addAll(listRemove);
                }
            }
        }
        Logger.d(this.l, "get CIs by hash code, number of CIs: ", Integer.valueOf(arrayList.size()), ", hash code: ", Integer.valueOf(i));
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> v(String str) {
        List<CreativeInfo> listRemove;
        if (str == null) {
            return null;
        }
        synchronized (this.K) {
            listRemove = this.K.remove(str);
        }
        return listRemove;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> a(String str, String str2, WebView webView) {
        String strA = a(str, str2, new WeakReference<>(webView));
        if (strA != null) {
            return a(webView, strA);
        }
        return new ArrayList();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(String str, String str2, BrandSafetyEvent.AdFormatType adFormatType, Object obj) {
        String strC = c(str2, str2);
        if (strC != null) {
            Logger.printFullVerboseLog(this.l, "handling shown ad by api, format: ", adFormatType, ", ad id: ", strC);
            if (adFormatType == BrandSafetyEvent.AdFormatType.INTER || adFormatType == BrandSafetyEvent.AdFormatType.NATIVE) {
                for (CreativeInfo creativeInfo : t(strC)) {
                    creativeInfo.a(obj);
                    CreativeInfoManager.a(creativeInfo, CreativeInfo.m);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void d(Object obj, Object obj2) {
        CreativeInfo creativeInfoA = a(obj);
        if (creativeInfoA != null) {
            Logger.d(this.l, Logger.FeatureTag.CI_MATCHING, "ad object ready impl, calling set creative in ad finder with ", creativeInfoA);
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(this.U);
            if (adNetworkDiscoveryJ != null) {
                CreativeInfoManager.a(adNetworkDiscoveryJ, creativeInfoA, obj2);
            }
            if ((BrandSafetyUtils.AdType.NATIVE.equals(creativeInfoA.K()) && obj2 == null) ? false : true) {
                s(creativeInfoA.L());
                return;
            }
            return;
        }
        Logger.d(this.l, "ad object ready impl, no CI returned.");
        a(obj, obj2);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(WebView webView, String str, String str2) {
        return str2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(String str, String str2, WebView webView) {
        String strM = com.safedk.android.utils.k.m(str2);
        Logger.d(this.l, "data loaded to webView: ", webView, ", package: ", this.U);
        String strA = a(strM, str, new WeakReference<>(webView));
        Logger.d(this.l, "data loaded to webView ad id ", strA);
        String strA2 = BrandSafetyUtils.a((Object) webView);
        if (strA != null) {
            c(webView, strA);
            return;
        }
        int i = i(str2);
        Logger.d(this.l, "Trying to match by hashcode: ", Integer.valueOf(i));
        List<CreativeInfo> listA = a(i);
        if (!listA.isEmpty()) {
            Logger.d(this.l, Logger.FeatureTag.CI_MATCHING, "match found by hashcode: ", Integer.valueOf(i));
        }
        for (CreativeInfo creativeInfo : listA) {
            Iterator<String> it = n.h(str2).iterator();
            while (it.hasNext()) {
                com.safedk.android.analytics.brandsafety.creatives.g.a(creativeInfo.Q(), webView, it.next(), (Map<String, String>) null);
            }
            creativeInfo.a((Object) webView);
            if (!this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                synchronized (this.J) {
                    this.J.remove(creativeInfo.L());
                }
            }
            if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                SafeDKWebAppInterface.a(strA2);
            }
            if (TextUtils.isEmpty(strA2)) {
                Logger.d(this.l, "webView address is empty - can't link creative info to webview");
            }
            Logger.d(this.l, "linking ", Integer.valueOf(creativeInfo.S()), " to web view ", strA2);
            synchronized (this.M) {
                this.M.put(strA2, creativeInfo);
            }
            if (creativeInfo.K() == BrandSafetyUtils.AdType.INTERSTITIAL || creativeInfo.K() == BrandSafetyUtils.AdType.BANNER || creativeInfo.K() == BrandSafetyUtils.AdType.MREC) {
                CreativeInfoManager.a(creativeInfo, CreativeInfo.j, (String) null, String.valueOf(creativeInfo.S()));
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void s(String str) {
        CreativeInfo creativeInfoRemove;
        Logger.d(this.l, "remove CIs by ad id, started, ci id = ", str);
        if (str == null) {
            return;
        }
        synchronized (this.J) {
            if (this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE)) {
                creativeInfoRemove = this.J.get(str);
                if (creativeInfoRemove != null) {
                    Logger.d(this.l, "remove CIs by ad id, reset expiration time as network support prefetch reuse. ci id = ", creativeInfoRemove.L(), ", ad type = ", creativeInfoRemove.K());
                    List<CreativeInfo> arrayList = this.K.get(str);
                    if (arrayList == null || arrayList.isEmpty()) {
                        arrayList = new ArrayList<>();
                        arrayList.add(creativeInfoRemove);
                    }
                    for (CreativeInfo creativeInfo : arrayList) {
                        creativeInfo.ad();
                        creativeInfo.a(false);
                        creativeInfo.a((Boolean) false);
                    }
                }
            } else {
                creativeInfoRemove = this.J.remove(str);
                if (creativeInfoRemove != null) {
                    Logger.d(this.l, "remove CIs by ad id, ci removed. ci id = ", creativeInfoRemove.L(), ", ad type = ", creativeInfoRemove.K());
                } else {
                    Logger.d(this.l, "remove CIs by ad id, ci not found, id = ", str);
                }
                this.K.remove(str);
            }
        }
        if (creativeInfoRemove != null) {
            creativeInfoRemove.b(this.L);
            creativeInfoRemove.c(this.M);
        }
    }

    protected static boolean a(String str, CreativeInfo creativeInfo, Map<Integer, Set<CreativeInfo>> map) {
        Iterator<Map.Entry<Integer, Set<CreativeInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Set<CreativeInfo>> next = it.next();
            if (next.getValue() != null && next.getValue().contains(creativeInfo)) {
                Logger.d(str, "is matched by media player - removing ci id= ", creativeInfo.L(), ",   video url= ", next.getKey());
                it.remove();
                return true;
            }
        }
        return false;
    }

    protected void c(CreativeInfo creativeInfo, String str) {
    }

    protected void a(CreativeInfo creativeInfo, List<String> list) {
    }

    protected static void b(String str, CreativeInfo creativeInfo, Map<String, CreativeInfo> map) {
        Iterator<Map.Entry<String, CreativeInfo>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, CreativeInfo> next = it.next();
            if (next.getValue() == creativeInfo) {
                Logger.d(str, "remove ci from collection - key to remove: ", next.getKey(), ",    ci to remove: ", creativeInfo.aa());
                it.remove();
            }
        }
    }

    protected static void c(String str, CreativeInfo creativeInfo, Map<?, Set<CreativeInfo>> map) {
        Iterator<Map.Entry<?, Set<CreativeInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<?, Set<CreativeInfo>> next = it.next();
            if (next.getValue() != null && next.getValue().contains(creativeInfo)) {
                Logger.d(str, "remove ci from collection set - key to remove: ", next.getKey(), ",    ci to remove: ", creativeInfo.aa());
                it.remove();
            }
        }
    }

    protected String M(String str) {
        BufferedReader bufferedReader;
        StringBuffer stringBuffer = new StringBuffer();
        InputStream inputStreamOpenStream = null;
        try {
            Logger.d(this.l, "downloadUrl fetching ", str);
            inputStreamOpenStream = new URL(str).openStream();
            bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenStream));
        } catch (Throwable th) {
            try {
                Logger.d(this.l, "Exception in downloadUrl : ", th.getMessage(), th);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
            } catch (Throwable th2) {
                Logger.d(this.l, "Exception in downloadUrl inner : ", th.getMessage(), th);
            }
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            stringBuffer.append(line);
            return stringBuffer.toString();
        }
        inputStreamOpenStream.close();
        return stringBuffer.toString();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(com.safedk.android.analytics.brandsafety.c cVar) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(WebView webView, String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public HashMap<Integer, String> g() {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String w(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void x(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(WebView webView) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo d(Object obj) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void f(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String y(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void g(String str, String str2) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo a(SimpleConcurrentHashSet<String> simpleConcurrentHashSet) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void z(String str) {
        try {
            l.c(str);
        } catch (Exception e2) {
            Logger.d(this.l, "interceptXmlHttpRequest - encountered exception= ", e2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(Object obj) {
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(WeakReference<WebView> weakReference, String str) {
    }

    protected void a(c.a aVar, String str, CreativeInfo creativeInfo) {
        BrandSafetyEvent.AdFormatType adFormatTypeA = aVar != null ? aVar.b : null;
        if (adFormatTypeA == null && creativeInfo != null) {
            adFormatTypeA = BrandSafetyUtils.a(creativeInfo.K());
        }
        if (adFormatTypeA != BrandSafetyEvent.AdFormatType.NATIVE) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.d(this.l, "save native prefetch hash code to ci map - prefetch is empty, discarding ci= ", creativeInfo.aa());
            return;
        }
        int iHashCode = str.hashCode();
        if (!TextUtils.isEmpty(str)) {
            Logger.d(this.l, "save native prefetch hash code to ci map - hash code= ", Integer.valueOf(iHashCode), ",      ci= ", creativeInfo.aa());
            this.S.put(Integer.valueOf(iHashCode), creativeInfo);
        }
    }

    protected CreativeInfo N(String str) {
        String strH = h(str);
        if (TextUtils.isEmpty(strH)) {
            Logger.d(this.l, "get native ci from prefetch hash code - buffer is empty, return null");
            return null;
        }
        int iHashCode = strH.hashCode();
        CreativeInfo creativeInfo = this.S.get(Integer.valueOf(iHashCode));
        String str2 = this.l;
        Object[] objArr = new Object[4];
        objArr[0] = "get native ci from prefetch hash code - hash code= ";
        objArr[1] = Integer.valueOf(iHashCode);
        objArr[2] = ",    ci found= ";
        objArr[3] = creativeInfo != null ? creativeInfo.aa() : null;
        Logger.d(str2, objArr);
        return creativeInfo;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String h(String str) {
        return str;
    }
}
