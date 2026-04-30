package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class b implements a {
    protected static final float A = 80.0f;
    protected static final List<String> B = Arrays.asList(com.safedk.android.utils.h.k);
    protected static final Map<String, m> F = new LimitedConcurrentHashMap(90);
    public static final String f = "ad_format";
    protected static final String g = "type";
    protected static final String h = "WILL_DISPLAY";
    protected static final String i = "WILL_LOAD";
    protected static final String j = "DID_HIDE";
    protected static final String k = "DID_CLICKED";
    protected static final String l = "DID_LOAD";
    protected static final String m = "DID_DISPLAY";
    protected static final String n = "DID_FAIL_DISPLAY";
    protected static final String o = "id";
    protected static final String p = "network_name";
    protected static final String q = "third_party_ad_placement_id";
    protected static final String r = "creative_id";
    protected static final String s = "max_ad_unit_id";
    protected static final String t = "ad_view";
    protected static final String u = "dsp_name";
    public static final int v = 120;
    public static final String w = "revenue_event";
    public static final String x = "unknown";
    public static final String y = "no_CI_report";
    protected static final String z = "_BIDDING";
    protected String a;
    protected List<String> b;
    protected BrandSafetyUtils.AdType c;
    int e;
    protected int d = 0;
    protected final Map<String, c> C = new ConcurrentHashMap();
    protected final Set<String> D = new HashSet();
    protected final ScheduledExecutorService E = Executors.newScheduledThreadPool(1);
    protected final List<v> G = new ArrayList();
    protected Map<String, RedirectData> H = null;

    protected abstract c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5);

    protected b(BrandSafetyUtils.AdType adType, List<String> list, String str, int i2) {
        this.e = 0;
        this.a = str;
        this.c = adType;
        this.b = list;
        this.e = i2;
        Logger.d(str, "ctor started, type: ", adType, ", supported formats: ", list, ", maxAttemptsToCaptureImage = ", Integer.valueOf(i2), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        f();
        com.safedk.android.internal.b.getInstance().registerBackgroundForegroundListener(this);
        AppLovinBridge.registerToReceiveMaxEvents(this);
        AppLovinBridge.registerToReceiveMaxRevenueEvents(this);
        if (Build.VERSION.SDK_INT >= 21) {
            ((ScheduledThreadPoolExecutor) this.E).setRemoveOnCancelPolicy(true);
            Logger.d(this.a, "ctor thread pool removal policy set");
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public c d(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public BrandSafetyUtils.AdType a() {
        return this.c;
    }

    public int d() {
        return this.C.size();
    }

    private void f() {
        List<BrandSafetyUtils.d> listC = BrandSafetyUtils.c(this.c);
        for (int i2 = 0; i2 < listC.size(); i2++) {
            BrandSafetyUtils.d dVar = listC.get(i2);
            String str = dVar.a() + "_" + dVar.c();
            synchronized (this.C) {
                this.C.put(str, a(dVar.a(), dVar.b(), dVar.c(), dVar.d(), dVar.e(), dVar.f()));
            }
        }
        Logger.d(this.a, "restore impressions for upload - number of loaded impressions to report ", Integer.valueOf(this.C.size()), " ", this.C.keySet());
        if (this.C.size() > 0 && StatsCollector.b()) {
            e();
        }
    }

    protected boolean a(String str, View view) {
        AdNetworkDiscovery adNetworkDiscoveryJ;
        if (str != null && (adNetworkDiscoveryJ = CreativeInfoManager.j(str)) != null) {
            return adNetworkDiscoveryJ.e(view);
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void a(FileUploadManager.b bVar, FileUploadManager.a aVar, String str, String str2) {
        Logger.d(this.a, "handle upload request started, imageToUpload=", str, ", adInfoCollectionForUpload=", this.C);
        if (this.C.get(str) != null) {
            a(str, bVar, aVar, str2);
        } else {
            Logger.d(this.a, "handle upload request - adInfoCollectionForUpload doesn't contain imageToUpload ", str);
        }
        Logger.d(this.a, "handle upload request - adInfoCollectionForUpload remove key ", str);
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void g(String str) {
        Logger.d(this.a, "handle discard request started, imageToDiscard=", str, ", adInfoCollectionForUpload=", this.C, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        h(str);
        c cVar = this.C.get(str);
        if (cVar != null) {
            for (l lVar : cVar.g()) {
                if (str.contains(lVar.a)) {
                    b(lVar);
                }
            }
        }
        Logger.d(this.a, "handle discard request - adInfoCollectionForUpload remove key ", str);
        synchronized (this.C) {
            this.C.remove(str);
            Logger.d(this.a, "handle discard request - number of loaded impressions to report ", Integer.valueOf(this.C.size()), " ", this.C.keySet());
        }
    }

    public void h(String str) {
        Logger.d(this.a, "Cleaning stored impressions: ", str);
        BrandSafetyUtils.a(this.c, str);
        i(str);
    }

    protected void i(String str) {
        Logger.d(this.a, "removal all impression images started, reportedImage = ", str, ", adInfoCollectionForUpload keys = ", this.C.keySet(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (str.contains("_")) {
            String str2 = str.split("_")[1];
            Logger.d(this.a, "removal all impression images impressionId = ", str2);
            synchronized (this.C) {
                Iterator<Map.Entry<String, c>> it = this.C.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, c> next = it.next();
                    if (next.getKey().endsWith(str2)) {
                        Logger.d(this.a, "removal all impression images removing ", next.getKey(), " ");
                        it.remove();
                    }
                }
                Logger.d(this.a, "removal all impression images - number of loaded impressions to report ", Integer.valueOf(this.C.size()), " ", this.C.keySet());
            }
        }
        File file = new File(SafeDK.getInstance().ae() + this.c);
        Logger.d(this.a, "removal all impression images getting files for dir", file.getPath());
        Logger.d(this.a, "removal all impression images files for dir", file.getPath(), " : ", com.safedk.android.utils.b.a(file.getPath()));
    }

    protected String j(String str) {
        String[] strArrSplit;
        if (str != null && (strArrSplit = new File(str).getName().replace(BrandSafetyUtils.a, "").split("_")) != null && strArrSplit.length >= 4) {
            return strArrSplit[0] + "_" + strArrSplit[2];
        }
        return null;
    }

    private void a(final String str, final FileUploadManager.b bVar, final FileUploadManager.a aVar, final String str2) {
        synchronized (this.C) {
            Logger.d(this.a, "Uploading impression ", str, " to server, timeout=", Integer.valueOf(SafeDK.getInstance().L()), "ms", ", adInfoCollectionForUpload = ", this.C, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        }
        this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.a(str, bVar, aVar, str2, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(final java.lang.String r21, final com.safedk.android.analytics.brandsafety.FileUploadManager.b r22, final com.safedk.android.analytics.brandsafety.FileUploadManager.a r23, final java.lang.String r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.b.a(java.lang.String, com.safedk.android.analytics.brandsafety.FileUploadManager$b, com.safedk.android.analytics.brandsafety.FileUploadManager$a, java.lang.String, int):void");
    }

    public synchronized void e() {
        Logger.d(this.a, "synchronize impressions and events - impression size is: ", Integer.valueOf(this.C.size()), " and keys: ", this.C.keySet(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        Logger.d(this.a, "synchronize impressions and events - BrandSafetyEvents keys ", StatsCollector.c().a(StatsCollector.EventType.BrandSafety).keySet());
        ConcurrentHashMap<String, StatsEvent> concurrentHashMapA = StatsCollector.c().a(StatsCollector.EventType.BrandSafety);
        Iterator<Map.Entry<String, c>> it = this.C.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, c> next = it.next();
            c value = next.getValue();
            String key = next.getKey();
            l lVarI = value.i();
            if (lVarI != null) {
                if (lVarI.c != null && lVarI.c.b != null) {
                    Logger.d(this.a, "synchronize impressions and events - deleting file: ", lVarI.c.b);
                    BrandSafetyUtils.d(lVarI.c.b);
                }
                BrandSafetyEvent brandSafetyEvent = (BrandSafetyEvent) concurrentHashMapA.get(lVarI.a);
                if (brandSafetyEvent == null || key == null || !key.equals(brandSafetyEvent.h())) {
                    String str = this.a;
                    Object[] objArr = new Object[6];
                    objArr[0] = "synchronize impressions and events - remove impressionId: ";
                    objArr[1] = lVarI.a;
                    objArr[2] = ", impression hash: ";
                    objArr[3] = key;
                    objArr[4] = ", event hash: ";
                    objArr[5] = brandSafetyEvent != null ? brandSafetyEvent.h() : AbstractJsonLexerKt.NULL;
                    Logger.d(str, objArr);
                    it.remove();
                } else if (brandSafetyEvent.h() != null) {
                    Logger.d(this.a, "synchronize impressions and events - clearing image hash value: ", brandSafetyEvent.h());
                    brandSafetyEvent.c();
                }
            }
        }
        Logger.d(this.a, "synchronize impressions and events - number of loaded impressions to report ", Integer.valueOf(this.C.size()), " ", this.C.keySet());
    }

    public static c k(String str) {
        if (str != null) {
            for (b bVar : SafeDK.getInstance().y()) {
                synchronized (bVar.C) {
                    Logger.d("AdFinderBase", "get impression ad info by image ID: ", str, ", type: ", bVar.a(), ", keys: ", bVar.C.keySet(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                }
                c cVar = bVar.C.get(str);
                if (cVar != null) {
                    return cVar;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public c c(String str) {
        return null;
    }

    public c l(String str) {
        return null;
    }

    public void a(c cVar, l lVar) {
        if (cVar != null && lVar.c != null && lVar.c.a != null && lVar.a != null) {
            Logger.d(this.a, "add info collection for upload ", lVar.c.a, "_", lVar.a, ", file = ", lVar.c.b);
            synchronized (this.C) {
                this.C.put(lVar.c.a + "_" + lVar.a, cVar);
                Logger.d(this.a, "add info collection for upload - number of loaded impressions to report ", Integer.valueOf(this.C.size()), " ", this.C.keySet());
            }
        }
    }

    public boolean c(String str, String str2) {
        return this.C.containsKey(str + "_" + str2);
    }

    public boolean d(String str, String str2) {
        return this.D.contains(str + "_" + str2);
    }

    protected boolean d(String str, String str2, String str3) {
        boolean z2;
        BrandSafetyUtils.a aVarB;
        try {
            if (new File(str).exists()) {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                if (com.safedk.android.utils.n.a(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight()) || com.safedk.android.utils.n.b(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight())) {
                    aVarB = BrandSafetyUtils.b(str2, bitmapDecodeFile);
                    z2 = BrandSafetyUtils.b(str2, aVarB) == BrandSafetyUtils.ScreenshotValidity.VALID;
                } else {
                    aVarB = BrandSafetyUtils.a(str2, bitmapDecodeFile);
                    z2 = BrandSafetyUtils.a(str2, aVarB) == BrandSafetyUtils.ScreenshotValidity.VALID;
                }
                try {
                    Logger.d(this.a, "Image file validation check hashValue = ", str3, ", dimen h,w: ", Integer.valueOf(bitmapDecodeFile.getHeight()), ",", Integer.valueOf(bitmapDecodeFile.getWidth()), ", bitmapScanResult result = ", aVarB, ", isValid = ", Boolean.valueOf(z2), ", filename = ", str);
                    return z2;
                } catch (Throwable th) {
                    th = th;
                    Logger.d(this.a, "Image file validation check exception : ", th.getMessage(), th);
                    return z2;
                }
            }
            Logger.d(this.a, "Image file validation check file does not exist = ", str);
            return true;
        } catch (Throwable th2) {
            th = th2;
            z2 = true;
        }
    }

    protected String a(List<p> list) {
        if (list == null || list.size() == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i2 = 0; i2 < list.size() - 1; i2++) {
            sb.append(list.get(i2).a.ak());
            sb.append(", ");
        }
        sb.append(list.get(list.size() - 1).a.ak());
        sb.append("]");
        return sb.toString();
    }

    protected static String[] a(Activity activity) {
        String str;
        String strA = null;
        if (activity == null) {
            str = null;
        } else {
            String string = activity.toString();
            String strA2 = BrandSafetyUtils.a(string, true);
            strA = BrandSafetyUtils.a(string, false);
            str = strA2;
        }
        return new String[]{strA, str};
    }

    protected void a(c cVar) {
        if (cVar != null && !cVar.I) {
            Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "clearing any images taken previously");
            l lVarI = cVar.i();
            if (lVarI != null) {
                a(lVarI);
            }
            cVar.I = true;
            return;
        }
        Logger.d(this.a, "avoid clearing any images taken previously");
    }

    public void a(l lVar) {
        String str = this.a;
        Object[] objArr = new Object[4];
        objArr[0] = "remove impression screenshots started with impression: ";
        objArr[1] = lVar;
        objArr[2] = ", report impression size is: ";
        Set<String> set = this.D;
        objArr[3] = set != null ? Integer.valueOf(set.size()) : AbstractJsonLexerKt.NULL;
        Logger.d(str, objArr);
        if (lVar != null) {
            String str2 = lVar.d;
            if (str2 == null && lVar.c != null) {
                str2 = lVar.c.b;
            }
            if (str2 != null) {
                Logger.d(this.a, "Calling remove ad files, filename = ", str2);
                BrandSafetyUtils.d(str2);
                lVar.d = null;
            } else {
                Logger.d(this.a, "lastActivityImpressionScreenshotFilename is null and image is: ", lVar.c);
            }
        }
        this.D.clear();
    }

    public static boolean a(c cVar, CreativeInfo creativeInfo) {
        String strA;
        return CreativeInfoManager.a(creativeInfo.R() == null ? creativeInfo.Q() : creativeInfo.R(), AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, false) && (strA = CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, (String) null)) != null && strA.contains(cVar.A()) && cVar.z() != null;
    }

    protected void b(c cVar, CreativeInfo creativeInfo) {
        Logger.d(this.a, "should replace prefetch creativeId with max value, ad info sdk : ", cVar.c(), ", ci sdk : ", creativeInfo.Q(), ", actual sdk : ", creativeInfo.R());
        if (a(cVar, creativeInfo)) {
            Logger.d(this.a, "updating creativeId from ", cVar.j().N(), " to ", cVar.z());
            cVar.j().k(cVar.z());
        }
    }

    static void a(ViewGroup viewGroup, List<WeakReference<View>> list) {
        if (viewGroup == null) {
            return;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            list.add(new WeakReference<>(childAt));
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, list);
            }
        }
    }

    static List<WeakReference<View>> a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WeakReference(viewGroup));
        a(viewGroup, arrayList);
        return arrayList;
    }

    protected List<WeakReference<WebView>> b(List<WeakReference<View>> list) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<View> weakReference : list) {
            if (com.safedk.android.utils.n.a((Reference<?>) weakReference) && (weakReference.get() instanceof WebView)) {
                WebView webView = (WebView) weakReference.get();
                arrayList.add(new WeakReference(webView));
                Logger.d(this.a, "getWebViews added WebView address ", webView);
            }
        }
        return arrayList;
    }

    static List<String> c(List<WeakReference<View>> list) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<View> weakReference : list) {
            if (com.safedk.android.utils.n.a((Reference<?>) weakReference)) {
                arrayList.add(BrandSafetyUtils.a(weakReference.get()));
            } else {
                arrayList.add("");
            }
        }
        return arrayList;
    }

    public Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Logger.d(this.a, "getActivity: now context type is: ", context.getClass().getName());
        }
        return null;
    }

    static Activity a(Bundle bundle) {
        Logger.d("AdFinderBase", "getMaxAdViewActivity: started", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        String strO = BrandSafetyUtils.o(bundle.getString(t, null));
        Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
        try {
        } catch (Exception e) {
            Logger.d("AdFinderBase", "getMaxAdViewActivity: exception occurred ", e.getMessage());
        }
        for (WeakReference<Activity> weakReference : com.safedk.android.internal.b.getInstance().getAppActivities()) {
            if (weakReference != null && weakReference.get() != null) {
                Activity activity = weakReference.get();
                View viewFindViewById = activity.findViewById(R.id.content);
                if ((viewFindViewById instanceof ViewGroup) && c(a((ViewGroup) viewFindViewById)).contains(strO)) {
                    Logger.d("AdFinderBase", "getMaxAdViewActivity: found activity with name ", activity.getClass().getName());
                    return activity;
                }
                return foregroundActivity;
            }
        }
        return foregroundActivity;
    }

    void b(Activity activity) {
        String strA = BrandSafetyUtils.a(com.safedk.android.internal.b.getInstance().getForegroundActivity().getClass().getName(), true);
        String strA2 = BrandSafetyUtils.a(activity.getClass().getName(), true);
        if (strA2 != null && !strA2.equals(strA)) {
            Logger.d(this.a, "compare ad activity to foreground found ad activity different than foreground, ", "foreground address is: ", strA, ", and activity address is: ", strA2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void c(String str, String str2, String str3) {
    }

    public static boolean e(String str, String str2) {
        m mVar;
        if (str != null && (mVar = F.get(str)) != null) {
            return mVar.a(str2);
        }
        return false;
    }

    public static void a(String str, Long l2, Long l3, String str2, m.a... aVarArr) {
        if (str != null) {
            synchronized (F) {
                m mVar = F.get(str);
                if (mVar == null) {
                    mVar = new m();
                    F.put(str, mVar);
                    Logger.d("AdFinderBase", "add impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(F.size()));
                }
                mVar.a(l2, l3, str2, aVarArr);
            }
            return;
        }
        Logger.d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    public static void a(String str, String str2, m.a... aVarArr) {
        if (str != null) {
            synchronized (F) {
                m mVar = F.get(str);
                if (mVar == null) {
                    mVar = new m();
                    F.put(str, mVar);
                    Logger.d("AdFinderBase", "add impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(F.size()));
                }
                mVar.a(str2, aVarArr);
            }
            return;
        }
        Logger.d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    public static void a(c cVar, String str, m.a... aVarArr) {
        if (cVar != null) {
            if (cVar.K != null) {
                a(cVar.K, str, aVarArr);
                return;
            } else {
                cVar.a(str, aVarArr);
                return;
            }
        }
        Logger.d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    public static void b(String str, String str2, m.a... aVarArr) {
        if (str != null) {
            synchronized (F) {
                m mVar = F.get(str);
                if (mVar == null) {
                    mVar = new m();
                    F.put(str, mVar);
                    Logger.d("AdFinderBase", "add cumulative impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(F.size()));
                }
                mVar.b(str2, aVarArr);
            }
            return;
        }
        Logger.d("AdFinderBase", "add cumulative impression log event - event id is null, not adding impression log event");
    }

    protected static void b(c cVar) {
        if (cVar != null) {
            synchronized (F) {
                if (cVar.L != null && F.remove(cVar.L) != null) {
                    Logger.d("AdFinderBase", "clear impression log, eventId: ", cVar.L, ", impression log map size: ", Integer.valueOf(F.size()));
                }
                if (cVar.x() != null) {
                    for (String str : cVar.x()) {
                        if (str != null && F.remove(str) != null) {
                            Logger.d("AdFinderBase", "clear impression log, viewAddress: ", str, ", impression log map size: ", Integer.valueOf(F.size()));
                        }
                    }
                } else if (cVar.K != null && F.remove(cVar.K) != null) {
                    Logger.d("AdFinderBase", "clear impression log, viewAddress: ", cVar.K, ", impression log map size: ", Integer.valueOf(F.size()));
                }
            }
        }
    }

    protected static m b(c cVar, l lVar) {
        m mVarRemove;
        m mVarRemove2;
        m mVarRemove3;
        if (cVar != null && lVar != null) {
            synchronized (F) {
                if (cVar.L != null && (mVarRemove3 = F.remove(cVar.L)) != null) {
                    cVar.R.a(mVarRemove3);
                    Logger.d("AdFinderBase", "collect impression logs - key: ", cVar.L, ", events: ", Integer.valueOf(mVarRemove3.a()), ", impression log map size: ", Integer.valueOf(F.size()));
                }
                if (!cVar.U) {
                    if (cVar.x() != null) {
                        for (String str : cVar.x()) {
                            if (str != null && (mVarRemove2 = F.remove(str)) != null) {
                                lVar.h.a(mVarRemove2);
                                Logger.d("AdFinderBase", "collect impression logs - key: ", str, ", events: ", Integer.valueOf(mVarRemove2.a()), ", impression log map size: ", Integer.valueOf(F.size()));
                            }
                        }
                    } else if (cVar.K != null && (mVarRemove = F.remove(cVar.K)) != null) {
                        lVar.h.a(mVarRemove);
                        Logger.d("AdFinderBase", "collect impression logs - key: ", cVar.K, ", events: ", Integer.valueOf(mVarRemove.a()), ", impression log map size: ", Integer.valueOf(F.size()));
                    }
                }
            }
            m mVar = new m(cVar.R);
            mVar.a(lVar.h);
            StringBuilder sb = new StringBuilder("collect impression logs, ad info: ");
            sb.append(cVar.R.a());
            sb.append(", impression: ");
            sb.append(lVar.h.a());
            if (lVar.j() != null) {
                m mVarE = lVar.j().E();
                mVar.a(mVarE);
                sb.append(", ci: ");
                sb.append(mVarE.a());
            }
            sb.append(", total: ");
            sb.append(mVar.a());
            Logger.d("AdFinderBase", sb.toString());
            return mVar;
        }
        return null;
    }

    public static List<String> a(View view) {
        if (view == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            arrayList.add(parent.toString());
        }
        return arrayList;
    }

    public static List<ViewParent> b(View view) {
        ArrayList arrayList = new ArrayList();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            arrayList.add(parent);
        }
        return arrayList;
    }

    public static void a(ViewGroup viewGroup, List<String> list, List<String> list2, int i2) {
        if (viewGroup == null) {
            return;
        }
        int i3 = i2 + 1;
        int i4 = 0;
        while (i4 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i4);
            list.add(BrandSafetyUtils.a(childAt));
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i3);
            sb.append("c");
            i4++;
            sb.append(i4);
            sb.append(":");
            sb.append(childAt);
            list2.add(sb.toString());
            if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, list, list2, i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.view.ViewParent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.ViewParent] */
    public static BrandSafetyUtils.AdType a(String str, WebView webView) {
        if (webView != 0) {
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
            do {
                if (webView instanceof View) {
                    View view = (View) webView;
                    if (com.safedk.android.utils.n.a(view.getWidth(), view.getHeight())) {
                        Logger.d("AdFinderBase", "extract ad type from view: ", view, ", BANNER ratio", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                        return BrandSafetyUtils.AdType.BANNER;
                    }
                    if (com.safedk.android.utils.n.b(view.getWidth(), view.getHeight())) {
                        Logger.d("AdFinderBase", "extract ad type from view: ", view, ", MREC ratio", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                        return BrandSafetyUtils.AdType.MREC;
                    }
                    if (webView instanceof MaxAdView) {
                        BrandSafetyUtils.AdType adType = BannerFinder.f().get(BrandSafetyUtils.a((Object) webView));
                        if (adType != null) {
                            Logger.d("AdFinderBase", "extract ad type from view: ", view, ", MaxAdView type: ", adType.name(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                            return adType;
                        }
                    } else {
                        if ((webView instanceof MaxNativeAdView) || webView.getClass().getName().equals("com.applovin.reactnative.AppLovinMAXNativeAdView")) {
                            Logger.d("AdFinderBase", "extract ad type from view: ", view, ", native ad view", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                            return BrandSafetyUtils.AdType.NATIVE;
                        }
                        if (adNetworkDiscoveryJ != null) {
                            BrandSafetyUtils.AdType adTypeF = adNetworkDiscoveryJ.f(view);
                            if (adTypeF != null) {
                                Logger.d("AdFinderBase", "extract ad type from view: ", view, ", discovery detected type: ", adTypeF);
                                return adTypeF;
                            }
                        } else if (com.safedk.android.internal.b.getInstance().isInterstitialActivity(view.getContext()) && SafeDK.getInstance().A().c(BrandSafetyUtils.a(view)) == null) {
                            Logger.d("AdFinderBase", "extract ad type from view: ", view, ", INTERSTITIAL activity: ", view.getContext(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                            return BrandSafetyUtils.AdType.INTERSTITIAL;
                        }
                    }
                }
                webView = webView.getParent();
            } while (webView != 0);
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(Bitmap bitmap, c cVar) {
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void b() {
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void c() {
    }

    protected void b(ViewGroup viewGroup, List<WeakReference<WebView>> list) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            try {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof WebView) {
                    list.add(new WeakReference<>((WebView) childAt));
                    String str = this.a;
                    Object[] objArr = new Object[4];
                    objArr[0] = "find WebViews in view group - found view: ";
                    objArr[1] = childAt;
                    objArr[2] = " , parent: ";
                    objArr[3] = childAt.getParent() != null ? childAt.getParent().toString() : AbstractJsonLexerKt.NULL;
                    Logger.d(str, objArr);
                } else if (childAt instanceof ViewGroup) {
                    b((ViewGroup) childAt, list);
                }
            } catch (Throwable th) {
                Logger.d(this.a, "caught exception: ", th);
                return;
            }
        }
    }

    static void c(ViewGroup viewGroup, List<WeakReference<View>> list) {
        if (viewGroup == null) {
            return;
        }
        View view = list.get(0).get();
        long width = view.getWidth() * view.getHeight();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            long width2 = childAt.getWidth() * childAt.getHeight();
            if (width > 0 && width2 > 0 && (width2 / width) * 100.0f >= A) {
                list.add(new WeakReference<>(childAt));
            }
            if (childAt instanceof ViewGroup) {
                c((ViewGroup) childAt, list);
            }
        }
    }

    public c b(String str, z zVar) {
        w wVarA;
        String strC = zVar.c();
        c cVarC = c(strC);
        if (cVarC != null && cVarC.c().equals(str)) {
            char c = 0;
            Logger.d(this.a, "handle website opened for ", str, " ", cVarC.p.name(), ", view address: ", zVar.c(), ", requested URL: ", zVar.a(), ", target URL: ", zVar.b());
            RedirectData redirectData = new RedirectData(str, BrandSafetyUtils.a(cVarC.p));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iH = SafeDK.getInstance().h();
            int size = cVarC.x().size() - 1;
            boolean z2 = false;
            w wVar = null;
            while (true) {
                if (size < 0) {
                    wVarA = wVar;
                    break;
                }
                wVarA = DetectTouchUtils.a(str, cVarC.x().get(size));
                long jLongValue = wVarA == null ? 0L : wVarA.a.longValue();
                String str2 = this.a;
                Object[] objArr = new Object[8];
                objArr[c] = "handle website opened, view: ";
                objArr[1] = strC;
                objArr[2] = ", last touch event time: ";
                objArr[3] = Long.valueOf(jLongValue);
                objArr[4] = ", diff: ";
                long j2 = jElapsedRealtime - jLongValue;
                objArr[5] = Long.valueOf(j2);
                objArr[6] = ", threshold: ";
                objArr[7] = Integer.valueOf(iH);
                Logger.d(str2, objArr);
                z2 = (iH == 0 || jLongValue == 0 || j2 > ((long) iH)) ? false : true;
                if (z2) {
                    break;
                }
                size--;
                wVar = wVarA;
                c = 0;
            }
            zVar.a(cVarC);
            zVar.a(wVarA);
            zVar.e();
            l lVarI = cVarC.i();
            if (lVarI != null) {
                redirectData.a(zVar.a(), zVar.b());
                redirectData.l = !z2;
                String str3 = this.a;
                Object[] objArr2 = new Object[12];
                objArr2[0] = "handle ";
                objArr2[1] = redirectData.l ? "auto " : "";
                objArr2[2] = "website opened for ";
                objArr2[3] = str;
                objArr2[4] = " ";
                objArr2[5] = cVarC.p.name();
                objArr2[6] = ", view address: ";
                objArr2[7] = strC;
                objArr2[8] = ", requested URL: ";
                objArr2[9] = zVar.a();
                objArr2[10] = ", redirect URL: ";
                objArr2[11] = zVar.b();
                Logger.d(str3, objArr2);
                lVarI.a(redirectData);
                return cVarC;
            }
            return null;
        }
        return null;
    }

    public void a(v vVar) {
        this.G.add(vVar);
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public c a(String str, RedirectDetails redirectDetails, n nVar, boolean z2, boolean z3) {
        String str2;
        c cVar;
        c cVar2;
        boolean z4;
        Logger.d(this.a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.e.name().toLowerCase(), " for ", str, " ", this.c.name(), ", view address: ", redirectDetails.f, ", requested URL: ", redirectDetails.g, ", redirect URL: ", nVar.d, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        RedirectData redirectData = new RedirectData(str, BrandSafetyUtils.a(redirectDetails.d));
        if (redirectDetails.e == RedirectDetails.RedirectType.REDIRECT) {
            String str3 = nVar.f;
            if (TextUtils.isEmpty(str3)) {
                str3 = z2 ? RedirectEvent.h : RedirectEvent.i;
            }
            redirectData.a(redirectDetails.g, nVar.d, str3);
        } else if (redirectDetails.e == RedirectDetails.RedirectType.EXPAND) {
            redirectData.b(redirectDetails.g, nVar.d, nVar.e);
            redirectData.a("expandedWebviewAddress=" + nVar.e);
        }
        if (redirectData.i || redirectData.j) {
            if (redirectDetails.i != null) {
                redirectData.a("prev " + redirectDetails.i);
            }
            if (nVar.g != null) {
                redirectData.a("prev " + nVar.g);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iF = SafeDK.getInstance().f();
            c cVarC = c(redirectDetails.f);
            String str4 = "typ";
            if (cVarC != null && str.equals(cVarC.v)) {
                int size = cVarC.m.size() - 1;
                boolean z5 = false;
                while (true) {
                    if (size < 0) {
                        str2 = str4;
                        cVar = cVarC;
                        break;
                    }
                    String str5 = cVarC.m.get(size);
                    w wVarA = DetectTouchUtils.a(str, str5);
                    long jLongValue = wVarA == null ? 0L : wVarA.a.longValue();
                    str2 = str4;
                    cVar = cVarC;
                    long j2 = jElapsedRealtime - jLongValue;
                    Logger.d(this.a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.e.name().toLowerCase(), ", view: ", str5, ", last touch event time: ", Long.valueOf(jLongValue), ", diff: ", Long.valueOf(j2), ", threshold: ", Integer.valueOf(iF));
                    z5 = (iF == 0 || jLongValue == 0 || j2 > ((long) iF)) ? false : true;
                    if (z5) {
                        break;
                    }
                    size--;
                    str4 = str2;
                    cVarC = cVar;
                }
                redirectData.l = !z5;
                String str6 = this.a;
                Logger.FeatureTag featureTag = Logger.FeatureTag.REDIRECTS;
                Object[] objArr = new Object[13];
                objArr[0] = "handle ";
                objArr[1] = redirectData.l ? "auto " : "";
                objArr[2] = redirectDetails.e.name().toLowerCase();
                objArr[3] = " for ";
                objArr[4] = str;
                objArr[5] = " ";
                objArr[6] = this.c.name();
                objArr[7] = ", view address: ";
                objArr[8] = redirectDetails.f;
                objArr[9] = ", requested URL: ";
                objArr[10] = redirectDetails.g;
                objArr[11] = ", redirect URL: ";
                objArr[12] = nVar.d;
                Logger.d(str6, featureTag, objArr);
                if (z3) {
                    if (redirectData.j || (redirectData.i && redirectData.l)) {
                        if (redirectData.t == null) {
                            redirectData.t = BrandSafetyUtils.a(this.c);
                        }
                        if (!redirectData.j) {
                            cVar2 = cVar;
                        } else {
                            cVar2 = cVar;
                            cVar2.V = true;
                        }
                        l lVarI = cVar2.i();
                        if (lVarI != null) {
                            if (redirectData.j) {
                                m.a[] aVarArr = new m.a[1];
                                aVarArr[0] = new m.a(str2, redirectData.l ? "auto" : "regular");
                                cVar2.a("exp", aVarArr);
                                z4 = false;
                            } else {
                                m.a[] aVarArr2 = new m.a[1];
                                z4 = false;
                                aVarArr2[0] = new m.a(m.M, z2 ? RedirectEvent.h : RedirectEvent.i);
                                cVar2.a("rid", aVarArr2);
                            }
                            lVarI.a(redirectData);
                            a(cVar2, "handleRedirect", z4);
                            return cVar2;
                        }
                        return null;
                    }
                    Logger.d(this.a, "skip reporting ", redirectDetails.e.name().toLowerCase(), " for ", str, " ", this.c.name(), ", view address: ", redirectDetails.f, ", requested URL: ", redirectDetails.g, ", redirect URL: ", nVar.d);
                    return null;
                }
                String str7 = str2;
                c cVar3 = cVar;
                Logger.d(this.a, "add redirect intent log events to ad info, ", redirectDetails, ", ", nVar);
                Long l2 = nVar.a;
                Long l3 = nVar.b;
                m.a[] aVarArr3 = new m.a[2];
                aVarArr3[0] = new m.a(str7, nVar.f != null ? nVar.f : "normal");
                aVarArr3[1] = new m.a("url", nVar.d);
                cVar3.a(l2, l3, m.w, aVarArr3);
                return cVar3;
            }
            if (z3) {
                w wVarA2 = DetectTouchUtils.a(str, redirectDetails.f);
                if (wVarA2 == null) {
                    Logger.d(this.a, "handle ", redirectDetails.e.name().toLowerCase(), " for ", str, " ", this.c.name(), ", try to get last touch event from by package name only");
                    wVarA2 = DetectTouchUtils.a(str);
                }
                long jLongValue2 = wVarA2 == null ? 0L : wVarA2.a.longValue();
                long j3 = jElapsedRealtime - jLongValue2;
                Logger.d(this.a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.e.name().toLowerCase(), ", last touch event time: ", Long.valueOf(jLongValue2), ", diff: ", Long.valueOf(j3), ", threshold: ", Integer.valueOf(iF));
                redirectData.l = iF == 0 || jLongValue2 == 0 || j3 > ((long) iF);
                if (redirectData.j || (redirectData.i && redirectData.l)) {
                    String str8 = this.a;
                    Logger.FeatureTag featureTag2 = Logger.FeatureTag.REDIRECTS;
                    Object[] objArr2 = new Object[9];
                    objArr2[0] = "handle ";
                    objArr2[1] = redirectData.l ? "auto " : "";
                    objArr2[2] = redirectDetails.e.name().toLowerCase();
                    objArr2[3] = " for ";
                    objArr2[4] = str;
                    objArr2[5] = " ";
                    objArr2[6] = this.c.name();
                    objArr2[7] = ", no banner info found, add to pending, webview: ";
                    objArr2[8] = redirectDetails.f;
                    Logger.d(str8, featureTag2, objArr2);
                    this.H.put(redirectDetails.f, redirectData);
                    return null;
                }
                String str9 = this.a;
                Logger.FeatureTag featureTag3 = Logger.FeatureTag.REDIRECTS;
                Object[] objArr3 = new Object[9];
                objArr3[0] = "handle ";
                objArr3[1] = redirectData.l ? "auto " : "";
                objArr3[2] = redirectDetails.e.name().toLowerCase();
                objArr3[3] = " for ";
                objArr3[4] = str;
                objArr3[5] = " ";
                objArr3[6] = this.c.name();
                objArr3[7] = ", no banner info found, don't add to pending, webview: ";
                objArr3[8] = redirectDetails.f;
                Logger.d(str9, featureTag3, objArr3);
                return null;
            }
            Logger.d(this.a, "add redirect intent log events to view address, ", redirectDetails, ", ", nVar);
            String str10 = redirectDetails.f;
            Long l4 = nVar.a;
            Long l5 = nVar.b;
            m.a[] aVarArr4 = new m.a[2];
            aVarArr4[0] = new m.a("typ", nVar.f != null ? nVar.f : "normal");
            aVarArr4[1] = new m.a("url", nVar.d);
            a(str10, l4, l5, m.w, aVarArr4);
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(c cVar, String str, boolean z2) {
    }
}
