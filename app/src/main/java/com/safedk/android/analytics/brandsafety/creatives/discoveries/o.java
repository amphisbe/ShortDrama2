package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobExtras;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.b;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.e;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class o extends d {
    private static final String V = "endcard";
    private static final String W = "video_url";
    private static final String X = "cover_url";
    private static final String Y = "media_ext";
    private static final String Z = "request_id";
    private static final String aA = "(function(){var sdkId=\"{{SDK_ID}}\";var address=\"{{ADDRESS}}\";var log=function(message){try{if(typeof window.webkit.messageHandlers.safedkDebug.postMessage===\"function\"){window.webkit.messageHandlers.safedkDebug.postMessage(message)}else{console.log(\"SafeDKWebApInterface safedkDebug object missing\")}}catch(error){}};var lookForPrivacyPolicy=function(){try{var isPrivacyPolicy=document.getElementsByClassName(\"renderer-policy-dialog__container\").length>0;if(isPrivacyPolicy){if(typeof window.webkit.messageHandlers.safedkNoSampling.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSampling.postMessage(sdkId,address,0,0)}else{console.log(\"SafeDKWebApInterface safedkNoSampling object missing\")}}}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}};lookForPrivacyPolicy();try{var MutationObserver=window.WebKitMutationObserver||window.MutationObserver;var observer=new MutationObserver(function(mutations){mutations.forEach(function(mutation){for(var i=0;i<mutation.addedNodes.length;i++){var node=mutation.addedNodes[i];if(node&&node.nodeName!=\"#text\"){lookForPrivacyPolicy()}}})});var config={childList:true,subtree:true};observer.observe(document,config)}catch(error){if(typeof window.webkit.messageHandlers.safedkNoSamplingExc.postMessage===\"function\"){window.webkit.messageHandlers.safedkNoSamplingExc.postMessage(error.message+\"\\n\"+error.stack)}else{console.log(\"SafeDKWebApInterface safedkNoSamplingExc object missing\")}}})();\n";
    private static final String aD = "com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog";
    private static final String aE = "com.bytedance.sdk.openadsdk.common.no";
    private static final String aF = "dynamic_creative";
    private static final String aG = "dpa_related_products";
    private static final String aH = "ivrv";
    private static final String aI = "render_type";
    private static final String aJ = "max_aggregation_endcard_count";
    private static final String aK = "show_endcard";
    private static final String aL = "show_origin_endcard";
    private static final String aM = "endcard_style";
    private static final String aa = "playable";
    private static final String ab = "playable_url";
    private static final String ac = "icon";
    private static final String ad = "image";
    private static final String ae = "dsp_vast";
    private static final String af = "url";
    private static final String ag = "title";
    private static final String ah = "app_name";
    private static final String ai = "button_text";
    private static final String aj = "source";
    private static final String ak = "description";
    private static final String al = "null";
    private static final String am = "tpl_info";
    private static final String an = "data";
    private static final String ao = "dpa_description";
    private static final String ap = "dpa_price_unit";
    private static final String aq = "dpa_price";
    private static final String ar = "dpa_sale_price";
    private static final String as = "url";
    private static final String at = "multi_ad_config";
    private static final String au = "auto_switch";
    private static final String av = "can_loop";
    private static final String aw = "ceiling_type";
    private static final String ax = "has_more";
    private static final String ay = "load_more_strategy";
    private static final String c = "PangleDiscovery";
    private static final String d = "creatives";
    private static final String e = "is_playable";
    private static final String f = "ext";
    private static final String g = "ad_id";
    private static final String h = "ad_slot_type";
    private static final String i = "rit";
    private static final String j = "creative_id";
    private static final String k = "is_dsp_ad";
    private static final String l = "app";
    private static final String m = "package_name";
    private static final String n = "download_url";
    private static final String o = "target_url";
    private static final String p = "video";
    private static final String q = "h265_video";
    private final Map<String, CreativeInfo> aN;
    private final Map<String, CreativeInfo> aO;
    private final Map<String, CreativeInfo> aP;
    private final Set<Integer> aQ;
    private final Map<String, c.a> aR;
    private final Map<String, CreativeInfo> aS;
    final ScheduledExecutorService b;
    private static final String[] az = {"pglstatp.com", "ipstatp.com", "pglstatp-toutiao.com", "pstatp.com"};
    private static final String[] aB = {DeviceRequestsHelper.DEVICE_INFO_DEVICE, "thumbnail"};
    private static final String[] aC = {"app_version", "app_name", "developer_name", "orientation", "height", "width", AdMobExtras.Keys.ASPECT_RATIO, "lp", "is_pre_render"};

    public o() {
        super(h.u, c);
        this.aN = new ConcurrentHashMap();
        this.aO = new ConcurrentHashMap();
        this.aP = new ConcurrentHashMap();
        this.aQ = new LinkedHashSetWithItemLimit(20L);
        this.aR = new LimitedConcurrentHashMap(50);
        this.aS = new LimitedConcurrentHashMap(50);
        this.b = Executors.newScheduledThreadPool(1);
        this.E.b(AdNetworkConfiguration.SUPPORTS_PREFETCH_RECEIVING_BY_APPLOVIN, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_JAVASCRIPT_BASED_PRIVACY_BUTTON_CLICK_DETECTION_IN_FULLSCREEN_ADS, true);
        this.E.b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION, true);
        this.E.b(AdNetworkConfiguration.AD_NETWORK_SUPPORTS_PREFETCH_REUSE, true);
        this.E.b(AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, true);
        this.E.b(AdNetworkConfiguration.AD_ID_EXTRACTED_FROM_BANNER_WEB_VIEW_IS_MAX_CREATIVE_ID, true);
        this.E.b(AdNetworkConfiguration.JS_PRIVACY_BUTTON_CLICK_DETECTION_SCRIPT, aA);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, true);
        this.E.b(AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, true);
        this.E.a(AdNetworkConfiguration.MREC_SCREENSHOT_TAKING_DELAY, 2L);
        this.E.b(AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, true);
        Logger.d(c, "PangleDiscovery ctor created");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<CreativeInfo> a(String str, String str2, Map<String, List<String>> map, c.a aVar, byte[] bArr) throws JSONException {
        Object[] objArr = new Object[6];
        objArr[0] = "generate info url: ";
        objArr[1] = str;
        objArr[2] = " , headers: ";
        objArr[3] = map != null ? map.toString() : "null";
        objArr[4] = ", buffer: ";
        objArr[5] = str2;
        Logger.printFullVerboseLog(c, objArr);
        if (aVar == null) {
            return C(str2);
        }
        Logger.d(c, "generate info, event id: ", aVar.a, ", max params: ", aVar);
        this.aR.put(aVar.a, aVar);
        return null;
    }

    private List<CreativeInfo> C(String str) throws JSONException {
        c.a aVar;
        String str2;
        String str3;
        ArrayList<CreativeInfo> arrayList = new ArrayList();
        if (!this.aQ.add(Integer.valueOf(str.hashCode()))) {
            Logger.d(c, "generate info, already parsed a similar prefetch, ignoring...");
            return arrayList;
        }
        if (!n.n(str)) {
            Logger.d(c, "generate info - not a valid JSON string");
        } else {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("request_id");
            if (strOptString == null) {
                aVar = null;
            } else {
                c.a aVar2 = this.aR.get(strOptString);
                Logger.d(c, "generate info, request id: ", strOptString, ", max params: ", aVar2);
                aVar = aVar2;
            }
            ArrayList arrayList2 = new ArrayList();
            if (jSONObject.has(d)) {
                JSONArray jSONArray = jSONObject.getJSONArray(d);
                str2 = strOptString;
                Logger.d(c, "generate info creatives contains ", Integer.valueOf(jSONArray.length()), " items");
                int i2 = 0;
                while (i2 < jSONArray.length()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    JSONArray jSONArray2 = jSONArray;
                    this.aQ.add(Integer.valueOf(jSONObject2.toString().hashCode()));
                    PangleCreativeInfo pangleCreativeInfoA = a(jSONObject2, i2, arrayList2, aVar);
                    if (pangleCreativeInfoA != null) {
                        arrayList.add(pangleCreativeInfoA);
                        if (!arrayList2.isEmpty()) {
                            arrayList.addAll(arrayList2);
                        }
                    }
                    i2++;
                    jSONArray = jSONArray2;
                }
            } else {
                str2 = strOptString;
                PangleCreativeInfo pangleCreativeInfoA2 = a(jSONObject, 0, arrayList2, aVar);
                if (pangleCreativeInfoA2 != null) {
                    arrayList.add(pangleCreativeInfoA2);
                    if (!arrayList2.isEmpty()) {
                        arrayList.addAll(arrayList2);
                    }
                }
            }
            Logger.d(c, "generate info - total creatives: ", Integer.valueOf(arrayList.size()));
            try {
                String str4 = "fe0";
                if (!arrayList.isEmpty() && jSONObject.has(at)) {
                    String string = jSONObject.getString(at);
                    if (TextUtils.isEmpty(string)) {
                        str4 = "fe=1|len=0";
                    } else {
                        String str5 = "fe=1|len=" + string.length();
                        JSONObject jSONObject3 = new JSONObject(string);
                        if (jSONObject3.has(au)) {
                            str5 = str5 + "|as=" + jSONObject3.getInt(au);
                        }
                        if (jSONObject3.has(av)) {
                            str5 = str5 + "|cl=" + jSONObject3.getInt(av);
                        }
                        if (jSONObject3.has(aw)) {
                            str5 = str5 + "|ct=" + jSONObject3.getInt(aw);
                        }
                        if (jSONObject3.has(ax)) {
                            str5 = str5 + "|hm=" + jSONObject3.getBoolean(ax);
                        }
                        if (!jSONObject3.has(ay)) {
                            str4 = str5;
                        } else {
                            str4 = str5 + "|lms=" + jSONObject3.getInt(ay);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (((PangleCreativeInfo) ((CreativeInfo) it.next())).av()) {
                        i3++;
                    }
                }
                String string2 = UUID.randomUUID().toString();
                String str6 = "/multi_ad/ad_count_" + arrayList.size() + PangleCreativeInfo.aa + i3;
                for (CreativeInfo creativeInfo : arrayList) {
                    creativeInfo.u(str4);
                    if (aVar != null) {
                        creativeInfo.h(aVar.a);
                    }
                    if (!TextUtils.isEmpty(creativeInfo.n()) || TextUtils.isEmpty(str2)) {
                        str3 = str2;
                    } else {
                        str3 = str2;
                        creativeInfo.h(str3);
                    }
                    if (arrayList.size() > 1) {
                        PangleCreativeInfo pangleCreativeInfo = (PangleCreativeInfo) creativeInfo;
                        pangleCreativeInfo.a(string2);
                        pangleCreativeInfo.ao();
                        pangleCreativeInfo.e(pangleCreativeInfo.h() + str6 + PangleCreativeInfo.Z + pangleCreativeInfo.at());
                        Logger.d(c, "generate info - multi ci downstream struct set to ", pangleCreativeInfo.h(), " for id ", pangleCreativeInfo.L(), ", common multi UUD: ", string2);
                    }
                    str2 = str3;
                }
            } catch (Exception e2) {
                Logger.d(c, "parsing exc: ", e2.getMessage());
            }
        }
        return arrayList;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<CreativeInfo> u(String str) {
        List<CreativeInfo> list;
        ArrayList<CreativeInfo> arrayList;
        try {
            list = this.K.get(str);
        } catch (Exception e2) {
            Logger.d(c, "multi: exc: ", e2.getMessage());
        }
        if (list != null && list.size() != 0) {
            if (list.size() == 1) {
                return list;
            }
            Logger.d(c, "multi: multiCiList size: ", Integer.valueOf(list.size()));
            synchronized (list) {
                arrayList = new ArrayList(list);
            }
            String str2 = null;
            for (CreativeInfo creativeInfo : arrayList) {
                if (creativeInfo instanceof PangleCreativeInfo) {
                    String strAs = ((PangleCreativeInfo) creativeInfo).as();
                    if (!TextUtils.isEmpty(strAs)) {
                        str2 = strAs;
                    }
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                ArrayList arrayList2 = new ArrayList();
                for (CreativeInfo creativeInfo2 : arrayList) {
                    if (creativeInfo2 instanceof PangleCreativeInfo) {
                        PangleCreativeInfo pangleCreativeInfo = (PangleCreativeInfo) creativeInfo2;
                        if (str2.equals(pangleCreativeInfo.as())) {
                            Logger.d(c, "multi: current commonUuid: ", str2, ", ad ID: ", pangleCreativeInfo.L());
                            arrayList2.add(pangleCreativeInfo);
                        }
                    }
                }
                return arrayList2;
            }
            Logger.d(c, "multi: no commonUuid found in cis, adId: ", str);
            return null;
        }
        return null;
    }

    private PangleCreativeInfo a(JSONObject jSONObject, int i2, List<PangleCreativeInfo> list, c.a aVar) throws JSONException {
        BrandSafetyUtils.AdType adTypeA;
        BrandSafetyUtils.AdType adType;
        String strOptString;
        String strOptString2;
        String str;
        String str2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String str3;
        String str4;
        String str5;
        String str6;
        String strOptString7;
        JSONObject jSONObject2;
        String str7;
        String strOptString8;
        if (jSONObject.has(f)) {
            JSONObject jSONObject3 = new JSONObject(jSONObject.getString(f));
            String strOptString9 = jSONObject3.optString(i, null);
            String strOptString10 = jSONObject3.optString("creative_id", null);
            int iOptInt = jSONObject3.optInt(h, 0);
            if (aVar == null) {
                adTypeA = null;
            } else {
                adTypeA = BrandSafetyUtils.a(aVar.b);
            }
            if (adTypeA != null) {
                adType = adTypeA;
            } else {
                BrandSafetyUtils.AdType adType2 = (iOptInt == 1 || iOptInt == 5) ? BrandSafetyUtils.AdType.BANNER : BrandSafetyUtils.AdType.INTERSTITIAL;
                Logger.d(c, "generate info - ad type fallback, adSlotType=", Integer.valueOf(iOptInt), ", adType=", adType2);
                adType = adType2;
            }
            if (!jSONObject.has(Y)) {
                strOptString = null;
            } else {
                strOptString = jSONObject.getJSONObject(Y).optString("request_id", null);
            }
            if (!jSONObject.has("app")) {
                strOptString2 = null;
                str = null;
                str2 = PangleCreativeInfo.E;
                strOptString3 = null;
            } else {
                JSONObject jSONObject4 = jSONObject.getJSONObject("app");
                String strOptString11 = jSONObject4.optString("package_name", null);
                strOptString2 = jSONObject4.optString("download_url", null);
                str = strOptString11;
                strOptString3 = jSONObject4.optString("app_name", null);
                str2 = "app";
            }
            String strOptString12 = jSONObject.optString(o, null);
            if (strOptString2 == null) {
                strOptString2 = strOptString12;
            }
            boolean zOptBoolean = jSONObject.optBoolean(e, false);
            String str8 = !zOptBoolean ? str2 : str2 + PangleCreativeInfo.Y;
            if (!jSONObject.has("video")) {
                strOptString4 = null;
                strOptString5 = null;
                strOptString6 = null;
            } else {
                JSONObject jSONObject5 = jSONObject.getJSONObject("video");
                strOptString5 = jSONObject5.optString("endcard", null);
                strOptString6 = jSONObject5.optString("video_url", null);
                strOptString4 = jSONObject5.optString(X, null);
            }
            if (!jSONObject.has(q)) {
                String str9 = strOptString6;
                str3 = strOptString5;
                str4 = str9;
            } else {
                JSONObject jSONObject6 = jSONObject.getJSONObject(q);
                if (TextUtils.isEmpty(strOptString5)) {
                    strOptString5 = jSONObject6.optString("endcard", null);
                }
                if (TextUtils.isEmpty(strOptString6)) {
                    strOptString6 = jSONObject6.optString("video_url", null);
                }
                if (TextUtils.isEmpty(strOptString4)) {
                    strOptString4 = jSONObject6.optString(X, null);
                }
                String str10 = strOptString6;
                str3 = strOptString5;
                str4 = str10;
            }
            String strOptString13 = jSONObject.optString(ab, null);
            if (strOptString13 == null && jSONObject.has("playable")) {
                strOptString13 = jSONObject.getJSONObject("playable").optString(ab, null);
            }
            if (strOptString13 == null) {
                strOptString13 = jSONObject3.optString(ab, null);
            }
            if (!"null".equals(strOptString13)) {
                str5 = strOptString13;
            } else {
                str5 = null;
            }
            String str11 = str4;
            String str12 = strOptString2;
            String str13 = strOptString;
            BrandSafetyUtils.AdType adType3 = adType;
            String str14 = strOptString3;
            String str15 = str3;
            PangleCreativeInfo pangleCreativeInfo = new PangleCreativeInfo(adType, strOptString, strOptString10, str12, str11, str5, zOptBoolean, strOptString9, this.I, str, str8);
            Logger.d(c, "generate info - CI created: ", pangleCreativeInfo);
            List<String> listF = n.f(a(jSONObject).toString());
            if (jSONObject.has(ae)) {
                a((CreativeInfo) pangleCreativeInfo, (String) null, jSONObject.getString(ae), true);
                pangleCreativeInfo.e(CreativeInfo.r);
            } else {
                if (str11 != null) {
                    listF.remove(str11);
                }
                pangleCreativeInfo.b(listF);
            }
            List<String> arrayList = new ArrayList<>();
            for (String str16 : listF) {
                CharSequence[] charSequenceArr = az;
                int length = charSequenceArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    if (!str16.contains(charSequenceArr[i3])) {
                        i3++;
                    } else {
                        arrayList.add(str16);
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(str15)) {
                str6 = str15;
            } else {
                str6 = str15;
                arrayList.add(str6);
            }
            if (!TextUtils.isEmpty(strOptString4)) {
                arrayList.add(strOptString4);
            }
            pangleCreativeInfo.c(arrayList);
            if (iOptInt == 5 && aVar != null) {
                String strOptString14 = jSONObject.optString("app_name");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
                if (jSONObjectOptJSONObject != null) {
                    strOptString7 = jSONObjectOptJSONObject.optString("url", null);
                } else {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
                    if (jSONArrayOptJSONArray != null && (jSONObject2 = jSONArrayOptJSONArray.getJSONObject(0)) != null) {
                        strOptString7 = jSONObject2.optString("url", null);
                    } else {
                        strOptString7 = null;
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("icon");
                if (jSONObjectOptJSONObject2 == null) {
                    str7 = null;
                    strOptString8 = null;
                } else {
                    str7 = null;
                    strOptString8 = jSONObjectOptJSONObject2.optString("url", null);
                }
                String strOptString15 = jSONObject.optString("title", str7);
                if (aVar.b == BrandSafetyEvent.AdFormatType.NATIVE) {
                    if (!TextUtils.isEmpty(str14)) {
                        strOptString14 = str14;
                    }
                    if (!TextUtils.isEmpty(strOptString7)) {
                        strOptString4 = strOptString7;
                    }
                    String strOptString16 = jSONObject.optString(ao);
                    String strOptString17 = jSONObject.optString(ai);
                    if (!TextUtils.isEmpty(strOptString14)) {
                        pangleCreativeInfo.A(CreativeInfo.aK + strOptString14);
                    }
                    if (!TextUtils.isEmpty(strOptString4)) {
                        pangleCreativeInfo.A(CreativeInfo.aL + strOptString4);
                    }
                    if (!TextUtils.isEmpty(strOptString8)) {
                        pangleCreativeInfo.A(CreativeInfo.aM + strOptString8);
                    }
                    if (!TextUtils.isEmpty(strOptString15) || !TextUtils.isEmpty(strOptString16)) {
                        pangleCreativeInfo.A(CreativeInfo.aN + strOptString15 + " " + strOptString16);
                    }
                    if (!TextUtils.isEmpty(strOptString17)) {
                        pangleCreativeInfo.A(CreativeInfo.aO + strOptString17);
                    }
                } else if (aVar.b == BrandSafetyEvent.AdFormatType.BANNER || aVar.b == BrandSafetyEvent.AdFormatType.MREC) {
                    pangleCreativeInfo.z(strOptString15);
                    pangleCreativeInfo.z(strOptString14);
                    pangleCreativeInfo.z(str14);
                    pangleCreativeInfo.z(jSONObject.optString("source", null));
                    pangleCreativeInfo.y(strOptString8);
                    pangleCreativeInfo.y(strOptString7);
                }
            }
            if (adType3 == BrandSafetyUtils.AdType.INTERSTITIAL) {
                if (str6 != null) {
                    String strA = com.safedk.android.utils.k.a(com.safedk.android.utils.k.a(n.z(str6), aC), aB);
                    Logger.d(c, "generate info - keep interstitial CI by end-card: ", strA);
                    synchronized (this.aO) {
                        this.aO.put(strA, pangleCreativeInfo);
                    }
                    synchronized (this.aS) {
                        this.aS.put(strA, pangleCreativeInfo);
                    }
                }
                if (!TextUtils.isEmpty(strOptString12)) {
                    String strReplace = n.z(strOptString12).replace("/?", "?");
                    Logger.d(c, "generate info - keep interstitial CI by target url: ", strReplace);
                    synchronized (this.aO) {
                        this.aO.put(strReplace, pangleCreativeInfo);
                    }
                    synchronized (this.aS) {
                        this.aS.put(strReplace, pangleCreativeInfo);
                    }
                }
                if (!TextUtils.isEmpty(str5)) {
                    String strReplace2 = n.z(str5).replace("/?", "?");
                    Logger.d(c, "generate info - clean playable url : ", strReplace2);
                    synchronized (this.aS) {
                        this.aS.put(strReplace2, pangleCreativeInfo);
                    }
                }
                String strDecode = str12;
                if (strDecode != null) {
                    try {
                        strDecode = URLDecoder.decode(strDecode, "UTF-8");
                    } catch (Throwable th) {
                    }
                    String strA2 = com.safedk.android.utils.k.a(strDecode, aB);
                    Logger.d(c, "generate info - keep interstitial CI by click url: ", strA2);
                    synchronized (this.aN) {
                        this.aN.put(strA2, pangleCreativeInfo);
                    }
                }
            } else {
                a(jSONObject, (CreativeInfo) pangleCreativeInfo);
            }
            Logger.d(c, "generate info - keep CI with adId: ", str13);
            synchronized (this.aP) {
                this.aP.put(str13, pangleCreativeInfo);
            }
            String strOptString18 = jSONObject.optString(ao);
            String strOptString19 = jSONObject.optString(ap);
            int iOptInt2 = jSONObject.optInt(aq, 0);
            int iOptInt3 = jSONObject.optInt(ar, 0);
            if (!TextUtils.isEmpty(strOptString18) || !TextUtils.isEmpty(strOptString19) || iOptInt2 > 0 || iOptInt3 > 0) {
                Logger.d(c, "generate info - DPA detected for adId ", str13);
                pangleCreativeInfo.au();
                pangleCreativeInfo.e(pangleCreativeInfo.h() + PangleCreativeInfo.ab);
            }
            a(jSONObject, pangleCreativeInfo, i2, list, aVar);
            return pangleCreativeInfo;
        }
        Logger.d(c, "generate info 'ext' element is missing");
        return null;
    }

    private JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            Pair<JSONObject, String> pairB = b(jSONObject2);
            JSONObject jSONObject3 = (JSONObject) pairB.first;
            if (jSONObject3 != null) {
                jSONObject3.remove(d);
                jSONObject3.remove(aG);
                if (am.equals(pairB.second) && (jSONObjectOptJSONObject = jSONObject2.optJSONObject((String) pairB.second)) != null) {
                    jSONObjectOptJSONObject.put(aF, jSONObject3.toString());
                }
            }
            return jSONObject2;
        } catch (JSONException e2) {
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<org.json.JSONObject, java.lang.String> b(org.json.JSONObject r7) {
        /*
            java.lang.String r0 = "PangleDiscovery"
            java.lang.String r1 = "dynamic_creative"
            org.json.JSONObject r2 = r7.optJSONObject(r1)
            java.lang.String r3 = "tpl_info"
            java.lang.String r4 = "creatives"
            if (r2 != 0) goto L46
            org.json.JSONObject r7 = r7.optJSONObject(r3)
            if (r7 == 0) goto L46
            java.lang.String r7 = r7.optString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 != 0) goto L46
            r1 = 1
            r4 = 0
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L34
            r5.<init>(r7)     // Catch: org.json.JSONException -> L34
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: org.json.JSONException -> L31
            java.lang.String r2 = "generate info - found dynamic creative block under creatives->tpl_info"
            r7[r4] = r2     // Catch: org.json.JSONException -> L31
            com.safedk.android.utils.Logger.d(r0, r7)     // Catch: org.json.JSONException -> L31
            r2 = r5
            goto L47
        L31:
            r7 = move-exception
            r2 = r5
            goto L35
        L34:
            r7 = move-exception
        L35:
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "generate info - failed to find dynamic creative block: "
            r5[r4] = r6
            java.lang.String r7 = r7.getMessage()
            r5[r1] = r7
            com.safedk.android.utils.Logger.d(r0, r5)
            goto L47
        L46:
            r3 = r4
        L47:
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r2, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.o.b(org.json.JSONObject):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(org.json.JSONObject r17, com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo r18, int r19, java.util.List<com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo> r20, com.safedk.android.analytics.brandsafety.creatives.discoveries.c.a r21) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.o.a(org.json.JSONObject, com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo, int, java.util.List, com.safedk.android.analytics.brandsafety.creatives.discoveries.c$a):void");
    }

    private void a(JSONObject jSONObject, CreativeInfo creativeInfo) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(am);
        Logger.d(c, "check if not video ad - tpl info obj= ", jSONObjectOptJSONObject);
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("data");
            Logger.d(c, "check if not video ad - tpl info string= ", strOptString);
            if (!TextUtils.isEmpty(strOptString)) {
                if (strOptString.contains("\\\"type\\\":\\\"video-") || strOptString.contains("\"type\":\"video-")) {
                    Logger.d(c, "check if not video ad - ad is video. adding to downstream struct");
                    creativeInfo.a("video", "/");
                } else {
                    Logger.d(c, "check if not video ad - setting ad not a video ad!");
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(String str, CreativeInfo creativeInfo) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean B(String str) {
        String strA = com.safedk.android.utils.k.a(str, aB);
        if (this.aN.containsKey(strA)) {
            return true;
        }
        return this.aO.containsKey(com.safedk.android.utils.k.a(strA, aC).replace("/?", "?"));
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected boolean b(String str, Bundle bundle) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public AdNetworkDiscovery.WebViewResourceMatchingMethod b() {
        return AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public String c(String str, String str2) {
        Logger.d(c, "get ad ID from resource started, bufferValue = ", str, ", url =", str2);
        if (str2 == null) {
            return null;
        }
        String strReplace = com.safedk.android.utils.k.a(com.safedk.android.utils.k.a(str2, aB), aC).replace("/?", "?");
        PangleCreativeInfo pangleCreativeInfo = (PangleCreativeInfo) this.aO.get(strReplace);
        if (pangleCreativeInfo != null) {
            Logger.d(c, Logger.FeatureTag.CI_MATCHING, "get ad ID from resource - ci found for url : ", str2);
            if (pangleCreativeInfo.h() != null && pangleCreativeInfo.h().contains(PangleCreativeInfo.E)) {
                Logger.d(c, "get ad ID from resource - identified website end card for url : ", str2);
                pangleCreativeInfo.a(true);
                pangleCreativeInfo.a((Boolean) true);
            }
            Logger.d(c, "get ad ID from resource - found interstitial CI by end card: ", strReplace);
            return pangleCreativeInfo.L();
        }
        try {
            str2 = URLDecoder.decode(str2, "UTF-8");
        } catch (Throwable th) {
        }
        String strA = com.safedk.android.utils.k.a(str2, aB);
        PangleCreativeInfo pangleCreativeInfo2 = (PangleCreativeInfo) this.aN.get(strA);
        if (pangleCreativeInfo2 == null) {
            return null;
        }
        Logger.d(c, "get ad ID from resource - found interstitial CI by click url: ", strA);
        return pangleCreativeInfo2.L();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean e(View view) {
        if (view == null) {
            Logger.d(c, "Ad View view is null");
            return false;
        }
        if (super.e(view) || view.getClass().getName().equals("com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView") || view.getClass().getName().equals("com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout") || view.getClass().getName().equals("com.bytedance.sdk.openadsdk.component.view.OpenScreenAdVideoExpressView") || view.getClass().getName().equals("com.bytedance.sdk.openadsdk.component.view.OpenScreenAdExpressView") || view.getClass().getName().startsWith("com.bytedance.sdk.openadsdk.core.video.nativevideo") || (view.getClass().getName().startsWith("com.bytedance.sdk.openadsdk.core") && (view instanceof FrameLayout))) {
            return true;
        }
        return (view.getClass().getName().startsWith("com.bytedance.sdk.openadsdk.core") || view.getClass().getName().startsWith("com.bytedance.sdk.component")) && (view instanceof FrameLayout);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected List<String> j() {
        return Arrays.asList(h.u);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    protected String a(BrandSafetyUtils.AdType adType, Object obj, String str) {
        Object obj2;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey("request_id") && (obj2 = map.get("request_id")) != null) {
                Logger.d(c, "extract ad info - request ID: ", obj2);
                return obj2.toString();
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public CreativeInfo b(Object obj) {
        CreativeInfo creativeInfo;
        if (obj instanceof String) {
            String str = (String) obj;
            Logger.d(c, "match info find ci, creative infos by id: ", this.aP.keySet());
            synchronized (this.aP) {
                creativeInfo = this.aP.get(str);
            }
            if (creativeInfo != null) {
                Logger.d(c, "match info by id - MATCH FOUND, CI: ", creativeInfo.aa());
                creativeInfo.t("creative_id");
                Logger.d(c, Logger.FeatureTag.CI_MATCHING, "match info by id - MATCH FOUND, CI: ", creativeInfo.aa());
                return creativeInfo;
            }
            synchronized (this.aO) {
                Logger.d(c, "match info find ci, creative infos by endcard: ", this.aO.keySet());
                for (CreativeInfo creativeInfo2 : this.aO.values()) {
                    if (creativeInfo2.L().equals(str)) {
                        Logger.d(c, "match info by endcard - MATCH FOUND, ci: ", creativeInfo2.aa());
                        creativeInfo2.t("endcard");
                        return creativeInfo2;
                    }
                }
                synchronized (this.aP) {
                    Logger.d(c, "match info find ci, creative infos by event id: ", this.aO.keySet());
                    for (CreativeInfo creativeInfo3 : this.aP.values()) {
                        if (creativeInfo3.K() == BrandSafetyUtils.AdType.NATIVE && creativeInfo3.L().contains(str)) {
                            Logger.d(c, "match info by event id - MATCH FOUND, ci: ", creativeInfo3.aa());
                            return creativeInfo3;
                        }
                    }
                    Logger.d(c, "match info find ci no match cannot match with: ", str);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void c(View view) {
        j(view);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void d(View view) {
        j(view);
    }

    private boolean i(View view) {
        int iIntValue;
        int identifier = SafeDK.getInstance().m().getResources().getIdentifier("tt_reward_full_feedback", com.smartdigimkt.v0.k.d, SafeDK.getInstance().m().getPackageName());
        if (n(view)) {
            try {
                Field declaredField = ImageView.class.getDeclaredField("mResource");
                declaredField.setAccessible(true);
                iIntValue = ((Integer) declaredField.get(view)).intValue();
            } catch (Exception e2) {
                Logger.d(c, "on view clicked - could not get mResource from ShadowImageView");
                iIntValue = -1;
            }
        } else {
            iIntValue = -1;
        }
        return iIntValue == identifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j(android.view.View r17) {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.discoveries.o.j(android.view.View):void");
    }

    private boolean k(View view) {
        boolean z = view.getParent().getClass().getName().equals("com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislikeFeedBack") || (view.getParent().getClass().getName().startsWith("com.bytedance.sdk.component") && (view instanceof FrameLayout));
        if (z) {
            Logger.d(c, "isViewDynamicDislikeFeedBack identified ", view);
        }
        return z;
    }

    private boolean l(View view) {
        boolean z = view.getParent().getClass().getName().equals("com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2") || (view.getParent() instanceof FrameLayout);
        if (z) {
            Logger.d(c, "isViewTopLayoutDislike2 identified ", view);
        }
        return z;
    }

    private boolean m(View view) {
        boolean z = view.getClass().getName().equals("com.bytedance.sdk.openadsdk.core.widget.ShadowTextView") || (view.getClass().getName().startsWith(h.u) && (view instanceof TextView));
        if (z) {
            Logger.d(c, "isViewShadowTextView identified ", view);
        }
        return z;
    }

    private boolean n(View view) {
        boolean z = view.getClass().getName().equals("com.bytedance.sdk.openadsdk.core.widget.ShadowImageView") || (view.getClass().getName().startsWith(h.u) && (view instanceof ImageView));
        if (z) {
            Logger.d(c, "isViewShadowImageView identified ", view);
        }
        return z;
    }

    private boolean a(WeakReference<View> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        boolean zContains = weakReference.get().getClass().getName().contains("NativeExpressVideoView");
        if (zContains) {
            Logger.d(c, "isViewNativeExpressVideoView identified ", weakReference.get());
        }
        return zContains;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(com.safedk.android.analytics.brandsafety.d dVar, List<WeakReference<View>> list) {
        boolean z = false;
        for (WeakReference<View> weakReference : list) {
            if (weakReference != null && weakReference.get() != null && a(weakReference)) {
                Logger.d(c, "save screenshot view - saving view= ", weakReference.get(), ", with key= ", dVar);
                this.Q.put(dVar, new WeakReference<>(weakReference.get()));
                z = true;
            }
        }
        if (!z) {
            super.a(dVar, list);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d
    public void i() {
        super.i();
        e.a(this.aP, "PangleDiscovery:creativeInfosById");
        e.a(this.aO, "PangleDiscovery:creativeInfosByEndcard");
        e.a(this.aN, "PangleDiscovery:creativeInfosByClickUrl");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void a(View view, int i2, int i3) {
        boolean z = (View.MeasureSpec.getSize(i2) == 0 && View.MeasureSpec.getSize(i3) == 0) ? false : true;
        Logger.d(c, "view on measure - view= ", view, ",   size is not zero= ", Boolean.valueOf(z));
        String name = view.getClass().getName();
        if (TextUtils.isEmpty(name)) {
            return;
        }
        if ((name.equals(aD) || name.equals(aE)) && z) {
            String strA = BrandSafetyUtils.a(view);
            Logger.d(c, Logger.FeatureTag.AD_CAPTURE, "view on measure - view is pp/dislike, Stop taking screenshot for current impression, address=", strA);
            b.a(strA, m.q, new m.a[0]);
            CreativeInfoManager.b(h.u, strA);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean q(String str) {
        HashMap map;
        if (str == null) {
            return false;
        }
        String strReplace = str.replace("/?", "?");
        synchronized (this.aS) {
            map = new HashMap(this.aS);
        }
        for (String str2 : map.keySet()) {
            if (strReplace.toLowerCase().startsWith(str2.toLowerCase())) {
                Logger.d(c, "should stop collecting resources, url: ", strReplace);
                PangleCreativeInfo pangleCreativeInfo = (PangleCreativeInfo) map.get(str2);
                if (pangleCreativeInfo != null) {
                    Logger.d(c, "should stop collecting resources, ci found for url : ", strReplace);
                    if (pangleCreativeInfo.h() != null && pangleCreativeInfo.h().contains(PangleCreativeInfo.E)) {
                        Logger.d(c, "should stop collecting resources, identified website end card for url : ", strReplace);
                        List<CreativeInfo> arrayList = this.K.get(pangleCreativeInfo.L());
                        if (arrayList == null || arrayList.isEmpty()) {
                            arrayList = new ArrayList<>();
                            arrayList.add(pangleCreativeInfo);
                        }
                        for (CreativeInfo creativeInfo : arrayList) {
                            creativeInfo.a(true);
                            creativeInfo.a((Boolean) true);
                        }
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public boolean A(String str) {
        if (str.contains("\"did\"") && str.contains("\"s_send_ts\"")) {
            return true;
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public void e(String str) {
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        try {
            if (!str.startsWith("{\"creatives\"") && !str.startsWith("{\"interaction_type\"")) {
                if (str.contains("{\"app_log_url\"")) {
                    Logger.printFullVerboseLog(c, "message is: ", str);
                    final SafeDK safeDK = SafeDK.getInstance();
                    if (str.contains("\"tag\":\"fullscreen_interstitial_ad\"") || str.contains("\"tag\":\"rewarded_video\"")) {
                        if (!str.contains("\"label\":\"feed_over\"") && !str.contains("\"label\":\"skip\"") && (!str.contains("\"label\":\"endcard_page_info\"") || !str.contains("\"track_name\\\":\\\"endcard_pageview\\\""))) {
                            if (str.contains("\"event\":\"feed_play\"")) {
                                Logger.d(c, "video start event detected");
                                CreativeInfoManager.a(this.U, (String) null, false, "event");
                            }
                            z = false;
                        }
                        CreativeInfoManager.a(this.U, (String) null, true, "event");
                        z = true;
                    } else {
                        if (!str.contains("\"tag\":\"landingpage_direct\",\"label\":\"load_finish\"") && (!str.contains("\"tag\":\"landingpage_direct\"") || !str.contains("\"event\":\"progress_load_finish\""))) {
                            if (str.contains("\"tag\":\"banner_ad\"") && ((str.contains("\"event\":\"feed_over\"") || str.contains("\"event\":\"play_error\"")) && n.n(str) && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("params")) != null)) {
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("log_extra");
                                String strOptString = jSONObjectOptJSONObject.optString("log_extra");
                                if (!TextUtils.isEmpty(strOptString) && n.n(strOptString) && jSONObjectOptJSONObject2 == null) {
                                    jSONObjectOptJSONObject2 = new JSONObject(strOptString);
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    final String string = jSONObjectOptJSONObject2.getString("req_id");
                                    if (!TextUtils.isEmpty(string) && safeDK != null && safeDK.A() != null) {
                                        this.b.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.creatives.discoveries.o.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                safeDK.A().g(o.this.U, string);
                                            }
                                        }, 1L, TimeUnit.SECONDS);
                                    }
                                }
                            }
                            z = false;
                        }
                        CreativeInfoManager.a(this.U, (String) null, true, "event");
                        if (safeDK != null && safeDK.z() != null) {
                            Logger.d(c, "landingpage_direct added to downstream struct");
                            safeDK.z().g(h.u, "landingpage_direct");
                        }
                        z = true;
                    }
                    if (z && safeDK != null && safeDK.z() != null) {
                        safeDK.z().s(this.U);
                    }
                    return;
                }
                if (n.n(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString2 = jSONObject.optString("track_name");
                    if (!TextUtils.isEmpty(strOptString2) && strOptString2.equals("endcard_pageview")) {
                        Logger.d(c, "json object init - found endcard");
                        CreativeInfoManager.f(this.U);
                    } else if (!TextUtils.isEmpty(jSONObject.optString("video_url")) && !TextUtils.isEmpty(jSONObject.optString("total_duration"))) {
                        Logger.d(c, "json object init - video ended");
                        CreativeInfoManager.a(this.U, (String) null, true, "event");
                    }
                    if (jSONObject.has("clickAreaType") && jSONObject.get("clickAreaType").equals("View-DISLIKE")) {
                        Logger.d(c, "json object init - dislike view clicked");
                        List<com.safedk.android.analytics.brandsafety.o> listA = SafeDK.getInstance().z().I.a(h.u);
                        if (listA != null && listA.size() == 1) {
                            String strA = BrandSafetyUtils.a(listA.get(0).K());
                            Logger.d(c, Logger.FeatureTag.AD_CAPTURE, "json object init - clicked the 'top dislike' ShadowTextView. Stop taking screenshot for current impression, address=", strA);
                            b.a(strA, m.q, new m.a[0]);
                            CreativeInfoManager.b(h.u, strA);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            CreativeInfoManager.a(this.U, "@!1:ad_fetch@!", str, (Map<String, List<String>>) null);
        } catch (Throwable th) {
            Logger.e(c, "Exception in json object detected", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.discoveries.d, com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery
    public List<String> e() {
        List<String> listE = super.e();
        listE.add("url");
        return listE;
    }

    public static String a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                if (bitmapDrawable.getBitmap() != null) {
                    byte[] ninePatchChunk = bitmapDrawable.getBitmap().getNinePatchChunk();
                    if (ninePatchChunk != null) {
                        messageDigest.update(ninePatchChunk);
                    } else {
                        messageDigest.update(bitmapDrawable.getBitmap().getConfig().toString().getBytes("UTF-8"));
                        messageDigest.update(String.valueOf(bitmapDrawable.getBitmap().getWidth()).getBytes("UTF-8"));
                        messageDigest.update(String.valueOf(bitmapDrawable.getBitmap().getHeight()).getBytes("UTF-8"));
                    }
                }
            } else if (drawable instanceof ColorDrawable) {
                messageDigest.update(String.valueOf(((ColorDrawable) drawable).getColor()).getBytes("UTF-8"));
            } else {
                messageDigest.update(drawable.getClass().getName().getBytes("UTF-8"));
                messageDigest.update(String.valueOf(drawable.getIntrinsicWidth()).getBytes("UTF-8"));
                messageDigest.update(String.valueOf(drawable.getIntrinsicHeight()).getBytes("UTF-8"));
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e2) {
            Logger.d(c, "Exception : ", e2.getMessage(), e2);
            return null;
        }
    }
}
