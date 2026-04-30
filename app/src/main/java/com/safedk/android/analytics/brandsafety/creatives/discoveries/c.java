package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinAdSize;
import com.facebook.internal.ServerProtocol;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.e;
import com.safedk.android.analytics.brandsafety.creatives.infos.AppLovinCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class c extends d {
    private static final String V = "AppLovinDiscovery";
    private static final String W = "json_v3!";
    private static final String X = "ad_size";
    private static final String Y = "ad_format";
    private static final String Z = "REWARD";
    private static final String aA = "HOSTED_HTML_UNIVERSAL";
    private static final String aB = "res1.applovin.com";
    private static final String aC = "/collage";
    private static final String aE = "server_parameters";
    private static final String aF = "ortb_response";
    private static final String aG = "version";
    private static final String aH = "value";
    private static final String aI = "native";
    private static final String aJ = "link";
    private static final String aK = "assets";
    private static final String aL = "title";
    private static final String aM = "text";
    private static final String aN = "img";
    private static final String aO = "id";
    private static final String aP = "type";
    private static final String aQ = "url";
    private static final String aR = "w";
    private static final String aS = "h";
    private static final String aT = "video";
    private static final String aU = "vasttag";
    private static final String aV = "data";
    private static final String aW = "fallback";
    private static final String aX = "clicktrackers";
    private static final String aY = "imptrackers";
    private static final String aZ = "eventtrackers";
    private static final String aa = "ad_type";
    private static final String ab = "REGULAR";
    private static final String ac = "VIDEOA";
    private static final String ad = "zone_id";
    private static final String ae = "event_id";
    private static final String af = "clcodes";
    private static final String ag = "dsp_name";
    private static final String ah = "is_js_tag_ad";
    private static final String ai = "html";
    private static final String aj = "html_template";
    private static final String ak = "status";
    private static final String al = "ads";
    private static final String am = "click_url";
    private static final String an = "&listing=";
    private static final String ao = "video";
    private static final String ap = "ad_id";
    private static final String aq = "clcode";
    private static final String ar = "bid_response";
    private static final String as = "creative_id";
    private static final String at = "adomain";
    private static final String au = "third_party_ad_placement_id";
    private static final String av = "xml";
    private static final String aw = "stream_url";
    private static final String ax = "network_name";
    private static final String ay = "HOSTED_HTML_UNIVERSAL_VIDEO";
    private static final String az = "HOSTED_HTML_UNIVERSAL_REWARD";
    public static final String b = "video";
    private static final String bA = "endcard";
    private static final String bB = "productCatalog";
    private static final String bC = "productCatalogBannerImageUrl";
    private static final String bD = "imageUrl";
    private static MessageDigest bG = null;
    private static final String ba = "click_tracking_urls";
    private static final String bb = "manual";
    private static final String bc = "ad_info";
    private static final String bd = "ad_unit_id";
    private static final String be = "name";
    private static final int bf = 200;
    private static final String bh = "event_type=skip";
    private static final String bi = "exchange=APPLOVIN";
    private static String bj = null;
    private static final int bk = 15;
    private static final String bq = "&current_retry_attempt=";
    private static final String br = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.SafeDKWebAppInterface.logMessage===\"function\"){window.SafeDKWebAppInterface.logMessage(message)}else{console.log(\"SafeDKWebApInterface log object missing\")}}catch(error){}};var isElementOnTop=function(element){var rect=element.getBoundingClientRect();var x=rect.left+rect.width/2;var y=rect.top+rect.height/2;var topElement=document.elementFromPoint(x,y);var result=element===topElement||element.contains(topElement);log(\"is element on top: \"+result);return result};var addObservers=function(){try{var isContainerExpanded=false;var privacyElements=[];var isContainerExpanded=false;var elementBigAd=document.getElementById(\"al_bigAdInfo\");if(elementBigAd){privacyElements.push(elementBigAd)}var elementOutput=document.getElementById(\"al_optout_container_expanded\");if(elementOutput){privacyElements.push(elementOutput);isContainerExpanded=true}var backgroundElements=document.querySelectorAll('div[class^=\"_background_\"]');if(backgroundElements.length>0){for(var i=0;i<backgroundElements.length;i++){privacyElements.push(backgroundElements[i])}}for(var j=0;j<privacyElements.length;j++){var privacyElement=privacyElements[j];if(privacyElement&&privacyElement.style){var displayState=privacyElement.style.display;var visibility=getComputedStyle(privacyElement).visibility;var isVisible=visibility==\"visible\";if(isContainerExpanded&&isVisible){isVisible=privacyElement.offsetWidth!=0&&privacyElement.offsetHeight!=0}var privacyElementText=privacyElement.textContent.trim();var isInstallText=privacyElementText!=null&&privacyElementText.toLowerCase().includes(\"install\");var isSingleWord=privacyElementText.trim().split(/\\s+/).length===1;if((!isSingleWord||!isInstallText)&&(displayState!=\"none\"&&displayState!=\"\"||isVisible)){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}else{if(privacyElement.safedkPrivacyDialogObserver!=true){privacyElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":var isVisible=getComputedStyle(mutation.target).visibility==\"visible\";if(mutation.target.id==\"al_optout_container_expanded\"){isVisible=mutation.target.offsetWidth!=0&&mutation.target.offsetHeight!=0}var composedStyle=getComputedStyle(mutation.target).display;var privacyElementText=privacyElement.textContent.trim();var isInstallText=privacyElementText!=null&&privacyElementText.toLowerCase().includes(\"install\");var isSingleWord=privacyElementText.trim().split(/\\s+/).length===1;if((!isSingleWord||!isInstallText)&&(isVisible||composedStyle==\"block\"||composedStyle!=\"none\"&&displayState!=\"\")){if(typeof window.SafeDKWebAppInterface.requestNoSampling===\"function\"){window.SafeDKWebAppInterface.requestNoSampling(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\",\"class\"]};observer.observe(privacyElement,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}}}}}}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}};addObservers();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){addObservers()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.SafeDKWebAppInterface.postMessage===\"function\"){window.SafeDKWebAppInterface.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface SafeDKWebAppInterface object missing\")}}})();\n";
    private static final String bs = "{PLACEMENT}";
    private static final String bt = "(\\/)([A-Za-z0-9]{8}_)([^'\"\\?]*?['\"\\?])";
    private static final String bu = "(ad[-_A-Za-z_\\/]+[0-9]*[_\\/])(index\\.js)";
    private static final String bv = "(?:file|http[s]?):\\/{2,3}.*?([^\\/'\\\"\\?]*)(['\\\"\\?])";
    private static final String bw = "[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}";
    private static final String bx = "(<head>\\s*)(<script.*?</script>)";
    private static final String by = "open";
    private static final String bz = "redirectUrl";
    public static final String c = "playable";
    public static final String d = "metaData";
    public static final String e = "creativeSetId";
    public static final String f = "ah_parameters";
    public static final String g = "ad.package_name";
    public static final String h = "template";
    public static final String i = ".applovin.com/redirect";
    public static final String j = "n";
    public static final String k = "applovin://com.applovin.sdk/adservice/expand_ad";
    public static final String l = "SSP_MRAID";
    public static final String n = "APPLOVIN_EXCHANGE";
    public static final String o = "APPLOVIN_NETWORK";
    public static final String p = "APPLOVIN_DIRECTSOLD";
    private final ConcurrentHashMap<String, CreativeInfo> bn;
    private final Map<String, a> bo;
    private final LimitedConcurrentHashMap<String, String> bp;
    private static final String[] aD = {"jpeg", "jpg", "png", "gif", "raw"};
    public static final String[] m = {"applovin://com.applovin.sdk/webview_event", "applovin://com.applovin.sdk/save_template_state"};
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> bl = new LimitedConcurrentHashMap<>(15);
    private static final LimitedConcurrentHashMap<String, String> bm = new LimitedConcurrentHashMap<>(15);
    private static final List<String> bE = Arrays.asList("a.applovin.com/4.0/ad", "a.applvn.com/4.0/ad", "a4.applovin.com/4.0/ad", "a4.applvn.com/4.0/ad");
    private static boolean bF = false;
    private static final String bg = "BANNER_NATIVE";
    public static List<String> q = Arrays.asList("BANNER_GRAPHIC_BLANK_UNIFIED", "BANNER_STOREKIT", bg, "BANNER_STOREASSETS");

    static {
        try {
            bG = MessageDigest.getInstance("SHA-256");
        } catch (Throwable th) {
        }
    }

    private static class b {
        private static final int a = 1;
        private static final int b = 2;
        private static final int c = 3;
        private static final int d = 4;
        private static final int e = 5;
        private static final int f = 6;
        private static final int g = 7;
        private static final int h = 8;
        private static final int i = 1;
        private static final int j = 3;
        private static final int k = 1;
        private static final int l = 2;
        private static final int m = 12;
        private static final int n = -1;

        private b() {
        }
    }

    public static void h() {
        bF = true;
    }

    public c() {
        super(h.a, V);
        this.bn = new ConcurrentHashMap<>();
        this.bo = new HashMap();
        this.bp = new LimitedConcurrentHashMap<>(15);
        bj = n.a();
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_MRECS, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_BANNERS, true);
        this.E.b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, br);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION_BY_MAX_EVENT, true);
        this.E.b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, true);
        this.E.b(AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, "APPLOVIN_EXCHANGE");
        this.E.b(AdNetworkConfiguration.DONT_USE_PLACEMENT_ID_IN_BANNER_AD_INFO_KEY, "APPLOVIN_NETWORK_&_APPLOVIN_DIRECTSOLD");
        this.E.a(AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 4800000L);
        this.E.a(AdNetworkConfiguration.BANNER_CI_MAX_AGE, 4800000L);
        AsyncTask.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.c.1
            @Override // java.lang.Runnable
            public void run() {
                com.safedk.android.analytics.brandsafety.creatives.h.a("<vast><ad id=\"stam\"></ad></vast>", false, "");
            }
        });
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> a(String str, String str2, byte[] bArr, Map<String, List<String>> map, a aVar) {
        String strSubstring;
        int iIndexOf = str.indexOf(bq);
        if (iIndexOf <= -1) {
            strSubstring = str;
        } else {
            strSubstring = str.substring(0, iIndexOf);
        }
        return super.a(strSubstring, str2, bArr, map, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027c A[Catch: all -> 0x0482, TryCatch #3 {all -> 0x0482, blocks: (B:129:0x030a, B:132:0x031c, B:134:0x0324, B:135:0x0326, B:136:0x035d, B:138:0x0363, B:140:0x0384, B:143:0x0391, B:145:0x0399, B:97:0x0259, B:99:0x0261, B:101:0x0276, B:104:0x027e, B:106:0x0282, B:108:0x028e, B:111:0x029b, B:113:0x02a7, B:128:0x02f9, B:114:0x02ac, B:116:0x02b8, B:117:0x02bd, B:119:0x02c9, B:120:0x02ce, B:122:0x02da, B:123:0x02df, B:125:0x02eb, B:126:0x02f0, B:103:0x027c), top: B:197:0x0259 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0450  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo>] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> a(java.lang.String r25, java.lang.String r26, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r27, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a r28, byte[] r29) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a(java.lang.String, java.lang.String, java.util.Map, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a, byte[]):java.util.List");
    }

    private void e(CreativeInfo creativeInfo) {
        int i2;
        HashSet<String> hashSetR = creativeInfo.r();
        if (hashSetR == null) {
            i2 = 0;
        } else {
            i2 = 0;
            for (String str : hashSetR) {
                if (str.contains(aB)) {
                    for (String str2 : aD) {
                        if (str.endsWith(str2)) {
                            i2++;
                        }
                    }
                }
            }
        }
        Logger.d(V, "set e-commerce collage ad - counter= ", Integer.valueOf(i2));
        if (i2 >= 3) {
            creativeInfo.c(true);
            creativeInfo.f(aC);
        }
    }

    private String a(JSONObject jSONObject, String str, String str2, String str3) {
        String strReplace = null;
        if (!(str2 != null && str2.startsWith(l))) {
            String strOptString = jSONObject.optString("click_url", null);
            if (strOptString != null && strOptString.startsWith(an)) {
                Logger.d(V, "extract clickUrl - clickUrl extraction from json is invalid, will be set to null. clickUrl= ", strOptString);
            } else {
                strReplace = strOptString;
            }
            if (strReplace == null && !TextUtils.isEmpty(str)) {
                strReplace = F(str);
                if (strReplace == null) {
                    strReplace = a(com.safedk.android.utils.g.a("(market:[^'\"]+)['\"]"), str);
                }
                if (strReplace == null) {
                    strReplace = a(com.safedk.android.utils.g.a("clickUrl: '([^']+)'"), str);
                }
                if (strReplace == null && (strReplace = a(com.safedk.android.utils.g.a("\"URL over\"[ ]href=\"(.*?)\"", 2), str)) != null && strReplace.startsWith("javascript:")) {
                    strReplace = h(strReplace, str);
                }
                if (strReplace == null && str3 != null && q.contains(str3.trim().split(" ")[0])) {
                    strReplace = a(e.f(), str);
                    Logger.d(V, "extract clickUrl - clickUrl ad, ", str3, " = ", strReplace);
                }
            }
            if (strReplace == null && !TextUtils.isEmpty(str)) {
                Logger.d(V, "extract clickUrl - click_url attempting extracting Mraid click url on html ", str);
                Matcher matcher = com.safedk.android.utils.g.a("trackingUrl = (\\'|\\\\\\\"|\\\")(.*?)(\\'|\\\\\\\"|\\\")(;| \\+)", 2).matcher(str);
                if (matcher.find() && matcher.group(2) != null) {
                    try {
                        strReplace = matcher.group(2).replace("\\/", "/");
                        Logger.d(V, "extract clickUrl - click_url extracting via Mraid click url regex : ", strReplace);
                    } catch (Throwable th) {
                        Logger.d(V, "Exception extracting Mraid click url : ", th.getMessage(), th);
                    }
                }
            }
            Logger.d(V, "extract clickUrl - downstream struct: ", str2, " click url is: ", strReplace);
            return strReplace;
        }
        Logger.d(V, "extract clickUrl - SSP Mraid - not extracting click url from prefetch");
        return null;
    }

    public static Pattern C(String str) {
        return com.safedk.android.utils.g.a("function\\s+" + str + ".*?\\{.*?targetUrl\\s*=\\s*\\\\?\\\"(.*?)\\\\?\\\"", 32);
    }

    private String h(String str, String str2) {
        Logger.d(V, "resolve click url started with click url: ", str);
        String strSubstring = str.substring("javascript:".length());
        if (strSubstring.endsWith(";")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (strSubstring.endsWith("()")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
        }
        Matcher matcher = C(strSubstring).matcher(str2);
        if (matcher.find() && matcher.group(1) != null) {
            try {
                str = matcher.group(1);
                Logger.d(V, "resolve click url - click_url extracting via target url regex : ", str);
                return str;
            } catch (Throwable th) {
                Logger.d(V, "Exception extracting resolve click url: ", th.getMessage(), th);
                return str;
            }
        }
        return str;
    }

    private void b(String str, CreativeInfo creativeInfo) {
        try {
            Matcher matcher = com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)script\\s+type=\"application/json\"\\s+id=\"ad-context\"(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)(.*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)/script").matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                String strTrim = matcher.group(1).trim();
                Logger.d(V, strTrim);
                JSONObject jSONObject = new JSONObject(strTrim);
                if (jSONObject.has("open")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("open");
                    if (jSONObject2.has(bz)) {
                        String string = jSONObject2.getString(bz);
                        Logger.d(V, "extract applovin catalog data - found redirect url: ", string);
                        if (TextUtils.isEmpty(creativeInfo.M())) {
                            creativeInfo.a(string, true);
                        }
                    }
                }
                if (jSONObject.has("endcard")) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("endcard");
                    if (jSONObject3.has(bB)) {
                        JSONArray jSONArray = jSONObject3.getJSONArray(bB);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            String string2 = jSONArray.getJSONObject(i2).getString(bD);
                            Logger.d(V, "extract applovin catalog data - found image url: ", string2);
                            creativeInfo.y(string2);
                        }
                    }
                    if (jSONObject3.has(bC)) {
                        String string3 = jSONObject3.getString(bC);
                        Logger.d(V, "extract applovin catalog data - found product catalog: ", string3);
                        creativeInfo.y(string3);
                    }
                }
            }
        } catch (Exception e2) {
            Logger.d(V, "extract applovin catalog data - exception occurred: ", e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    private CreativeInfo a(String str, BrandSafetyUtils.AdType adType, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, JSONObject jSONObject, String str5) throws JSONException {
        String str6;
        String str7;
        String strOptString;
        String str8;
        String string;
        boolean z;
        String str9;
        String strA;
        String strOptString2;
        boolean z2;
        int i2;
        ?? r7;
        int i3;
        String strOptString3 = jSONObject.optString("html");
        ArrayList<String> arrayListO = null;
        if (adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC) {
            String strD = D(strOptString3);
            String strA2 = a(e.h(), strOptString3);
            Logger.printFullVerboseLog(V, "parse ad, prefetch bannerType = ", strA2, ", html hash = ", strD, ", content = ", strOptString3);
            str6 = strD;
            str7 = strA2;
        } else {
            str7 = null;
            str6 = null;
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            strOptString = strOptString3;
        } else {
            strOptString = jSONObject.optString(aj);
        }
        jSONObject.optString(aw);
        String strOptString4 = jSONObject.optString("video");
        if (strOptString4.isEmpty()) {
            strOptString4 = a(e.g(), strOptString);
        }
        String strA3 = a(com.safedk.android.utils.g.a("<script .*id=\"ad-context\">(.*?)</script>"), strOptString);
        if (strA3 != null && com.safedk.android.utils.k.n(strA3)) {
            JSONObject jSONObject2 = new JSONObject(strA3);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("video");
            if (jSONObjectOptJSONObject != null && TextUtils.isEmpty(strOptString4)) {
                strOptString4 = jSONObjectOptJSONObject.optString("url");
            }
            boolean zHas = jSONObject2.has("playable");
            if (jSONObject2.has(d) && jSONObject2.getJSONObject(d).has(e)) {
                string = jSONObject2.getJSONObject(d).getString(e);
            } else {
                string = null;
            }
            Logger.d(V, "parse ad, new template, video: ", strOptString4, ", is playable? ", Boolean.valueOf(zHas), ", creativeId: ", string);
            str8 = strOptString4;
            z = zHas;
        } else {
            str8 = strOptString4;
            string = null;
            z = false;
        }
        String strA4 = a(e.h(), strOptString);
        if (strA4 != null) {
            str9 = strA4.trim() + "/";
        } else if (!z) {
            str9 = strA4;
        } else {
            str9 = "playable/";
        }
        String strA5 = a(jSONObject, strOptString, str9, str7);
        String strG = G(strOptString);
        if (!TextUtils.isEmpty(strG)) {
            strA = strG;
        } else {
            strA = a(jSONObject);
        }
        if (string != null) {
            strOptString2 = string;
        } else {
            strOptString2 = jSONObject.optString("ad_id");
        }
        if (jSONObject.has("network_name") && jSONObject.getString("network_name").equals(CreativeInfoManager.h) && jSONObject.has(ah)) {
            boolean zOptBoolean = jSONObject.optBoolean(ah);
            Logger.d(V, "parse ad, field ", ah, " value is ", Boolean.valueOf(zOptBoolean));
            z2 = zOptBoolean;
        } else {
            z2 = false;
        }
        String str10 = strOptString;
        String str11 = str8;
        String str12 = str7;
        String str13 = str6;
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, strOptString2, strA5, str11, adFormatType, str2, bj, str9, str4, str3, strA, z, z2);
        b(str10, (CreativeInfo) appLovinCreativeInfo);
        if (this.bp.containsKey(str5)) {
            String strRemove = this.bp.remove(str5);
            i2 = 4;
            r7 = 1;
            i3 = 2;
            Logger.d(V, "parse ad - found ad unit id: ", strRemove, ", urlToAdUnitId contains the key url: ", str5);
            appLovinCreativeInfo.g(strRemove);
        } else {
            i2 = 4;
            r7 = 1;
            i3 = 2;
            Logger.printFullVerboseLog(V, "parse ad - urlToAdUnitId contains the key url: ", str5, " the keys are: ", this.bp.keySet());
        }
        Object[] objArr = new Object[i2];
        objArr[0] = "parse ad, adding CI id: ";
        objArr[r7] = str;
        objArr[i3] = ", CI: ";
        objArr[3] = appLovinCreativeInfo;
        Logger.d(V, objArr);
        if (adType.equals(BrandSafetyUtils.AdType.BANNER) || adType.equals(BrandSafetyUtils.AdType.MREC)) {
            String str14 = str2 + "_" + str3 + "_" + h.a;
            synchronized (this.bn) {
                this.bn.put(str14, appLovinCreativeInfo);
                if (str13 != null) {
                    bm.put(str, str13);
                    this.bn.put(str13, appLovinCreativeInfo);
                }
            }
        }
        String strOptString5 = jSONObject.optString(av);
        if (!TextUtils.isEmpty(strOptString5)) {
            a(appLovinCreativeInfo, str5, strOptString5, (boolean) r7);
        }
        appLovinCreativeInfo.b((List<String>) n.f(str10));
        if (!TextUtils.isEmpty(str10)) {
            appLovinCreativeInfo.a(str.hashCode());
        }
        if (n.a(str5, bE) || (str12 != null && str12.contains(bg))) {
            arrayListO = O(str10);
        }
        if (arrayListO != null && arrayListO.size() > 0) {
            for (String str15 : arrayListO) {
                Object[] objArr2 = new Object[i3];
                objArr2[0] = "parse ad, json object text ";
                objArr2[r7] = str15;
                Logger.d(V, objArr2);
                appLovinCreativeInfo.z(str15);
            }
        }
        return appLovinCreativeInfo;
    }

    private String b(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("zone_id")) {
            String string = jSONObject.getString("zone_id");
            Logger.d(V, "generate info - found placement id in zone id - ", string);
            return string;
        }
        return "";
    }

    private CreativeInfo a(String str, BrandSafetyUtils.AdType adType, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        String str5;
        String str6;
        JSONArray jSONArray;
        String str7;
        String strOptString = jSONObject.optString("ad_id");
        JSONObject jSONObject2 = jSONObject.getJSONObject(aF);
        String strOptString2 = jSONObject2.optString("version");
        JSONObject jSONObject3 = jSONObject2.getJSONObject("value");
        int i2 = 2;
        char c2 = 0;
        Logger.d(V, "parse native ad, rendering native ad for oRTB version: ", strOptString2);
        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("native");
        if (jSONObjectOptJSONObject != null) {
            jSONObject3 = jSONObjectOptJSONObject;
        } else {
            Logger.d(V, "parse native ad, no native object, continue...");
        }
        String str8 = "link";
        JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("link");
        JSONArray jSONArray2 = jSONObject3.getJSONArray(aK);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        String strOptString3 = null;
        while (i3 < jSONArray2.length()) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i3);
            if (jSONObject4.has("title")) {
                JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("title");
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString4 = jSONObjectOptJSONObject3.optString("text");
                    if (!strOptString4.isEmpty()) {
                        arrayList.add(CreativeInfo.aK + strOptString4);
                        Object[] objArr = new Object[i2];
                        objArr[c2] = "parse native ad, processed title: ";
                        objArr[1] = strOptString4;
                        Logger.d(V, objArr);
                    }
                }
                str6 = str8;
                jSONArray = jSONArray2;
                str7 = strOptString3;
            } else {
                if (jSONObject4.has(str8)) {
                    jSONObjectOptJSONObject2 = jSONObject4.optJSONObject(str8);
                    str6 = str8;
                    jSONArray = jSONArray2;
                } else {
                    str6 = str8;
                    if (jSONObject4.has("img")) {
                        int iOptInt = jSONObject4.optInt("id", -1);
                        JSONObject jSONObjectOptJSONObject4 = jSONObject4.optJSONObject("img");
                        if (jSONObjectOptJSONObject4 == null) {
                            jSONArray = jSONArray2;
                            str7 = strOptString3;
                        } else {
                            int iOptInt2 = jSONObjectOptJSONObject4.optInt("type", -1);
                            String strOptString5 = jSONObjectOptJSONObject4.optString("url");
                            if (strOptString5.isEmpty()) {
                                jSONArray = jSONArray2;
                                str7 = strOptString3;
                            } else {
                                jSONArray = jSONArray2;
                                if (3 == iOptInt || iOptInt2 == 1) {
                                    str7 = strOptString3;
                                    arrayList.add(CreativeInfo.aM + strOptString5);
                                    Logger.d(V, "parse native ad, processed icon URL: ", strOptString5);
                                } else {
                                    str7 = strOptString3;
                                    if (2 == iOptInt || iOptInt2 == 3) {
                                        arrayList.add(CreativeInfo.aL + strOptString5);
                                        Logger.d(V, "parse native ad, processed main image URL: ", strOptString5);
                                    } else {
                                        Logger.d(V, "parse native ad, unrecognized image: ", jSONObject4);
                                        int iOptInt3 = jSONObjectOptJSONObject4.optInt(aR, -1);
                                        int iOptInt4 = jSONObjectOptJSONObject4.optInt("h", -1);
                                        if (iOptInt3 <= 0 || iOptInt4 <= 0) {
                                            Logger.d(V, "parse native ad, skipping...");
                                        } else if (iOptInt3 / iOptInt4 > 1.0d) {
                                            Logger.d(V, "parse native ad, inferring main image from ", Integer.valueOf(iOptInt3), "x", Integer.valueOf(iOptInt4), ", processed main image URL: ", strOptString5);
                                            arrayList.add(CreativeInfo.aL + strOptString5);
                                        } else {
                                            Logger.d(V, "parse native ad, inferring icon image from ", Integer.valueOf(iOptInt3), "x", Integer.valueOf(iOptInt4), ", processed icon URL: ", strOptString5);
                                            arrayList.add(CreativeInfo.aM + strOptString5);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        jSONArray = jSONArray2;
                        str7 = strOptString3;
                        if (jSONObject4.has("video")) {
                            JSONObject jSONObjectOptJSONObject5 = jSONObject4.optJSONObject("video");
                            if (jSONObjectOptJSONObject5 == null) {
                                strOptString3 = str7;
                            } else {
                                strOptString3 = jSONObjectOptJSONObject5.optString(aU);
                                Logger.d(V, "parse native ad, processed VAST video: ", strOptString3);
                            }
                        } else if (jSONObject4.has("data")) {
                            int iOptInt5 = jSONObject4.optInt("id", -1);
                            JSONObject jSONObjectOptJSONObject6 = jSONObject4.optJSONObject("data");
                            if (jSONObjectOptJSONObject6 != null) {
                                int iOptInt6 = jSONObjectOptJSONObject6.optInt("type", -1);
                                String strOptString6 = jSONObjectOptJSONObject6.optString("value");
                                if (!strOptString6.isEmpty()) {
                                    if (iOptInt5 == 8 || iOptInt6 == 1) {
                                        arrayList.add(CreativeInfo.aQ + strOptString6);
                                        Logger.d(V, "parse native ad, processed advertiser: ", strOptString6);
                                    } else if (iOptInt5 == 4 || iOptInt6 == 2) {
                                        arrayList.add(CreativeInfo.aN + strOptString6);
                                        Logger.d(V, "parse native ad, processed body: ", strOptString6);
                                    } else if (iOptInt5 == 5 || iOptInt6 == 12) {
                                        arrayList.add(CreativeInfo.aO + strOptString6);
                                        Logger.d(V, "parse native ad, processed cta: ", strOptString6);
                                    } else if (iOptInt5 == 6 || iOptInt6 == -1) {
                                        arrayList.add(CreativeInfo.aP + strOptString6);
                                        Logger.d(V, "parse native ad, processed star rating: ", strOptString6);
                                    } else {
                                        Logger.d(V, "parse native ad, skipping unsupported data: ", jSONObject4);
                                    }
                                }
                            }
                        } else {
                            Logger.d(V, "parse native ad, unsupported asset object: ", jSONObject4);
                        }
                    }
                }
                i3++;
                str8 = str6;
                jSONArray2 = jSONArray;
                c2 = 0;
                i2 = 2;
            }
            strOptString3 = str7;
            i3++;
            str8 = str6;
            jSONArray2 = jSONArray;
            c2 = 0;
            i2 = 2;
        }
        String str9 = strOptString3;
        ArrayList arrayList2 = new ArrayList();
        if (jSONObjectOptJSONObject2 == null) {
            str5 = null;
        } else {
            String strOptString7 = jSONObjectOptJSONObject2.optString("url");
            Logger.d(V, "parse native ad, processed click destination URL: ", strOptString7);
            Logger.d(V, "parse native ad, processed click destination backup URL: ", jSONObjectOptJSONObject2.optString(aW));
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray(aX);
            if (jSONArrayOptJSONArray != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    arrayList2.add(jSONArrayOptJSONArray.optString(i4));
                }
                Logger.d(V, "parse native ad, processed click trackers: ", arrayList2);
            }
            str5 = strOptString7;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject3.optJSONArray(aY);
        if (jSONArrayOptJSONArray2 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray2.length(); i5++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i5));
            }
            Logger.d(V, "parse native ad, processed imp trackers: ", arrayList2);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject3.optJSONArray(aZ);
        if (jSONArrayOptJSONArray3 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray3.length(); i6++) {
                if (jSONArrayOptJSONArray3.get(i6) instanceof JSONObject) {
                    JSONObject jSONObject5 = jSONArrayOptJSONArray3.getJSONObject(i6);
                    if (jSONObject5.has("url")) {
                        arrayList2.add(jSONObject5.getString("url"));
                    }
                } else {
                    arrayList2.add(jSONArrayOptJSONArray3.getString(i6));
                }
            }
            Logger.d(V, "parse native ad, processed event trackers: ", arrayList2);
        }
        if (jSONObject.has(ba)) {
            arrayList2.add(jSONObject.getString(ba));
            Logger.d(V, "parse native ad, processed click tracking URLs: ", arrayList2);
        }
        AppLovinCreativeInfo appLovinCreativeInfo = new AppLovinCreativeInfo(adType, str, strOptString, str5, null, adFormatType, str2, bj, null, str3, str4, null, false, false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            appLovinCreativeInfo.A((String) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            appLovinCreativeInfo.x((String) it2.next());
        }
        if (!TextUtils.isEmpty(str9)) {
            a((CreativeInfo) appLovinCreativeInfo, (String) null, str9, false);
            appLovinCreativeInfo.e(CreativeInfo.r);
        }
        Logger.d(V, "parse native ad, new CI detected, ad ID: ", appLovinCreativeInfo.L(), ", event ID: ", appLovinCreativeInfo.n(), ", CI: ", appLovinCreativeInfo);
        return appLovinCreativeInfo;
    }

    private String D(String str) {
        return n.a(bG.digest(n.a(str, com.safedk.android.utils.g.a("(src\\s*=\\s*['\\\"].*?\\/)([A-Za-z0-9]{8}_)(.*?['\\\"\\?])|(url\\(.*?\\/)([A-Za-z0-9]{8}_)(.*?[)\\?])", 2), 2, "").replace(bs, "").replaceAll(bt, "$1$3").replaceAll(bu, "$2").replaceAll(bv, "$1$2").replaceAll(bw, "").replaceAll(bx, "$1").getBytes(Charset.defaultCharset())));
    }

    private ArrayList<String> O(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        String strA = a(com.safedk.android.utils.g.a("<span class=\"banner-title\">(.*?)</span>"), str);
        String strA2 = a(com.safedk.android.utils.g.a("<span class=\"banner-description\">(.*?)</span>"), str);
        Logger.d(V, "found ad text: title=", strA, ", description=", strA2);
        arrayList.add(strA);
        arrayList.add(strA2);
        return arrayList;
    }

    private void a(String str, Map<String, List<String>> map, JSONArray jSONArray, a aVar) throws JSONException {
        String str2;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String strOptString = jSONObject.optString("name");
            String strOptString2 = jSONObject.optString(ar, null);
            String strOptString3 = jSONObject.optString("creative_id", null);
            String strOptString4 = jSONObject.optString("third_party_ad_placement_id");
            String strOptString5 = jSONObject.optString(at, null);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(aE);
            if (jSONObjectOptJSONObject == null) {
                str2 = bb;
            } else {
                String strOptString6 = jSONObjectOptJSONObject.optString("template");
                if (!TextUtils.isEmpty(strOptString6)) {
                    str2 = strOptString6;
                } else {
                    str2 = bb;
                }
            }
            Logger.d(V, "parse Max prefetch response started url=", str, " ,max params = ", aVar.toString());
            a aVar2 = new a(aVar.a, aVar.b, strOptString4, strOptString3, strOptString5, str2);
            if (CreativeInfoManager.a().contains(strOptString)) {
                String strP = P(strOptString2);
                if (strP != null) {
                    Logger.d(V, "parse Max prefetch response ", strOptString, " ", aVar2.b, " base64 bid response is ", strOptString2);
                    CreativeInfoManager.a(strOptString, str, strP, map, aVar2);
                } else {
                    Logger.d(V, "parse Max prefetch response ", strOptString, " bidder ", aVar2.b, ", bid response is clcode ", strOptString2);
                    this.bo.put(strOptString2, aVar2);
                }
            } else if (strOptString2 == null) {
                Logger.d(V, "parse Max prefetch response ", strOptString, " ", aVar2.b, " bid response empty.");
            } else {
                if (CreativeInfoManager.a(CreativeInfoManager.c(strOptString), AdNetworkConfiguration.SHOULD_DECODE_BASE64_PREFECT_RECEIVED_BY_APPLOVIN, false)) {
                    try {
                        strOptString2 = new String(Base64.decode(strOptString2, 0));
                    } catch (Throwable th) {
                        Logger.d(V, "Exception decoding payload : ", th.getMessage(), th);
                    }
                }
                Logger.d(V, "parse Max prefetch response ", strOptString, " ", aVar2.b, " bid response is ", strOptString2);
                CreativeInfoManager.a(strOptString, str, strOptString2, map, aVar2);
            }
        }
    }

    private static String P(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("!");
            if (strArrSplit.length == 2) {
                return new String(Base64.decode(strArrSplit[1], 0));
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(String str, CreativeInfo creativeInfo) {
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean B(String str) {
        Logger.d(V, "should follow get url: ", str);
        return str.contains("4.0/ad");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean b(String str, Bundle bundle) {
        boolean z;
        int iIndexOf = str.indexOf(bq);
        if (iIndexOf <= -1) {
            z = false;
        } else {
            str = J(str.substring(0, iIndexOf));
            if (!this.F.containsKey(new com.safedk.android.analytics.brandsafety.creatives.i(str))) {
                z = false;
            } else {
                z = true;
            }
        }
        boolean z2 = z || str.contains("4.0/ad") || CreativeInfoManager.i(str);
        if (z2) {
            Logger.d(V, "should follow input stream: ", str);
        }
        return z2;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(String str, String str2) {
        return a(str, str2, (WeakReference<WebView>) null);
    }

    private String Q(String str) {
        Logger.d(V, "get ad ID from resource: url is an html doc");
        Matcher matcher = com.safedk.android.utils.g.a("window.al_clcode\\s*=\\s*'(.*?)'").matcher(str);
        if (matcher.find() && matcher.groupCount() >= 1) {
            String strGroup = matcher.group(1);
            Logger.d(V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: found ad id using applovin window clcode pattern in html, adId = ", strGroup);
            return strGroup;
        }
        Matcher matcher2 = com.safedk.android.utils.g.a("\"clcode\"\\s*:\\s*\"(.*?)\"").matcher(str);
        if (matcher2.find() && matcher2.groupCount() >= 1) {
            String strGroup2 = matcher2.group(1);
            Logger.d(V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: found ad id using applovin json clcode pattern in html, adId = ", strGroup2);
            return strGroup2;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, WeakReference<WebView> weakReference) {
        String strQ;
        Logger.printFullVerboseLog(V, "get ad ID from resource started, url: ", str2, ", value: ", str);
        if (str2 != null) {
            try {
                if (com.safedk.android.utils.k.k(str2)) {
                    String strQ2 = Q(str2);
                    if (strQ2 != null) {
                        return strQ2;
                    }
                } else {
                    String[] strArrSplit = str2.split("clcode=");
                    if (strArrSplit.length > 1) {
                        String[] strArrSplit2 = strArrSplit[1].split("\"|\\&|&");
                        if (strArrSplit2.length > 0) {
                            String str3 = strArrSplit2[0];
                            Logger.d(V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH, adId = ", str3);
                            return str3;
                        }
                    } else {
                        Logger.d(V, "get ad ID from resource: cant split string by clcode, url: ", str2);
                    }
                }
                if (str != null && !str.equals(str2) && com.safedk.android.utils.k.k(str) && (strQ = Q(str)) != null) {
                    return strQ;
                }
            } catch (Exception e2) {
                Logger.d(V, "get ad ID from resource: cant extract ad id from: ", str2, e2);
            }
        } else if (str != null) {
            return strQ;
        }
        if (com.safedk.android.utils.k.k(str)) {
            String strD = D(str);
            Logger.d(V, "get ad ID from resource: the banner hash is: ", strD);
            if (bl.containsKey(strD)) {
                Logger.d(V, "get ad ID from resource: bannerHtmlHash already in sourceToWebviewRef map - bannerHtmlHash=", strD);
            }
            if (n.a((Reference<?>) weakReference)) {
                bl.put(strD, weakReference);
            } else {
                Logger.d(V, "get ad id from resource - webview is null, not storing bannerHtmlHash in sourceToWebviewRef");
            }
            if (this.bn.containsKey(strD)) {
                CreativeInfo creativeInfo = this.bn.get(strD);
                if (creativeInfo != null) {
                    String strL = creativeInfo.L();
                    Logger.d(V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH! : id = ", strL, ", ci : ", creativeInfo.aa());
                    if (bm.containsKey(strL)) {
                        Logger.d(V, "get ad ID from resource: ad id already in adIdToSource map - adId=", strL);
                    }
                    bm.put(strL, strD);
                    return strL;
                }
                Logger.d(V, "get ad ID from resource: failed to mach by html hash. will try to extract ad id...");
                String strA = a(com.safedk.android.utils.g.a("\\\"clcode\\\":\\\"(\\S*?)\\\""), str);
                if (strA != null) {
                    Logger.d(V, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource: CI MATCH! : id = ", strA);
                    return strA;
                }
                Logger.d(V, "get ad ID from resource: NO MATCH, can't extract clcode from html");
                return null;
            }
            Logger.d(V, "get ad ID from resource: NO MATCH, putting the banner hash into the sourceToWebviewRef");
            return null;
        }
        Logger.d(V, "get ad ID from resource: NO MATCH, putting the value into sourceToWebviewRef");
        if (n.a((Reference<?>) weakReference)) {
            bl.put(str, weakReference);
            return null;
        }
        Logger.d(V, "get ad id from resource - webview is null, not storing value in sourceToWebviewRef");
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public int i(String str) {
        String strC = c(str, str);
        if (strC == null) {
            return 0;
        }
        Logger.d(V, String.format("ad id %s, hash code: %s, from webview html: %s, ", strC, Integer.valueOf(strC.hashCode()), str));
        return strC.hashCode();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> c() {
        return new HashSet();
    }

    public class a {
        public String a;
        public BrandSafetyEvent.AdFormatType b;
        public String c;
        public String d;
        public String e;
        public String f;

        public a(String str, BrandSafetyEvent.AdFormatType adFormatType, String str2, String str3, String str4, String str5) {
            this.a = str;
            this.b = adFormatType;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
        }

        public a(c cVar, String str, BrandSafetyEvent.AdFormatType adFormatType, String str2) {
            this(str, adFormatType, str2, null, null, null);
        }

        public a(c cVar, String str, BrandSafetyEvent.AdFormatType adFormatType) {
            this(str, adFormatType, null, null, null, null);
        }

        public a(String str) {
            this.a = str;
        }

        public String toString() {
            return "{eventId=" + this.a + ", adFormat=" + this.b + ", placementId=" + this.c + ", creativeId=" + this.d + ", adDomain=" + this.e + AbstractJsonLexerKt.END_OBJ;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (this.bn.containsKey(str)) {
                Logger.d(V, "match info started, complex key = ", str, " , banner CIs key set = ", this.bn.keySet());
                CreativeInfo creativeInfo = this.bn.get(str);
                if (creativeInfo == null) {
                    return creativeInfo;
                }
                Logger.d(V, "match info found, banner CI: ", creativeInfo.aa());
                return creativeInfo;
            }
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public void i() {
        super.i();
        com.safedk.android.utils.e.a(this.bn, "AppLovinDiscovery:bannerCreativeInfos");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean a(View view) {
        return g(view);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean b(View view) {
        return h(view);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public RedirectDetails.RedirectType l(String str) {
        if (str != null) {
            if (str.contains(i)) {
                return RedirectDetails.RedirectType.REDIRECT;
            }
            if (str.contains(k)) {
                return RedirectDetails.RedirectType.EXPAND;
            }
            for (String str2 : m) {
                if (str.startsWith(str2)) {
                    return null;
                }
            }
        }
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String m(String str) {
        if (str != null) {
            if (str.contains(i)) {
                return com.safedk.android.utils.k.d(str, "n");
            }
            if (str.contains(k)) {
                return null;
            }
        }
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public BrandSafetyUtils.AdType f(View view) {
        if (view instanceof AppLovinAdView) {
            AppLovinAdSize size = ((AppLovinAdView) view).getSize();
            if (size.equals(AppLovinAdSize.BANNER) || size.equals(AppLovinAdSize.LEADER)) {
                return BrandSafetyUtils.AdType.BANNER;
            }
            if (size.equals(AppLovinAdSize.MREC)) {
                return BrandSafetyUtils.AdType.MREC;
            }
            if (size.equals(AppLovinAdSize.INTERSTITIAL)) {
                return BrandSafetyUtils.AdType.INTERSTITIAL;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static Bundle a(MaxAd maxAd) {
        Class<?> superclass = maxAd.getClass();
        ArrayList<Field> arrayList = new ArrayList();
        do {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                break;
            }
        } while (superclass.getName().startsWith(h.a));
        String string = null;
        String strC = null;
        String string2 = null;
        for (Field field : arrayList) {
            field.setAccessible(true);
            try {
                Object obj = field.get(maxAd);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject.has("event_id")) {
                        string = jSONObject.getString("event_id");
                    }
                    if (jSONObject.has(ar)) {
                        strC = CreativeInfoManager.c(jSONObject.getString("name"));
                        string2 = jSONObject.getString(ar);
                    } else if (jSONObject.has("name")) {
                        String strOptString = jSONObject.optString("name");
                        if (!TextUtils.isEmpty(strOptString)) {
                            String strC2 = CreativeInfoManager.c(strOptString);
                            if (CreativeInfoManager.a(strC2, AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false)) {
                                string2 = "";
                                strC = strC2;
                            }
                        }
                    }
                }
                if (string != null && strC != null && string2 != null) {
                    Logger.d(V, "extract data from Max ad, event ID: ", string, ", sdk: ", strC, ", bid response: ", string2);
                    Bundle bundle = new Bundle();
                    bundle.putString("eventId", string);
                    bundle.putString(ServerProtocol.DIALOG_PARAM_SDK_VERSION, strC);
                    bundle.putString("bidResponse", string2);
                    return bundle;
                }
            } catch (IllegalAccessException e2) {
                Logger.e(V, "extract data from Max ad exception: ", e2.getMessage(), e2);
            } catch (Throwable th) {
                Logger.e(V, "extract data from Max ad exception: ", th.getMessage(), th);
            }
        }
        return null;
    }

    protected String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getJSONObject(f).getString(g);
        } catch (JSONException e2) {
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean g(String str) {
        Iterator<String> it = CreativeInfoManager.j.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, byte[] bArr) {
        if (!g(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            if (com.safedk.android.utils.k.n(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                Logger.printFullVerboseLog(V, "handle on request sent - parsing json. url: ", str, ", content: ", str2);
                if (jSONObject.has(bc)) {
                    Logger.d(V, "handle on request sent - applovin request json has ad info");
                    JSONObject jSONObject2 = jSONObject.getJSONObject(bc);
                    if (jSONObject2.has(bd)) {
                        String string = jSONObject2.getString(bd);
                        Logger.d(V, "handle on request sent - found ad unit id ", string, " inside the request");
                        this.bp.put(str, string);
                        return null;
                    }
                }
            } else {
                Logger.d(V, "handle on request sent - content is not json. content = ", str2);
            }
        } catch (Throwable th) {
            Logger.printFullVerboseLog(V, "handle on request sent - exception occurred: ", th.getMessage());
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean n(String str) {
        if (!bm.containsKey(str)) {
            Logger.d(V, "try reverse matching with ad id - ad id ", str, " is not in the ad id to source keys: ", bm.keySet());
            return false;
        }
        return a(bm.get(str), h.a, bl, this.bn, d.s);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void o(String str) {
        String strRemove = bm.remove(str);
        Logger.d(V, "clean resources started with ad id: ", str, ", and source is: ", strRemove);
        if (strRemove != null) {
            bl.remove(strRemove);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(String str) {
        try {
            Logger.d(V, "on json object detected started ", ", isOnUiThread = ", Boolean.valueOf(n.c()));
            if (str.contains("\"ads\"")) {
                CreativeInfoManager.a(this.U, "@!1:ad_fetch@!", str, (Map<String, List<String>>) null);
            }
        } catch (Throwable th) {
            Logger.e(V, "Exception in json object detected", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && str.contains(bi) && str.contains(bh)) {
            Logger.d(V, "handle webview response - webview= ", webView, ", calling setOnEndcardDisplayed");
            CreativeInfoManager.a(this.U, BrandSafetyUtils.a((Object) webView), true, "url");
            CreativeInfoManager.f(this.U);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String h(String str) {
        return P(str);
    }
}
