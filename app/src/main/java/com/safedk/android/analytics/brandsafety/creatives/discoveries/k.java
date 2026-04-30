package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.mbridge.msdk.out.MBConfiguration;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.c;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.l;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.MintegralCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.e;
import com.safedk.android.utils.h;
import com.smartdigimkt.m6.a;
import com.thinkup.core.common.n.mo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class k extends d {
    private static final String c = "MintegralDiscovery";
    private static final String i = "url";
    private static final String j = "http";
    private static final String k = "mof_data";
    private static final String l = "crt_rid";
    private static final String m = "impressionURL";
    private static final String n = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(message)}else{console.log(\"SafeDKWebApInterface safedkDebug object missing\")}}catch(error){}};var lookForPrivacyPolicy=function(){try{var isPrivacyPolicy=document.getElementsByClassName(\"g-dialog-contianer\").length>0;if(isPrivacyPolicy){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}};lookForPrivacyPolicy();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){lookForPrivacyPolicy()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}})();\n";
    private static Map<String, CreativeInfo> o;
    private static final String d = ".rayjump.com/openapi/ad";
    private static final String e = ".rayjump.com/load";
    private static final String f = "mtgglobals.com/load";
    private static final String g = "mtgglobals.com/openapi/ad/v3";
    private static final List<String> h = Arrays.asList(d, e, f, g, l.i, l.j, l.k);
    private static final Set<String> p = new HashSet();
    public static final Map<String, c.a> b = new HashMap();

    private void h() {
        this.E.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, true);
        this.E.b(AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, true);
        this.E.b(AdNetworkConfiguration.SHOULD_REPORT_AD_ID_ON_CI_CREATION, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SHOULD_IGNORE_BANNER_MULTI_AD_DID_CLICK_EVENT, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.E.b(AdNetworkConfiguration.SET_AD_FORMAT_FROM_APPLOVIN_BUNDLE, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.E.b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, n);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
    }

    private void k() {
        try {
            if (CreativeInfoManager.l) {
                o = new ConcurrentHashMap();
            } else {
                PersistentConcurrentHashMap persistentConcurrentHashMap = new PersistentConcurrentHashMap("MintegralDiscovery_kToCInfo");
                o = persistentConcurrentHashMap;
                Logger.d(c, "generate collections - k to Ci info loaded, keyset=", persistentConcurrentHashMap.keySet());
            }
        } catch (InvalidParameterException e2) {
            Logger.e(c, "generate collections - error initializing caching will not be available", e2);
        }
    }

    public k() {
        super(h.o, c);
        h();
        k();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar, byte[] bArr) throws JSONException {
        JSONObject jSONObject;
        Object[] objArr = new Object[6];
        objArr[0] = "generate info - started, url: ";
        objArr[1] = str;
        objArr[2] = ", maxParams = ";
        objArr[3] = aVar;
        objArr[4] = ", buffer size: ";
        objArr[5] = str2 == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(str2.length());
        Logger.d(c, objArr);
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e2) {
            Logger.d(c, "generate info - not a valid JSON string: ", e2.getMessage());
            jSONObject = null;
        } catch (Throwable th) {
            Logger.d(c, "generate info - not a valid JSON string: ", th.getMessage(), th);
            jSONObject = null;
        }
        if (jSONObject == null) {
            if (aVar != null) {
                Logger.d(c, "generate info - saving max params of native ad. token id= ", str2, ", max params= ", aVar);
                b.put(str2, aVar);
            }
            Logger.d(c, "generate info - obj is null, skipping.");
            return null;
        }
        int i2 = jSONObject.getInt("status");
        if (i2 != 1) {
            Logger.d(c, "generate info - status is not okay, skipping. status= ", Integer.valueOf(i2));
            return null;
        }
        if (!jSONObject.has("data")) {
            Logger.d(c, "generate info - JSON object does not contain a 'data' key. this is not s prefetch");
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        if (!a(jSONObject2) && !b(str, jSONObject2)) {
            Logger.d(c, "generate info - invalid ad type= ", Integer.valueOf(l.d(jSONObject2)));
            return null;
        }
        if (!l.a(jSONObject2)) {
            List<CreativeInfo> listA = l.a(jSONObject2, (CreativeInfo) null, this.I, b.get(str));
            a(listA);
            a(str, listA);
            return listA;
        }
        Logger.d(c, "generate info - data object is complementary prefetch");
        a(str, jSONObject2);
        return null;
    }

    private void a(List<CreativeInfo> list) {
        for (CreativeInfo creativeInfo : list) {
            if (creativeInfo instanceof MintegralCreativeInfo) {
                MintegralCreativeInfo mintegralCreativeInfo = (MintegralCreativeInfo) creativeInfo;
                synchronized (o) {
                    o.put(mintegralCreativeInfo.as(), creativeInfo);
                }
                Logger.d(c, "save creative info - adding CI to k map, key: ", mintegralCreativeInfo.as(), ", new map size: ", Integer.valueOf(o.size()));
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x00c4
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private void a(java.lang.String r9, org.json.JSONObject r10) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.k.a(java.lang.String, org.json.JSONObject):void");
    }

    private static boolean a(JSONObject jSONObject) {
        int iD = l.d(jSONObject);
        boolean z = iD == 287 || iD == 94 || iD == 296 || iD == 295;
        Logger.d(c, "is supported ad type - returning= ", Boolean.valueOf(z));
        return z;
    }

    private static boolean b(String str, JSONObject jSONObject) {
        return l.d(jSONObject) == 42 && b.containsKey(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        CreativeInfo creativeInfo;
        Logger.d(c, "match info - started. ad instance= ", obj);
        if (obj == null) {
            Logger.d(c, "match info - ad instance is null, returning.");
            return null;
        }
        String str = (String) obj;
        synchronized (this.J) {
            creativeInfo = this.J.get(str);
        }
        return creativeInfo;
    }

    public static String C(String str) {
        l.a aVarD = l.d(str);
        if (aVarD == null) {
            return null;
        }
        return l.a(aVarD);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        Logger.d(c, "get creative info after media player start call - player id= ", Integer.valueOf(iIdentityHashCode));
        return c((String) null, String.valueOf(iIdentityHashCode));
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(String str, String str2) {
        Logger.d(c, "get ad id from resource - started, value: ", str, ", ad ID:", str2);
        if (str2 != null && !str2.startsWith("http")) {
            return str2;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean e(View view) {
        if (!super.e(view) && !view.getClass().getName().startsWith(MBConfiguration.LOG_TAG)) {
            return false;
        }
        Logger.d(c, "is ad view: ", view.getClass().getName(), " is a Mintegral ad content view");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<String> j() {
        return Arrays.asList(MBConfiguration.LOG_TAG);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(BrandSafetyUtils.AdType adType, Object obj, String str) {
        if ((obj instanceof String) && str.equals(m)) {
            String string = obj.toString();
            Logger.d(c, "extract ad info - impression url: ", string);
            String strC = C(string);
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    private static boolean D(String str) {
        boolean z;
        Iterator<String> it = h.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (str.contains(it.next())) {
                z = true;
                break;
            }
        }
        Logger.d(c, "should follow url - returning= ", Boolean.valueOf(z), ", url= ", str);
        return z;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean B(String str) {
        boolean zD = D(str);
        Logger.d(c, "should follow get url impl - returning= ", Boolean.valueOf(zD), ", url= ", str);
        return zD;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean b(String str, Bundle bundle) {
        boolean zD = D(str);
        Logger.d(c, "should follow input stream impl - returning= ", Boolean.valueOf(zD), ", url= ", str);
        return zD;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> c() {
        return new HashSet();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        Logger.d(c, "get webView resource matching method - returning= ", AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP);
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean k(String str) {
        Logger.d(c, "should ignore redirect url - ignoring redirect url: ", str);
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public void i() {
        super.i();
        e.a(o, "MintegralDiscovery:kToCInfo");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(String str) {
        if (str.contains("\"status\"") && str.contains("\"ad_type\"")) {
            Logger.printFullVerboseLog(c, Logger.FeatureTag.PREFETCH, "on JsonObject detected: ", str);
            CreativeInfoManager.a(this.U, "@!1:ad_fetch@!", str, (Map<String, List<String>>) null);
        }
    }

    public static void a(Object obj, JSONObject jSONObject) {
        String strF = f(obj);
        Logger.d(c, "on mintegral native controller - token id found= ", strF);
        if (!TextUtils.isEmpty(strF)) {
            CreativeInfoManager.a(h.o, strF, jSONObject.toString(), (Map<String, List<String>>) null);
        }
    }

    private static String f(Object obj) {
        if (obj != null && obj.getClass().getSuperclass() != null) {
            for (Field field : obj.getClass().getSuperclass().getDeclaredFields()) {
                field.setAccessible(true);
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 instanceof String) {
                        return (String) obj2;
                    }
                    continue;
                } catch (Exception e2) {
                    Logger.d(c, "get token id from controller - exception= ", e2);
                }
            }
            return null;
        }
        return null;
    }

    private static void a(String str, List<CreativeInfo> list) {
        c.a aVarRemove = b.remove(str);
        Logger.d(c, "handle native ci - max param found= ", aVarRemove);
        if (aVarRemove != null) {
            for (CreativeInfo creativeInfo : list) {
                creativeInfo.h(aVarRemove.a);
                creativeInfo.j(aVarRemove.c);
                if (aVarRemove.b == BrandSafetyEvent.AdFormatType.NATIVE) {
                    creativeInfo.r(str);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<String> e() {
        List<String> listE = super.e();
        listE.add("url");
        return listE;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(WeakReference<WebView> weakReference, String str) {
        if (weakReference == null || weakReference.get() == null || str == null) {
            return;
        }
        WebView webView = weakReference.get();
        try {
            Matcher matcher = com.safedk.android.utils.g.a("(.+?)://(.+?):(.+?)/(.+?)\\?(.*)?").matcher(str);
            if (!matcher.find()) {
                if (str.startsWith(t.m)) {
                    String strB = com.safedk.android.utils.k.b(str);
                    String strD = com.safedk.android.utils.k.d(str, "url");
                    if ("open".equals(strB) || "expand".equals(strB)) {
                        RedirectDetails.RedirectType redirectType = "expand".equals(strB) ? RedirectDetails.RedirectType.EXPAND : RedirectDetails.RedirectType.REDIRECT;
                        Logger.d(c, "on JS prompt, webview: ", webView, ", url: ", strD, ", command: mraid.js.", strB);
                        BrandSafetyUtils.a(h.o, webView, strD, redirectType, "mraid.js." + strB);
                        return;
                    }
                    return;
                }
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            String strGroup3 = matcher.group(4);
            String strGroup4 = matcher.group(5);
            Logger.d(c, "on JS prompt, object: ", strGroup2, ", command: ", strGroup3, ", jsonParams: ", strGroup4);
            if ("mv".equals(strGroup) && ("click".equals(strGroup3) || a.r.v.equals(strGroup3))) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strGroup4).optJSONObject("pt");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("click_url");
                    Logger.d(c, "on JS prompt, webview: ", webView, ", url: ", strOptString, ", command: ", strGroup, mo.ono, strGroup3);
                    BrandSafetyUtils.a(h.o, webView, strOptString, RedirectDetails.RedirectType.REDIRECT, strGroup + mo.ono + strGroup3);
                }
            } else if (("mv".equals(strGroup) && "openUrl".equals(strGroup3)) || ("mraid".equals(strGroup) && ("open".equals(strGroup3) || "expand".equals(strGroup3)))) {
                String strOptString2 = new JSONObject(strGroup4).optString("url");
                RedirectDetails.RedirectType redirectType2 = "expand".equals(strGroup3) ? RedirectDetails.RedirectType.EXPAND : RedirectDetails.RedirectType.REDIRECT;
                Logger.d(c, "on JS prompt, webview: ", webView, ", url: ", strOptString2, ", command: ", strGroup, mo.ono, strGroup3);
                BrandSafetyUtils.a(h.o, webView, strOptString2, redirectType2, strGroup + mo.ono + strGroup3);
            }
        } catch (Exception e2) {
            Logger.d(c, "on JS prompt exception, webview: ", webView, e2);
        }
    }
}
