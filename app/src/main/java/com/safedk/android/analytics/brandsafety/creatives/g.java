package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.AdMobCreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.l;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import com.safedk.android.utils.k;
import com.safedk.android.utils.n;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class g {
    public static final String a = "ResourceUrlFilter";
    public static final String b = "attribution.urls";
    public static final String c = "general_exclusion_list";
    public static final String d = "general_inclusion_list";
    public static final String e = "http";
    private static final float i = 1.1f;
    private static final float j = 1.3f;
    private static final String k = "BannerView";
    private static final float l = 6.0f;
    private static final float m = 8.0f;
    private static final int o = 10;
    private static final ConcurrentHashMap<String, String[]> h = b();
    private static final LinkedHashSet<String> n = new LinkedHashSet<>();
    public static int f = 691155085;
    public static int g = 2105362402;
    private static final ConcurrentHashMap<String, a> p = new ConcurrentHashMap<>();

    public static ConcurrentHashMap<String, String[]> a() {
        return h;
    }

    private static class a {
        SimpleConcurrentHashSet<String> a = new SimpleConcurrentHashSet<>();
        SimpleConcurrentHashSet<String> b = new SimpleConcurrentHashSet<>();

        a() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            synchronized (this.b) {
                sb.append("networkResources=");
                sb.append(this.b != null ? this.b.toString() : AbstractJsonLexerKt.NULL);
            }
            synchronized (this.a) {
                sb.append(", webpageResources=");
                sb.append(this.a != null ? this.a.toString() : AbstractJsonLexerKt.NULL);
            }
            return sb.toString();
        }
    }

    private static ConcurrentHashMap<String, String[]> b() {
        ConcurrentHashMap<String, String[]> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put(com.safedk.android.utils.h.a, new String[]{".applovin.com", ".applvn.com", ".appl.vn", ".axon.ai"});
        concurrentHashMap.put(com.safedk.android.utils.h.f, new String[]{".supersonicads.com", ".supersonic.com", "streamrail.com", "streamrail.net", "simharif.com", "atom-data.io", "supersonicads-a.akamaihd.net", ".ssacdn.com", ".isprog.com", "unity3d.com", "ironsrc.mobi"});
        concurrentHashMap.put(com.safedk.android.utils.h.d, new String[]{".vungle.com", ".liftoff.com", ".liftoff.io", ".chinaliftoff.io", "liftoff-creatives.io"});
        concurrentHashMap.put(com.safedk.android.utils.h.k, new String[]{".unity3d.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.e, new String[]{".facebook.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.h, new String[]{".doubleclick.net", ".google.com", ".googlesyndication.com", ".googleadservices.com", ".googleapis.com", ".youtube.com", ".googleusercontent.com", ".gstatic.com", ".googlevideo.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.o, new String[]{"rayjump.com", "mobvista.com", "mintegral.com", "mindworks-creative.com", "mtgglobals.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.b, new String[]{"adcolony.com", "adccache.cn", "adtilt.com", "admarvel.com"});
        concurrentHashMap.put(b, new String[]{"play.google.com", ".appsflyer.com", ".adjust.com", ".singular.net", ".tenjin.io", ".kochava.com", ".tune.com", ".partytrack.it", ".tapstream.com", ".apsalar.com", ".adj.st", ".singular.com", ".sng.link", ".tenjin.com", ".doubleverify.com", ".onelink.me", ".moatads.com", ".moatpixel.com", ".adsafeprotected.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.p, new String[]{".inner-active.mobi", ".inner-active.com", "w3.org"});
        concurrentHashMap.put(com.safedk.android.utils.h.i, new String[]{"inmobicdn.net", "inmobi.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.u, new String[]{"pangle.io", "byteoversea.com", "tiktokcdn.com", "ipstatp.com", "pglstatp.com", "snssdk.com", "pangolin-sdk-toutiao.com", "toutiao.com", "ibytedtos.com", "tiktokpangle-cdn-us.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.z, new String[]{"fivecdm.io", "fivecdm.com", "line.me"});
        concurrentHashMap.put(com.safedk.android.utils.h.v, new String[]{"smaato.net"});
        concurrentHashMap.put(com.safedk.android.utils.h.D, new String[]{"moloco.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.B, new String[]{"bidmachine.io", "bm-ads.io", "lazybumblebee.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.C, new String[]{"pubnative.net"});
        concurrentHashMap.put(com.safedk.android.utils.h.E, new String[]{"mobilefuse.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.c, new String[]{"chartboost.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.F, new String[]{"pubmatic.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.A, new String[]{"amazon-adsystem.com", "media-amazon.com"});
        concurrentHashMap.put(com.safedk.android.utils.h.y, new String[]{"yandex.net", "yandex.ru", "yandexadexchange.net"});
        concurrentHashMap.put(c, new String[]{"outcome-cdn.supersonicads.com/", "click-haproxy.supersonicads.com/", "supersonicads.com/pixel", "supersonicads.com/endcardclick", "supersonicads.com/videoimpression", "supersonicads.com/isendcardclick", "supersonicads.com/isvideoimpression", "k.isprog.com", "events.isprog.com", ".simharif.com", "csi.gstatic.com/csi", "googleads.g.doubleclick.net/pagead/conversion", ".applovin.com/imp", ".applovin.com/click", ".applovin.com/interact", com.safedk.android.analytics.brandsafety.creatives.discoveries.c.i, ".applvn.com/imp", ".applvn.com/click", ".applvn.com/interact", ".applvn.com/redirect", "event.inner-active.mobi", "events.inner-active.mobi"});
        concurrentHashMap.put(d, new String[]{"gstatic.com", "googleusercontent.com", "tpc.googlesyndication.com", "/simgad/", "pglstatp.com", "ipstatp.com", "pglstatp-toutiao.com", "pstatp.com", "googleadsserving.cn", "ggpht.com", "ibyteimg.com"});
        return concurrentHashMap;
    }

    public static boolean a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (!a(SdksMapping.getMainSdkPackage(str2), str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        boolean z;
        String[] strArr;
        int i2 = 0;
        if (!str2.startsWith("http")) {
            return false;
        }
        String strC = k.c(str2);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        if (!TextUtils.isEmpty(mainSdkPackage) && (strArr = h.get(mainSdkPackage)) != null) {
            for (String str3 : strArr) {
                if (strC.contains(str3)) {
                    Logger.d(a, "isDspUrlTracking filtering out ", str2);
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        String[] strArr2 = h.get(b);
        if (strArr2 != null) {
            int length = strArr2.length;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (!strC.contains(strArr2[i2])) {
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    private static void a(String str, String str2, String str3, Map<String, String> map, List<l> list, boolean z) {
        char c2 = 2;
        if (z || a(str, str3, map)) {
            String strY = n.y(str3);
            for (l lVar : list) {
                if (lVar != null) {
                    if (lVar.j() != null && lVar.j().m()) {
                        Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                        Object[] objArr = new Object[10];
                        objArr[0] = "add resource to impression if needed, skip resource for ";
                        objArr[1] = str2;
                        objArr[c2] = ", type: ";
                        objArr[3] = lVar.j;
                        objArr[4] = ", package: ";
                        objArr[5] = str;
                        objArr[6] = ", impression id: ";
                        objArr[7] = lVar.k();
                        objArr[8] = ", resource: ";
                        objArr[9] = strY;
                        Logger.d(a, featureTag, objArr);
                    } else {
                        lVar.b(strY);
                        Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "add resource to impression if needed, added resource for ", str2, ", type: ", lVar.j, ", package: ", str, ", impression id: ", lVar.k(), ", resource: ", strY);
                    }
                }
                c2 = 2;
            }
            return;
        }
        if (a(str, str3)) {
            Logger.d(a, "add resource to impression if needed, WebView resource discarded (should not be added to dsp domains). resource = ", str3);
        }
    }

    private static a a(String str) {
        a aVar;
        synchronized (p) {
            aVar = p.get(str);
            if (aVar == null) {
                aVar = new a();
                p.put(str, aVar);
            }
        }
        return aVar;
    }

    private static boolean b(String str, String str2) {
        for (com.safedk.android.analytics.brandsafety.b bVar : SafeDK.getInstance().y()) {
            if (bVar != null) {
                List<CreativeInfo> listA = bVar.a(str, str2);
                if (n.a((Collection<?>) listA)) {
                    continue;
                } else {
                    Iterator<CreativeInfo> it = listA.iterator();
                    while (it.hasNext()) {
                        if (it.next().m()) {
                            Logger.d(a, Logger.FeatureTag.RESOURCES, "should stop collecting resource for CI returned true with webViewAddress ", str2, " is set to not collect resources");
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void a(String str, String str2, String str3, Map<String, String> map, boolean z) {
        if (z || a(str, str3, map)) {
            a aVarA = a(str2);
            String strY = n.y(str3);
            if (!b(str, str2)) {
                Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "add resource to collection, added resource for ", str2, ", package: ", str, ", resource: ", strY);
                synchronized (aVarA.b) {
                    aVarA.b.a(strY);
                }
                return;
            }
            Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "did not add resource to collection, webViewAddress = ", str2, ", ci stopCollectingResources is true  for at least one CI , resource = ", strY);
            return;
        }
        if (a(str, str3)) {
            Logger.d(a, "add resource to collection, WebView resource discarded (should not be added to dsp domains). resource = ", str3);
        }
    }

    private static void a(String str, l lVar, WeakReference<WebView> weakReference, List<String> list, boolean z) {
        ArrayList arrayList;
        WebView webView;
        String strA;
        try {
            arrayList = new ArrayList();
            for (String str2 : list) {
                if (z || a(str, str2, (Map<String, String>) null)) {
                    arrayList.add(n.y(str2));
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "Exception: ", th.getMessage(), th);
        }
        if (!arrayList.isEmpty()) {
            if (lVar != null) {
                if (lVar.v) {
                    synchronized (lVar.p) {
                        lVar.p.a(arrayList);
                        Logger.d(a, Logger.FeatureTag.JS_RESOURCES, "adding ", Integer.valueOf(arrayList.size()), " expanded webpage resources, type: ", lVar.j, ", package: ", str, ", impression id: ", lVar.k());
                    }
                    return;
                } else {
                    synchronized (lVar.n) {
                        lVar.n.a(arrayList);
                        Logger.d(a, Logger.FeatureTag.JS_RESOURCES, "adding ", Integer.valueOf(arrayList.size()), " webpage resources, type: ", lVar.j, ", package: ", str, ", impression id: ", lVar.k());
                    }
                    return;
                }
            }
            if (weakReference != null && weakReference.get() != null && (webView = weakReference.get()) != null && (strA = BrandSafetyUtils.a((Object) webView)) != null) {
                a aVarA = a(strA);
                synchronized (aVarA.a) {
                    aVarA.a.a(arrayList);
                }
                return;
            }
            return;
            Logger.e(a, "Exception: ", th.getMessage(), th);
        }
    }

    private static void a(String str, WebView webView, String str2, Map<String, String> map, com.safedk.android.analytics.brandsafety.a aVar) {
        boolean zA;
        try {
            zA = a(str, str2, map);
        } catch (Throwable th) {
            Logger.e(a, "Exception: ", th.getMessage(), th);
        }
        if (zA && zA) {
            String strA = BrandSafetyUtils.a((Object) webView);
            Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "add resource to collection started, current resource: ", str2, " for ", strA, " is resource: ", Boolean.valueOf(zA));
            String strY = n.y(str2);
            if (!b(str, strA)) {
                com.safedk.android.analytics.brandsafety.c cVarC = null;
                if (aVar != null) {
                    cVarC = aVar.c(strA);
                }
                if (cVarC != null) {
                    l lVarI = cVarC.i();
                    if (lVarI != null) {
                        if (lVarI.v) {
                            Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "add expanded resource to collection, added resource ", strY, " into ", strA);
                            synchronized (lVarI.q) {
                                lVarI.q.a(strY);
                            }
                        } else {
                            synchronized (lVarI.o) {
                                lVarI.o.a(strY);
                            }
                        }
                    }
                    return;
                }
                a aVarA = a(strA);
                synchronized (aVarA.b) {
                    aVarA.b.a(strY);
                }
                return;
                Logger.e(a, "Exception: ", th.getMessage(), th);
            }
        }
    }

    private static void a(String str, l lVar, WeakReference<WebView> weakReference, List<String> list) {
        if (lVar != null) {
            try {
                synchronized (lVar.r) {
                    lVar.r.a(list);
                    Logger.d(a, Logger.FeatureTag.JS_RESOURCES, "adding ", Integer.valueOf(list.size()), " hidden webpage resources, type: ", lVar.j, ", package: ", str, ", impression id: ", lVar.k());
                }
            } catch (Throwable th) {
                Logger.e(a, "Exception: ", th.getMessage(), th);
            }
        }
    }

    public static void a(List<WeakReference<WebView>> list, com.safedk.android.analytics.brandsafety.c cVar) {
        String strA;
        a aVarA;
        List<l> listG;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (WeakReference<WebView> weakReference : list) {
                        if (n.a((Reference<?>) weakReference) && (strA = BrandSafetyUtils.a((Object) weakReference.get())) != null && (aVarA = a(strA)) != null) {
                            if (CreativeInfoManager.a(cVar.c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false)) {
                                listG = new ArrayList<>();
                                listG.add(cVar.i());
                            } else {
                                listG = cVar.g();
                            }
                            p.remove(strA);
                            SimpleConcurrentHashSet<String> simpleConcurrentHashSet = aVarA.b;
                            SimpleConcurrentHashSet<String> simpleConcurrentHashSet2 = aVarA.a;
                            for (l lVar : listG) {
                                if (lVar != null) {
                                    Logger.d(a, "propagateWebviewResourcesToImpression, webview: ", strA, ", view address: ", lVar.b());
                                    if (simpleConcurrentHashSet != null && !simpleConcurrentHashSet.isEmpty()) {
                                        Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                                        Object[] objArr = new Object[2];
                                        objArr[0] = "propagate network resources, shouldStopCollectingResources=";
                                        objArr[1] = lVar.j() != null ? Boolean.valueOf(lVar.j().m()) : null;
                                        Logger.d(a, featureTag, objArr);
                                        if (lVar.j() != null && lVar.j().m()) {
                                            Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "propagate network resources, skip ", Integer.valueOf(simpleConcurrentHashSet.size()), " resources for ", strA, ", type: ", lVar.j, ", package: ", cVar.c(), ", impression id: ", lVar.k());
                                        } else {
                                            Logger.d(a, Logger.FeatureTag.NW_RESOURCES, "propagate network resources, adding ", Integer.valueOf(simpleConcurrentHashSet.size()), " resources to collection for ", strA, ", type: ", lVar.j, ", package: ", cVar.c(), ", impression id: ", lVar.k());
                                            synchronized (lVar.o) {
                                                lVar.o.putAll(simpleConcurrentHashSet);
                                            }
                                        }
                                    }
                                    if (simpleConcurrentHashSet2 != null && !simpleConcurrentHashSet2.isEmpty()) {
                                        if (lVar.j() != null && lVar.j().m()) {
                                            Logger.d(a, Logger.FeatureTag.JS_RESOURCES, "propagate webpage resources, skip ", Integer.valueOf(simpleConcurrentHashSet2.size()), " resources for ", strA, ", type: ", lVar.j, ", package: ", cVar.c(), ", impression id: ", lVar.k());
                                        } else {
                                            Logger.d(a, Logger.FeatureTag.JS_RESOURCES, "propagate webpage resources, adding ", Integer.valueOf(simpleConcurrentHashSet2.size()), " resources to collection for ", strA, ", type: ", lVar.j, ", package: ", cVar.c(), ", impression id: ", lVar.k());
                                            synchronized (lVar.n) {
                                                lVar.n.putAll(simpleConcurrentHashSet2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.d(a, "caught exception: ", th);
            }
        }
    }

    public static void a(List<WeakReference<WebView>> list) {
        String strA;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (WeakReference<WebView> weakReference : list) {
                        if (weakReference.get() != null && (strA = BrandSafetyUtils.a((Object) weakReference.get())) != null) {
                            p.remove(strA);
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.d(a, "caught exception: ", th);
            }
        }
    }

    public static void a(String str, String str2, WeakReference<WebView> weakReference, String str3, List<String> list, boolean z, Boolean bool, Boolean bool2, List<String> list2) {
        String mainSdkPackage;
        boolean z2;
        List<l> listG;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        if (SafeDK.getInstance() == null || !SafeDK.ab() || (mainSdkPackage = SdksMapping.getMainSdkPackage(str)) == null) {
            return;
        }
        com.safedk.android.analytics.brandsafety.c cVarL = null;
        if (!TextUtils.isEmpty(str3)) {
            cVarL = BrandSafetyUtils.k(str3);
        }
        char c2 = 2;
        if (cVarL == null) {
            Logger.d(a, "no info object found by event id: ", str3);
            cVarL = BrandSafetyUtils.l(str2);
            z2 = true;
        } else {
            z2 = false;
        }
        if (cVarL != null) {
            String strW = cVarL.w();
            if (CreativeInfoManager.a(str, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false)) {
                listG = new ArrayList<>();
                listG.add(cVarL.i());
            } else {
                listG = cVarL.g();
            }
            for (l lVar : listG) {
                if (lVar != null) {
                    Object[] objArr = new Object[4];
                    objArr[0] = "handleResourcesCollected, webview: ";
                    objArr[1] = str2;
                    objArr[c2] = ", view address: ";
                    objArr[3] = lVar.b();
                    Logger.d(a, objArr);
                    if (z2) {
                        lVar.w = 1;
                    }
                    if (strW == null || !strW.equals(str3)) {
                        Logger.d(a, "event ids don't match. current = ", strW, " js: ", str3);
                        lVar.w += 2;
                    } else {
                        if (bool != null) {
                            if (lVar.m == null) {
                                zBooleanValue2 = bool.booleanValue();
                            } else {
                                zBooleanValue2 = lVar.m.booleanValue() || bool.booleanValue();
                            }
                            lVar.m = Boolean.valueOf(zBooleanValue2);
                        }
                        if (bool2 != null) {
                            if (lVar.x == null) {
                                zBooleanValue = bool2.booleanValue();
                            } else {
                                zBooleanValue = lVar.x.booleanValue() || bool2.booleanValue();
                            }
                            lVar.x = Boolean.valueOf(zBooleanValue);
                        }
                        if (lVar.j() != null && lVar.j().m()) {
                            Logger.FeatureTag featureTag = Logger.FeatureTag.NW_RESOURCES;
                            Object[] objArr2 = new Object[10];
                            objArr2[0] = "handle resources collected, skip resource for ";
                            objArr2[1] = str2;
                            objArr2[c2] = ", type: ";
                            objArr2[3] = lVar.j;
                            objArr2[4] = ", package: ";
                            objArr2[5] = mainSdkPackage;
                            objArr2[6] = ", impression id: ";
                            objArr2[7] = lVar.k();
                            objArr2[8] = ", resources: ";
                            objArr2[9] = Boolean.valueOf(z);
                            Logger.printFullVerboseLog(a, featureTag, objArr2);
                        } else {
                            if (list != null) {
                                a(mainSdkPackage, lVar, weakReference, list, z);
                            }
                            if (list2 != null) {
                                a(mainSdkPackage, lVar, weakReference, list2);
                            }
                        }
                    }
                    c2 = 2;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0180, code lost:
    
        if (r24.startsWith("text:") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0186, code lost:
    
        if (com.safedk.android.utils.a.a(r4) != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0188, code lost:
    
        com.safedk.android.utils.Logger.d(com.safedk.android.analytics.brandsafety.creatives.g.a, "handle resource url, sdk ", r4, " does not support banner monitoring, skipping text resources");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0199, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019a, code lost:
    
        r7 = com.safedk.android.analytics.brandsafety.b.a(r4, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x019e, code lost:
    
        if (r12 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a4, code lost:
    
        if (r12.isEmpty() != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a6, code lost:
    
        r0 = com.safedk.android.internal.b.getInstance().isInterstitialActivity(r23.getContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01b6, code lost:
    
        if (r24.startsWith("text:") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01ba, code lost:
    
        if (r15 == com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType.INTERSTITIAL) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01be, code lost:
    
        if (r7 != com.safedk.android.analytics.brandsafety.BrandSafetyUtils.AdType.INTERSTITIAL) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c0, code lost:
    
        com.safedk.android.utils.Logger.d(com.safedk.android.analytics.brandsafety.creatives.g.a, "handle resource url, skipping text resource for interstitial ", r4, " on webview ", r1, ", resource ", r24, ", interstitial activity = ", java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01e5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01e6, code lost:
    
        a(r4, r1, r24, r25, r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01f1, code lost:
    
        a(r4, r1, r24, r25, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01f4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r22, android.webkit.WebView r23, java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.g.a(java.lang.String, android.webkit.WebView, java.lang.String, java.util.Map):void");
    }

    public static void b(List<String> list) {
        a aVarRemove;
        if (list != null) {
            synchronized (list) {
                for (String str : list) {
                    if (str != null && (aVarRemove = p.remove(str)) != null) {
                        Logger.d(a, "clearing for ", str, " succeeded, ", Integer.valueOf(aVarRemove.a.size()), " webpageResources removed, ", Integer.valueOf(aVarRemove.b.size()), " networkResourcess removed");
                    }
                }
            }
        }
    }

    public static void a(String str, String str2, l lVar) {
        AdNetworkDiscovery adNetworkDiscoveryJ;
        if (str2 != null && lVar != null && (adNetworkDiscoveryJ = CreativeInfoManager.j(str)) != null) {
            adNetworkDiscoveryJ.r(str2).add(str2);
        }
    }

    public static void a(String str, WebView webView, String str2, String str3, Map<String, String> map) {
        if (webView == null) {
            return;
        }
        String strA = BrandSafetyUtils.a((Object) webView);
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
        boolean zA = CreativeInfoManager.a(mainSdkPackage, AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, false);
        Logger.d(a, "handle resource url ", mainSdkPackage, " on webview ", strA, ", context: ", webView.getContext(), " resource: ", str2, " size: ", Integer.valueOf(webView.getWidth()), ",", Integer.valueOf(webView.getHeight()), ", webView id: ", Integer.toHexString(webView.getId()), ", headers: ", map, ", supportsMrecMonitoring = ", Boolean.valueOf(zA), ", webview = ", webView, ", getMaxAdViewFromChildView : ", n.c(webView), ", isMrecWebView = ", Boolean.valueOf(n.a(webView)));
        if (!zA && (n.b(webView.getWidth(), webView.getHeight()) || n.a(webView))) {
            Logger.d(a, "handle resource url - ignoring url ", str2, ",  supportsMrecMonitoring = ", Boolean.valueOf(zA), ", webview = ", webView, ", isMrecWebView =  ", Boolean.valueOf(n.a(webView)), " , isMrecRatio = ", Boolean.valueOf(n.b(webView.getWidth(), webView.getHeight())));
            b(Arrays.asList(strA));
            return;
        }
        if (map != null) {
            Logger.d(a, "handle resource url - headers: ", map);
        }
        boolean zIsInterstitialActivity = com.safedk.android.internal.b.getInstance().isInterstitialActivity(webView.getContext());
        BrandSafetyUtils.AdType adTypeA = com.safedk.android.analytics.brandsafety.b.a(mainSdkPackage, webView);
        Logger.d(a, "handle resource url - interstitial activity: ", Boolean.valueOf(zIsInterstitialActivity), " adType: ", adTypeA);
        if (!zIsInterstitialActivity && (adTypeA == BrandSafetyUtils.AdType.MREC || adTypeA == BrandSafetyUtils.AdType.BANNER)) {
            if (!com.safedk.android.utils.a.a(mainSdkPackage)) {
                Logger.d(a, "Sdk ", mainSdkPackage, " does not support banner monitoring, skipping");
                return;
            }
            if (com.safedk.android.utils.h.k.equals(mainSdkPackage) && webView.getContext().toString().contains("UnityPlayerActivity")) {
                return;
            }
            if (!com.safedk.android.utils.h.p.equals(mainSdkPackage)) {
                Logger.d(a, strA, " will be added to Webview address list");
                n.add(strA);
            } else {
                AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(mainSdkPackage);
                if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.g().containsKey(Integer.valueOf(webView.getId()))) {
                    return;
                }
            }
            boolean zA2 = a(webView);
            Logger.d(a, "webview context: ", webView.getContext(), " size: ", Integer.valueOf(webView.getWidth()), ",", Integer.valueOf(webView.getHeight()), ", interstitial: ", Boolean.valueOf(zA2));
            if (!zA2) {
                Logger.d(a, "handle resource url - no interstitial, skipping");
                return;
            }
        }
        if (a(mainSdkPackage, str2, map)) {
            com.safedk.android.analytics.brandsafety.a aVarA = null;
            if (adTypeA != null) {
                aVarA = SafeDK.getInstance().a(adTypeA);
            }
            a(mainSdkPackage, webView, str2, map, aVarA);
        }
    }

    public static boolean a(String str, String str2, Map<String, String> map) {
        return n.a(str2, map) || c(str, str2);
    }

    private static boolean c(String str, String str2) {
        if (!SdksMapping.getMainSdkPackage(str).equals(com.safedk.android.utils.h.k)) {
            return false;
        }
        boolean zA = AdMobCreativeInfo.a(str2);
        if (zA) {
            Logger.d(a, "admob known domain url = ", str2);
        }
        return zA;
    }

    public static boolean a(WebView webView) {
        try {
            float width = webView.getWidth();
            float height = webView.getHeight();
            if (height > 0.0f) {
                float f2 = width / height;
                Logger.d(a, "interstitial webView proportions : ", Float.valueOf(f2));
                return (((f2 > i ? 1 : (f2 == i ? 0 : -1)) >= 0 && (f2 > j ? 1 : (f2 == j ? 0 : -1)) <= 0) || ((f2 > l ? 1 : (f2 == l ? 0 : -1)) >= 0 && (f2 > 8.0f ? 1 : (f2 == 8.0f ? 0 : -1)) <= 0)) ? false : true;
            }
        } catch (Throwable th) {
            Logger.d(a, "Exception in interstitial webView proportions : ", th.getMessage(), th);
        }
        return true;
    }
}
