package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.ads.MaxAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BannerFinder extends com.safedk.android.analytics.brandsafety.b {
    protected static final int I = 5;
    protected static final long J = 1000;
    protected static final long K = 500;
    protected static final long N = 10;
    protected final LinkedHashSetWithItemLimit<String> O;
    private final HashSet<d> T;
    private final Set<String> U;
    protected static final Map<d, e> L = new ConcurrentHashMap();
    protected static final Map<String, List<p>> M = new ConcurrentHashMap();
    private static h P = null;
    private static final Map<String, List<WeakReference<MaxAdView>>> Q = new ConcurrentHashMap();
    private static final Map<String, BrandSafetyUtils.AdType> R = new ConcurrentHashMap();
    private static final Map<String, d> S = new ConcurrentHashMap();

    public static Map<String, BrandSafetyUtils.AdType> f() {
        return R;
    }

    public Set<String> i() {
        return this.U;
    }

    public BannerFinder(int maxAttemptsToCaptureImage) {
        super(BrandSafetyUtils.AdType.BANNER, Arrays.asList(BrandSafetyUtils.m, BrandSafetyUtils.n), "BannerFinder", maxAttemptsToCaptureImage);
        this.T = new HashSet<>();
        this.U = new HashSet();
        this.O = new LinkedHashSetWithItemLimit<>(10L);
        l();
    }

    protected BannerFinder(BrandSafetyUtils.AdType adType, List<String> supportedAdFormats, String logTag, int maxAttemptsToCaptureImage) {
        super(adType, supportedAdFormats, logTag, maxAttemptsToCaptureImage);
        this.T = new HashSet<>();
        this.U = new HashSet();
        this.O = new LinkedHashSetWithItemLimit<>(10L);
        l();
    }

    private void l() {
        e eVar;
        this.H = new PersistentConcurrentHashMap("SafeDKRedirects." + com.safedk.android.utils.n.a(SafeDK.getInstance().m()));
        Logger.d("BannerFinder", "handle saved redirects from previous session, found ", Integer.valueOf(this.H.size()), " redirects", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        ArrayList arrayList = new ArrayList();
        for (String str : this.H.keySet()) {
            RedirectData redirectData = this.H.get(str);
            if (redirectData != null && (redirectData.i || redirectData.j)) {
                redirectData.a("UnmatchedRedirectWebview=" + str);
                if (redirectData.t == BrandSafetyEvent.AdFormatType.MREC) {
                    eVar = new s(redirectData.r, redirectData.s);
                } else {
                    if (redirectData.t == null) {
                        redirectData.t = BrandSafetyEvent.AdFormatType.BANNER;
                        redirectData.a("UnmatchedRedirectFallback=BANNER");
                    }
                    eVar = new e(redirectData.r, redirectData.s);
                }
                e eVar2 = eVar;
                eVar2.a(F.get(str));
                BrandSafetyEvent brandSafetyEventA = a(eVar2, new l(redirectData), true, false, Long.MAX_VALUE, (String) null);
                brandSafetyEventA.c(true);
                brandSafetyEventA.a(SafeDK.getInstance().e());
                arrayList.add(brandSafetyEventA);
            }
        }
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
            this.H.clear();
        } else {
            Logger.w("BannerFinder", "handle saved redirects from previous session, cannot report brand safety event");
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b
    protected c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new e(str, str2, str3, screenShotOrientation, str4, str5);
    }

    protected e a(Activity activity, String str, int i, String str2, Bundle bundle, String str3) {
        e eVar = new e(a(com.safedk.android.internal.b.getInstance().getForegroundActivity()), str, i, str2, bundle, str3);
        eVar.ag = new WeakReference<>(activity);
        return eVar;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        String string2;
        d dVar;
        String str;
        String str2;
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().p() || SafeDK.getInstance() == null || !SafeDK.getInstance().q()) {
            return;
        }
        Bundle messageData = message.getMessageData();
        if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.b.contains(messageData.getString("ad_format"))) {
            Logger.d(this.a, "Revenue event detected : ", messageData);
            string = "revenue_event";
        } else {
            string = messageData.getString("type");
        }
        String string3 = messageData.getString("ad_format");
        String string4 = messageData.getString(BrandSafetyEvent.k);
        String string5 = messageData.getString(BrandSafetyEvent.l);
        String string6 = messageData.getString("id", null);
        if (string6 == null) {
            Logger.d(this.a, "No eventId in data bundle, cannot match");
        }
        String string7 = messageData.getString("network_name");
        String strC = CreativeInfoManager.c(string7);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = com.safedk.android.utils.n.b(jCurrentTimeMillis);
        if (!messageData.containsKey("creative_id")) {
            string2 = null;
        } else {
            string2 = messageData.getString("creative_id");
        }
        if (this.b.contains(string3)) {
            Logger.d(this.a, "Max message received, package: ", strC, ", ts (seconds): ", Long.valueOf(jB), ", message received: ", message.getMessageData(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            String str3 = string2;
            d dVar2 = new d(string5, string4, string6, strC, string7, BrandSafetyUtils.b(string3));
            if (!"WILL_DISPLAY".equals(string)) {
                if ("revenue_event".equals(string)) {
                    if (strC != null && f(string7, strC)) {
                        Logger.d(this.a, "REVENUE_EVENT event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                        a(string6, m.k, new m.a("typ", messageData.getString("revenue_event")));
                    }
                    a(string7, strC, str3, dVar2, messageData);
                    return;
                }
                if ("DID_CLICKED".equals(string)) {
                    if (f(string7, strC)) {
                        e eVar = L.get(dVar2);
                        Logger.d(this.a, "DID_CLICKED event currentActivityBanner = ", eVar);
                        a(string6, m.h, new m.a[0]);
                        if (eVar != null) {
                            String str4 = this.a;
                            Object[] objArr = new Object[4];
                            objArr[0] = "DID_CLICKED event for package=";
                            objArr[1] = strC == null ? string7 : strC;
                            objArr[2] = ", slot count=";
                            objArr[3] = Integer.valueOf(this.d);
                            Logger.d(str4, objArr);
                            d(dVar2);
                            return;
                        }
                        Logger.d(this.a, "DID_CLICKED event cannot find banner key ", dVar2);
                        return;
                    }
                    return;
                }
                if ("WILL_LOAD".equals(string)) {
                    if (strC != null && f(string7, strC)) {
                        Logger.d(this.a, "WILL_LOAD event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                        a(string6, m.d, new m.a(m.N, string7));
                        return;
                    }
                    return;
                }
                if ("DID_HIDE".equals(string)) {
                    if (strC != null && f(string7, strC)) {
                        Logger.d(this.a, "DID_HIDE event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                        a(string6, m.i, new m.a[0]);
                        c(dVar2);
                        return;
                    }
                    return;
                }
                if ("DID_LOAD".equals(string)) {
                    if (strC != null && f(string7, strC)) {
                        Logger.d(this.a, "DID_LOAD event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                        a(string6, m.e, new m.a(m.N, string7));
                        return;
                    }
                    return;
                }
                if ("DID_DISPLAY".equals(string)) {
                    if (strC != null && f(string7, strC)) {
                        Logger.d(this.a, "DID_DISPLAY event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                        a(string6, m.g, new m.a[0]);
                        a(strC, dVar2, str3, messageData, jCurrentTimeMillis);
                        return;
                    }
                    return;
                }
                if ("DID_FAIL_DISPLAY".equals(string) && strC != null && f(string7, strC)) {
                    Logger.d(this.a, "DID_FAIL_DISPLAY event for package=", strC, " banner key=", dVar2, ", slot count=", Integer.valueOf(this.d));
                    a(string6, m.j, new m.a[0]);
                    a(dVar2);
                    return;
                }
                return;
            }
            if (strC != null) {
                str2 = string7;
                if (!f(str2, strC)) {
                    dVar = dVar2;
                    str = str3;
                } else {
                    dVar = dVar2;
                    Logger.d(this.a, "WILL_DISPLAY event for package=", strC, " banner key=", dVar, ", slot count=", Integer.valueOf(this.d));
                    str = str3;
                    CreativeInfoManager.a(strC, string4, str, string6, string3);
                    a(string6, m.f, new m.a(m.L, BrandSafetyUtils.o(messageData.getString("ad_view"))));
                }
            } else {
                dVar = dVar2;
                str = str3;
                str2 = string7;
            }
            a(str2, strC, str, dVar, messageData, jCurrentTimeMillis);
        }
    }

    private void a(d dVar) {
        e eVar = L.get(dVar);
        if (eVar != null) {
            eVar.N = true;
        }
    }

    public boolean m(String str) {
        Set<d> setKeySet;
        if (str != null) {
            synchronized (L) {
                setKeySet = L.keySet();
            }
            if (!setKeySet.isEmpty()) {
                Iterator<d> it = setKeySet.iterator();
                while (it.hasNext()) {
                    e eVar = L.get(it.next());
                    Logger.d(this.a, "is banner web view address: banner view: ", eVar.K, " given address: ", str, " view hierarchy: ", eVar.m);
                    if ((eVar.K != null && str.equals(eVar.K)) || (eVar.m != null && eVar.m.contains(str))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private class b implements Runnable {
        String a;
        String b;
        String c;
        d d;
        Bundle e;
        int f = 0;
        int g = 0;
        ScheduledFuture<?> h;

        public b(String str, String str2, d dVar, Bundle bundle) {
            this.a = dVar.e;
            this.b = str;
            this.c = str2;
            this.d = dVar;
            this.e = bundle;
            Logger.d(BannerFinder.this.a, "web view scanner created, networkName = ", this.a, ", packageName = ", str, ", maxCreativeId = ", str2, ", adInfoKey = ", dVar, ", applovinData = ", bundle, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x038f A[Catch: Exception -> 0x04bf, TryCatch #0 {Exception -> 0x04bf, blocks: (B:17:0x0059, B:19:0x0062, B:21:0x008d, B:23:0x00bf, B:24:0x00c5, B:26:0x00cb, B:28:0x00d9, B:30:0x00f1, B:33:0x00fa, B:35:0x00fe, B:107:0x038f, B:109:0x03c1, B:111:0x03cf, B:113:0x03e3, B:115:0x03ea, B:117:0x03f0, B:132:0x0446, B:134:0x044c, B:118:0x03f6, B:125:0x0416, B:127:0x041c, B:129:0x0420, B:121:0x040c, B:131:0x0435, B:108:0x03b2, B:36:0x0123, B:38:0x0129, B:40:0x015f, B:42:0x0169, B:45:0x01a8, B:66:0x0232, B:70:0x0244, B:71:0x0247, B:73:0x0256, B:76:0x0262, B:78:0x0268, B:79:0x0270, B:81:0x0276, B:82:0x0286, B:84:0x028f, B:87:0x02c8, B:89:0x02cc, B:91:0x02d4, B:93:0x02fd, B:95:0x031b, B:97:0x0335, B:99:0x033b, B:101:0x035d, B:103:0x0361, B:47:0x01ae, B:49:0x01b4, B:51:0x01d6, B:55:0x01ef, B:57:0x01f7, B:59:0x020f, B:61:0x0213, B:63:0x0223, B:65:0x022f, B:135:0x0459, B:137:0x045e, B:139:0x0464, B:143:0x046d, B:149:0x04b8, B:146:0x0473, B:148:0x0477), top: B:160:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x03b2 A[Catch: Exception -> 0x04bf, TryCatch #0 {Exception -> 0x04bf, blocks: (B:17:0x0059, B:19:0x0062, B:21:0x008d, B:23:0x00bf, B:24:0x00c5, B:26:0x00cb, B:28:0x00d9, B:30:0x00f1, B:33:0x00fa, B:35:0x00fe, B:107:0x038f, B:109:0x03c1, B:111:0x03cf, B:113:0x03e3, B:115:0x03ea, B:117:0x03f0, B:132:0x0446, B:134:0x044c, B:118:0x03f6, B:125:0x0416, B:127:0x041c, B:129:0x0420, B:121:0x040c, B:131:0x0435, B:108:0x03b2, B:36:0x0123, B:38:0x0129, B:40:0x015f, B:42:0x0169, B:45:0x01a8, B:66:0x0232, B:70:0x0244, B:71:0x0247, B:73:0x0256, B:76:0x0262, B:78:0x0268, B:79:0x0270, B:81:0x0276, B:82:0x0286, B:84:0x028f, B:87:0x02c8, B:89:0x02cc, B:91:0x02d4, B:93:0x02fd, B:95:0x031b, B:97:0x0335, B:99:0x033b, B:101:0x035d, B:103:0x0361, B:47:0x01ae, B:49:0x01b4, B:51:0x01d6, B:55:0x01ef, B:57:0x01f7, B:59:0x020f, B:61:0x0213, B:63:0x0223, B:65:0x022f, B:135:0x0459, B:137:0x045e, B:139:0x0464, B:143:0x046d, B:149:0x04b8, B:146:0x0473, B:148:0x0477), top: B:160:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:111:0x03cf A[Catch: Exception -> 0x04bf, TryCatch #0 {Exception -> 0x04bf, blocks: (B:17:0x0059, B:19:0x0062, B:21:0x008d, B:23:0x00bf, B:24:0x00c5, B:26:0x00cb, B:28:0x00d9, B:30:0x00f1, B:33:0x00fa, B:35:0x00fe, B:107:0x038f, B:109:0x03c1, B:111:0x03cf, B:113:0x03e3, B:115:0x03ea, B:117:0x03f0, B:132:0x0446, B:134:0x044c, B:118:0x03f6, B:125:0x0416, B:127:0x041c, B:129:0x0420, B:121:0x040c, B:131:0x0435, B:108:0x03b2, B:36:0x0123, B:38:0x0129, B:40:0x015f, B:42:0x0169, B:45:0x01a8, B:66:0x0232, B:70:0x0244, B:71:0x0247, B:73:0x0256, B:76:0x0262, B:78:0x0268, B:79:0x0270, B:81:0x0276, B:82:0x0286, B:84:0x028f, B:87:0x02c8, B:89:0x02cc, B:91:0x02d4, B:93:0x02fd, B:95:0x031b, B:97:0x0335, B:99:0x033b, B:101:0x035d, B:103:0x0361, B:47:0x01ae, B:49:0x01b4, B:51:0x01d6, B:55:0x01ef, B:57:0x01f7, B:59:0x020f, B:61:0x0213, B:63:0x0223, B:65:0x022f, B:135:0x0459, B:137:0x045e, B:139:0x0464, B:143:0x046d, B:149:0x04b8, B:146:0x0473, B:148:0x0477), top: B:160:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:131:0x0435 A[Catch: Exception -> 0x04bf, TryCatch #0 {Exception -> 0x04bf, blocks: (B:17:0x0059, B:19:0x0062, B:21:0x008d, B:23:0x00bf, B:24:0x00c5, B:26:0x00cb, B:28:0x00d9, B:30:0x00f1, B:33:0x00fa, B:35:0x00fe, B:107:0x038f, B:109:0x03c1, B:111:0x03cf, B:113:0x03e3, B:115:0x03ea, B:117:0x03f0, B:132:0x0446, B:134:0x044c, B:118:0x03f6, B:125:0x0416, B:127:0x041c, B:129:0x0420, B:121:0x040c, B:131:0x0435, B:108:0x03b2, B:36:0x0123, B:38:0x0129, B:40:0x015f, B:42:0x0169, B:45:0x01a8, B:66:0x0232, B:70:0x0244, B:71:0x0247, B:73:0x0256, B:76:0x0262, B:78:0x0268, B:79:0x0270, B:81:0x0276, B:82:0x0286, B:84:0x028f, B:87:0x02c8, B:89:0x02cc, B:91:0x02d4, B:93:0x02fd, B:95:0x031b, B:97:0x0335, B:99:0x033b, B:101:0x035d, B:103:0x0361, B:47:0x01ae, B:49:0x01b4, B:51:0x01d6, B:55:0x01ef, B:57:0x01f7, B:59:0x020f, B:61:0x0213, B:63:0x0223, B:65:0x022f, B:135:0x0459, B:137:0x045e, B:139:0x0464, B:143:0x046d, B:149:0x04b8, B:146:0x0473, B:148:0x0477), top: B:160:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:134:0x044c A[Catch: Exception -> 0x04bf, TryCatch #0 {Exception -> 0x04bf, blocks: (B:17:0x0059, B:19:0x0062, B:21:0x008d, B:23:0x00bf, B:24:0x00c5, B:26:0x00cb, B:28:0x00d9, B:30:0x00f1, B:33:0x00fa, B:35:0x00fe, B:107:0x038f, B:109:0x03c1, B:111:0x03cf, B:113:0x03e3, B:115:0x03ea, B:117:0x03f0, B:132:0x0446, B:134:0x044c, B:118:0x03f6, B:125:0x0416, B:127:0x041c, B:129:0x0420, B:121:0x040c, B:131:0x0435, B:108:0x03b2, B:36:0x0123, B:38:0x0129, B:40:0x015f, B:42:0x0169, B:45:0x01a8, B:66:0x0232, B:70:0x0244, B:71:0x0247, B:73:0x0256, B:76:0x0262, B:78:0x0268, B:79:0x0270, B:81:0x0276, B:82:0x0286, B:84:0x028f, B:87:0x02c8, B:89:0x02cc, B:91:0x02d4, B:93:0x02fd, B:95:0x031b, B:97:0x0335, B:99:0x033b, B:101:0x035d, B:103:0x0361, B:47:0x01ae, B:49:0x01b4, B:51:0x01d6, B:55:0x01ef, B:57:0x01f7, B:59:0x020f, B:61:0x0213, B:63:0x0223, B:65:0x022f, B:135:0x0459, B:137:0x045e, B:139:0x0464, B:143:0x046d, B:149:0x04b8, B:146:0x0473, B:148:0x0477), top: B:160:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x02fc  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.b.run():void");
        }

        private boolean a() {
            List<Integer> listC = com.safedk.android.internal.d.C();
            return listC == null || listC.isEmpty() || this.g >= listC.get(listC.size() - 1).intValue();
        }

        private boolean b() {
            List<Integer> listE = com.safedk.android.internal.d.E();
            return listE == null || listE.isEmpty() || this.g >= listE.get(listE.size() - 1).intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, WeakReference<WebView> weakReference, int i) {
        boolean zContains = com.safedk.android.internal.d.C().contains(Integer.valueOf(i));
        boolean zContains2 = com.safedk.android.internal.d.E().contains(Integer.valueOf(i));
        if (zContains || zContains2) {
            Logger.d(this.a, "inject periodic script, cycle: ", Integer.valueOf(i));
            String str = eVar.v;
            if (CreativeInfoManager.j(str) != null && com.safedk.android.utils.n.a((Reference<?>) weakReference)) {
                com.safedk.android.analytics.brandsafety.creatives.b bVarK = CreativeInfoManager.k(str);
                String strA = BrandSafetyUtils.a((Object) weakReference.get());
                if (!(weakReference.get().getVisibility() == 0)) {
                    String str2 = this.a;
                    Object[] objArr = new Object[3];
                    objArr[0] = "webView: ";
                    objArr[1] = weakReference != null ? weakReference.get() : AbstractJsonLexerKt.NULL;
                    objArr[2] = " is not visible - will not collect resources in this cycle";
                    Logger.d(str2, objArr);
                    return;
                }
                if (zContains && bVarK != null && bVarK.b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_BANNERS)) {
                    List<String> listX = eVar.x();
                    if (strA != null && listX != null && !listX.contains(strA)) {
                        listX.add(strA);
                        eVar.a(listX);
                    }
                    SafeDKWebAppInterface.a(str, weakReference.get(), SafeDKWebAppInterface.b(str, strA, eVar.w()));
                }
                if (zContains2 && bVarK != null && bVarK.b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES)) {
                    String str3 = "javascript:" + SafeDKWebAppInterface.c(str, strA);
                    if (str3 != null) {
                        SafeDKWebAppInterface.a(str, weakReference.get(), str3);
                    }
                }
            }
        }
    }

    public void a(CreativeInfo creativeInfo) {
        Set<d> setKeySet;
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            for (d dVar : setKeySet) {
                e eVar = L.get(new d(dVar.a, creativeInfo.F(), creativeInfo.n(), creativeInfo.Q(), dVar.e, creativeInfo.K()));
                if (eVar != null) {
                    if (eVar.m() != null && eVar.m().b != null) {
                        BrandSafetyUtils.d(eVar.m().b);
                        eVar.i().l();
                    }
                    if (eVar.D == null) {
                        eVar.D = UUID.randomUUID().toString();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, WeakReference<View> weakReference) {
        String strA = BrandSafetyUtils.a(weakReference.get());
        RedirectData redirectData = this.H.get(strA);
        Logger.d(this.a, "web view scanner - check for pending redirect: ", redirectData, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (redirectData != null) {
            redirectData.a("LateMatchedRedirectWebview=" + strA);
            if (redirectData.t == null) {
                redirectData.t = BrandSafetyUtils.a(this.c);
            }
            if (redirectData.j) {
                eVar.V = true;
            }
            l lVarI = eVar.i();
            if (lVarI != null) {
                lVarI.a(redirectData);
                this.H.remove(strA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, String str) {
        Logger.d(this.a, "handle web view change - web view change detected from: ", eVar.K, ", to: ", str, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        l lVarI = eVar.i();
        if (lVarI != null && lVarI.j() != null && !lVarI.j().an()) {
            lVarI.j().ao();
            String strH = lVarI.j().h();
            if (strH != null) {
                lVarI.j().e(strH + CreativeInfo.aI);
            }
        }
        eVar.K = str;
        eVar.g().add(new l(UUID.randomUUID().toString(), str));
        if (eVar.D == null) {
            eVar.D = UUID.randomUUID().toString();
        }
        eVar.ad = false;
    }

    private void a(String str, String str2, d dVar, Bundle bundle) {
        if (this.T.contains(dVar)) {
            Logger.d(this.a, "webview scanner already created for: ", dVar.c);
            return;
        }
        Logger.d(this.a, "creating webview scanner task for: ", dVar);
        synchronized (this.T) {
            this.T.add(dVar);
        }
        b bVar = new b(str, str2, dVar, bundle);
        bVar.h = this.E.scheduleWithFixedDelay(bVar, 0L, 1000L, TimeUnit.MILLISECONDS);
        Logger.d(this.a, "wvscanner - create task, eventId:", dVar.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, ScheduledFuture<?> scheduledFuture) {
        synchronized (this.T) {
            this.T.remove(dVar);
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        Logger.d(this.a, "wvscanner - cancel task, eventId:", dVar.c, ", taskFuture: ", scheduledFuture);
    }

    private void a(String str, String str2, String str3, d dVar, Bundle bundle, long j) {
        S.put(dVar.a, dVar);
        this.U.add(dVar.c);
        Logger.d(this.a, "handle WILL_DISPLAY - eventIds added ", dVar.c);
        if (this.O.contains(dVar.c)) {
            Logger.d(this.a, "handle WILL_DISPLAY - impression with id ", dVar.c, " has already been reported, ignoring. ");
            return;
        }
        Activity activityA = a(bundle);
        Logger.d(this.a, "handle WILL_DISPLAY - adActivity = ", activityA);
        Logger.d(this.a, "handle WILL_DISPLAY - image count for ", this.c.name(), " is ", Integer.valueOf(BrandSafetyUtils.b(this.c)), ", # impressions to report: ", Integer.valueOf(this.C.keySet().size()));
        if (!f(str, str2)) {
            this.d++;
        } else {
            e eVarA = L.get(dVar);
            if (eVarA == null) {
                eVarA = a(activityA, str2, dVar.c, bundle);
                synchronized (L) {
                    L.put(dVar, eVarA);
                }
                Logger.d(this.a, "handle WILL_DISPLAY New activity banner created for ", str2, ", banner key is ", dVar, ", current activity banners size is ", Integer.valueOf(L.size()));
            } else {
                if (eVarA.A == null) {
                    eVarA.A = bundle;
                }
                if (eVarA.B == null || eVarA.C == null) {
                    eVarA.a(a(activityA));
                }
            }
            eVarA.ab = true;
            eVarA.ah = true;
            eVarA.aj = j;
            a(eVarA, false, "handleWillDisplay");
        }
        a(str2, str3, dVar, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, List<WeakReference<View>> list) {
        Logger.d(this.a, "save screenshot view for ", dVar.d);
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(dVar.d);
        if (adNetworkDiscoveryJ != null) {
            adNetworkDiscoveryJ.a(dVar, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WeakReference<View> d(List<WeakReference<View>> list) {
        WeakReference<View> weakReference = null;
        for (WeakReference<View> weakReference2 : list) {
            Logger.d(this.a, "select monitor view: iterating view is ", weakReference2.get());
            if (weakReference == null) {
                Logger.d(this.a, "select monitor view: setting view ", weakReference2.get());
            } else if (weakReference2.get() instanceof WebView) {
                Logger.d(this.a, "select monitor view: re-setting view ", weakReference2.get());
                weakReference.clear();
            } else {
                Logger.d(this.a, "select monitor view: clearing view ", weakReference2.get());
                weakReference2.clear();
            }
            weakReference = weakReference2;
        }
        return weakReference;
    }

    private void a(String str, d dVar, String str2, Bundle bundle, long j) {
        e eVarA;
        this.U.add(dVar.c);
        Logger.d(this.a, "handle DID_DISPLAY - eventIds added ", dVar.c);
        if (this.O.contains(dVar.c)) {
            Logger.d(this.a, "handle DID_DISPLAY - impression with id ", dVar.c, " has already been reported, ignoring. ");
            return;
        }
        Logger.d(this.a, "handle DID_DISPLAY package=", str, " banner key=", dVar);
        Activity activityA = a(bundle);
        synchronized (L) {
            eVarA = L.get(dVar);
            if (eVarA != null) {
                Logger.d(this.a, "Banner info already exists, package=", str, " activity banner=", eVarA);
                eVarA.z = this.d;
                if (eVarA.B == null || eVarA.C == null) {
                    eVarA.a(a(activityA));
                }
            } else {
                b(dVar);
                eVarA = a(activityA, str, dVar.c, bundle);
                L.put(dVar, eVarA);
                Logger.d(this.a, "New activity banner created for ", str, ", banner key is ", dVar, ", current activity banners size is ", Integer.valueOf(L.size()));
            }
        }
        eVarA.M = str2;
        eVarA.ak = j;
        a(eVarA, false, "handleDidDisplay");
        a(str, str2, dVar, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, d dVar, WeakReference<View> weakReference) {
        Logger.d(this.a, "monitor impression started for ", str, ", adInfoKey = ", dVar, ", creativeId = ", str2, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (com.safedk.android.utils.n.a((Reference<?>) weakReference)) {
            e eVar = L.get(dVar);
            if (eVar != null) {
                a(str, dVar);
                eVar.M = str2;
                eVar.ai = true;
                eVar.al = 0.0f;
                if (weakReference.get().getWidth() > 0 && weakReference.get().getHeight() > 0) {
                    eVar.al = weakReference.get().getWidth() / weakReference.get().getHeight();
                }
                a(weakReference, eVar, dVar);
                return;
            }
            Logger.d(this.a, "monitor impression, banner info is null for ", str, ", adInfoKey = ", dVar);
            return;
        }
        Logger.d(this.a, "monitor impression, view is null for ", str, ", adInfoKey = ", dVar);
    }

    private void a(WeakReference<View> weakReference, e eVar, d dVar) {
        if (eVar.an != null) {
            Logger.d(this.a, "set impression handler task if needed - already exist for event id: ", dVar.c, ", exiting");
            return;
        }
        eVar.an = new a(eVar, weakReference, this.e, dVar);
        eVar.av = dVar;
        l lVarI = eVar.i();
        if (lVarI != null && lVarI.l && n(eVar.c())) {
            Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "set impression handler task if needed : task set but not started since the ad is a video ad and the video hasn't finished yet. ", eVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            return;
        }
        int iZ = SafeDK.getInstance().Z() * 1000;
        Logger.d(this.a, "start taking screenshots for view: ", weakReference.get().toString(), ", sampling interval = ", Integer.valueOf(iZ), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        eVar.an.d = this.E.scheduleWithFixedDelay(eVar.an, 500L, iZ, TimeUnit.MILLISECONDS);
        Logger.d(this.a, "set impression handler task if needed : task created and started : ", eVar);
    }

    protected boolean n(String str) {
        return false;
    }

    private boolean t(String str) {
        Set<d> setKeySet;
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            Iterator<d> it = setKeySet.iterator();
            while (it.hasNext()) {
                e eVar = L.get(it.next());
                if (eVar != null && eVar.m != null && eVar.m.contains(str) && eVar.j() != null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void o(String str) {
        Set<d> setKeySet;
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            Iterator<d> it = setKeySet.iterator();
            while (it.hasNext()) {
                e eVar = L.get(it.next());
                if (eVar != null && eVar.K != null && eVar.K.equals(str) && eVar.j() == null) {
                    Logger.d(this.a, "handle multiple impressions - reset webview data in: ", eVar);
                    eVar.K = null;
                    eVar.ai = false;
                }
            }
        }
    }

    private void b(d dVar) {
        synchronized (L) {
            Iterator<Map.Entry<d, e>> it = L.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<d, e> next = it.next();
                d key = next.getKey();
                e value = next.getValue();
                if (key.a.equals(dVar.a) && key.b.equals(dVar.b) && !key.c.equals(dVar.c) && !value.ah) {
                    Logger.d(this.a, "report undetected banner started for AdInfoKey=", key);
                    a(value, true, "reportUndetectedBannerIfNeeded");
                    it.remove();
                    a(value);
                }
            }
        }
    }

    protected boolean f(String str, String str2) {
        boolean zA = CreativeInfoManager.a(str2, AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, false);
        String strA = CreativeInfoManager.a(str2, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        Logger.d(this.a, "sdk ", str2, ": config item SUPPORTS_BANNER_IMPRESSION_TRACKING is ", Boolean.valueOf(zA), ", config item AD_NETWORK_TO_IGNORE is ", strA);
        if (zA && !str.equals(strA)) {
            return true;
        }
        Logger.d(this.a, "Banners tracking is not supported for this ad network (", str, ")");
        return false;
    }

    private e a(Activity activity, String str, String str2, Bundle bundle) {
        String lowerCase = BrandSafetyUtils.c().name().toLowerCase();
        this.d++;
        Logger.d(this.a, "slot number incremented to ", Integer.valueOf(this.d), ", eventId is ", str2, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        return a(activity, str, this.d, lowerCase, bundle, str2);
    }

    private void a(String str, d dVar) {
        ArrayList<p> arrayList;
        Logger.d(this.a, "pending ci check started, sdkPackageName = ", str, ", adInfoKey = ", dVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (dVar == null) {
            Logger.d(this.a, "pending ci check - no activity key");
            return;
        }
        e eVar = L.get(dVar);
        if (eVar == null) {
            Logger.d(this.a, "pending ci check - no banner info");
            return;
        }
        CreativeInfo creativeInfoJ = eVar.j();
        if (creativeInfoJ != null && !creativeInfoJ.an()) {
            Logger.d(this.a, "pending ci check - CI already exist");
            return;
        }
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
        if (adNetworkDiscoveryJ == null) {
            Logger.d(this.a, "pending ci check - no ad discovery found, exit. activity key : ", dVar);
            return;
        }
        if (dVar.c != null) {
            Logger.d(this.a, "pending ci check - activity key : ", dVar);
            if (!CreativeInfoManager.a(str, AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, false)) {
                CreativeInfo creativeInfoA = adNetworkDiscoveryJ.a((Object) (dVar.b + "_" + dVar.c + "_" + str));
                if (creativeInfoA != null) {
                    Logger.d(this.a, "pending ci check - discovery class returned a ci: ", creativeInfoA.aa());
                    if (creativeInfoA.I() == null) {
                        BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(eVar.A);
                        Logger.d(this.a, "pending ci check - set ad format: ", adFormatTypeA);
                        creativeInfoA.a(adFormatTypeA);
                    }
                    if (creativeInfoA.n() == null) {
                        creativeInfoA.h(dVar.c);
                    }
                    Logger.d(this.a, "pending ci check - CI event ID set");
                }
            }
        }
        List<p> list = M.get(str);
        if (list != null) {
            Logger.d(this.a, "pending ci check - sdk: ", str, ", no. of pending candidates: ", Integer.valueOf(list.size()));
            synchronized (list) {
                arrayList = new ArrayList(list);
            }
            for (p pVar : arrayList) {
                Logger.d(this.a, "pending ci check - pending candidate: ", pVar);
                CreativeInfo creativeInfo = pVar.a;
                if (a(creativeInfo, eVar)) {
                    Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "pending ci check - creative info found by WebView/eventID, CI: ", creativeInfo);
                    List<CreativeInfo> listV = adNetworkDiscoveryJ.v(creativeInfo.L());
                    String str2 = this.a;
                    Object[] objArr = new Object[2];
                    objArr[0] = "pending ci check - number of multi ad creative infos: ";
                    objArr[1] = Integer.valueOf(listV != null ? listV.size() : 0);
                    Logger.d(str2, objArr);
                    if (listV == null) {
                        listV = new ArrayList<>();
                        listV.add(creativeInfo);
                    }
                    boolean zA = false;
                    for (CreativeInfo creativeInfo2 : listV) {
                        b(creativeInfo2, eVar);
                        if (creativeInfo2.n() == null) {
                            creativeInfo2.h(dVar.c);
                            creativeInfo2.f(true);
                        }
                        zA = a(dVar.a, dVar.e, new p(creativeInfo2, pVar.b, pVar.c, pVar.d));
                        if (!zA) {
                            break;
                        }
                    }
                    if (zA) {
                        synchronized (list) {
                            list.remove(pVar);
                        }
                        eVar.d("pcim|ts=" + System.currentTimeMillis() + "|ls=" + list.size() + ";" + pVar.b + "|o=" + pVar.a.aj() + ";" + pVar.a.ak());
                        return;
                    }
                    if (creativeInfo.B()) {
                        Logger.d(this.a, "pending ci check - unreal match and event id set happened, setting ci event id back to null");
                        creativeInfo.h((String) null);
                        creativeInfo.f(false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        Logger.d(this.a, "pending ci check - there are no pending candidates");
    }

    private void c(d dVar) {
        e eVar = L.get(dVar);
        if (eVar != null) {
            Logger.d(this.a, "handle DID_HIDE, placementId=", dVar.b);
            eVar.ad = true;
        }
    }

    private void d(d dVar) {
        e eVar = L.get(dVar);
        if (eVar == null) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner is null");
            return;
        }
        if (eVar.D != null && CreativeInfoManager.a(eVar.c(), AdNetworkConfiguration.SHOULD_IGNORE_BANNER_MULTI_AD_DID_CLICK_EVENT, false)) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner multi ad");
            return;
        }
        eVar.a(true);
        if (eVar.e() != null) {
            Logger.d(this.a, "handle DID_CLICKED current activity banner already have click url");
        } else {
            h hVar = P;
            if (hVar == null) {
                Logger.d(this.a, "handle DID_CLICKED current click url candidate is null");
            } else if (hVar.a == 0) {
                Logger.d(this.a, "handle DID_CLICKED current click url candidate has zero timestamp");
            } else if (!a(eVar, P.b, P.c)) {
                Logger.d(this.a, "handle DID_CLICKED ad click url is not valid");
            } else if (System.currentTimeMillis() - P.a >= 5000) {
                Logger.d(this.a, "handle DID_CLICKED click url candidate's timestamp is not within the time range");
            } else {
                Logger.d(this.a, "handle DID_CLICKED setting click URL to ", P.b);
                eVar.c(P.b);
                P = null;
            }
        }
        a(eVar, false, "handleDidClicked");
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.a;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(String str) {
        synchronized (L) {
            Iterator<e> it = L.values().iterator();
            while (it.hasNext()) {
                it.next().ad = true;
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, z zVar) {
        c cVarB = b(str, zVar);
        if (!(cVarB instanceof e)) {
            return false;
        }
        a((e) cVarB, false, "handleWebsiteOpened");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> a(String str, String str2) {
        List<CreativeInfo> listL;
        Logger.d(this.a, "getCreativeInfoByWebViewAddress started webViewAddress: ", str2, ", sdkPackageName: ", str);
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.m != null && eVar.m.contains(str2) && eVar.ab && !eVar.U) {
                    List<CreativeInfo> listL2 = null;
                    if (eVar.v != null && eVar.v.equals(str)) {
                        listL = eVar.l();
                    } else {
                        Logger.d(this.a, "getCreativeInfoByWebViewAddress checking scar-admob, #cis : ", Integer.valueOf(eVar.k().size()));
                        for (CreativeInfo creativeInfo : eVar.k()) {
                            Logger.d(this.a, "getCreativeInfoByWebViewAddress found cis by actual sdk. sdkPackageName : ", str, ", webViewAddress : ", str2, ", creativeInfo = ", creativeInfo);
                            if (creativeInfo.R() != null && creativeInfo.R().equals(str)) {
                                listL2 = eVar.l();
                                Logger.d(this.a, "getCreativeInfoByWebViewAddress found cis by actual sdk. webViewAddress : ", str2, ", found ", Integer.valueOf(listL2.size()));
                            }
                        }
                        listL = listL2;
                    }
                    return listL;
                }
            }
            List<p> list = M.get(str);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                synchronized (list) {
                    for (p pVar : list) {
                        if (pVar.a != null && pVar.a.ak() != null && pVar.a.ak().equals(str2)) {
                            arrayList.add(pVar.a);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Logger.d(this.a, "get current CIs for webview address: ", str2, ", found ", Integer.valueOf(arrayList.size()), " pending CIs");
            }
            return arrayList;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> b(String str) {
        List<CreativeInfo> listL;
        Logger.d(this.a, "getCreativeInfoByWebViewAddress started, sdkPackageName: ", str);
        synchronized (L) {
            listL = null;
            for (e eVar : L.values()) {
                if (eVar.m != null && eVar.v != null && eVar.c().equals(str) && eVar.ab && !eVar.U) {
                    listL = eVar.l();
                    if (!listL.isEmpty()) {
                        Logger.d(this.a, "get CreativeInfo By Sdk Package Name returned ", listL);
                    } else {
                        Logger.d(this.a, "get CreativeInfo By Sdk Package Name no ci found ");
                    }
                }
            }
        }
        return listL;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> b(String str, String str2) {
        List<CreativeInfo> listK;
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar != null && (listK = eVar.k()) != null && !listK.isEmpty() && listK.get(0) != null && listK.get(0).L().equals(str2)) {
                    return listK;
                }
            }
            List<p> list = M.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                synchronized (list) {
                    for (p pVar : list) {
                        if (pVar.a != null && pVar.a.L().equals(str2)) {
                            arrayList.add(pVar.a);
                        }
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b
    public c l(String str) {
        Set<d> setKeySet;
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            Iterator<d> it = setKeySet.iterator();
            while (it.hasNext()) {
                e eVar = L.get(it.next());
                if (eVar != null && eVar.L != null && eVar.L.equals(str)) {
                    return eVar;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public c c(String str) {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.m != null && eVar.m.contains(str) && eVar.ab && !eVar.U) {
                    return eVar;
                }
            }
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public c d(String str) {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.ao != null && eVar.ao.equals(str) && eVar.ab && !eVar.U) {
                    return eVar;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar) {
        try {
            Logger.d(this.a, "clean started, currentActivityBanners size is ", Integer.valueOf(L.size()), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            if (eVar != null) {
                Logger.d(this.a, "clean, adding to reported impressions map. id =  ", eVar.L);
                synchronized (this.O) {
                    this.O.add(eVar.L);
                }
                eVar.ad = true;
                if (eVar.af != null) {
                    Logger.d(this.a, "clean, cancel WebView scanner task. id =  ", eVar.L);
                    if (eVar.af != null) {
                        eVar.af.cancel(false);
                    }
                }
                for (l lVar : eVar.g()) {
                    if (lVar.c != null && lVar.c.b != null) {
                        lVar.d = lVar.c.b;
                        Logger.d(this.a, "clean, set last impression screenshot filename to ", lVar.c.b);
                    }
                    String strB = lVar.b();
                    com.safedk.android.analytics.brandsafety.creatives.g.a(eVar.v, strB, lVar);
                    SafeDKWebAppInterface.a(strB);
                }
                if (eVar.k().isEmpty()) {
                    com.safedk.android.analytics.brandsafety.creatives.g.b(eVar.n);
                    SafeDKWebAppInterface.a(eVar.K);
                } else {
                    for (CreativeInfo creativeInfo : eVar.k()) {
                        if (creativeInfo != null) {
                            com.safedk.android.analytics.brandsafety.creatives.g.b(eVar.n);
                            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(creativeInfo.Q());
                            if (adNetworkDiscoveryJ != null) {
                                adNetworkDiscoveryJ.p(creativeInfo.L());
                            }
                            if (creativeInfo.X() != null) {
                                Logger.d(this.a, "clean and report - resetting CI matching method for ci ", creativeInfo);
                                creativeInfo.U();
                            }
                        }
                    }
                }
                b(eVar);
            }
        } catch (Throwable th) {
            Logger.e(this.a, "Error in clean ", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, boolean z, String str) {
        long j;
        ArrayList arrayList;
        String str2;
        if (eVar == null) {
            Logger.d(this.a, "reporting event - info is null, cannot report brand safety event");
            return;
        }
        boolean z2 = !eVar.E;
        int i = 8;
        Logger.d(this.a, "reporting event started, root=", str, ", info.isClickReported=", Boolean.valueOf(eVar.F), ", info.isClicked()=", Boolean.valueOf(eVar.d()), ", shouldReportImpression=", Boolean.valueOf(z2), ", eventId=", eVar.L, ", isMature=", Boolean.valueOf(z), ", isOnUiThread=", Boolean.valueOf(com.safedk.android.utils.n.c()));
        boolean z3 = !eVar.F && eVar.d();
        if (eVar.aj > 0 && eVar.ak > 0) {
            j = eVar.aj - eVar.ak;
        } else {
            j = Long.MAX_VALUE;
        }
        ArrayList arrayList2 = new ArrayList();
        if (eVar != null && eVar.k().isEmpty() && eVar.i() != null) {
            Logger.d(this.a, "reporting event, root=", str, ", isMature=", Boolean.valueOf(z), ", info=", eVar);
            arrayList2.add(a(eVar, eVar.i(), z, eVar.F || z3, j, (String) null));
            arrayList = arrayList2;
        } else {
            for (l lVar : eVar.g()) {
                if (lVar.j() != null && !lVar.j().an() && lVar.j().X() == null) {
                    Logger.d(this.a, "reporting event - don't report CI as it was matched only by eventId and not by webview resources");
                    lVar.a((CreativeInfo) null);
                }
                if (z && lVar.c != null && lVar.c.a != null) {
                    String str3 = lVar.c.a + "_" + lVar.a;
                    Logger.d(this.a, "reporting event - imageFileIsValid filename = ", BrandSafetyUtils.a(eVar.p, lVar.c.a, eVar.c(), lVar.a, lVar.c.f));
                    str2 = str3;
                } else {
                    str2 = null;
                }
                float fA = lVar.c != null ? lVar.c.a(500) : 0.0f;
                String str4 = this.a;
                Object[] objArr = new Object[i];
                objArr[0] = "reporting event, root=";
                objArr[1] = str;
                objArr[2] = ", isMature=";
                objArr[3] = Boolean.valueOf(z);
                objArr[4] = ", info=";
                objArr[5] = eVar;
                objArr[6] = ", uniformity=";
                objArr[7] = Float.valueOf(fA);
                Logger.d(str4, objArr);
                if (z) {
                    com.safedk.android.analytics.brandsafety.creatives.g.a(eVar.v, eVar.j().ak(), eVar.i());
                }
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(a(eVar, lVar, z, eVar.F || z3, j, str2));
                if (z && lVar.j() != null && lVar.c != null) {
                    if (this.C.size() <= SafeDK.getInstance().J()) {
                        Logger.d(this.a, "reporting event waiting to report file ", lVar.c.b);
                        a(eVar, lVar);
                    } else {
                        Logger.d(this.a, "reporting event no open slot for ", this.c, ", ", lVar.c.a);
                        BrandSafetyUtils.d(lVar.c.b);
                    }
                    lVar.i();
                }
                arrayList2 = arrayList3;
                i = 8;
            }
            arrayList = arrayList2;
        }
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
        } else {
            Logger.d(this.a, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z2) {
            eVar.c(true);
        }
        if (z3) {
            eVar.d(true);
            Logger.d(this.a, "reporting event - setIsClickReported set to true");
        }
    }

    private static BrandSafetyEvent a(e eVar, l lVar, boolean z, boolean z2, long j, String str) {
        return new BrandSafetyEvent(eVar.c(), eVar.q(), str, z2, eVar.d() ? eVar.e() : null, lVar.j(), eVar.a(), eVar.p(), lVar.a != null ? lVar.a : "", eVar.D, z, eVar.r(), lVar.c != null ? lVar.c.f : null, lVar.c != null ? lVar.c.c : 0L, lVar.c != null ? lVar.c.a(500) : 0.0f, lVar.c != null ? lVar.c.e : 0, eVar.ah, eVar.ai, j, eVar.al, eVar.am, eVar.T, SafeDK.getInstance().e(), eVar.w(), eVar.M, eVar.N, eVar.P, eVar.Q, b(eVar, lVar).toString(), lVar.e, lVar.f, lVar.g, lVar.m, lVar.n, lVar.o, lVar.p, lVar.q, lVar.x, lVar.r);
    }

    protected void a(CreativeInfo creativeInfo, p pVar) {
        String strQ = creativeInfo.Q();
        Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "set CI details - adding as pending, sdk: ", strQ, " matching info: ", pVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        List<p> arrayList = M.get(strQ);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            synchronized (M) {
                M.put(strQ, arrayList);
            }
        }
        if (!CreativeInfoManager.a(strQ, AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false)) {
            for (p pVar2 : arrayList) {
                if (pVar2.a != null && pVar2.a.equals(creativeInfo)) {
                    Logger.d(this.a, "set CI details - CI already exists in pending list, sdk: ", strQ, " matching info: ", pVar);
                    return;
                }
            }
            arrayList.add(pVar);
            creativeInfo.u("apci|ts=" + System.currentTimeMillis() + ";" + pVar.b + "|o=" + pVar.a.aj() + ";" + pVar.a.ak());
            return;
        }
        Logger.d(this.a, "set CI details - NOT adding as pending (config based), sdk: ", strQ, " matching info: ", pVar);
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(p pVar) {
        Set<d> setKeySet;
        try {
            Logger.printFullVerboseLog(this.a, "set CI details started. matchingInfo = ", pVar.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            CreativeInfo creativeInfo = pVar.a;
            if (creativeInfo != null) {
                Logger.d(this.a, "set CI details - CI exists in matchingInfo, sdk = ", creativeInfo.Q());
                creativeInfo.g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.c()));
                synchronized (L) {
                    setKeySet = L.keySet();
                    Logger.d(this.a, "set CI details - starting to iterate over current activity banners: ", L.keySet());
                }
                if (!setKeySet.isEmpty()) {
                    for (d dVar : setKeySet) {
                        e eVar = L.get(dVar);
                        if (a(creativeInfo, eVar)) {
                            Logger.d(this.a, "set CI details - matched by webView/eventID, CI: ", creativeInfo);
                            if (creativeInfo.n() == null) {
                                Logger.d(this.a, "set CI details - updated creative info eventId to ", dVar.c, ", banner key = ", dVar);
                                creativeInfo.h(dVar.c);
                                creativeInfo.f(true);
                            }
                            if (creativeInfo.I() == null) {
                                BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(eVar.A);
                                Logger.d(this.a, "set CI details - set ad format: ", adFormatTypeA);
                                creativeInfo.a(adFormatTypeA);
                            }
                            if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false)) {
                                Logger.d(this.a, "set CI details - SDK_USES_PLACEMENT_ID_ARRAY config item is true");
                                if (!creativeInfo.F().equals(dVar.b)) {
                                    Logger.d(this.a, "set CI details - updated creative info placementId to ", dVar.b, ", banner key = ", dVar);
                                    creativeInfo.j(dVar.b);
                                }
                            }
                            if (a(dVar.a, dVar.e, pVar)) {
                                return true;
                            }
                            if (creativeInfo.B()) {
                                Logger.d(this.a, "set CI details - unreal match and event id set happened, setting ci event id back to null");
                                creativeInfo.f(false);
                                creativeInfo.h((String) null);
                            }
                        }
                    }
                }
                a(creativeInfo, pVar);
                return true;
            }
        } catch (Throwable th) {
            Logger.e(this.a, "set CI details exception: ", th.getMessage(), th);
        }
        return false;
    }

    public void a(p pVar, d dVar) {
        try {
            Logger.printFullVerboseLog(this.a, "set CI details started. matchingInfo = ", pVar.toString(), ", bannerKey = ", dVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            CreativeInfo creativeInfo = pVar.a;
            if (creativeInfo != null) {
                Logger.d(this.a, "set CI details - CI exists in matchingInfo, sdk = ", creativeInfo.Q());
                creativeInfo.g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.c()));
                e eVar = L.get(dVar);
                if (a(creativeInfo, eVar)) {
                    Logger.d(this.a, "set CI details - matched by webView/eventID, CI: ", creativeInfo);
                    if (creativeInfo.n() == null) {
                        Logger.d(this.a, "set CI details - updated creative info eventId to ", dVar.c, ", banner key = ", dVar);
                        creativeInfo.h(dVar.c);
                        creativeInfo.f(true);
                    }
                    if (creativeInfo.I() == null) {
                        BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(eVar.A);
                        Logger.d(this.a, "set CI details - set ad format: ", adFormatTypeA);
                        creativeInfo.a(adFormatTypeA);
                    }
                    if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false)) {
                        Logger.d(this.a, "set CI details - SDK_USES_PLACEMENT_ID_ARRAY config item is true");
                        if (!creativeInfo.F().equals(dVar.b)) {
                            Logger.d(this.a, "set CI details - updated creative info placementId to ", dVar.b, ", banner key = ", dVar);
                            creativeInfo.j(dVar.b);
                        }
                    }
                    if (a(dVar.a, dVar.e, pVar)) {
                        return;
                    }
                    if (creativeInfo.B()) {
                        Logger.d(this.a, "set CI details - unreal match and event id set happened, setting ci event id back to null");
                        creativeInfo.f(false);
                        creativeInfo.h((String) null);
                    }
                }
                a(creativeInfo, pVar);
            }
        } catch (Throwable th) {
            Logger.e(this.a, "set CI details exception: ", th.getMessage(), th);
        }
    }

    private boolean a(CreativeInfo creativeInfo, e eVar) {
        if (eVar == null) {
            Logger.d(this.a, "verify matching - banner info is null");
            return false;
        }
        if (eVar.v == null) {
            Logger.d(this.a, "verify matching - banner info maxSdk is null");
            return false;
        }
        if (creativeInfo == null) {
            Logger.d(this.a, "verify matching - creative info is null");
            return false;
        }
        String strQ = creativeInfo.Q();
        if (!eVar.v.equals(strQ)) {
            Logger.d(this.a, "verify matching  - sdks does not match, ci sdk is: ", strQ, " and banner sdk is: ", eVar.v);
            return false;
        }
        Logger.d(this.a, "verify matching - ci sdk is: ", strQ, ", banner info: ", eVar);
        if (eVar.L != null && creativeInfo.n() != null && !eVar.L.equals(creativeInfo.n())) {
            Logger.d(this.a, "verify matching - incompatible event ID, ci: ", creativeInfo.n(), ", info: ", eVar.L);
            if (!CreativeInfoManager.a(eVar.v, AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false)) {
                return false;
            }
            creativeInfo.u("CiMatchingWithIncompatibleEventId=" + creativeInfo.n());
        }
        return a(creativeInfo.aj(), creativeInfo.ak(), eVar);
    }

    private boolean a(String str, String str2, e eVar) {
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str)) {
            Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "verify matching object skipped, event ID: ", eVar.L, ", object address: ", str2, ", object type: ", str);
            return true;
        }
        if (eVar.x() != null && eVar.x().contains(str2)) {
            Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "verify matching object done, event ID: ", eVar.L, ", object address: ", str2, ", views hierarchy: ", eVar.x());
            return true;
        }
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(eVar.v);
        if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.a(str2, eVar)) {
            Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "verify matching object done, multiple webviews detected for banner. event ID: ", eVar.L, ", object address: ", str2, ", views hierarchy: ", eVar.x());
            return true;
        }
        Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "verify matching object failed, event ID: ", eVar.L, ", object address: ", str2, ", views hierarchy: ", eVar.x());
        return false;
    }

    private boolean a(String str, String str2, p pVar) {
        String strJ;
        e eVar;
        Logger.printFullVerboseLog(this.a, Logger.FeatureTag.CI_MATCHING, "set CI started, adUnitId=", str, " matchingInfo=", pVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (pVar == null) {
            Logger.d(this.a, "set CI - no matching info");
            return false;
        }
        CreativeInfo creativeInfo = pVar.a;
        if (creativeInfo != null) {
            if (creativeInfo.j() == null) {
                strJ = str;
            } else {
                strJ = creativeInfo.j();
            }
            d dVar = new d(strJ, creativeInfo.F(), creativeInfo.n(), creativeInfo.Q(), str2, creativeInfo.K());
            Logger.d(this.a, "set CI - activity key: ", dVar);
            synchronized (L) {
                Iterator<d> it = L.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        eVar = null;
                        break;
                    }
                    d next = it.next();
                    if (dVar.a(next, creativeInfo)) {
                        eVar = L.get(next);
                        break;
                    }
                }
                Logger.printFullVerboseLog(this.a, "set CI - current activity banner: ", eVar);
            }
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(creativeInfo.Q());
            if (adNetworkDiscoveryJ == null) {
                Logger.d(this.a, "set CI - no ad network discovery for sdk: ", creativeInfo.Q());
                return false;
            }
            if (eVar != null) {
                if (!eVar.ae && StatsReporter.b().a(creativeInfo, eVar)) {
                    eVar.ae = true;
                }
                CreativeInfo creativeInfoJ = eVar.j();
                if (creativeInfoJ != null) {
                    Logger.d(this.a, "set CI - previous CI id: ", creativeInfoJ.L());
                    if (creativeInfoJ.L() != null && creativeInfoJ.L().equals(creativeInfo.L())) {
                        adNetworkDiscoveryJ.d(creativeInfoJ);
                        Logger.printFullVerboseLog(this.a, "set CI - already matched, same ad ID. current match: ", creativeInfo.aa(), ", previous match: ", creativeInfoJ.aa());
                    }
                }
                boolean z = creativeInfo.X() != null;
                creativeInfo.a(pVar.b, pVar.c, pVar.d);
                Logger.d(this.a, "set CI - current banner webview address: ", eVar.K, " is CI set earlier: ", Boolean.valueOf(z));
                Logger.d(this.a, "set CI - current banner: ", eVar);
                Logger.d(this.a, "set CI - current debug info: ", creativeInfo.W());
                eVar.a(creativeInfo);
                adNetworkDiscoveryJ.s(creativeInfo.L());
                l lVarI = eVar.i();
                if (!z) {
                    a(lVarI);
                    lVarI.l();
                }
                Logger.d(this.a, "set CI - CI is set for activity banner ", dVar, ". CI : ", creativeInfo);
                if (n(eVar.c()) && lVarI.l && eVar.an != null && !lVarI.k && eVar.an.d != null) {
                    eVar.an.d.cancel(false);
                    eVar.an = null;
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "set CI - canceling running impression handler task (ad is a video ad) ", eVar);
                }
                o(creativeInfo.ak());
                if (eVar.K != null && (eVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP || eVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO)) {
                    Logger.printFullVerboseLog(this.a, "set CI - attach resources to CI, webview address: ", eVar.K, " , ci: ", creativeInfo);
                    com.safedk.android.analytics.brandsafety.creatives.g.a(eVar.v, eVar.K, lVarI);
                }
                b(eVar, creativeInfo);
                a(eVar, false, "setCreativeInfo");
                return true;
            }
            adNetworkDiscoveryJ.d(creativeInfo);
        } else {
            Logger.d(this.a, "set CI - no CI");
        }
        return false;
    }

    private boolean a(c cVar, String str, String str2) {
        if (cVar != null) {
            String strD = com.safedk.android.utils.k.d(str, "clcode");
            Logger.d(this.a, "check ad click URL validity - clcode: ", strD, ", view address: ", str2, ", views hierarchy: ", cVar.x());
            CreativeInfo creativeInfoJ = cVar.j();
            if ((strD != null && creativeInfoJ != null && !creativeInfoJ.L().equals(strD)) || cVar.x() == null || str2 == null || !cVar.x().contains(str2)) {
                Logger.d(this.a, "check ad click URL validity - ad ID or view address does not match. clcode: ", strD, ", view address: ", str2, ", views hierarchy: ", cVar.x());
                return false;
            }
        }
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, String str2, String str3, boolean z, String str4) {
        boolean z2;
        Set<d> setKeySet;
        Logger.printFullVerboseLog(this.a, "set ad click URL started, sdkPackageName: ", str2, ", url: ", str, ", view address: ", str3, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        List<CreativeInfo> listA = a(str2, str3);
        if (listA == null) {
            z2 = false;
        } else {
            z2 = false;
            for (CreativeInfo creativeInfo : listA) {
                Logger.printFullVerboseLog(this.a, "set ad click URL , ci : ", creativeInfo);
                if (!creativeInfo.an() && (z || TextUtils.isEmpty(creativeInfo.M()) || creativeInfo.ap())) {
                    Logger.d(this.a, "set ad click URL check ad click URL validity - view address: ", str3, ", updating click_url in pending CIs list. url = ", str, ", adId = ", creativeInfo.L());
                    creativeInfo.a(str, false);
                    z2 = true;
                }
            }
        }
        if (str != null) {
            synchronized (L) {
                setKeySet = L.keySet();
            }
            if (!setKeySet.isEmpty()) {
                Iterator<d> it = setKeySet.iterator();
                while (it.hasNext()) {
                    e eVar = L.get(it.next());
                    if (eVar != null && eVar.c() != null && SdksMapping.isSameSdkByPackages(eVar.c(), str2) && a(eVar, str, str3)) {
                        if (!eVar.d() && (z || P == null)) {
                            Logger.d(this.a, "set ad click URL - current activity banner is not marked as clicked, setting candidate: ", str);
                            h(str, str3);
                        } else if (eVar.e() == null) {
                            Logger.printFullVerboseLog(this.a, "set ad click URL - no click URL yet, setting click URL: ", str, ", CI: ", eVar.j());
                            if (eVar.c(str)) {
                                a(eVar, false, "setCurrentAdClickURL");
                            }
                        } else {
                            Logger.printFullVerboseLog(this.a, "set ad click URL - click URL already set: ", eVar.e(), ", CI: ", eVar.j());
                        }
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(String str, String str2, String str3) {
    }

    public void p(String str) {
        Set<d> setKeySet;
        Logger.d(this.a, "stop taking screenshots started, address = ", str, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            Iterator<d> it = setKeySet.iterator();
            while (it.hasNext()) {
                e eVar = L.get(it.next());
                Logger.d(this.a, "stop taking screenshots - checking banner info address = ", eVar.K);
                if (eVar.K != null && eVar.K.equals(str)) {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots - address found. setting requestNoSamplingReceived. banner info address = ", eVar.K);
                    eVar.O = true;
                    for (l lVar : eVar.g()) {
                        if (lVar.j() != null && str != null && str.equals(lVar.j().ak())) {
                            c(lVar);
                        }
                    }
                    a(eVar, false, "stopTakingScreenshotsForImpression");
                }
            }
        }
    }

    private void c(l lVar) {
        Logger.d(this.a, "stop taking screenshots impl started , impression = ", lVar);
        a(lVar);
        if (lVar.c != null && lVar.c.b != null) {
            Logger.d(this.a, "stop taking screenshots impl - removing hash and file ", lVar.c.b);
            BrandSafetyUtils.d(lVar.c.b);
            lVar.c.a = null;
        }
    }

    public void q(String str) {
        Set<d> setKeySet;
        Logger.d(this.a, "stop taking screenshots started, sdkPackageName = ", str);
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            Iterator<d> it = setKeySet.iterator();
            while (it.hasNext()) {
                e eVar = L.get(it.next());
                Logger.d(this.a, "stop taking screenshots - checking banner info address = ", eVar.K);
                if (eVar.c() != null && eVar.c().equals(str)) {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots - address found. setting requestNoSamplingReceived. banner info address = ", eVar.K);
                    eVar.O = true;
                    Iterator<l> it2 = eVar.g().iterator();
                    while (it2.hasNext()) {
                        c(it2.next());
                    }
                    a(eVar, false, "stopTakingScreenshotsForImpression");
                }
            }
        }
    }

    private boolean a(int i) {
        boolean zB = BrandSafetyUtils.b(i);
        Logger.d(this.a, "should stop sampling, max uniformed pixels count=", Integer.valueOf(i), ", return value=", Boolean.valueOf(zB));
        return zB;
    }

    @Override // com.safedk.android.internal.a
    public void g() {
        Set<d> setKeySet;
        Logger.d(this.a, "on background started");
        synchronized (L) {
            setKeySet = L.keySet();
        }
        Iterator<d> it = setKeySet.iterator();
        while (it.hasNext()) {
            e eVar = L.get(it.next());
            if (eVar != null && eVar.ab && eVar.p == this.c) {
                eVar.a(m.z, new m.a[0]);
                a(eVar, false, "onBackground");
            }
        }
    }

    @Override // com.safedk.android.internal.a
    public void h() {
        Set<d> setKeySet;
        Logger.d(this.a, "on foreground started");
        synchronized (L) {
            setKeySet = L.keySet();
        }
        Iterator<d> it = setKeySet.iterator();
        while (it.hasNext()) {
            e eVar = L.get(it.next());
            if (eVar != null && eVar.ab && eVar.p == this.c) {
                eVar.a(m.A, new m.a[0]);
                a(eVar, false, "onForeground");
            }
        }
    }

    private void h(String str, String str2) {
        P = new h(System.currentTimeMillis(), str, str2, null);
    }

    public static void a(String str, MaxAdView maxAdView, BrandSafetyUtils.AdType adType) {
        if (str != null && maxAdView != null) {
            String strA = BrandSafetyUtils.a(maxAdView);
            synchronized (R) {
                R.put(strA, adType);
            }
            List<WeakReference<MaxAdView>> arrayList = Q.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                synchronized (Q) {
                    Q.put(str, arrayList);
                }
                Logger.d("BannerFinder", "add Max ad view: added adUnitId: ", str, " to maxAdViews map", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            } else if (arrayList.get(0).get() == maxAdView) {
                return;
            }
            arrayList.add(0, new WeakReference<>(maxAdView));
            Logger.d("BannerFinder", "add Max ad view: ", maxAdView, ", address: ", BrandSafetyUtils.a(maxAdView), ", list size: ", Integer.valueOf(arrayList.size()));
        }
    }

    public static void a(MaxAdView maxAdView) {
        String strA = BrandSafetyUtils.a(maxAdView);
        synchronized (R) {
            R.remove(strA);
        }
        synchronized (Q) {
            Iterator<String> it = Q.keySet().iterator();
            while (it.hasNext()) {
                if (a(it.next(), maxAdView)) {
                    return;
                }
            }
        }
    }

    public static boolean a(String str, MaxAdView maxAdView) {
        List<WeakReference<MaxAdView>> list = Q.get(str);
        if (maxAdView != null && list != null) {
            for (WeakReference<MaxAdView> weakReference : list) {
                if (weakReference != null && maxAdView == weakReference.get()) {
                    weakReference.clear();
                    list.remove(weakReference);
                    Logger.d("BannerFinder", "remove Max ad view: ", maxAdView, ", address: ", BrandSafetyUtils.a(maxAdView), ", list size: ", Integer.valueOf(list.size()), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                    if (list.isEmpty()) {
                        synchronized (Q) {
                            Q.remove(str);
                        }
                        Logger.d("BannerFinder", "remove Max ad view: removing adUnitId: ", str, " from maxAdViews");
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void b(l lVar) {
        a(lVar);
    }

    public class a implements Runnable {
        e a;
        WeakReference<View> b;
        ScheduledFuture<?> d;
        int e;
        int f;
        int c = 0;
        int g = 0;
        boolean h = false;

        public a(e eVar, WeakReference<View> weakReference, int i, d dVar) {
            WeakReference<View> weakReferenceA;
            this.f = 0;
            this.f = 0;
            this.b = weakReference;
            this.a = eVar;
            this.e = i;
            String strA = BrandSafetyUtils.a(weakReference.get());
            if (eVar != null) {
                eVar.av = dVar;
                eVar.K = strA;
                l lVarI = eVar.i();
                String str = BannerFinder.this.a;
                Object[] objArr = new Object[8];
                objArr[0] = "impression handler task, webviewAddress: ";
                objArr[1] = strA;
                objArr[2] = ", impression is: ";
                objArr[3] = lVarI;
                objArr[4] = " CI is: ";
                objArr[5] = lVarI != null ? lVarI.j() : null;
                objArr[6] = ", isOnUiThread = ";
                objArr[7] = Boolean.valueOf(com.safedk.android.utils.n.c());
                Logger.d(str, objArr);
                if (lVarI != null && lVarI.j() != null) {
                    com.safedk.android.analytics.brandsafety.creatives.g.a(eVar.v, strA, lVarI);
                }
            } else {
                Logger.d(BannerFinder.this.a, "impression handler task, currentActivityBanner is null with webview address: ", strA);
            }
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(eVar.c());
            if (adNetworkDiscoveryJ != null && (weakReferenceA = adNetworkDiscoveryJ.a(dVar)) != null && weakReferenceA.get() != null) {
                this.b = weakReferenceA;
                Logger.d(BannerFinder.this.a, "Impression handler task, view to take screenshot updated to: ", this.b.get());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f++;
                Logger.d(BannerFinder.this.a, "impression handler task start, timerIterationCounter: ", Integer.valueOf(this.f), ", impression is: ", this.a);
                if (this.a != null) {
                    this.c++;
                    if (com.safedk.android.utils.n.a((Reference<?>) this.a.ag)) {
                        if (this.c <= this.e && !this.a.ad) {
                            int iE = this.a.E();
                            if (iE > 0 && (this.b.get() instanceof ViewGroup)) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(this.b);
                                com.safedk.android.analytics.brandsafety.b.c((ViewGroup) this.b.get(), arrayList);
                                Logger.d(BannerFinder.this.a, "take screenshot (for screenshots) - views hierarchy : ", arrayList);
                                if (iE < arrayList.size()) {
                                    this.b = (WeakReference) arrayList.get(iE);
                                    Logger.d(BannerFinder.this.a, "take screenshot - get screenshot view, index: ", Integer.valueOf(iE), ", view: ", this.b.get());
                                } else {
                                    this.a.G();
                                    Logger.d(BannerFinder.this.a, "take screenshot - reset screenshot view: ", this.b.get());
                                }
                            }
                            if (this.a.O) {
                                Logger.d(BannerFinder.this.a, "no creative info yet or request no sampling received, current activity banner = ", this.a);
                            } else if (BannerFinder.this.a(this.a, this.f)) {
                                if (com.safedk.android.utils.n.a((Reference<?>) this.b)) {
                                    a(this.a, this.b.get());
                                    if ((this.b.get() instanceof ViewGroup) && CreativeInfoManager.a(this.a.c(), AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false)) {
                                        BannerFinder.this.a((ViewGroup) this.b.get(), this.a);
                                    }
                                } else {
                                    Logger.d(BannerFinder.this.a, "Impression handler task - view is not alive, can't taking screenshot");
                                }
                            }
                            return;
                        }
                        Logger.d(BannerFinder.this.a, "Impression handler task - Going to report banner, eventId=", this.a.L, ", stopTimerAndReport=", Boolean.valueOf(this.a.ad), ", image counter=", Integer.valueOf(this.c), ", max attempts=", Integer.valueOf(this.e), ", isImpressionReported=", Boolean.valueOf(this.a.E));
                        if (!this.a.E) {
                            BannerFinder.this.a(this.a, false, "ImpressionHandlerTask");
                        }
                        BannerFinder.this.a(this.a.av, this.d);
                        return;
                    }
                    String str = BannerFinder.this.a;
                    Object[] objArr = new Object[4];
                    objArr[0] = "Impression handler task - timer task cannot be started: banner activity=";
                    objArr[1] = !com.safedk.android.utils.n.a((Reference<?>) this.a.ag) ? "" : this.a.ag.get().getClass().getName();
                    objArr[2] = ", current activity banner=";
                    objArr[3] = this.a;
                    Logger.d(str, objArr);
                }
            } catch (Throwable th) {
                Logger.e(BannerFinder.this.a, "Impression handler task - exception: ", th);
            }
        }

        private void a(final e eVar, final View view) {
            try {
                if (eVar == null || view == null) {
                    Logger.d(BannerFinder.this.a, "taking screenshot, view=", view, ", currentActivityBanner=", eVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                    return;
                }
                Logger.d(BannerFinder.this.a, "taking screenshot, view=", view, ", event id=", eVar.L, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                eVar.c();
                WeakReference<Activity> weakReference = eVar.ag;
                if (com.safedk.android.utils.n.a((Reference<?>) weakReference)) {
                    weakReference.get().runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.d(BannerFinder.this.a, "taking screenshot, using old method");
                            final Bitmap bitmapA = ScreenshotHelper.a(view, SafeDK.getInstance().aa(), eVar);
                            if (bitmapA == null) {
                                eVar.F();
                                Logger.d(BannerFinder.this.a, "taking screenshot, black screenshot detected index = ", Integer.valueOf(eVar.E()));
                            }
                            BannerFinder.this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    BannerFinder.this.a(eVar, bitmapA, a.this.c);
                                }
                            });
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.e(BannerFinder.this.a, "error while taking screenshot", th);
                Logger.printStackTrace();
                new CrashReporter().caughtException(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void a(e eVar, Bitmap bitmap, int i) {
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        char c;
        if (bitmap == null) {
            return;
        }
        String strC = eVar.c();
        BrandSafetyUtils.a aVarB = BrandSafetyUtils.b(strC, bitmap);
        int iA = aVarB.a();
        BrandSafetyUtils.ScreenshotValidity screenshotValidityB = BrandSafetyUtils.b(strC, aVarB);
        if (screenshotValidityB != BrandSafetyUtils.ScreenshotValidity.VALID) {
            if (screenshotValidityB == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_BLACK || screenshotValidityB == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_VERY_HIGH) {
                eVar.F();
                Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot, black/uniform screenshot detected, index = ", Integer.valueOf(eVar.E()));
                return;
            } else {
                Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot is not valid: ", screenshotValidityB.name(), ", pixel count: ", Integer.valueOf(iA), ", counter = ", Integer.valueOf(i), ", try again...");
                return;
            }
        }
        String strA = BrandSafetyUtils.a(bitmap);
        BrandSafetyUtils.ScreenShotOrientation screenShotOrientationB = BrandSafetyUtils.b(bitmap);
        l lVarI = eVar.i();
        String strA2 = BrandSafetyUtils.a(bitmap, this.c, strA, strC, lVarI.a, screenShotOrientationB);
        if (!d(strA2, strC, strA)) {
            Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - image is not valid : ", strA2);
        }
        Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot file created, counter = ", Integer.valueOf(i), " filename = ", strA2, ", hash = ", strA);
        long jC = BrandSafetyUtils.c(strA2);
        Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - hash ", strA, ", stored file size is ", Long.valueOf(jC), " bytes, counter is ", Integer.valueOf(i), ", uniform pixel count is ", Integer.valueOf(iA), " (", Float.valueOf((iA / 500.0f) * 100.0f), "%)");
        int size = this.C.size();
        if (!d(strA, lVarI.a)) {
            if (size <= SafeDK.getInstance().J()) {
                if (lVarI.c != null && lVarI.c.a != null && !lVarI.c.a.equals(strA)) {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - removing ad file ", lVarI.c.b);
                    BrandSafetyUtils.d(lVarI.c.b);
                }
                lVarI.b(m.t, new m.a("typ", m.X));
                Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - setting data hash = ", strA, ", file name = ", strA2, ", file size = ", Long.valueOf(jC), ", max uniformed pixel count = ", Integer.valueOf(iA), ", image counter = ", Integer.valueOf(i));
                str2 = strA;
                str = "typ";
                c = 0;
                i3 = 1;
                i2 = iA;
                lVarI.c = new k(str2, strA2, jC, iA, i, screenShotOrientationB, false);
                a(eVar, false, "processScreenshot");
                str3 = m.t;
            } else {
                str = "typ";
                str2 = strA;
                str3 = m.t;
                i2 = iA;
                i3 = 1;
                i3 = 1;
                c = 0;
                if (!c(str2, lVarI.a)) {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - No open slot for ", str2, "_", lVarI.a);
                    BrandSafetyUtils.d(strA2);
                } else {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - Image ", str2, "_", lVarI.a, " is already scheduled for upload");
                }
            }
        } else {
            str = "typ";
            str2 = strA;
            str3 = m.t;
            i2 = iA;
            i3 = 1;
            c = 0;
            Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - Not saving file for ", str2, "_", lVarI.a);
            BrandSafetyUtils.d(strA2);
        }
        if (a(i2)) {
            if (!TextUtils.isEmpty(str2)) {
                eVar.e(i3);
                eVar.ad = i3;
            }
            m.a[] aVarArr = new m.a[i3];
            aVarArr[c] = new m.a(str, m.Y);
            lVarI.a(str3, aVarArr);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void a(final Bitmap bitmap, final c cVar) {
        this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.1
            @Override // java.lang.Runnable
            public void run() {
                e eVar = (e) cVar;
                BannerFinder.this.a(eVar, bitmap, eVar.an.c);
            }
        });
    }

    protected boolean a(e eVar, long j) {
        if (eVar == null || com.safedk.android.utils.e.a((c) eVar)) {
            Logger.d(this.a, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", eVar, ", low memory");
            return false;
        }
        if (!SafeDK.getInstance().I()) {
            CreativeInfo creativeInfoJ = eVar.j();
            if (creativeInfoJ == null) {
                Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, no creative info yet");
            } else {
                boolean zA = CreativeInfoManager.a(eVar.v, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                if (creativeInfoJ.an() && !zA) {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, multi ad, sdk: ", eVar.v);
                } else {
                    Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, banner ad");
                    return true;
                }
            }
            return false;
        }
        Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, SafeDK Config item 'AlwaysTakeScreenshot' is true");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(d dVar, Bundle bundle, String str) {
        e eVar = L.get(dVar);
        if (eVar == null || dVar.g == null) {
            return false;
        }
        d dVar2 = S.get(dVar.a);
        if (dVar2 != null && !dVar2.equals(dVar)) {
            Logger.d(this.a, "clear CI from banner info - a new banner has loaded instead, not deleting it");
            return false;
        }
        Logger.d(this.a, "clear CI from banner info started with maxCreativeId: ", str, " and webview address: ", dVar.g, " and adInfoKey: ", dVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        Logger.d(this.a, "clear CI from banner info started with impressions size: ", Integer.valueOf(eVar.g().size()), " banner info: ", eVar);
        List<l> listG = eVar.g();
        for (l lVar : listG) {
            a(lVar);
            if (StatsCollector.c() != null) {
                StatsCollector.c().a(lVar.a);
            }
        }
        listG.clear();
        long j = eVar.aj;
        long j2 = eVar.ak;
        e eVarA = a(eVar.ag.get(), eVar.v, dVar.c, bundle);
        eVarA.ab = true;
        eVarA.ah = true;
        eVarA.aj = j;
        eVarA.ak = j2;
        eVarA.ai = true;
        synchronized (L) {
            L.put(dVar, eVarA);
        }
        Logger.d(this.a, "handle WILL_DISPLAY New activity banner created for ", eVarA.v, ", banner key is ", dVar, ", current activity banners size is ", Integer.valueOf(L.size()));
        dVar.h = null;
        return true;
    }

    private boolean a(String str, WeakReference<MaxAdView> weakReference, d dVar) {
        if (!CreativeInfoManager.a(str, AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false) || dVar.g == null) {
            return false;
        }
        List<WeakReference<View>> listA = a((ViewGroup) weakReference.get());
        List<String> listC = c(listA);
        List<WeakReference<WebView>> listB = b(listA);
        Logger.d(this.a, "find banner impression - webview is: ", dVar.g, " there are ", Integer.valueOf(listB.size()), " webViews and the views addresses list is: ", listC, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (listC.contains(dVar.g) || listB.size() <= 0) {
            return false;
        }
        Logger.d(this.a, "find banner impression - did not find webview address ", dVar.g, " inside the views list, first webview address is: ", BrandSafetyUtils.a((Object) listB.get(0).get()));
        return true;
    }

    protected Boolean a(String str, String str2, d dVar, String str3, List<WeakReference<View>> list, List<String> list2, List<WeakReference<WebView>> list3) {
        int i;
        boolean z;
        int i2;
        List<String> list4 = list2;
        char c = 2;
        int i3 = 1;
        try {
            List<WeakReference<MaxAdView>> list5 = Q.get(dVar.a);
            if (list5 == null) {
                z = true;
            } else {
                try {
                    synchronized (list5) {
                        try {
                            for (WeakReference<MaxAdView> weakReference : list5) {
                                if (weakReference.get() != null) {
                                    String str4 = this.a;
                                    Object[] objArr = new Object[10];
                                    objArr[0] = "find banner impression - sdk: ";
                                    objArr[i3] = str;
                                    objArr[c] = ", ad unit id: ";
                                    objArr[3] = dVar.a;
                                    objArr[4] = ", max ad view: ";
                                    objArr[5] = weakReference.get().toString();
                                    objArr[6] = ", address: ";
                                    objArr[7] = BrandSafetyUtils.a(weakReference.get());
                                    objArr[8] = ", isOnUiThread = ";
                                    objArr[9] = Boolean.valueOf(com.safedk.android.utils.n.c());
                                    Logger.d(str4, objArr);
                                    if (list5.size() > i3 && (!weakReference.get().isShown() || weakReference.get().getWindowVisibility() != 0)) {
                                        String str5 = this.a;
                                        Object[] objArr2 = new Object[i3];
                                        objArr2[0] = "find banner impression - window is not visible, continue to next max ad view";
                                        Logger.d(str5, objArr2);
                                    } else {
                                        b(weakReference.get(), list3);
                                        ArrayList arrayList = new ArrayList();
                                        ArrayList arrayList2 = new ArrayList();
                                        list4.add(BrandSafetyUtils.a(weakReference.get()));
                                        arrayList2.add("h1c1:" + weakReference.get().toString());
                                        String strO = BrandSafetyUtils.o(str3);
                                        dVar.i = a(str, weakReference, dVar);
                                        z = true;
                                        try {
                                            a(weakReference.get(), str, strO, str2, dVar, list, arrayList, list2, arrayList2, 1, false, false);
                                            Logger.printFullVerboseLog(this.a, "find banner impression - views hierarchy: ", arrayList2);
                                            if (!list.isEmpty()) {
                                                Logger.d(this.a, "find banner impression - found views: ", arrayList);
                                                return true;
                                            }
                                            if (TextUtils.isEmpty(strO)) {
                                                i2 = 2;
                                            } else {
                                                i2 = 2;
                                                if (!list2.contains(strO)) {
                                                    list2.clear();
                                                    list.clear();
                                                    return false;
                                                }
                                            }
                                            String str6 = this.a;
                                            Object[] objArr3 = new Object[i2];
                                            objArr3[0] = "find banner impression - no new views found for top view: ";
                                            objArr3[1] = weakReference.get().toString();
                                            Logger.d(str6, objArr3);
                                            return true;
                                        } catch (Throwable th) {
                                            th = th;
                                            i = 2;
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                String str7 = this.a;
                                                Object[] objArr4 = new Object[i];
                                                objArr4[0] = "Failed while scanning the screen for banners";
                                                objArr4[z ? 1 : 0] = th;
                                                Logger.e(str7, objArr4);
                                                new CrashReporter().caughtException(th);
                                                return Boolean.valueOf(z);
                                            }
                                        }
                                    }
                                } else {
                                    Logger.d(this.a, "find banner impression - sdk: ", str, ", ad unit id: ", dVar.a, ", max ad view not valid");
                                    list4 = list4;
                                    i3 = 1;
                                    c = 2;
                                }
                            }
                            z = true;
                        } catch (Throwable th3) {
                            th = th3;
                            i = 2;
                            z = true;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            i = 2;
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.List<java.lang.ref.WeakReference<android.view.View>> r15, final java.util.List<java.lang.ref.WeakReference<android.webkit.WebView>> r16, com.safedk.android.analytics.brandsafety.d r17, long r18) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.a(java.util.List, java.util.List, com.safedk.android.analytics.brandsafety.d, long):void");
    }

    protected void a(ViewGroup viewGroup, String str, String str2, String str3, d dVar, List<WeakReference<View>> list, List<y> list2, List<String> list3, List<String> list4, int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        e eVar;
        e eVar2;
        int i2;
        boolean z5;
        int i3;
        String str4 = str2;
        String str5 = str3;
        d dVar2 = dVar;
        if (viewGroup == null) {
            return;
        }
        int i4 = i + 1;
        boolean z6 = z;
        boolean z7 = z2;
        int i5 = 0;
        while (i5 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i5);
            String strA = BrandSafetyUtils.a(childAt);
            list3.add(strA);
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i4);
            sb.append("c");
            int i6 = i5 + 1;
            sb.append(i6);
            sb.append(":");
            sb.append(childAt);
            list4.add(sb.toString());
            if (TextUtils.isEmpty(str2)) {
                z3 = true;
            } else if (!str4.equals(strA)) {
                z3 = z6;
            } else {
                Logger.d(this.a, "scan for banner views - verified by ad network view address received from Max: ", str4, ", view: ", childAt, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                z3 = true;
            }
            e eVar3 = L.get(dVar2);
            if (!z3) {
                z4 = z7;
                eVar = eVar3;
            } else {
                boolean zA = a(viewGroup, str, dVar2);
                if (!((eVar3 != null && eVar3.j() == null && eVar3.m != null && !eVar3.m.isEmpty()) || !CreativeInfoManager.a(str, AdNetworkConfiguration.AVOID_MATCHING_CI_FROM_BANNER_WEB_VIEW_BEFORE_SCANNING, false))) {
                    z4 = z7;
                    eVar = eVar3;
                } else {
                    boolean zA2 = CreativeInfoManager.a(str, AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, false);
                    z4 = z7;
                    boolean zA3 = CreativeInfoManager.a(str, AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false);
                    eVar = eVar3;
                    boolean zA4 = CreativeInfoManager.a(str, AdNetworkConfiguration.SUPPORTS_NATIVE_BANNERS_USING_BANNER_KEY, false);
                    if (zA2) {
                        if (a(childAt, str, str5, dVar2)) {
                            return;
                        }
                    } else if (zA3) {
                        b(childAt, str, str5, dVar2);
                    } else if (zA) {
                        String strB = BrandSafetyUtils.b(childAt.getClass());
                        if (CreativeInfoManager.a(strB, AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false)) {
                            b(childAt, strB, str5, dVar2);
                        }
                    } else if (zA4) {
                        a(childAt, str, dVar2);
                    }
                }
            }
            if (z3 && (childAt instanceof WebView)) {
                a(childAt, str, list, list2, dVar);
                return;
            }
            if (!z3 || !a(str, childAt)) {
                eVar2 = eVar;
                i2 = i6;
                z5 = z4;
            } else {
                eVar2 = eVar;
                i2 = i6;
                a(childAt, str, list, list2, dVar);
                z5 = true;
            }
            if ((childAt instanceof TextView) && z5) {
                if (eVar2 == null || eVar2.j() == null || eVar2.H()) {
                    i3 = i4;
                } else {
                    TextView textView = (TextView) childAt;
                    eVar2.i().b("text:" + textView.getText().toString());
                    Logger.d(this.a, "scan for banner views - added text ", textView.getText().toString());
                    i3 = i4;
                }
            } else if (!(childAt instanceof ViewGroup)) {
                i3 = i4;
            } else {
                i3 = i4;
                a((ViewGroup) childAt, str, str2, str3, dVar, list, list2, list3, list4, i3, z3, z5);
            }
            str4 = str2;
            str5 = str3;
            dVar2 = dVar;
            z6 = z3;
            i5 = i2;
            z7 = z5;
            i4 = i3;
        }
    }

    protected void b(ViewGroup viewGroup, List<y> list, List<String> list2, int i) {
        if (viewGroup == null) {
            return;
        }
        int i2 = i + 1;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i3);
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i2);
            sb.append("c");
            i3++;
            sb.append(i3);
            sb.append(":");
            sb.append(childAt);
            list2.add(sb.toString());
            if (childAt instanceof WebView) {
                list.add(new y(BrandSafetyUtils.a(childAt), childAt.getClass().getName(), childAt.getWidth(), childAt.getHeight()));
                Logger.d(this.a, "found expanded view: ", childAt, ": width: ", Integer.valueOf(childAt.getWidth()), " height: ", Integer.valueOf(childAt.getHeight()), " sdk: ", childAt.getClass().getName());
            } else if (childAt instanceof ViewGroup) {
                b((ViewGroup) childAt, list, list2, i2);
            }
        }
    }

    protected void a(ViewGroup viewGroup, e eVar) {
        Logger.d(this.a, "collect banner text started. view : ", viewGroup, ", bannerInfo : ", eVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (viewGroup == null) {
            return;
        }
        if (eVar.H()) {
            Logger.d(this.a, "collect banner text - ad is a native ad: ", viewGroup, ", child count is: ", Integer.valueOf(viewGroup.getChildCount()));
            return;
        }
        Logger.d(this.a, "collect banner text - view is: ", viewGroup, ", child count is: ", Integer.valueOf(viewGroup.getChildCount()));
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.d(this.a, "collect banner text - child view ", Integer.valueOf(i), " is: ", childAt);
            if (childAt instanceof TextView) {
                Logger.d(this.a, "collect banner text - text box found. view ", childAt);
                if (eVar != null && eVar.j() != null) {
                    TextView textView = (TextView) childAt;
                    eVar.i().b("text:" + textView.getText().toString());
                    Logger.d(this.a, "collect banner text - added text ", textView.getText().toString());
                }
            } else if (childAt instanceof ViewGroup) {
                a((ViewGroup) childAt, eVar);
            }
        }
    }

    protected void a(View view, String str, List<WeakReference<View>> list, List<y> list2, d dVar) {
        String strA = BrandSafetyUtils.a(view);
        Logger.d(this.a, "handle ad view - view is an instance of ", view.getClass().getName(), " : ", strA, ", class : ", view.getClass().getCanonicalName(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(view.getClass().getName());
        e eVar = L.get(dVar);
        Logger.d(this.a, "handle ad view - sdk of view: ", sdkPackageByClass, ", sdk: ", str, " and event id: ", dVar.c);
        boolean z = eVar != null && eVar.T;
        if ((c(view) || z || sdkPackageByClass == null || sdkPackageByClass.equals(str)) && !t(strA)) {
            list2.add(new y(strA, view.getClass().getName(), view.getWidth(), view.getHeight()));
            list.add(new WeakReference<>(view));
            Logger.d(this.a, "found view: ", view, ": width: ", Integer.valueOf(view.getWidth()), " height: ", Integer.valueOf(view.getHeight()), " sdk: ", view.getClass().getName());
        }
        Logger.d(this.a, "view is not a valid instance of web view, or web view already matched, view: ", view);
    }

    public static boolean c(View view) {
        return view != null && view.getClass().getName().equals(com.safedk.android.analytics.brandsafety.creatives.discoveries.d.r);
    }

    private boolean a(View view, String str, String str2, d dVar) {
        e eVar;
        String strA;
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
        if (adNetworkDiscoveryJ != null && (eVar = L.get(dVar)) != null && eVar.j() == null && eVar.m != null && (strA = adNetworkDiscoveryJ.a(view, dVar.f)) != null) {
            char c = 3;
            if (CreativeInfoManager.a(str, AdNetworkConfiguration.AD_ID_EXTRACTED_FROM_BANNER_WEB_VIEW_IS_MAX_CREATIVE_ID, false) && str2 != null && !str2.equals(strA)) {
                Logger.d(this.a, "extract ad ID from view - value extracted (", strA, ") from widget is not equal to creative ID (", str2, ")");
                return true;
            }
            Logger.d(this.a, "extract ad ID from view - attempting to locate ci by ad ID value ", strA, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            CreativeInfo creativeInfoA = adNetworkDiscoveryJ.a((Object) strA);
            if (creativeInfoA != null) {
                List<CreativeInfo> listT = adNetworkDiscoveryJ.t(creativeInfoA.L());
                Logger.d(this.a, Logger.FeatureTag.CI_MATCHING, "extract ad ID from view - found CI for adId ", strA, ", size : ", Integer.valueOf(listT.size()), " : ", listT);
                for (CreativeInfo creativeInfo : listT) {
                    creativeInfo.a((Object) view);
                    creativeInfo.h(dVar.c);
                    creativeInfo.j(dVar.b);
                    b(creativeInfo, eVar);
                    String str3 = this.a;
                    Object[] objArr = new Object[6];
                    objArr[0] = "extract ad ID from view - ci placementId set to ";
                    objArr[1] = dVar.b;
                    objArr[2] = ", event ID : ";
                    objArr[c] = dVar.c;
                    objArr[4] = " , ad type  = ";
                    objArr[5] = creativeInfoA.K();
                    Logger.d(str3, objArr);
                    a(new p(creativeInfo, CreativeInfo.n, creativeInfoA.Y(), BrandSafetyUtils.a(view)));
                    c = 3;
                }
            } else {
                Logger.d(this.a, "extract ad ID from view - CI not found, adId = ", strA);
            }
        }
        return false;
    }

    private void b(final View view, final String str, final String str2, final d dVar) {
        final e eVar = L.get(dVar);
        final boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false);
        final String strA = BrandSafetyUtils.a(view);
        d dVar2 = S.get(dVar.a);
        final boolean z = dVar.i && !dVar.g.equals(strA) && (dVar2 == null || dVar2.equals(dVar));
        Logger.d(this.a, "try to match using reflection, sdk:", str, ", view: ", view, ", isWebviewChange: ", Boolean.valueOf(z), ", info: ", eVar);
        if (eVar != null) {
            if (eVar.k().isEmpty() || z) {
                this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.3
                    /* JADX WARN: Removed duplicated region for block: B:42:0x01a7  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x01d1  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x01d4 A[Catch: all -> 0x02cd, TryCatch #0 {all -> 0x02cd, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0016, B:9:0x001a, B:11:0x0020, B:13:0x002f, B:15:0x0037, B:17:0x004b, B:20:0x0053, B:21:0x00c6, B:23:0x00cc, B:25:0x00f6, B:26:0x00fd, B:28:0x013f, B:30:0x0149, B:33:0x0162, B:35:0x0169, B:37:0x016f, B:40:0x018e, B:43:0x01a9, B:45:0x01c2, B:48:0x01d4, B:50:0x01da, B:52:0x01f7, B:54:0x0210, B:56:0x0229, B:58:0x023d, B:60:0x0265, B:67:0x0294, B:62:0x026f, B:66:0x0292, B:65:0x0278, B:68:0x02a6), top: B:74:0x0006 }] */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x01f7 A[Catch: all -> 0x02cd, TryCatch #0 {all -> 0x02cd, blocks: (B:3:0x0006, B:5:0x000a, B:7:0x0016, B:9:0x001a, B:11:0x0020, B:13:0x002f, B:15:0x0037, B:17:0x004b, B:20:0x0053, B:21:0x00c6, B:23:0x00cc, B:25:0x00f6, B:26:0x00fd, B:28:0x013f, B:30:0x0149, B:33:0x0162, B:35:0x0169, B:37:0x016f, B:40:0x018e, B:43:0x01a9, B:45:0x01c2, B:48:0x01d4, B:50:0x01da, B:52:0x01f7, B:54:0x0210, B:56:0x0229, B:58:0x023d, B:60:0x0265, B:67:0x0294, B:62:0x026f, B:66:0x0292, B:65:0x0278, B:68:0x02a6), top: B:74:0x0006 }] */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0229 A[SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            Method dump skipped, instruction units count: 740
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.AnonymousClass3.run():void");
                    }
                });
            }
        }
    }

    private void a(final View view, final String str, final d dVar) {
        e eVar = L.get(dVar);
        if (eVar != null && eVar.k().isEmpty() && a(str, view) && eVar.H()) {
            Logger.printFullVerboseLog(this.a, "extract ad ID from view - info :", eVar, ", ci : ", eVar.k());
            Logger.d(this.a, "extract ad ID from view - attempting to find CI by adInfoKey ", dVar);
            this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
                    if (adNetworkDiscoveryJ != null) {
                        CreativeInfo creativeInfoA = adNetworkDiscoveryJ.a((Object) (dVar.b + "_" + dVar.c + "_" + dVar.d));
                        if (creativeInfoA != null) {
                            Logger.d(BannerFinder.this.a, Logger.FeatureTag.CI_MATCHING, "extract ad ID from view - find CI by key found, adInfoKey : ", dVar, ", creativeInfo : ", creativeInfoA, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                            creativeInfoA.a((Object) view);
                            creativeInfoA.a(BannerFinder.this.c);
                            creativeInfoA.h(dVar.c);
                            creativeInfoA.j(dVar.b);
                            if (creativeInfoA.L() == null) {
                                creativeInfoA.r(creativeInfoA.N());
                            }
                            Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect ci placement ID set to ", dVar.b, ", event ID : ", dVar.c);
                            BannerFinder.this.a(new p(creativeInfoA, CreativeInfo.n));
                            return;
                        }
                        Logger.d(BannerFinder.this.a, "extract ad ID from view - reflect CI not found");
                    }
                }
            });
        }
    }

    private void b(CreativeInfo creativeInfo, e eVar) {
        BrandSafetyEvent.AdFormatType adFormatType;
        Logger.d(this.a, "update ad format : started, sdk = ", creativeInfo.Q(), ", initial ad type = ", creativeInfo.I(), " , bannerInfo = ", eVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.SET_AD_FORMAT_FROM_APPLOVIN_BUNDLE, false)) {
            if (eVar.I()) {
                adFormatType = BrandSafetyEvent.AdFormatType.MREC;
            } else {
                adFormatType = BrandSafetyEvent.AdFormatType.BANNER;
            }
            creativeInfo.a(adFormatType);
            Logger.d(this.a, "update ad type. ad type set to ", adFormatType);
        }
    }

    private boolean a(ViewGroup viewGroup, String str, d dVar) {
        e eVar;
        String strA = BrandSafetyUtils.a((Class) viewGroup.getClass());
        if (!TextUtils.isEmpty(strA) && !strA.equals(str) && strA.equals(com.safedk.android.utils.h.h) && (eVar = L.get(dVar)) != null) {
            eVar.T = true;
            return true;
        }
        return false;
    }

    private String a(View view, String str) {
        String strA = BrandSafetyUtils.a((Class) view.getClass());
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        if (TextUtils.isEmpty(str)) {
            return view.getClass().getName();
        }
        return str;
    }

    public void c(final Activity activity) {
        if (com.safedk.android.utils.n.c()) {
            this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.5
                @Override // java.lang.Runnable
                public void run() {
                    BannerFinder.this.d(activity);
                }
            });
        } else {
            d(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Activity activity) {
        e eVar;
        Logger.d(this.a, Logger.FeatureTag.REDIRECTS, "start monitoring of redirect/expand, activity: ", activity, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        c cVarA = BrandSafetyUtils.a(activity);
        if ((cVarA instanceof e) && (eVar = (e) cVarA) != null) {
            eVar.ap = activity.toString();
            l lVarI = eVar.i();
            if (lVarI != null && lVarI.e != null) {
                lVarI.e.a("redirectActivityName=" + eVar.ap);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void e(String str) {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.V && eVar.ap != null && eVar.ap.equals(str)) {
                    a(eVar, false, "onActivityDestroyed");
                    return;
                }
            }
        }
    }

    public void a(String str, String str2, String str3, d dVar, Bundle bundle) {
        e eVarA;
        Activity activityA = a(bundle);
        if (this.O.contains(dVar.c)) {
            Logger.d(this.a, "handle REVENUE_EVENT - impression with id ", dVar.c, " has already been reported, ignoring. ");
            return;
        }
        if (f(str, str2)) {
            synchronized (L) {
                eVarA = L.get(dVar);
                if (eVarA == null) {
                    eVarA = a(activityA, str2, dVar.c, bundle);
                    L.put(dVar, eVarA);
                    Logger.d(this.a, "New activity banner created for ", str2, ", banner key is ", dVar, ", current activity banners size is ", Integer.valueOf(L.size()), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                } else {
                    if (eVarA.A == null) {
                        eVarA.A = bundle;
                    }
                    if (eVarA.B == null || eVarA.C == null) {
                        eVarA.a(a(activityA));
                    }
                }
            }
            if (eVarA != null) {
                if (bundle.getString("revenue_event") != null) {
                    eVarA.P = bundle.getString("revenue_event");
                } else {
                    eVarA.P = "unknown";
                }
                eVarA.M = str3;
                a(eVarA, false, "handleRevenueEvent");
                Logger.d(this.a, "Revenue event set to ", bundle.getString("revenue_event"), " for eventId ", dVar.c);
                eVarA.ab = true;
            }
        } else {
            this.d++;
        }
        a(str2, str3, dVar, bundle);
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean b(String str, String str2, String str3) {
        Set<d> setKeySet;
        l lVarI;
        String strD = BrandSafetyUtils.d();
        synchronized (L) {
            setKeySet = L.keySet();
        }
        Iterator<d> it = setKeySet.iterator();
        while (it.hasNext()) {
            e eVar = L.get(it.next());
            if (eVar != null && str2 != null && str2.equals(eVar.K) && (lVarI = eVar.i()) != null && lVarI.e != null && str3 != null && (str3.equals(lVarI.e.m) || str3.equals(strD))) {
                Logger.d(this.a, "redirect url was loaded to the ad web view: ", str2, " url: ", str3, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                lVarI.j().a(true);
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, String str2, boolean z, String str3) {
        return false;
    }

    public static String r(String str) {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.m != null && eVar.m.contains(str)) {
                    return eVar.v;
                }
            }
            return null;
        }
    }

    public void g(String str, String str2) {
        Set<d> setKeySet;
        CreativeInfo creativeInfoJ;
        a aVar;
        AdNetworkDiscovery adNetworkDiscoveryJ;
        WeakReference<View> weakReferenceA;
        Logger.d(this.a, "set on video completed event has been triggered - started for sdk= ", str, ",   adId= ", str2);
        synchronized (L) {
            setKeySet = L.keySet();
        }
        for (d dVar : setKeySet) {
            e eVar = L.get(dVar);
            if (eVar != null && (creativeInfoJ = eVar.j()) != null && !TextUtils.isEmpty(creativeInfoJ.L()) && creativeInfoJ.L().equals(str2)) {
                Logger.d(this.a, "set on video completed event has been triggered - found ci= ", creativeInfoJ.aa());
                eVar.i().k = true;
                eVar.A();
                a aVar2 = eVar.an;
                if (aVar2 == null && (adNetworkDiscoveryJ = CreativeInfoManager.j(str)) != null && (weakReferenceA = adNetworkDiscoveryJ.a(dVar)) != null && weakReferenceA.get() != null) {
                    a aVar3 = new a(eVar, weakReferenceA, this.e, dVar);
                    eVar.an = aVar3;
                    Logger.d(this.a, "set on video completed event has been triggered - new task created= ", aVar3);
                    aVar = aVar3;
                } else {
                    aVar = aVar2;
                }
                if (aVar != null) {
                    if (eVar.an.d != null) {
                        Logger.d(this.a, Logger.FeatureTag.AD_CAPTURE, "on video completed - cancelling existing taskFuture ", eVar.an.d);
                        eVar.an.d.cancel(false);
                        eVar.an.d = null;
                    }
                    eVar.an.d = this.E.scheduleWithFixedDelay(aVar, 500L, SafeDK.getInstance().Z() * 1000, TimeUnit.MILLISECONDS);
                } else {
                    Logger.d(this.a, "set on video completed event has been triggered - impression handler is null, could not start future task.");
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void b() {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.ab) {
                    Logger.d(this.a, "report fullscreen ad detected, stop taking screenshots, event ID: ", eVar.w(), ", type: ", eVar.p.name());
                    eVar.O = true;
                    eVar.a(m.D, new m.a[0]);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void c() {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar.ab) {
                    eVar.a(m.E, new m.a[0]);
                }
            }
        }
    }

    public int j() {
        int i;
        synchronized (L) {
            Iterator<e> it = L.values().iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().ab) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean a(e eVar, List<String> list, d dVar) {
        boolean z;
        boolean z2;
        String strAk;
        String strAj;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (eVar.K != null && !list.contains(eVar.K)) {
                        Logger.d(this.a, "web view scanner - ad info view address not found in views hierarchy: ", eVar.K, " adUnitId: ", dVar.a, " no res propagation");
                        z = false;
                    } else {
                        z = true;
                    }
                    CreativeInfo creativeInfoJ = eVar.j();
                    if (creativeInfoJ == null || (strAj = creativeInfoJ.aj()) == null || !WebView.class.isAssignableFrom(Class.forName(strAj))) {
                        z2 = true;
                        strAk = null;
                    } else {
                        strAk = creativeInfoJ.ak();
                        if (strAk != null && !list.contains(strAk)) {
                            Logger.d(this.a, "web view scanner - matching object address not found in views hierarchy: ", strAk, " adUnitId: ", dVar.a, " no res propagation");
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    }
                    if (!z || !z2) {
                        Logger.d(this.a, "web view scanner - not all ad views are found in hierarchy - no propagation, adUnitId: ", dVar.a, "viewAddress: ", eVar.K, " matchingObjectAddress: ", strAk);
                        return false;
                    }
                    Logger.d(this.a, "web view scanner - found adInfo view in hierarchy. adUnitId: ", dVar.a, " viewAddress: ", eVar.K, " matchingObjectAddress: ", strAk);
                    return true;
                }
            } catch (Exception e) {
                Logger.e(this.a, "caught exception", e.getMessage());
                return false;
            }
        }
        Logger.d(this.a, "web view scanner - no views in hierarchy for info view: ", eVar.K, " adUnitId: ", dVar.a, " no res propagation");
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean f(String str) {
        synchronized (L) {
            for (e eVar : L.values()) {
                if (eVar != null && eVar.ab && eVar.c() != null && eVar.c().equals(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    public boolean s(String str) {
        Set<d> setKeySet;
        e eVar;
        if (str == null) {
            return false;
        }
        Logger.d(this.a, "bannerInfoExists started, creativeId = ", str);
        synchronized (L) {
            setKeySet = L.keySet();
        }
        if (!setKeySet.isEmpty()) {
            for (d dVar : setKeySet) {
                if (dVar != null && (eVar = L.get(dVar)) != null && eVar.z() != null && eVar.z().equals(str)) {
                    Logger.d(this.a, "bannerInfoExists banner info exists : ", eVar);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void a(c cVar, String str, boolean z) {
        if (cVar instanceof e) {
            a((e) cVar, z, str);
        }
    }

    public static void a(n nVar) {
        try {
            if (SafeDK.getInstance().Q()) {
                synchronized (L) {
                    for (e eVar : L.values()) {
                        if (eVar != null && eVar.ab && eVar.c() != null && eVar.c().equals(com.safedk.android.utils.h.o)) {
                            eVar.d("MUR:" + System.currentTimeMillis() + "|" + nVar);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.d("BannerFinder", "handleMintegralIntentReport exception", e);
        }
    }

    public static void a(RedirectDetails redirectDetails) {
        try {
            if (SafeDK.getInstance().Q()) {
                synchronized (L) {
                    for (e eVar : L.values()) {
                        if (eVar != null && eVar.ab && eVar.m != null && eVar.m.contains(redirectDetails.f)) {
                            eVar.d("MUR:" + System.currentTimeMillis() + "|" + redirectDetails);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.d("BannerFinder", "handleMintegralRedirectReport exception", e);
        }
    }

    public static void a(w wVar) {
        try {
            if (SafeDK.getInstance().Q()) {
                synchronized (L) {
                    for (e eVar : L.values()) {
                        if (eVar != null && eVar.ab && eVar.m != null && eVar.m.contains(wVar.c)) {
                            eVar.d("MUR:" + System.currentTimeMillis() + "|" + wVar);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.d("BannerFinder", "handleMintegralTouchReport exception", e);
        }
    }

    public static void a(String str, StackTraceElement[] stackTraceElementArr) {
        try {
            if (SafeDK.getInstance().Q()) {
                synchronized (L) {
                    for (e eVar : L.values()) {
                        if (eVar != null && eVar.ab && eVar.m != null && eVar.m.contains(str)) {
                            eVar.d("MUR:" + System.currentTimeMillis() + "|" + Arrays.asList(stackTraceElementArr));
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.d("BannerFinder", "handleMintegralCallStackTrace exception", e);
        }
    }

    public static void a(String str, List<String> list) {
        try {
            if (SafeDK.getInstance().Q()) {
                synchronized (L) {
                    for (e eVar : L.values()) {
                        if (eVar != null && eVar.ab && eVar.m != null && eVar.m.contains(str)) {
                            eVar.d("MUR:byAddr:" + System.currentTimeMillis() + "|" + list);
                            return;
                        }
                    }
                    for (e eVar2 : L.values()) {
                        if (eVar2 != null && eVar2.ab && eVar2.c() != null && eVar2.c().equals(com.safedk.android.utils.h.o)) {
                            eVar2.d("MUR:bySdk:" + System.currentTimeMillis() + "|" + list);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.d("BannerFinder", "handleMintegralReflectionCall exception", e);
        }
    }
}
