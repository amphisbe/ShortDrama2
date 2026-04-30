package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.c;
import com.safedk.android.analytics.brandsafety.creatives.h;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.InMobiCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.e;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class g extends d {
    private static final String V = "landingUrl";
    private static final String W = "landingPageUrl";
    private static final String X = "mainLink";
    private static final String Y = "onClick";
    private static final String Z = "markupType";
    private static final String aA = "star";
    private static final String aB = "impressionTrackers";
    private static final String aC = "com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL";
    private static final String aD = "com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX";
    private static final String aE = "text";
    private static final String aF = "url";
    private static final String aG = "media";
    private static final String aH = "image";
    private static final String aI = "assets";
    private static final String aJ = "video";
    private static final String aK = "type";
    private static final String aL = "vastTag";
    private static final String aM = "itemUrl";
    private static final float aN = 0.3f;
    private static final int aV = 50;
    private static final String aY = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(message)}else{console.log(\"SafeDKWebApInterface safedkDebug object missing\")}}catch(error){}};var lookForPrivacyPolicy=function(){try{var isPrivacyPolicy=document.querySelectorAll('[class^=\"overlay svelte-\"]').length>0;isPrivacyPolicy=isPrivacyPolicy||document.querySelectorAll('[class^=\"rate-ad svelte-\"]').length>0;isPrivacyPolicy=isPrivacyPolicy||document.querySelectorAll('[class*=\"reporting-container\"]').length>0;isPrivacyPolicy=isPrivacyPolicy||document.querySelectorAll('main.overlay.full-screen-ad-report[class*=\"svelte-\"]').length>0;if(isPrivacyPolicy&&!isPrivacyPolicyReported){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0);isPrivacyPolicyReported=true}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}};var isPrivacyPolicyReported=false;lookForPrivacyPolicy();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){lookForPrivacyPolicy()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}})();\n";
    private static final String aa = "inmobiJson";
    private static final String ab = "requestId";
    private static final String ac = ".w.inmobi.com/c.asm/";
    private static final String ad = "banner";
    private static final String ae = "mrec";
    private static final String af = "ads.inmobi.com/sdk";
    private static final String ag = "client-request-id";
    private static final String ah = "mk-ad-slot";
    private static final String ai = "im-plid";
    private static final String aj = "adtype";
    private static final String ak = "creativeType";
    private static final String al = "metaInfo";
    private static final String am = "omsdkInfo";
    private static final String an = "macros";
    private static final String ao = "$PLACEMENT_DIMENSION";
    private static final String ap = "content";
    private static final String aq = "trackers";
    private static final String ar = "title";
    private static final String as = "screenshots";
    private static final String at = "url";
    private static final String au = "icon";
    private static final String av = "iconUrl";
    private static final String aw = "description";
    private static final String ax = "cta";
    private static final String ay = "ctaText";
    private static final String az = "rating";
    public static final String b = "contextData";
    public static final String c = "advertisedContent";
    private static final String d = "InMobiDiscovery";
    private static final String e = "rootContainer";
    private static final String f = "assetValue";
    private static final String g = "placementId";
    private static final String h = "ads";
    private static final String i = "adSets";
    private static final String j = "creativeId";
    private static final String k = "impressionId";
    private static final String l = "bidBundle";
    private static final String m = "pubContent";
    private static final String n = "passThroughJson";
    private static final String o = "adContent";
    private static final String p = "trackingInfo";
    private static final String q = "assetsObject";
    private static final Map<String, com.safedk.android.analytics.brandsafety.creatives.i> aO = new HashMap();
    private static final Map<String, CreativeInfo> aP = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> aQ = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> aR = new ConcurrentHashMap();
    private static final Map<String, CreativeInfo> aS = new ConcurrentHashMap();
    private static final Map<String, String> aT = new ConcurrentHashMap();
    private static final Map<String, String> aU = new ConcurrentHashMap();
    private static final Map<String, String> aW = new LimitedConcurrentHashMap(50);
    private static final Map<String, WeakReference<WebView>> aX = new LimitedConcurrentHashMap(50);

    public g() {
        super(h.i, d);
        this.E.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.E.b(AdNetworkConfiguration.SHOULD_UPDATE_CREATIVE_INFO_FROM_VAST, false);
        this.E.b(AdNetworkConfiguration.SUPPORTS_GZIP_CONTENT, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, true);
        this.E.a(AdNetworkConfiguration.BITMAP_SCAN_BOTTOM_MARGIN_PERCENT, aN);
        this.E.b(AdNetworkConfiguration.BITMAP_SCAN_SHOULD_CHECK_FOR_GREYSCALE, true);
        this.E.b(AdNetworkConfiguration.ENFORCE_CLOSE_INPUT_STREAM_VAST_IN_VAST, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.AVOID_CLEANING_PENDING_CI_LIST_ON_AD_END, true);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_INTERNAL_BROWSER_OPENS_IN_SAME_ACTIVITY, true);
        this.E.b(AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, true);
        this.E.b(AdNetworkConfiguration.SHOULD_USE_EARLY_VAST_AD_TAG_URI_PARSING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.DOWNLOAD_INNER_VAST_URL_IF_NOT_LOADED, true);
        this.E.b(AdNetworkConfiguration.SHOULD_CALL_RESOURCE_LOADED_FROM_SHOULD_INTERCEPT_REQUEST, true);
        this.E.b(AdNetworkConfiguration.INJECT_SCRIPTS_IF_URL_IS_NULL, true);
        this.E.b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, aY);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar, byte[] bArr) {
        InMobiCreativeInfo inMobiCreativeInfo;
        Object[] objArr = new Object[6];
        objArr[0] = "generate info started, url: ";
        objArr[1] = str;
        objArr[2] = ", event id: ";
        objArr[3] = aVar == null ? "" : aVar.a;
        objArr[4] = ", buffer size: ";
        objArr[5] = str2 == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(str2.length());
        Logger.d(d, objArr);
        if (n.n(str2)) {
            if (O(str2)) {
                Logger.d(d, "generate info - InMobi prefetch");
                return a(str, str2, map, aVar);
            }
            return h(str, str2);
        }
        Logger.d(d, "generate info - InMobi pubContent, url: ", str);
        synchronized (aP) {
            inMobiCreativeInfo = (InMobiCreativeInfo) aP.remove(str);
        }
        if (inMobiCreativeInfo != null) {
            return a(str, str2, inMobiCreativeInfo, "", true);
        }
        Logger.d(d, "generate info - not a valid JSON string");
        return new ArrayList();
    }

    private List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar) {
        JSONObject jSONObject;
        String str3;
        String str4;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        String strOptString;
        BrandSafetyUtils.AdType adTypeC;
        BrandSafetyUtils.AdType adType;
        JSONArray jSONArray2;
        String str5;
        String str6;
        JSONObject jSONObject3;
        int i2;
        String str7;
        String str8;
        int i3;
        List<CreativeInfo> listA;
        JSONObject jSONObject4;
        String str9;
        BrandSafetyUtils.AdType adTypeC2;
        ArrayList arrayList = new ArrayList();
        char c2 = 2;
        char c3 = 0;
        char c4 = 1;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Throwable th) {
            Logger.e(d, "error: ", th.getMessage(), th);
        }
        if (jSONObject.has("requestId") && (jSONObject.has(i) || jSONObject.has("ads"))) {
            if (jSONObject.getJSONArray(i).length() == 0) {
                Logger.d(d, "generate info - ad sets array is empty, skipping");
                return arrayList;
            }
            if (!jSONObject.has("requestId")) {
                str3 = null;
            } else {
                String string = jSONObject.getString("requestId");
                Logger.d(d, "generate info - request id: ", string);
                str3 = string;
            }
            if (!jSONObject.has("placementId")) {
                str4 = null;
            } else {
                String string2 = jSONObject.getString("placementId");
                Logger.d(d, "generate info - placement id: ", string2);
                str4 = string2;
            }
            Object[] objArr = new Object[8];
            objArr[0] = "generate info - url: ";
            objArr[1] = str;
            objArr[2] = " , Headers: ";
            objArr[3] = map != null ? map.toString() : AbstractJsonLexerKt.NULL;
            int i4 = 4;
            objArr[4] = ", buffer size: ";
            objArr[5] = str2 == null ? "0" : Integer.valueOf(str2.length());
            objArr[6] = " , buffer: ";
            objArr[7] = str2;
            Logger.printFullVerboseLog(d, objArr);
            if (!jSONObject.has(i)) {
                jSONObject2 = null;
            } else {
                JSONArray jSONArray3 = jSONObject.getJSONArray(i);
                Logger.d(d, "generate info - ad sets : ", Integer.valueOf(jSONArray3.length()), " items");
                if (jSONArray3.length() > 0) {
                    jSONObject2 = jSONArray3.getJSONObject(0);
                } else {
                    Logger.d(d, "generate info - ad sets element has no items");
                    return arrayList;
                }
            }
            if (jSONObject2 != null) {
                jSONArray = jSONObject2.getJSONArray("ads");
            } else if (jSONObject.has("ads") && (jSONObject.get("ads") instanceof JSONArray)) {
                jSONArray = jSONObject.getJSONArray("ads");
            } else {
                Logger.d(d, "generate info - ads element has no items or is not an array");
                return arrayList;
            }
            int i5 = 0;
            while (i5 < jSONArray.length()) {
                JSONObject jSONObject5 = jSONArray.getJSONObject(i5);
                String string3 = jSONObject5.getString(j);
                String string4 = jSONObject5.getString(k);
                Object[] objArr2 = new Object[i4];
                objArr2[c3] = "generate info - impression id: ";
                objArr2[c4] = string4;
                objArr2[c2] = ", creative id: ";
                objArr2[3] = string3;
                Logger.d(d, objArr2);
                JSONObject jSONObjectOptJSONObject = jSONObject5.optJSONObject(b);
                if (jSONObjectOptJSONObject == null) {
                    strOptString = null;
                } else {
                    strOptString = jSONObjectOptJSONObject.optString(c);
                }
                if (str3 != null && aU.containsKey(str4)) {
                    String str10 = aU.get(str4);
                    Object[] objArr3 = new Object[i4];
                    objArr3[c3] = "generate info - placement id to ad type list contains ad type ";
                    objArr3[c4] = str10;
                    objArr3[2] = " for placement id ";
                    objArr3[3] = str4;
                    Logger.d(d, objArr3);
                    if (str10.equals("banner")) {
                        adTypeC2 = c(jSONObject5);
                        if (adTypeC2 == null) {
                            adTypeC2 = BrandSafetyUtils.AdType.BANNER;
                        }
                    } else if (str10.equals("mrec")) {
                        adTypeC2 = BrandSafetyUtils.AdType.MREC;
                    } else {
                        adTypeC2 = BrandSafetyUtils.AdType.INTERSTITIAL;
                    }
                    adType = adTypeC2;
                } else if (aVar != null && (aVar.b == BrandSafetyEvent.AdFormatType.BANNER || aVar.b == BrandSafetyEvent.AdFormatType.LEADER)) {
                    adType = BrandSafetyUtils.AdType.BANNER;
                } else if (aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.MREC) {
                    adType = BrandSafetyUtils.AdType.MREC;
                } else if (aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.NATIVE) {
                    adType = BrandSafetyUtils.AdType.NATIVE;
                } else if ((aVar == null || (aVar.b != BrandSafetyEvent.AdFormatType.INTER && aVar.b != BrandSafetyEvent.AdFormatType.REWARD)) && (adTypeC = c(jSONObject5)) != null) {
                    adType = adTypeC;
                } else {
                    adType = BrandSafetyUtils.AdType.INTERSTITIAL;
                }
                Object[] objArr4 = new Object[2];
                objArr4[c3] = "generate info - ad type: ";
                objArr4[c4] = adType != null ? adType.name() : AbstractJsonLexerKt.NULL;
                Logger.d(d, objArr4);
                InMobiCreativeInfo inMobiCreativeInfo = new InMobiCreativeInfo(string4, string3, str4, this.I, adType, jSONArray.length(), aVar == null ? null : aVar.b, aVar == null ? null : aVar.a, strOptString);
                boolean zA = a(jSONObject5);
                String string5 = jSONObject5.getString(m);
                String strC = C(string5);
                ArrayList arrayList2 = new ArrayList();
                if (n.a((Object) string5)) {
                    inMobiCreativeInfo.u("pubContentUrl=" + string5);
                    jSONArray2 = jSONArray;
                    Logger.d(d, "generate info - adding pubContent URL to follow: ", string5);
                    synchronized (aP) {
                        aP.put(string5, inMobiCreativeInfo);
                    }
                    aW.put(string5, inMobiCreativeInfo.L());
                    arrayList2.add(inMobiCreativeInfo);
                    str5 = string4;
                    jSONObject3 = jSONObject5;
                    i2 = i5;
                    str7 = str4;
                    listA = arrayList2;
                    str8 = str3;
                    i3 = 8;
                    str6 = string3;
                } else {
                    jSONArray2 = jSONArray;
                    if (adType == BrandSafetyUtils.AdType.NATIVE) {
                        String strA = a(inMobiCreativeInfo, jSONObject5, true);
                        if (strC != null) {
                            i2 = i5;
                            str8 = str3;
                            i3 = 8;
                            str6 = string3;
                            str7 = str4;
                            listA = a(str, strC, inMobiCreativeInfo, strA, true);
                            str5 = string4;
                            jSONObject4 = jSONObject5;
                        } else {
                            str5 = string4;
                            i2 = i5;
                            str7 = str4;
                            listA = arrayList2;
                            str8 = str3;
                            i3 = 8;
                            str6 = string3;
                            jSONObject4 = jSONObject5;
                            inMobiCreativeInfo.a(b(jSONObject4), true);
                        }
                        a(inMobiCreativeInfo, jSONObject4);
                        String strA2 = a(new JSONObject(string5), (CreativeInfo) inMobiCreativeInfo);
                        if (strA2 == null) {
                            jSONObject3 = jSONObject4;
                        } else {
                            jSONObject3 = jSONObject4;
                            listA = a(str, strA2, inMobiCreativeInfo, strA, true);
                        }
                        String str11 = str6 + "_" + str5;
                        Logger.d(d, "generate info - adding native ci with creative id as key: ", str11);
                        synchronized (aQ) {
                            aQ.put(str11, inMobiCreativeInfo);
                        }
                    } else {
                        str5 = string4;
                        str6 = string3;
                        jSONObject3 = jSONObject5;
                        i2 = i5;
                        str7 = str4;
                        str8 = str3;
                        i3 = 8;
                        if (zA && strC != null) {
                            Logger.printFullVerboseLog(d, "generate info - found native vast inside pubContent");
                            listA = a(str, strC, inMobiCreativeInfo, a(inMobiCreativeInfo, jSONObject3, false), true);
                        } else if (zA) {
                            String strA3 = a(inMobiCreativeInfo, jSONObject3, false);
                            listA = a(str, string5, inMobiCreativeInfo, strA3, true);
                            inMobiCreativeInfo.a(b(jSONObject3), true);
                            a(inMobiCreativeInfo, jSONObject3);
                            String strA4 = a(new JSONObject(string5), (CreativeInfo) inMobiCreativeInfo);
                            if (strA4 != null) {
                                listA = a(str, strA4, inMobiCreativeInfo, strA3, false);
                            }
                        } else {
                            listA = strC != null ? a(str, strC, inMobiCreativeInfo, "", true) : a(str, string5, inMobiCreativeInfo, "", true);
                        }
                    }
                }
                if (adType == BrandSafetyUtils.AdType.INTERSTITIAL) {
                    String strA5 = BrandSafetyUtils.a(string5.replace("\\/", "/").getBytes());
                    Logger.d(d, "generate info - added interstitial CI. # of cis is ", Integer.valueOf(aT.size()), ", content hash: ", strA5);
                    aT.put(strA5, inMobiCreativeInfo.L());
                    synchronized (aQ) {
                        aQ.put(inMobiCreativeInfo.L(), inMobiCreativeInfo);
                    }
                    if (aVar == null) {
                        Logger.d(d, "generate info - adding interstitial ci with creative id as key (", str6, ")");
                        synchronized (aQ) {
                            aQ.put(str6, inMobiCreativeInfo);
                        }
                        Object[] objArr5 = new Object[i3];
                        objArr5[0] = "generate info - added interstitial CI. # of cis is ";
                        objArr5[1] = Integer.valueOf(aQ.size());
                        objArr5[2] = ", impression id: ";
                        objArr5[3] = str5;
                        objArr5[4] = ", creative id: ";
                        objArr5[5] = str6;
                        objArr5[6] = ", CI: ";
                        objArr5[7] = inMobiCreativeInfo;
                        Logger.printFullVerboseLog(d, objArr5);
                    }
                    str9 = str7;
                } else if (adType == BrandSafetyUtils.AdType.BANNER || adType == BrandSafetyUtils.AdType.MREC) {
                    str9 = str7;
                    if (str9 != null && aVar != null && aVar.a != null && inMobiCreativeInfo.at() == 1) {
                        String strReplaceAll = string5.replaceAll("\\s+|\\\\n", "");
                        Logger.d(d, "adding ci with pubContent key: ", strReplaceAll);
                        aW.put(strReplaceAll, inMobiCreativeInfo.L());
                        String str12 = str9 + "_" + aVar.a + "_" + h.i;
                        Logger.d(d, "adding banner ci with complex key (", str12, ")");
                        synchronized (aR) {
                            aR.put(str12, inMobiCreativeInfo);
                        }
                        Object[] objArr6 = new Object[10];
                        objArr6[0] = "added banner CI. # of cis is ";
                        objArr6[1] = Integer.valueOf(aR.size());
                        objArr6[2] = ", impression id: ";
                        objArr6[3] = str5;
                        objArr6[4] = ", adType = ";
                        objArr6[5] = adType;
                        objArr6[6] = ", complex key: ";
                        objArr6[7] = str12;
                        objArr6[i3] = ", CI: ";
                        objArr6[9] = inMobiCreativeInfo.aa();
                        Logger.printFullVerboseLog(d, objArr6);
                    }
                } else {
                    str9 = str7;
                }
                if (inMobiCreativeInfo.p() == null && inMobiCreativeInfo.H() == null) {
                    String strOptString2 = jSONObject3.optString(l);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        inMobiCreativeInfo.q(strOptString2);
                    }
                }
                Logger.d(d, "recent creative IDs array item added. Key = ", str6);
                if (listA != null && listA.size() > 0) {
                    arrayList.addAll(listA);
                }
                i5 = i2 + 1;
                jSONArray = jSONArray2;
                str4 = str9;
                str3 = str8;
                c2 = 2;
                c3 = 0;
                c4 = 1;
                i4 = 4;
            }
            return arrayList;
        }
        Logger.d(d, "generate info - not a JSON prefetch");
        return arrayList;
    }

    private static String a(JSONObject jSONObject, CreativeInfo creativeInfo) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(n);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(o);
        String strOptString6 = null;
        if (jSONObjectOptJSONObject3 == null) {
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
            strOptString4 = null;
            strOptString5 = null;
        } else {
            strOptString2 = jSONObjectOptJSONObject3.optString("title");
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject(as);
            strOptString3 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("url") : null;
            strOptString4 = jSONObjectOptJSONObject3.optJSONObject("icon") != null ? jSONObjectOptJSONObject3.optString("url") : null;
            strOptString5 = jSONObjectOptJSONObject3.optString("description");
            strOptString = jSONObjectOptJSONObject3.optString("cta");
        }
        if (jSONObjectOptJSONObject4 != null) {
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = jSONObjectOptJSONObject4.optString("title");
            }
            if (TextUtils.isEmpty(strOptString4)) {
                strOptString4 = jSONObjectOptJSONObject4.optString(av);
            }
            if (TextUtils.isEmpty(strOptString5)) {
                strOptString5 = jSONObjectOptJSONObject4.optString("description");
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObjectOptJSONObject4.optString(ay);
            }
        }
        if (jSONObject.has(q) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(q)) != null) {
            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("title");
            if (jSONObjectOptJSONObject6 != null) {
                strOptString2 = jSONObjectOptJSONObject6.optString("text");
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject.optJSONObject("description");
            if (jSONObjectOptJSONObject7 != null) {
                strOptString5 = jSONObjectOptJSONObject7.optString("text");
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("cta");
            if (jSONObjectOptJSONObject8 != null) {
                strOptString = jSONObjectOptJSONObject8.optString("text");
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject.optJSONObject("icon");
            if (jSONObjectOptJSONObject9 != null) {
                strOptString4 = jSONObjectOptJSONObject9.optString("url");
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject.optJSONObject("media");
            if (jSONObjectOptJSONObject10 != null) {
                if ("video".equals(jSONObjectOptJSONObject10.optString("type"))) {
                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject("video");
                    if (jSONObjectOptJSONObject11 != null) {
                        strOptString6 = jSONObjectOptJSONObject11.optString(aL);
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject10.optJSONObject("image");
                    if (jSONObjectOptJSONObject12 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject12.optJSONArray(aI)) != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                        strOptString3 = jSONObjectOptJSONObject2.optString("url");
                    }
                }
            }
        }
        if (creativeInfo.K() == BrandSafetyUtils.AdType.NATIVE) {
            if (!TextUtils.isEmpty(strOptString2)) {
                creativeInfo.A(CreativeInfo.aK + strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                creativeInfo.A(CreativeInfo.aL + strOptString3);
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                creativeInfo.A(CreativeInfo.aM + strOptString4);
            }
            if (!TextUtils.isEmpty(strOptString5)) {
                creativeInfo.A(CreativeInfo.aN + strOptString5);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                creativeInfo.A(CreativeInfo.aO + strOptString);
            }
        } else {
            if (!TextUtils.isEmpty(strOptString2)) {
                creativeInfo.z(strOptString2);
            }
            if (!TextUtils.isEmpty(strOptString3)) {
                creativeInfo.y(strOptString3);
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                creativeInfo.y(strOptString4);
            }
            if (!TextUtils.isEmpty(strOptString5)) {
                creativeInfo.z(strOptString5);
            }
            if (!TextUtils.isEmpty(strOptString)) {
                creativeInfo.z(strOptString);
            }
        }
        return strOptString6;
    }

    private String C(String str) {
        try {
        } catch (JSONException e2) {
            Logger.d(d, "check vast format prefetch - exception occurred: ", e2.getMessage());
        }
        if (!n.n(str)) {
            Logger.d(d, "check vast format prefetch - pubContent is not a JSON");
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has(e)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(e);
        if (!jSONObject2.has(f)) {
            return null;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray(f);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
            if (jSONObject3.has(f)) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray(f);
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    if ((jSONArray2.get(i3) instanceof String) && com.safedk.android.analytics.brandsafety.creatives.h.b(jSONArray2.getString(i3))) {
                        Logger.d(d, "check vast format prefetch - found vast value inside");
                        return jSONArray2.getString(i3);
                    }
                }
            }
        }
        return null;
    }

    private void a(List<String> list, JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (z) {
                try {
                    list.add(jSONArray.getJSONObject(i2).optString("url"));
                } catch (JSONException e2) {
                }
            } else {
                list.add(jSONArray.getString(i2));
            }
        }
    }

    private void a(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(m);
        if (jSONObjectOptJSONObject != null) {
            a((List<String>) arrayList, jSONObjectOptJSONObject.optJSONArray(aq), true);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(n);
            if (jSONObjectOptJSONObject2 != null) {
                a((List<String>) arrayList, jSONObjectOptJSONObject2.optJSONArray(aB), false);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(e);
            if (jSONObjectOptJSONObject3 != null) {
                a((List<String>) arrayList, jSONObjectOptJSONObject3.optJSONArray(aq), true);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(f);
                if (jSONObjectOptJSONObject4 != null) {
                    a((List<String>) arrayList, jSONObjectOptJSONObject4.optJSONArray(aq), true);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(p);
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                try {
                    JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i2).optJSONArray(aq);
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            a((List<String>) arrayList, jSONArrayOptJSONArray2.getJSONObject(i3).optJSONArray("url"), false);
                        }
                    }
                } catch (JSONException e2) {
                }
            }
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            inMobiCreativeInfo.w(it.next());
        }
    }

    private String a(InMobiCreativeInfo inMobiCreativeInfo, JSONObject jSONObject, boolean z) {
        String str = z ? "" : CreativeInfo.aF;
        try {
            String str2 = str + "/" + jSONObject.getString(Z);
            if (!jSONObject.has(al)) {
                Logger.d(d, "set downstreamStruct failed because there is no metaInfo in ad object");
                return str2;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(al);
            if (!jSONObject2.has(ak)) {
                Logger.d(d, "set downstreamStruct failed because there is no creativeType in metaInfo");
                return str2;
            }
            String str3 = str2 + "/" + jSONObject2.getString(ak);
            inMobiCreativeInfo.e(str3);
            return str3;
        } catch (JSONException e2) {
            Logger.d(d, "set downstreamStruct - failed because of jsonException ", e2.getMessage());
            return str;
        }
    }

    private boolean a(JSONObject jSONObject) {
        try {
            boolean z = jSONObject.has(Z) && jSONObject.getString(Z).equals(aa);
            boolean z2 = jSONObject.has(m) && n.n(jSONObject.getString(m));
            boolean z3 = z2 && jSONObject.getJSONObject(m).has(o) && jSONObject.getJSONObject(m).getJSONObject(o).length() > 0;
            boolean z4 = z2 && jSONObject.getJSONObject(m).has(q) && jSONObject.getJSONObject(m).getJSONObject(q).length() > 0;
            if (z && z2 && (z3 || z4)) {
                Logger.d(d, "is native ad - adObj is indeed an inmobi native ad");
                return true;
            }
        } catch (JSONException e2) {
            Logger.d(d, "not a native ad");
        }
        return false;
    }

    private String b(JSONObject jSONObject) {
        if (jSONObject.has(m)) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(m);
                if (jSONObject2.has(n)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(n);
                    if (jSONObject3.has(V)) {
                        String string = jSONObject3.getString(V);
                        Logger.d(d, "get native ad click url from ", V, ": ", string);
                        return string;
                    }
                }
                if (jSONObject2.has(o)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(o);
                    if (jSONObject4.has(W)) {
                        String string2 = jSONObject4.getString(W);
                        Logger.d(d, "get native ad click url from ", W, ": ", string2);
                        return string2;
                    }
                }
                if (jSONObject2.has(X)) {
                    JSONObject jSONObject5 = jSONObject2.getJSONObject(X);
                    if (jSONObject5.has("url")) {
                        String string3 = jSONObject5.getString("url");
                        Logger.d(d, "get native ad click url from ", X, ": ", string3);
                        return string3;
                    }
                }
                if (jSONObject2.has(Y)) {
                    JSONObject jSONObject6 = jSONObject2.getJSONObject(Y);
                    if (jSONObject6.has(aM)) {
                        String string4 = jSONObject6.getString(aM);
                        Logger.d(d, "get native ad click url from ", Y, ": ", string4);
                        return string4;
                    }
                    return null;
                }
                return null;
            } catch (JSONException e2) {
                Logger.d(d, "get native ad click url, not a native ad (", e2.getMessage(), ")");
                return null;
            }
        }
        Logger.d(d, "get native ad click url did not find pub_content");
        return null;
    }

    private BrandSafetyUtils.AdType c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(al) && jSONObject.getJSONObject(al).has(am)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(al).getJSONObject(am);
            if (jSONObject2.has(an)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(an);
                if (jSONObject3.has(ao)) {
                    String string = jSONObject3.getString(ao);
                    Logger.d(d, "generate info - placementDimension = ", string);
                    if (string.contains("X")) {
                        String[] strArrSplit = string.split("X");
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        if (i2 != 0 && i3 != 0 && n.a(i2, i3)) {
                            BrandSafetyUtils.AdType adType = BrandSafetyUtils.AdType.BANNER;
                            Logger.d(d, "generate info - adtype set to BANNER : placementDimension is ", string);
                            return adType;
                        }
                        if (i2 != 0 && i3 != 0 && n.b(i2, i3)) {
                            BrandSafetyUtils.AdType adType2 = BrandSafetyUtils.AdType.MREC;
                            Logger.d(d, "generate info - adtype set to MREC : placementDimension is ", string);
                            return adType2;
                        }
                    }
                }
            }
        }
        return null;
    }

    private List<CreativeInfo> a(String str, String str2, InMobiCreativeInfo inMobiCreativeInfo, String str3, boolean z) {
        String strG;
        String strF;
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            arrayList.add(inMobiCreativeInfo);
            return arrayList;
        }
        BrandSafetyUtils.AdType adTypeK = inMobiCreativeInfo.K();
        ArrayList<h.a> arrayListA = null;
        String strG2 = com.safedk.android.utils.k.g(str2);
        if (com.safedk.android.analytics.brandsafety.creatives.h.b(strG2)) {
            arrayListA = com.safedk.android.analytics.brandsafety.creatives.h.a(strG2, true, com.safedk.android.utils.h.i, z);
            Object[] objArr = new Object[2];
            objArr[0] = "vast ad infos: ";
            objArr[1] = arrayListA != null ? arrayListA.toString() : AbstractJsonLexerKt.NULL;
            Logger.printFullVerboseLog(d, objArr);
        }
        if (arrayListA != null && arrayListA.size() > 0 && !str3.startsWith(CreativeInfo.r)) {
            str3 = TextUtils.isEmpty(str3) ? CreativeInfo.r : "vast/" + str3;
        }
        Logger.d(d, "is prefetch multi ad? ", Boolean.valueOf(inMobiCreativeInfo.at() > 1 || Q(strG2)));
        if (arrayListA == null || arrayListA.size() == 0) {
            Logger.d(d, "no vast info detected in prefetch");
            if (TextUtils.isEmpty(str3)) {
                str3 = "mraid";
                if (inMobiCreativeInfo.at() > 1) {
                    str3 = "mraid" + CreativeInfo.aG + inMobiCreativeInfo.at();
                }
            }
            if (inMobiCreativeInfo.M() == null && (strF = F(strG2)) != null) {
                inMobiCreativeInfo.a(strF, true);
            }
            if (inMobiCreativeInfo.p() == null && (strG = G(strG2)) != null) {
                inMobiCreativeInfo.q(strG);
            }
            arrayList.add(inMobiCreativeInfo);
        } else if (arrayListA.size() == 1) {
            Logger.d(d, "prefetch has vast info");
            a(inMobiCreativeInfo, arrayListA.get(0), str);
            if (inMobiCreativeInfo.at() > 1) {
                str3 = str3 + CreativeInfo.aG + inMobiCreativeInfo.at();
            }
            Logger.d(d, "downstream struct set to ", str3);
            inMobiCreativeInfo.b(true);
            arrayList.add(inMobiCreativeInfo);
        } else {
            Logger.d(d, "prefetch has multiple vast infos");
            for (h.a aVar : arrayListA) {
                InMobiCreativeInfo inMobiCreativeInfoAu = inMobiCreativeInfo.au();
                inMobiCreativeInfoAu.ao();
                a(inMobiCreativeInfoAu, aVar, str);
                inMobiCreativeInfo.b(true);
                arrayList.add(inMobiCreativeInfoAu);
            }
        }
        if (str3.endsWith("/")) {
            str3 = str3.substring(0, str3.length() - 1);
        }
        Logger.d(d, "downstream struct set to ", str3);
        if (inMobiCreativeInfo.h() == null || str3.contains(inMobiCreativeInfo.h())) {
            inMobiCreativeInfo.e(str3);
        }
        ArrayList<String> arrayListF = n.f(strG2);
        try {
            arrayListF.addAll(n.f(str2));
        } catch (Exception e2) {
            Logger.d(d, "handlePubContent - could not extract urls from encoded pubContent: ", e2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((CreativeInfo) it.next()).b((List<String>) arrayListF);
        }
        if (inMobiCreativeInfo.K() != BrandSafetyUtils.AdType.NATIVE && arrayListF.size() > 0) {
            for (String str4 : arrayListF) {
                if (str4.contains(ac)) {
                    Logger.d(d, "adding ", adTypeK.name().toLowerCase(), " ci with url as key (", str4, ")");
                    synchronized (aS) {
                        aS.put(str4, inMobiCreativeInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    private static List<String> d(CreativeInfo creativeInfo, String str) {
        Logger.d(d, "extracting urls");
        new ArrayList();
        ArrayList<String> arrayListF = n.f(str);
        Logger.d(d, "prefetch resources list after impression beacons urls removal : ", arrayListF);
        creativeInfo.b((List<String>) arrayListF);
        return arrayListF;
    }

    private List<CreativeInfo> h(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str2)) {
                Logger.d(d, "generate info - InMobi vast proxy prefetch. vast ad tag proxy urls to follow: ", aO.toString());
                CreativeInfo creativeInfoRemove = null;
                if (aO.containsKey(str)) {
                    Logger.d(d, "vasts proxy redirect url found: ", str);
                    creativeInfoRemove = this.F.remove(aO.remove(str));
                }
                String strJ = J(str);
                Logger.d(d, "decodedUrl : ", strJ);
                if (creativeInfoRemove == null && aO.containsKey(strJ)) {
                    Logger.d(d, "vasts proxy redirect url found: ", str);
                    com.safedk.android.analytics.brandsafety.creatives.i iVarRemove = aO.remove(strJ);
                    synchronized (this.F) {
                        creativeInfoRemove = this.F.remove(iVarRemove);
                    }
                }
                if (creativeInfoRemove != null) {
                    Logger.printFullVerboseLog(d, "found vast proxy url: ", str, ", ci: ", creativeInfoRemove, ", content: ", str2);
                    a(creativeInfoRemove, str, str2, true);
                    Logger.d(d, "vast processing was done in BaseDiscovery.");
                    arrayList.add(creativeInfoRemove);
                    return arrayList;
                }
            } else {
                Logger.d(d, "generate info - buffer value cannot be empty, skipping.");
            }
        } catch (Throwable th) {
            Logger.e(d, "generate info exception: ", th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected void a(String str, com.safedk.android.analytics.brandsafety.creatives.i iVar) {
        if (str != null) {
            String[] strArrSplit = str.split("://");
            if (strArrSplit.length == 2) {
                aO.put("http://vastproxy.brand.inmobi.com/g/" + strArrSplit[1], iVar);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected synchronized void a(com.safedk.android.analytics.brandsafety.creatives.i iVar) {
        if (iVar != null) {
            Iterator<Map.Entry<String, com.safedk.android.analytics.brandsafety.creatives.i>> it = aO.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, com.safedk.android.analytics.brandsafety.creatives.i> next = it.next();
                if (next.getValue().equals(iVar)) {
                    Logger.d(d, "remove vast ad tag proxy uri from url to follow list: ", next.getValue());
                    it.remove();
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> c() {
        Set<String> setC = super.c();
        setC.add("$TS");
        return setC;
    }

    private static String D(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONArray jSONArrayOptJSONArray2 = new JSONObject(str).optJSONArray(i);
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0 && (jSONArrayOptJSONArray = jSONArrayOptJSONArray2.getJSONObject(0).optJSONArray("ads")) != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(0);
                String strOptString = jSONObject.optString(j);
                String strOptString2 = jSONObject.optString(k);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    String str2 = strOptString + "_" + strOptString2;
                    Logger.d(d, "get creative id json - found creative id= ", str2);
                    return str2;
                }
                return null;
            }
            return null;
        } catch (JSONException e2) {
            Logger.d(d, "get creative id json - exception: ", e2);
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        try {
            Logger.d(d, "match info ad instance: ", obj);
        } catch (Throwable th) {
            Logger.d(d, "exception in match info ad instance", th);
        }
        if (obj == null) {
            Logger.d(d, "match info ad instance is null");
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (n.n(str)) {
                String strD = D(str);
                if (!TextUtils.isEmpty(strD)) {
                    Logger.d(d, "match info ad instance - updated ad instance key to= ", strD);
                    str = strD;
                }
            }
            Logger.printFullVerboseLog(d, "match info ad instance ", str, ", interstitial CIs map keys: ", aQ.keySet());
            if (aQ.containsKey(str)) {
                CreativeInfo creativeInfo = aQ.get(str);
                Logger.d(d, Logger.FeatureTag.CI_MATCHING, "match info ad instance - CI found by key ", str, ", ci = ", creativeInfo);
                return creativeInfo;
            }
            Logger.printFullVerboseLog(d, "match info ad instance ", str, ", banner CIs map keys: ", aR.keySet());
            if (aR.containsKey(str)) {
                CreativeInfo creativeInfo2 = aR.get(str);
                Logger.d(d, Logger.FeatureTag.CI_MATCHING, "match info ad instance - CI found by key: ", str, ", CI: ", creativeInfo2);
                return creativeInfo2;
            }
            Logger.d(d, "match info ad instance - cannot find CI");
        }
        return null;
    }

    private boolean O(String str) {
        return str.contains("requestId") && str.contains("placementId") && str.contains(i) && str.contains(j);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public boolean b(String str, Bundle bundle) {
        String strZ = n.z(str);
        boolean zContainsKey = aP.containsKey(strZ);
        if (zContainsKey && bundle != null) {
            bundle.putString(CreativeInfoManager.a, "text/html");
            bundle.putString(CreativeInfoManager.b, "UTF-8");
        }
        com.safedk.android.analytics.brandsafety.creatives.i iVar = new com.safedk.android.analytics.brandsafety.creatives.i(strZ);
        boolean z = this.F.containsKey(iVar) || com.safedk.android.analytics.brandsafety.creatives.h.p.contains(iVar) || aO.containsKey(strZ);
        if (strZ.contains("action=skip-btn-clicked")) {
            Logger.d(d, "video skipped event identified: ", strZ);
            CreativeInfoManager.onVideoCompleted(com.safedk.android.utils.h.i, "view-click");
        }
        if (!strZ.contains(af) && !zContainsKey && !z) {
            return false;
        }
        Logger.d(d, "should follow input stream returned true for: ", strZ);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, WeakReference<WebView> weakReference) {
        String str3;
        CreativeInfo creativeInfo;
        String strC = com.safedk.android.utils.k.c(str2);
        Logger.d(d, "get ad id from resource started, resource: ", str2, ", resource key: ", strC, ", content size: ", Integer.valueOf(str.length()));
        CreativeInfo creativeInfo2 = aS.get(strC);
        if (creativeInfo2 != null) {
            Logger.printFullVerboseLog(d, "get ad id from resource - CI identified, # of CIs: ", Integer.valueOf(aS.size()), ", CI: ", creativeInfo2);
            return creativeInfo2.L();
        }
        String strRemove = aW.remove(str2);
        if (strRemove != null) {
            str3 = "URL";
        } else {
            String strReplaceAll = str.replaceAll("\\s+|\\\\n", "");
            Logger.d(d, "get ad id from resource started, content: ", strReplaceAll);
            strRemove = aW.remove(strReplaceAll);
            if (strRemove == null && n.a((Reference<?>) weakReference)) {
                aX.put(strReplaceAll, weakReference);
            }
            str3 = "CONTENT";
        }
        if (strRemove != null && (creativeInfo = this.J.get(strRemove)) != null) {
            Logger.d(d, Logger.FeatureTag.CI_MATCHING, "get ad id from resource - match found ad id using pubContent, ad id: ", strRemove);
            creativeInfo.u("MBPC:" + str3);
            return strRemove;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean k(String str) {
        if (!str.contains(ac)) {
            return false;
        }
        Logger.d(d, "should ignore redirect url - tracking url detected");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean B(String str) {
        String strC = com.safedk.android.utils.k.c(str);
        if (!(str.contains(af) || aS.containsKey(strC))) {
            return false;
        }
        Logger.d(d, "should follow get url key: ", strC);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    private String P(String str) {
        Map<String, String> mapA;
        String next = null;
        if (str == null || (mapA = com.safedk.android.utils.k.a(str, false)) == null || mapA.size() <= 0) {
            return null;
        }
        Iterator<String> it = mapA.values().iterator();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(String str, String str2, String str3, String str4) {
        CreativeInfo creativeInfo;
        if (str4.equals(BrandSafetyEvent.AdFormatType.APPOPEN.name())) {
            Logger.d(d, "ignoring creative info details from Max, adFormat = ", str4, ", creativeId = ", str2, ", placementId = ", str);
            return;
        }
        if (str2 != null && str3 != null) {
            BrandSafetyEvent.AdFormatType adFormatType = null;
            if (str4.equals(BrandSafetyUtils.j)) {
                CreativeInfo creativeInfo2 = aQ.get(str2);
                adFormatType = BrandSafetyEvent.AdFormatType.INTER;
                creativeInfo = creativeInfo2;
            } else if (str4.equals(BrandSafetyUtils.k)) {
                CreativeInfo creativeInfo3 = aQ.get(str2);
                adFormatType = BrandSafetyEvent.AdFormatType.REWARD;
                creativeInfo = creativeInfo3;
            } else if (str4.equals(BrandSafetyUtils.m) || str4.equals(BrandSafetyUtils.n)) {
                CreativeInfo creativeInfo4 = aR.get(str + "_" + str3 + "_" + com.safedk.android.utils.h.i);
                adFormatType = BrandSafetyEvent.AdFormatType.BANNER;
                creativeInfo = creativeInfo4;
            } else if (!str4.equals(BrandSafetyUtils.o)) {
                creativeInfo = null;
            } else {
                CreativeInfo creativeInfo5 = aR.get(str + "_" + str3 + "_" + com.safedk.android.utils.h.i);
                adFormatType = BrandSafetyEvent.AdFormatType.MREC;
                creativeInfo = creativeInfo5;
            }
            if (adFormatType != null && creativeInfo != null) {
                creativeInfo.a(adFormatType);
                Logger.d(d, "update CI details from Max, creative id: ", str2, ", ID: ", creativeInfo.L(), ", placement id: ", creativeInfo.F(), ", ad format type: ", adFormatType);
            } else {
                Logger.d(d, "failed to update CI details from Max, creative id: ", str2, ", ad format: ", str4, ", ad format type: ", adFormatType, ", CI: ", creativeInfo);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean g(String str) {
        if (!str.contains(af)) {
            return false;
        }
        Logger.d(d, "should follow output stream returned true for url ", str);
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(String str, String str2, byte[] bArr) {
        Logger.d(d, "handle on request sent url: ", str, ", content: ", str2);
        String strD = com.safedk.android.utils.k.d(str + "?" + str2, ai);
        if (strD != null) {
            String strD2 = com.safedk.android.utils.k.d(str + "?" + str2, aj);
            if (strD2 != null) {
                if (strD2.equals("banner")) {
                    String strD3 = com.safedk.android.utils.k.d(str + "?" + str2, ah);
                    if (strD3 != null && strD3.contains("x")) {
                        String[] strArrSplit = strD3.split("x");
                        int i2 = Integer.parseInt(strArrSplit[0]);
                        int i3 = Integer.parseInt(strArrSplit[1]);
                        if (i2 != 0 && i3 != 0 && n.b(i2, i3)) {
                            Logger.d(d, "handle on request sent - adtype is MREC : mkAdSlot is ", strD3);
                            strD2 = "mrec";
                        }
                    }
                }
                Logger.d(d, "adding to placement id to ad type list - size: ", Integer.valueOf(aU.size()), ", placement id: ", strD, ", ad type: ", strD2);
                aU.put(strD, strD2);
                return null;
            }
            return null;
        }
        return null;
    }

    private boolean Q(String str) {
        List<String> listA = n.a(com.safedk.android.utils.g.a("VAST ", 16), str);
        List<String> listA2 = n.a(com.safedk.android.utils.g.a("pod.vast", 16), str);
        if ((listA != null && listA.size() > 1) || (listA2 != null && listA2.size() > 1)) {
            return true;
        }
        return false;
    }

    private void e(CreativeInfo creativeInfo, String str) {
        List<String> listA = n.a(com.safedk.android.utils.g.a("........VAST .*?AdSystem", 32), str);
        if (listA != null && listA.size() > 1) {
            for (String str2 : listA) {
                Logger.d(d, "adding vast clause ", str2, " to ci debug info");
                creativeInfo.u(str2);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<String> e() {
        List<String> listE = super.e();
        listE.add(aC);
        return listE;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String a(Bundle bundle) {
        int i2;
        if (bundle != null && (i2 = bundle.getInt(aD)) > 0) {
            String hexString = Integer.toHexString(i2);
            Logger.d(d, "found expanded ad webview address in intent extra: ", hexString);
            return hexString;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void c(View view) {
        a(view, Y);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void d(View view) {
        a(view, "onSource");
    }

    public static void a(View view, String str) {
        com.safedk.android.analytics.brandsafety.a aVarA;
        List<CreativeInfo> listA;
        Logger.d(d, "redirect potential source: ", view);
        if (n.a(view.getWidth(), view.getHeight())) {
            aVarA = SafeDK.getInstance().a(BrandSafetyUtils.AdType.BANNER);
        } else if (!n.b(view.getWidth(), view.getHeight())) {
            aVarA = null;
        } else {
            aVarA = SafeDK.getInstance().a(BrandSafetyUtils.AdType.MREC);
        }
        if (aVarA != null && (listA = aVarA.a(com.safedk.android.utils.h.i, BrandSafetyUtils.a(view))) != null) {
            Iterator<CreativeInfo> it = listA.iterator();
            while (it.hasNext()) {
                it.next().u("redirectPotentialSource=" + str + ",view=" + view);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean e(View view) {
        if (!super.e(view) && !view.getClass().getName().startsWith("com.inmobi.media")) {
            return false;
        }
        Logger.d(d, "is ad view: ", view.getClass().getName());
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<String> j() {
        return Arrays.asList(com.safedk.android.utils.h.i);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(BrandSafetyUtils.AdType adType, Object obj, String str) {
        if (obj instanceof JSONObject) {
            String strOptString = ((JSONObject) obj).optString(m);
            if (!strOptString.isEmpty()) {
                String strA = BrandSafetyUtils.a(strOptString.replace("\\/", "/").getBytes());
                String strRemove = aT.remove(strA);
                if (strRemove != null) {
                    Logger.d(d, "extract ad info impl - get interstitial CI. # of cis is ", Integer.valueOf(aT.size()), ", content hash: ", strA, ", id: ", strRemove);
                    return strRemove;
                }
                Logger.d(d, "extract ad info impl - failed to get interstitial CI. # of cis is ", Integer.valueOf(aT.size()), ", content hash: ", strA);
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean n(String str) {
        String str2;
        synchronized (aW) {
            str2 = null;
            for (String str3 : aW.keySet()) {
                String str4 = aW.get(str3);
                if (str4 != null && str4.equals(str) && !n.a((Object) str2)) {
                    Logger.d(d, "try reverse matching: found content for ad id: ", str, ", content: ", str3);
                    str2 = str3;
                }
            }
        }
        if (str2 != null) {
            WeakReference<WebView> weakReference = aX.get(str2);
            if (!n.a((Reference<?>) weakReference)) {
                Logger.d(d, "try reverse matching: webViewRef is null or points to null - webviewRef: ", weakReference);
                return false;
            }
            List<CreativeInfo> listA = a(weakReference.get(), str);
            if (!listA.isEmpty()) {
                Logger.d(d, "try reverse matching: found a match using reverse! adId=", str);
                Iterator<CreativeInfo> it = listA.iterator();
                while (it.hasNext()) {
                    it.next().u("MBPC:CONTENT");
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void o(String str) {
        String strRemove = aW.remove(str);
        Logger.d(d, "clean resources started with ad id: ", str, ", and source is: ", strRemove);
        if (strRemove != null) {
            aX.remove(strRemove);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public void i() {
        super.i();
        e.a(aQ, "InMobiDiscovery:creativeToIdMap");
        e.a(aR, "InMobiDiscovery:bannerCreativeToIdMap");
        e.a(aS, "InMobiDiscovery:creativeToUrlMap");
        e.a(aP, "InMobiDiscovery:pubContentUrlsToFollow");
    }
}
