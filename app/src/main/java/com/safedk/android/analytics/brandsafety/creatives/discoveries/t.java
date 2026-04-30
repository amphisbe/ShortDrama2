package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.VungleCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.e;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class t extends d {
    private static final String V = "creative_id";
    private static final String W = "callToActionDest";
    private static final String X = "callToActionUrl";
    private static final String Y = "info";
    private static final String Z = "impression auctioned but unsold";
    private static final String aA = "ad_market_id";
    private static final String aB = "APP_STORE_ID";
    private static final String aC = "CTA_BUTTON_URL";
    private static final String aD = "EC_CTA_URL";
    private static final String aE = "https://privacy.vungle.com/";
    private static final String aF = "vungle.com";
    private static final String aG = "adunit";
    private static final String aH = "AD_SOURCE";
    private static final String aI = "ADVERTISER_DOMAIN";
    private static final String aJ = "ads";
    private static final String aK = "APP_NAME";
    private static final String aL = "APP_DESCRIPTION";
    private static final String aM = "CTA_BUTTON_TEXT";
    private static final String aN = "MAIN_IMAGE";
    private static final String aO = "APP_ICON";
    private static final String aP = "vungle_playable";
    private static final String aQ = "MAIN_STREAM";
    private static final String aR = "STREAM_CHUNK_0";
    private static final String aS = "STREAM_CHUNK_1";
    private static final String aT = "V_";
    private static final String aU = "AD_EXPERIENCE";
    private static final String aV = "components";
    private static final String aW = "v_";
    private static final String aX = "events";
    private static final String aY = "html";
    private static final String aZ = "cta";
    private static final String aa = "request is rejected by filter";
    private static final String ab = "url";
    private static final String ac = "ORIGINAL_VIDEO_URL";
    private static final String ad = "showCloseIncentivized";
    private static final int ae = 9999;
    private static final String af = "placement_reference_id";
    private static final String ag = "cacheable_replacements";
    private static final String ah = "MAIN_VIDEO";
    private static final String ai = "postBundle";
    private static final String aj = "templateURL";
    private static final String ak = "template_type";
    private static final String al = "expiry";
    private static final String am = "adType";
    private static final String an = "ad_type";
    private static final String ao = "banner";
    private static final String ap = "mrec";
    private static final String aq = "native";
    private static final String ar = "fullscreen";
    private static final String as = "placements";
    private static final String at = "reference_id";
    private static final String au = "is_incentivized";
    private static final String av = "tpat";
    private static final String aw = "templateSettings";
    private static final String ax = "template_settings";
    private static final String ay = "normal_replacements";
    private static final String az = "clickUrl";
    public static final String b = "MAIN_VIDEO.mp4";
    private static final String ba = "originalUrl";
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> bb = null;
    private static PersistentConcurrentHashMap<Integer, VungleCreativeInfo> bc = null;
    private static PersistentConcurrentHashMap<String, VungleCreativeInfo> bd = null;
    private static PersistentConcurrentHashMap<String, Boolean> be = null;
    private static final Map<String, WeakReference<Object>> bf = new HashMap();
    private static final long bg = 259200000;
    public static final String c = "ad_markup";
    public static final String d = "com.vungle.warren.BuildConfig";
    public static final String e = "VERSION_NAME";
    public static final String f = "ADM_HTML";
    public static final String g = "EC_HTML";
    public static final String h = "adx.ads.vungle.com/api/v";
    public static final String i = "api.vungle.com/api/v";
    public static final String j = "adx-stage.ads.vungle.com/api/v";
    public static final String k = "api.vungle.com/config";
    public static final String l = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{console.log(\"log Vungle privacy policy sdkId : \"+sdkId+\",address = \"+address+\", msg : \"+message);if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(\"Vungle-Liftoff detect privacy ,address \"+address+\", message : \"+message)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkDebug object missing\")}}catch(error){console.log(\"log : \"+error)}};log(\"script started sdkId = \"+sdkId+\", address = \"+address);var dialogboxElement=null;var addPrivacyObservers=function(){try{log(\"addPrivacyObservers started, trying with DIALOGBOX\");dialogboxElement=document.getElementById(\"DIALOGBOX\");if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-dialog\");dialogboxElement=document.getElementById(\"privacy-dialog\")}if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-popup\");dialogboxElement=document.getElementById(\"privacy-popup\")}log(\"addPrivacyObservers privacy-popup : \"+dialogboxElement);if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-page\");dialogboxElement=document.getElementById(\"privacy-page\")}log(\"privacy-popup : \"+dialogboxElement);if(!dialogboxElement){log(\"addPrivacyObservers trying again with privacy-popup by class \");var elements=document.querySelectorAll(\"div#privacy-popup\");if(elements&&elements.length>0){log(\"found by class : \"+JSON.stringify(elements[0]));dialogboxElement=elements[0]}}log(\"dialogboxElement = \"+dialogboxElement);try{log(\"dialogboxElement (json) = \"+JSON.stringify(dialogboxElement))}catch(error){log(\"dialogboxElement error \"+error)}if(dialogboxElement&&dialogboxElement.hasAttribute(\"id\")){log(\"dialogboxElement.id ? \"+dialogboxElement.id)}if(dialogboxElement&&dialogboxElement.hasAttribute(\"aria-hidden\")){log(\"dialogboxElement.aria-hidden ? \"+dialogboxElement.getAttribute(\"aria-hidden\"))}if(dialogboxElement&&(dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement.hasAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\")){log(\"addPrivacyObservers found element \"+JSON.stringify(dialogboxElement));var element_style_visibility=dialogboxElement.style&&dialogboxElement.style.visibility||dialogboxElement&&dialogboxElement.hasAttribute(\"id\")&&dialogboxElement.id==\"privacy-popup\"&&dialogboxElement.classList.contains(\"ytoTpW_show\");if(element_style_visibility){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}log(\"addPrivacyObservers element is visible\")}else{log(\"addPrivacyObservers element is not visible\");{dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":log(\"addPrivacyObservers Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");if(getComputedStyle(mutation.target).visibility==\"visible\"||mutation.target.classList.contains(\"ytoTpW_show\")){log(\"privacy dialog is visible \");if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}}}}else{var privacyPageElement=document.getElementById(\"privacy-page\");if(privacyPageElement){var privacyPageParentElement=privacyPageElement.parentElement;if(privacyPageParentElement){var computedStyle=getComputedStyle(privacyPageParentElement);if(computedStyle){var displayState=computedStyle.display;if(displayState!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{{privacyPageParentElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(mutation.target.style.display!=\"none\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}break}})});var config={attributes:true,attributeOldValue:true,childList:true,subtree:true};observer.observe(privacyPageParentElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}}}}}}}}}catch(error){log(\"caught exception with error = \"+error+\", stack : \"+error.stack);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}return dialogboxElement};var addAdClosureObservers=function(){try{log(\"addAdClosureObservers trying with incentivized-dialog\");var dialogboxElement=document.getElementById(\"incentivized-dialog\");if(dialogboxElement&&dialogboxElement.style&&dialogboxElement.style.visibility){log(\"addAdClosureObservers found element : \"+dialogboxElement);var element_style_visibility=dialogboxElement.style.visibility;if(element_style_visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp object missing\")}log(\"addAdClosureObservers element is visible\")}else{log(\"addAdClosureObservers element is not visible\");if(dialogboxElement.safedkPrivacyDialogObserver!=true){dialogboxElement.safedkPrivacyDialogObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){switch(mutation.type){case\"attributes\":if(getComputedStyle(mutation.target).visibility==\"visible\"){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}log(\"addAdClosureObservers Attribute name \"+mutation.attributeName+\" changed to \"+getComputedStyle(mutation.target).visibility+\" (was \"+mutation.oldValue+\")\");break}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"style\"]};observer.observe(dialogboxElement,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}log(\"addAdClosureObservers Error : \"+\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSamplingExc object missing\")}}};var monitorNotifications=function(){try{var divIds=[\"ad-notification-modal\",\"gdpr-notification-view\"];for(var divId of divIds){var element=document.getElementById(divId);if(element){var className=element.className;if(element.className.endsWith(\"show\")){log(\"element.className = \"+element.className);if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}else{if(element.safedkVisibilityObserver!=true){element.safedkVisibilityObserver=true;try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){if(mutation.type==\"attributes\"){if(mutation.target.className.endsWith(\"show\")){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,window.outerHeight,window.outerWidth)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}})});var config={attributes:true,attributeOldValue:true,attributeFilter:[\"class\"]};observer.observe(element,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}}}}}}catch(error){log(\"caught exception with error = \"+error);if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}};var counter=0;setTimeout(()=>{if(!dialogboxElement&&counter<4){counter++;log(\"calling addPrivacyObservers() \"+counter);addPrivacyObservers()}},500);try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){for(const mutation of mutations){if(mutation.type===\"childList\"){}else if(mutation.type===\"attributes\"){log(mutation.attributeName+\" attribute was modified to \"+mutation.target.getAttribute(mutation.attributeName))}}mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];log(\"node iteration \"+i+\" : \"+JSON.stringify(node));if(node&&node.nodeName!=\"#text\"){addPrivacyObservers();addAdClosureObservers();monitorNotifications()}}})});var config={attributes:true,childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(\"address = \"+address+\" \"+error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface Vungle pp safedkNoSampling object missing\")}}})();\n";
    public static final String m = "mraid://";
    public static final String n = "url";
    private static final String o = "VungleDiscovery";
    private static final String p = "id";
    private static final String q = "campaign";

    public t() {
        super(h.d, o);
        try {
            PersistentConcurrentHashMap<String, VungleCreativeInfo> persistentConcurrentHashMap = new PersistentConcurrentHashMap<>("VungleDiscoverycreativeToIdMap");
            bb = persistentConcurrentHashMap;
            Logger.d(o, "CI to ID map loaded, key set: ", persistentConcurrentHashMap.keySet());
            PersistentConcurrentHashMap<Integer, VungleCreativeInfo> persistentConcurrentHashMap2 = new PersistentConcurrentHashMap<>("VungleDiscoverymediaPlayerIdToCreativeInfo");
            bc = persistentConcurrentHashMap2;
            Logger.d(o, "media player to CI loaded, key set: ", persistentConcurrentHashMap2.keySet());
            PersistentConcurrentHashMap<String, VungleCreativeInfo> persistentConcurrentHashMap3 = new PersistentConcurrentHashMap<>("VungleDiscoveryadToIdMap");
            bd = persistentConcurrentHashMap3;
            Logger.d(o, "ad to ID map loaded, key set: ", persistentConcurrentHashMap3.keySet());
            PersistentConcurrentHashMap<String, Boolean> persistentConcurrentHashMap4 = new PersistentConcurrentHashMap<>("VungleDiscoveryplacementData");
            be = persistentConcurrentHashMap4;
            Logger.d(o, "placement data loaded, key set: ", persistentConcurrentHashMap4.keySet());
        } catch (InvalidParameterException e2) {
            Logger.e(o, "Error initializing ", o, ", caching will not be available", e2);
        }
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.E.b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, l);
        this.E.a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, bg);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_VIDEO_STATE_DETECTION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, true);
        this.E.b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION, true);
        this.E.b(AdNetworkConfiguration.SHOULD_DELAY_BANNER_VIEWS_SCANNER, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, true);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar, byte[] bArr) throws JSONException {
        JSONObject jSONObject;
        Object[] objArr = new Object[6];
        objArr[0] = "generate info started, url: ";
        objArr[1] = str;
        objArr[2] = ", buffer size: ";
        objArr[3] = str2 == null ? "0" : Integer.valueOf(str2.length());
        objArr[4] = ", maxParams: ";
        objArr[5] = aVar;
        Logger.d(o, objArr);
        List<CreativeInfo> listA = null;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Throwable th) {
            Logger.d(o, "Exception parsing prefetch : ", th.getMessage(), th);
        }
        if (str.contains(k)) {
            C(str2);
            return null;
        }
        if (CreativeInfoManager.i(str) || str.equals("@!1:ad_fetch@!")) {
            Logger.d(o, "Url is a mediation url");
            if (jSONObject.has(aG)) {
                Logger.d(o, "content contains an AdUnit field");
                String strA = com.safedk.android.utils.c.a(Base64.decode(jSONObject.getString(aG), 0));
                Logger.printFullVerboseLog(o, "decodedAdUnitContent = ", strA);
                if (n.n(strA)) {
                    jSONObject = new JSONObject(strA);
                    Logger.d(o, "decodedAdUnitContent new JSONObject created");
                }
            }
        }
        boolean z = aVar != null && aVar.b == BrandSafetyEvent.AdFormatType.NATIVE;
        if (jSONObject.has("id")) {
            listA = a(jSONObject, (String) null, z, aVar);
        } else if (jSONObject.has("ads")) {
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(c);
                String string = jSONObject2.getString(af);
                if (c(jSONObject2)) {
                    listA = a(jSONObject3, string, z, aVar);
                }
            }
        }
        if (listA != null) {
            for (CreativeInfo creativeInfo : listA) {
                if (z) {
                    creativeInfo.h(aVar.a);
                }
                synchronized (bb) {
                    if (!bb.contains(creativeInfo.N())) {
                        bb.put(creativeInfo.N(), (VungleCreativeInfo) creativeInfo);
                        Logger.d(o, "ci to ID map key added ", creativeInfo.N(), ", key set: ", bb.keySet());
                    }
                }
            }
        }
        return listA;
    }

    private void C(String str) throws JSONException {
        Logger.printFullVerboseLog(o, "process placements started, buffer = ", str);
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(as)) {
            JSONArray jSONArray = jSONObject.getJSONArray(as);
            for (int i2 = 0; i2 < jSONArray.length() - 1; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (jSONObject2.has(at) && jSONObject2.has(au)) {
                    be.put(jSONObject2.getString(at), Boolean.valueOf(jSONObject2.getBoolean(au)));
                    Logger.d(o, "process placements added ", jSONObject2.getString(at), " : ", Boolean.valueOf(jSONObject2.getBoolean(au)));
                } else {
                    Logger.d(o, "process placements placement does not contains ref_id/is_incentivized data : ", jSONObject2);
                }
            }
            return;
        }
        Logger.d(o, "process placements no placements array");
    }

    private void d(CreativeInfo creativeInfo, String str) {
        try {
            Matcher matcher = com.safedk.android.utils.g.a("externalHtmlURL:\\s*\"([^\"]+)\"").matcher(str);
            if (matcher.find() && matcher.groupCount() > 0) {
                String strTrim = matcher.group(1).trim();
                Logger.d(o, "found vungle endcard url: ", strTrim);
                creativeInfo.H(strTrim);
            }
        } catch (Throwable th) {
            Logger.d(o, "extract vungle endcard url - exception occurred: ", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        Logger.d(o, "match info - started. ad instance= ", obj);
        if (obj instanceof String) {
            String str = (String) obj;
            Logger.d(o, "match info - started. ad id found= ", str);
            if (!TextUtils.isEmpty(str)) {
                VungleCreativeInfo vungleCreativeInfo = bd.get(str);
                Logger.d(o, "match info - FOUND by ad id= ", obj, ",    ci= ", vungleCreativeInfo);
                return vungleCreativeInfo;
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean n(String str) {
        VungleCreativeInfo vungleCreativeInfo = bd.get(str);
        WeakReference<Object> weakReferenceRemove = bf.remove(str);
        if (vungleCreativeInfo != null && vungleCreativeInfo.K() == BrandSafetyUtils.AdType.NATIVE && weakReferenceRemove != null) {
            Logger.d(o, Logger.FeatureTag.CI_MATCHING, "try reverse matching - value= ", str, ",   matching ref= ", weakReferenceRemove, ",    ci= ", vungleCreativeInfo.aa());
            CreativeInfoManager.b(h.d, str, weakReferenceRemove.get());
        }
        return false;
    }

    private String a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        try {
            if (jSONObject.has(aG)) {
                String strA = com.safedk.android.utils.c.a(Base64.decode(jSONObject.getString(aG), 0));
                if (n.n(strA) && (jSONArrayOptJSONArray = new JSONObject(strA).optJSONArray("ads")) != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.getJSONObject(0).optJSONObject(c)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    Logger.d(o, "get ad id from prefetch - ad id found= ", strOptString);
                    return strOptString;
                }
            }
        } catch (JSONException e2) {
            Logger.d(o, "get ad id from prefetch - exception: ", e2);
        }
        Logger.d(o, "get ad id from prefetch - could not find ad id");
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(Object obj, Object obj2) {
        Logger.d(o, "save matching object for reverse matching - matching object= ", obj2);
        if (obj instanceof String) {
            String str = (String) obj;
            if (n.n(str)) {
                try {
                    String strA = a(new JSONObject(str));
                    if (!TextUtils.isEmpty(strA) && obj2 != null) {
                        bf.put(strA, new WeakReference<>(obj2));
                        Logger.d(o, Logger.FeatureTag.CI_MATCHING, "save matching object for reverse matching - saving ad id= ", strA, ",     matching object= ", obj2);
                    }
                } catch (JSONException e2) {
                    Logger.d(o, "match info - exception: ", e2);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(String str, String str2) {
        String strD = D(str2);
        if (strD == null) {
            strD = D(str);
        }
        if (strD != null) {
            Logger.d(o, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource returned ad ID: ", strD);
            return strD;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public int i(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void b(Object obj, Object obj2) {
        try {
            Logger.d(o, "handle media player set data source call, media player: ", obj, ", video file: ", obj2);
            Uri uri = (Uri) obj2;
            Logger.d(o, "handle media player set data source call, uri: ", uri.toString());
            VungleCreativeInfo vungleCreativeInfoA = a(new File(uri.getPath()));
            if (vungleCreativeInfoA != null && !bc.containsKey(Integer.valueOf(System.identityHashCode(obj)))) {
                Logger.d(o, "handle media player set data source call, adding CI to map");
                synchronized (bc) {
                    bc.put(Integer.valueOf(System.identityHashCode(obj)), vungleCreativeInfoA);
                }
            }
        } catch (Exception e2) {
            Logger.e(o, "exception when trying to add mediaPlayer id and VungleCreativeInfo ", e2.getMessage());
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(Object obj) {
        VungleCreativeInfo vungleCreativeInfoRemove;
        VungleCreativeInfo vungleCreativeInfoRemove2;
        try {
            Logger.d(o, "get CI after media player start call, media player: ", obj);
            synchronized (bc) {
                vungleCreativeInfoRemove = bc.remove(Integer.valueOf(System.identityHashCode(obj)));
            }
            if (vungleCreativeInfoRemove != null) {
                synchronized (bb) {
                    vungleCreativeInfoRemove2 = bb.remove(vungleCreativeInfoRemove.N());
                }
                if (vungleCreativeInfoRemove2 == null) {
                    Logger.d(o, "Cannot find ", vungleCreativeInfoRemove.N(), " in creative to ID map");
                } else {
                    Logger.d(o, "creative to ID map key '", vungleCreativeInfoRemove.N(), "'removed, key set: ", bb.keySet());
                }
                Logger.d(o, "get CI after media player start call - returning ", vungleCreativeInfoRemove.L(), " as ad ID");
                return vungleCreativeInfoRemove.L();
            }
            Logger.d(o, "get CI after media player start call - cannot find creative in media player ID to CI map");
            return null;
        } catch (Exception e2) {
            Logger.e(o, "exception when trying to remove from media player ID to CI map", e2.getMessage());
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean B(String str) {
        Logger.d(o, "should follow get url: ", str);
        if (str.toLowerCase().endsWith(b.toLowerCase())) {
            Logger.d(o, "should follow get url - returning true for url: ", str);
            return true;
        }
        if (str.equals(aE)) {
            Logger.d(o, "Vungle privacy policy url invoked");
            CreativeInfoManager.b(h.d, (String) null);
        }
        String strD = D(str);
        if (strD != null && strD.length() > 0) {
            if (bd.containsKey(strD)) {
                Logger.d(o, "ad to ID map contains creative ID: ", strD, ", returning true");
                return true;
            }
            Logger.d(o, "ad to ID map does not contain creative ID: ", strD, " , key set : ", bd.keySet());
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean b(String str, Bundle bundle) {
        boolean z = str.contains(h) || str.contains(i) || str.contains(j) || str.contains(k);
        if (z) {
            Logger.d(o, "should follow input stream, url: ", str);
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028b A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02b5 A[Catch: all -> 0x0937, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0937, blocks: (B:62:0x0173, B:96:0x01de, B:100:0x0217, B:115:0x026c, B:121:0x0283, B:137:0x02c5, B:147:0x033e, B:170:0x03f9, B:176:0x042c, B:188:0x04cc, B:193:0x051f, B:196:0x0529, B:216:0x0574, B:241:0x05fc, B:254:0x065d, B:261:0x0680, B:232:0x05e0, B:236:0x05ed, B:152:0x036e, B:156:0x039d, B:132:0x02b5), top: B:393:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e5 A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0346 A[Catch: all -> 0x0185, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x043c A[Catch: all -> 0x0185, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0467 A[Catch: all -> 0x0185, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04fa A[Catch: all -> 0x0185, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a A[Catch: all -> 0x005e, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x005e, blocks: (B:5:0x002e, B:7:0x0036, B:9:0x0044, B:11:0x0052, B:19:0x007a, B:26:0x0096, B:28:0x009e, B:30:0x00ac, B:23:0x008b), top: B:399:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[Catch: all -> 0x093d, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x093d, blocks: (B:3:0x000e, B:17:0x0069, B:21:0x0082), top: B:397:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0606 A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0680 A[Catch: all -> 0x0937, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0937, blocks: (B:62:0x0173, B:96:0x01de, B:100:0x0217, B:115:0x026c, B:121:0x0283, B:137:0x02c5, B:147:0x033e, B:170:0x03f9, B:176:0x042c, B:188:0x04cc, B:193:0x051f, B:196:0x0529, B:216:0x0574, B:241:0x05fc, B:254:0x065d, B:261:0x0680, B:232:0x05e0, B:236:0x05ed, B:152:0x036e, B:156:0x039d, B:132:0x02b5), top: B:393:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x069d A[Catch: all -> 0x06a4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x06a4, blocks: (B:266:0x069d, B:275:0x06bd, B:277:0x06c5, B:282:0x06fb, B:291:0x0762, B:297:0x0776, B:300:0x077e, B:303:0x0788, B:313:0x07cf, B:314:0x0803, B:321:0x080e, B:324:0x0813, B:327:0x0824, B:332:0x084e, B:333:0x0856, B:335:0x085c, B:337:0x0868, B:272:0x06b2, B:315:0x0804, B:316:0x0809), top: B:383:0x069b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06aa A[Catch: all -> 0x092f, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x092f, blocks: (B:264:0x0694, B:280:0x06de, B:285:0x0702, B:289:0x0735, B:304:0x07a0, B:305:0x07ba, B:308:0x07c1, B:330:0x0848, B:344:0x088b, B:294:0x076f, B:270:0x06aa, B:263:0x068d), top: B:389:0x068d }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06fb A[Catch: all -> 0x06a4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x06a4, blocks: (B:266:0x069d, B:275:0x06bd, B:277:0x06c5, B:282:0x06fb, B:291:0x0762, B:297:0x0776, B:300:0x077e, B:303:0x0788, B:313:0x07cf, B:314:0x0803, B:321:0x080e, B:324:0x0813, B:327:0x0824, B:332:0x084e, B:333:0x0856, B:335:0x085c, B:337:0x0868, B:272:0x06b2, B:315:0x0804, B:316:0x0809), top: B:383:0x069b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0762 A[Catch: all -> 0x06a4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x06a4, blocks: (B:266:0x069d, B:275:0x06bd, B:277:0x06c5, B:282:0x06fb, B:291:0x0762, B:297:0x0776, B:300:0x077e, B:303:0x0788, B:313:0x07cf, B:314:0x0803, B:321:0x080e, B:324:0x0813, B:327:0x0824, B:332:0x084e, B:333:0x0856, B:335:0x085c, B:337:0x0868, B:272:0x06b2, B:315:0x0804, B:316:0x0809), top: B:383:0x069b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x077e A[Catch: all -> 0x06a4, TryCatch #2 {all -> 0x06a4, blocks: (B:266:0x069d, B:275:0x06bd, B:277:0x06c5, B:282:0x06fb, B:291:0x0762, B:297:0x0776, B:300:0x077e, B:303:0x0788, B:313:0x07cf, B:314:0x0803, B:321:0x080e, B:324:0x0813, B:327:0x0824, B:332:0x084e, B:333:0x0856, B:335:0x085c, B:337:0x0868, B:272:0x06b2, B:315:0x0804, B:316:0x0809), top: B:383:0x069b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0788 A[Catch: all -> 0x06a4, TRY_LEAVE, TryCatch #2 {all -> 0x06a4, blocks: (B:266:0x069d, B:275:0x06bd, B:277:0x06c5, B:282:0x06fb, B:291:0x0762, B:297:0x0776, B:300:0x077e, B:303:0x0788, B:313:0x07cf, B:314:0x0803, B:321:0x080e, B:324:0x0813, B:327:0x0824, B:332:0x084e, B:333:0x0856, B:335:0x085c, B:337:0x0868, B:272:0x06b2, B:315:0x0804, B:316:0x0809), top: B:383:0x069b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017c A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f8 A[Catch: all -> 0x0185, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0185, blocks: (B:33:0x00b4, B:35:0x00bc, B:37:0x00c4, B:39:0x00cc, B:41:0x00d8, B:44:0x00e0, B:47:0x00e8, B:56:0x0125, B:58:0x013e, B:64:0x017c, B:70:0x0192, B:80:0x01ac, B:86:0x01bd, B:88:0x01c5, B:91:0x01cf, B:99:0x01f8, B:102:0x021d, B:112:0x0257, B:117:0x0272, B:119:0x027a, B:123:0x028b, B:125:0x0293, B:128:0x029c, B:139:0x02e5, B:149:0x0346, B:160:0x03ae, B:162:0x03b6, B:164:0x03c2, B:166:0x03ca, B:173:0x0401, B:175:0x0409, B:179:0x0434, B:181:0x043c, B:182:0x0467, B:184:0x046f, B:185:0x049a, B:187:0x04a2, B:190:0x04fa, B:198:0x053c, B:200:0x0544, B:219:0x057a, B:221:0x0582, B:223:0x0590, B:225:0x0595, B:243:0x0606, B:244:0x060a, B:246:0x0610, B:248:0x061e, B:250:0x0626, B:256:0x0663, B:258:0x066c, B:224:0x0593, B:226:0x05b4, B:228:0x05d6, B:229:0x05d9, B:234:0x05e8, B:238:0x05f5, B:202:0x054a, B:204:0x0552, B:206:0x0558, B:208:0x0560, B:210:0x0566, B:212:0x056e, B:154:0x0377, B:142:0x0311, B:144:0x0319, B:129:0x02a6, B:134:0x02bd, B:111:0x023a, B:49:0x00fd, B:51:0x0107, B:53:0x0113, B:104:0x0223, B:106:0x022e), top: B:384:0x00b4, inners: #10 }] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v103 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v27 */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo>] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r39v0, types: [com.safedk.android.analytics.brandsafety.creatives.discoveries.t] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo> a(org.json.JSONObject r40, java.lang.String r41, boolean r42, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a r43) {
        /*
            Method dump skipped, instruction units count: 2393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.t.a(org.json.JSONObject, java.lang.String, boolean, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, com.safedk.android.analytics.brandsafety.creatives.infos.VungleCreativeInfo> a(org.json.JSONObject r31, java.lang.String r32, com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType r33, java.lang.String r34, java.lang.String r35, com.safedk.android.analytics.events.BrandSafetyEvent.AdFormatType r36, long r37, java.lang.String r39) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.t.a(org.json.JSONObject, java.lang.String, com.safedk.android.analytics.brandsafety.BrandSafetyUtils$AdType, java.lang.String, java.lang.String, com.safedk.android.analytics.events.BrandSafetyEvent$AdFormatType, long, java.lang.String):java.util.Map");
    }

    private void a(VungleCreativeInfo vungleCreativeInfo, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (vungleCreativeInfo.p() == null && jSONObject.has(W)) {
            a(jSONObject.getString(W), vungleCreativeInfo, W);
        }
        if (vungleCreativeInfo.p() == null && jSONObject.has(X)) {
            a(jSONObject.getString(X), vungleCreativeInfo, X);
        }
        if (vungleCreativeInfo.p() == null && jSONObject.has(aA)) {
            vungleCreativeInfo.q(jSONObject.getString(aA));
        }
        if (vungleCreativeInfo.p() == null && jSONObject2 != null && jSONObject2.has(aB)) {
            a(jSONObject2.getString(aB), vungleCreativeInfo, aB);
        }
        if (vungleCreativeInfo.p() == null && jSONObject2 != null && jSONObject2.has("CTA_BUTTON_URL")) {
            a(jSONObject2.getString("CTA_BUTTON_URL"), vungleCreativeInfo, "CTA_BUTTON_URL");
        }
        if (vungleCreativeInfo.p() == null && jSONObject2 != null && jSONObject2.has(aD)) {
            a(jSONObject2.getString(aD), vungleCreativeInfo, aD);
        }
        if (vungleCreativeInfo.p() == null && jSONObject3 != null && jSONObject3.has("clickUrl")) {
            Object obj = jSONObject3.get("clickUrl");
            if (obj instanceof String) {
                a(jSONObject3.getString("clickUrl"), vungleCreativeInfo, "clickUrl");
                return;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = jSONObject3.getJSONArray("clickUrl");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    if (vungleCreativeInfo.p() == null) {
                        a(jSONArray.getString(i2), vungleCreativeInfo, "clickUrl_" + i2);
                    }
                }
            }
        }
    }

    private void a(VungleCreativeInfo vungleCreativeInfo, String str, Map<String, String> map) throws JSONException {
        a(str, vungleCreativeInfo, "clickUrl");
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (str2.startsWith("clickUrl")) {
                    a(map.get(str2), vungleCreativeInfo, str2);
                }
            }
        }
    }

    private static void a(CreativeInfo creativeInfo, JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(aw);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject(ax);
        }
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ay);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("APP_NAME");
                if (!TextUtils.isEmpty(strOptString)) {
                    if (z) {
                        creativeInfo.A(CreativeInfo.aK + strOptString);
                    } else {
                        creativeInfo.z(strOptString);
                    }
                }
                String strOptString2 = jSONObjectOptJSONObject2.optString("APP_DESCRIPTION");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (z) {
                        creativeInfo.A(CreativeInfo.aN + strOptString2);
                    } else {
                        creativeInfo.z(strOptString2);
                    }
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString("CTA_BUTTON_TEXT");
                if (!TextUtils.isEmpty(strOptString3)) {
                    if (z) {
                        creativeInfo.A(CreativeInfo.aO + strOptString3);
                    } else {
                        creativeInfo.z(strOptString3);
                    }
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(ag);
            if (jSONObjectOptJSONObject3 != null) {
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("MAIN_IMAGE");
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString4 = jSONObjectOptJSONObject4.optString("url");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        if (z) {
                            creativeInfo.A(CreativeInfo.aL + strOptString4);
                        } else {
                            creativeInfo.y(strOptString4);
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("APP_ICON");
                if (jSONObjectOptJSONObject5 != null) {
                    String strOptString5 = jSONObjectOptJSONObject5.optString("url");
                    if (!TextUtils.isEmpty(strOptString5)) {
                        if (!z) {
                            creativeInfo.y(strOptString5);
                            return;
                        }
                        creativeInfo.A(CreativeInfo.aM + strOptString5);
                    }
                }
            }
        }
    }

    private void a(String str, VungleCreativeInfo vungleCreativeInfo, String str2) {
        if (str != null) {
            str = n.o(str);
        }
        if (str != null) {
            vungleCreativeInfo.q(str);
            Logger.d(o, "app package name will be updated from ", str2, " to ", str);
        }
    }

    private Map<String, String> b(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObject.get(next) instanceof JSONArray) {
                        JSONArray jSONArray = jSONObject.getJSONArray(next);
                        Logger.d(o, "iterating over key '", next, "' , content: ", jSONArray.toString());
                        if (jSONArray.length() > 0) {
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                if (!map.values().contains(jSONArray.getString(i2))) {
                                    map.put(next + "_" + i2, jSONArray.getString(i2));
                                    Logger.d(o, "collecting additional url: ", jSONArray.getString(i2));
                                } else {
                                    Logger.d(o, "url already in map. skipping: ", jSONArray.getString(i2));
                                }
                            }
                        }
                    } else {
                        Logger.d(o, "key '", next, "' is not a JSONArray, skipping");
                    }
                }
            } else {
                Logger.d(o, "tpat key does not exist, exiting");
            }
        } catch (JSONException e2) {
            Logger.e(o, "Error collecting urls under tpat key", e2);
        }
        return map;
    }

    private VungleCreativeInfo a(File file) {
        if (file == null) {
            Logger.d(o, "get ad ID by video file - file is null");
            return null;
        }
        String strD = D(file.getAbsolutePath());
        Logger.d(o, "get ad ID by video file - creative to ID map iteration, looking for '", strD, "', key set: ", bb.keySet().toString());
        PersistentConcurrentHashMap<String, VungleCreativeInfo> persistentConcurrentHashMap = bb;
        if (persistentConcurrentHashMap != null && strD != null) {
            synchronized (persistentConcurrentHashMap) {
                VungleCreativeInfo vungleCreativeInfoRemove = bb.remove(strD);
                if (vungleCreativeInfoRemove != null) {
                    Logger.d(o, Logger.FeatureTag.CI_MATCHING, "get ad ID by video file - CI MATCH! creative found: ", strD);
                    return vungleCreativeInfoRemove;
                }
                Iterator<String> it = bb.keySet().iterator();
                while (it.hasNext()) {
                    VungleCreativeInfo vungleCreativeInfo = bb.get(it.next());
                    if (vungleCreativeInfo.N().equals(strD)) {
                        Logger.d(o, Logger.FeatureTag.CI_MATCHING, "get ad ID by video file - CI MATCH! creative found: ", strD);
                        return vungleCreativeInfo;
                    }
                }
            }
        }
        Logger.d(o, "get ad ID by video file - creative not found");
        return null;
    }

    private String D(String str) {
        if (str != null && str.split("/").length > 1) {
            String str2 = str.split("/")[str.split("/").length - 2];
            Logger.d(o, "ad ID to be searched: ", str2);
            return str2;
        }
        Logger.d(o, "file path is not according to the expected pattern: ", str, ", cannot extract CreativeId");
        return null;
    }

    private boolean c(JSONObject jSONObject) throws JSONException {
        return !((JSONObject) jSONObject.get(c)).has("template_type") ? true : true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public Set<String> c() {
        return new HashSet();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public void i() {
        super.i();
        e.a(bb, "VungleDiscovery:creativeToIdMap");
        e.a(bc, "VungleDiscovery:mediaPlayerIdToCreativeInfo");
        e.a(bd, "VungleDiscovery:adToIdMap");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public RedirectDetails.RedirectType l(String str) {
        if (str != null && str.startsWith(m)) {
            if (str.contains("open")) {
                return RedirectDetails.RedirectType.REDIRECT;
            }
            return null;
        }
        return RedirectDetails.RedirectType.REDIRECT;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String m(String str) {
        if (str != null && str.contains(m)) {
            return com.safedk.android.utils.k.d(str, "url");
        }
        return str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String w(String str) {
        try {
            if (str.startsWith("window.vungle.mraidBridge.notifyReadyEvent")) {
                String strA = com.safedk.android.utils.k.a(str, "\"SESSION_ID\":\"", "\"");
                Logger.d(o, "get ad id from evaluate JS - session ID: ", strA);
                return strA;
            }
            return null;
        } catch (Throwable th) {
            Logger.d(o, "get ad id from evaluate JS exception", th);
            return null;
        }
    }
}
