package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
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
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class InterstitialFinder extends com.safedk.android.analytics.brandsafety.b {
    private static final String J = "InterstitialFinder";
    private static final long K = 500;
    private static final long L = 1000;
    private static final int M = 2;
    private static final int N = 3;
    public final InterstitialInfoCollection I;
    private final Map<String, List<p>> O;
    private final FullScreenActivitiesCollection P;
    private boolean Q;
    private String R;
    private final Object S;
    private final Set<String> T;

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean f(String str) {
        List<o> listA = this.I.a(str);
        return listA != null && listA.size() > 0;
    }

    public InterstitialFinder() {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, Arrays.asList(BrandSafetyUtils.j, BrandSafetyUtils.k, BrandSafetyUtils.l), J, 120);
        this.I = new InterstitialInfoCollection();
        this.O = new HashMap();
        this.P = new FullScreenActivitiesCollection();
        this.Q = false;
        this.S = new Object();
        this.T = new HashSet(Arrays.asList(CreativeInfo.j, CreativeInfo.i));
        this.H = new HashMap();
    }

    @Override // com.safedk.android.analytics.brandsafety.b
    protected c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new o(str, str2, str3, screenShotOrientation, str4, str5);
    }

    public void m(String str) {
        for (o oVar : this.I.a(str)) {
            CreativeInfo creativeInfoJ = oVar.j();
            if (creativeInfoJ != null) {
                if (creativeInfoJ.x()) {
                    Logger.d(J, "set on endcard displayed - setting ci endcard detected. ci= ", creativeInfoJ.aa());
                    oVar.i().s = true;
                    oVar.at = true;
                } else if (creativeInfoJ.H() != null || oVar.i().l) {
                    Logger.d(J, "set on endcard displayed - ci is video ad, setting video complete. ci= ", creativeInfoJ.aa());
                    oVar.i().s = true;
                    a(oVar, true, "endcard");
                }
            }
        }
    }

    public void n(String str) {
        for (o oVar : this.I.a(str)) {
            if (oVar.i() != null && oVar.i().c()) {
                oVar.i().t = true;
            }
        }
    }

    public void o(String str) {
        for (o oVar : this.I.a(str)) {
            if (oVar.i() != null && oVar.i().d()) {
                oVar.i().u = true;
                a((c) oVar);
            }
        }
    }

    public void f(String str, String str2) {
        List<o> listA;
        Logger.d(J, "on video completed - sdk = ", str, ", originatedBy = ", str2);
        if (str != null && (listA = this.I.a(str)) != null && !listA.isEmpty()) {
            Iterator<o> it = listA.iterator();
            if (it.hasNext()) {
                o next = it.next();
                Logger.d(J, "on video completed - sdk = ", str, ", found interstitialInfo by sdkPackage : ", next);
                a(next, true, str2);
                return;
            }
        }
        ArrayList<o> arrayList = new ArrayList();
        synchronized (this.I) {
            for (o oVar : this.I.values()) {
                if (oVar != null && oVar.v.equals(str)) {
                    arrayList.add(oVar);
                }
            }
        }
        for (o oVar2 : arrayList) {
            Logger.d(J, "on video completed - sdk = ", str, ", found interstitialInfo by eventId : ", oVar2);
            a(oVar2, true, str2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, String str2, boolean z, String str3) {
        o oVarA;
        Logger.d(J, "on video completed triggered started - for view address  : ", str2, ", sdkPackageName : ", str, ", completed: ", Boolean.valueOf(z));
        if (str2 != null && (oVarA = this.I.a(str2, !z)) != null) {
            a(oVarA, z, str3);
            l lVarI = oVarA.i();
            if (lVarI != null) {
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "on interstitial video event triggered - setting impression as video ad.");
                lVarI.l = true;
            }
            return true;
        }
        for (o oVar : this.I.a(str)) {
            Logger.d(J, "on video completed triggered - sdkPackageName : ", str, ", view address: ", str2, ", completed: ", Boolean.valueOf(z));
            a(oVar, z, str3);
        }
        return !r6.isEmpty();
    }

    private void a(o oVar, boolean z, String str) {
        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "set on video completed started, eventId: ", oVar.L, ", completed = ", Boolean.valueOf(z));
        synchronized (oVar.au) {
            l lVarI = oVar.i();
            if (lVarI != null) {
                if (!lVarI.k && z) {
                    if (lVarI.l) {
                        a((c) oVar);
                    } else {
                        lVarI.l = true;
                    }
                    Logger.d(J, "set on video completed started, onVideoCompletedEventHasBeenTriggered set to true ");
                    oVar.e(str);
                } else if (!z) {
                    a((c) oVar);
                    if (!lVarI.l || lVarI.k) {
                        oVar.b(m.o, new m.a(m.P, str));
                    }
                    if (!lVarI.l) {
                        lVarI.l = true;
                        Logger.d(J, "set on video completed - impression is set to be a video impression");
                    }
                    Logger.d(J, "set on video completed - eovEventTriggered set to false");
                    lVarI.k = false;
                    oVar.ab = false;
                    oVar.an = false;
                }
            }
        }
    }

    public void a(String str, String str2, boolean z) {
        if (str2 != null && this.I.a(str2, false) != null) {
            a(this.I.a(str2, false), z);
            return;
        }
        List<o> listA = this.I.a(str);
        if (listA != null) {
            Iterator<o> it = listA.iterator();
            while (it.hasNext()) {
                a(it.next(), z);
            }
        }
    }

    public void a(o oVar, boolean z) {
        if (oVar == null || oVar.af) {
            Logger.d(J, "stop taking screenshots for impression. info is null or already handled");
            return;
        }
        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots for impression. starting. address = ", oVar.K);
        if (z || this.Q) {
            oVar.af = true;
            a(oVar.i());
            Logger.d(J, "stop taking screenshots for impression. attempting to clear image hash and files");
            k kVarM = oVar.m();
            if (kVarM != null && kVarM.b != null) {
                a(oVar, kVarM);
            } else {
                Logger.d(J, "stop taking screenshots for impression. no active ci or no image taken.");
            }
            c(oVar, "stopTakingScreenshotsForImpression");
            return;
        }
        Logger.d(J, "stop taking screenshots for impression. no max ad is active. ignoring");
    }

    private void a(o oVar, k kVar) {
        Logger.d(J, "remove file and report event, file: ", kVar.b);
        BrandSafetyUtils.d(kVar.b);
        kVar.a = null;
        kVar.b = null;
        BrandSafetyUtils.d(oVar.b());
        kVar.c = 0L;
        oVar.s = null;
        kVar.d = 0;
        c(oVar, "removeFileAndReportEvent");
    }

    private void a(o oVar, String str, ViewGroup viewGroup, List<WeakReference<WebView>> list, List<String> list2, List<String> list3, int i) {
        String str2;
        int i2;
        char c;
        String str3;
        String strA;
        CreativeInfo creativeInfoA;
        char c2 = 1;
        int i3 = i + 1;
        char c3 = 0;
        int i4 = 0;
        while (i4 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i4);
            list2.add(BrandSafetyUtils.a(childAt));
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i3);
            sb.append("c");
            int i5 = i4 + 1;
            sb.append(i5);
            sb.append(":");
            sb.append(childAt);
            list3.add(sb.toString());
            if (childAt instanceof WebView) {
                list.add(new WeakReference<>((WebView) childAt));
                Object[] objArr = new Object[4];
                objArr[c3] = "find WebViews in view group - found view: ";
                objArr[c2] = childAt;
                objArr[2] = " , parent: ";
                objArr[3] = childAt.getParent() != null ? childAt.getParent().toString() : AbstractJsonLexerKt.NULL;
                Logger.d(J, objArr);
                str2 = J;
                i2 = i5;
                c = 4;
            } else if (!(childAt instanceof ViewGroup)) {
                str2 = J;
                i2 = i5;
                c = 4;
            } else {
                str2 = J;
                c = 4;
                i2 = i5;
                a(oVar, str, (ViewGroup) childAt, list, list2, list3, i3);
            }
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
            if (adNetworkDiscoveryJ != null) {
                if (!a(str, childAt) || oVar.m == null || oVar.j() != null || (strA = adNetworkDiscoveryJ.a(childAt, BrandSafetyUtils.AdType.INTERSTITIAL)) == null || (creativeInfoA = adNetworkDiscoveryJ.a((Object) strA)) == null) {
                    str3 = str2;
                } else {
                    List<CreativeInfo> listT = adNetworkDiscoveryJ.t(creativeInfoA.L());
                    Logger.FeatureTag featureTag = Logger.FeatureTag.CI_MATCHING;
                    Object[] objArr2 = new Object[6];
                    objArr2[c3] = "find WebViews in view group - found CI for adId ";
                    objArr2[c2] = strA;
                    int i6 = 2;
                    objArr2[2] = ", size : ";
                    objArr2[3] = Integer.valueOf(listT.size());
                    objArr2[c] = " : ";
                    objArr2[5] = listT;
                    str3 = str2;
                    Logger.d(str3, featureTag, objArr2);
                    for (CreativeInfo creativeInfo : listT) {
                        creativeInfo.a((Object) childAt);
                        if (oVar.A != null) {
                            BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(oVar.A);
                            Object[] objArr3 = new Object[i6];
                            objArr3[c3] = "find WebViews in view group - setting ad format type to ";
                            objArr3[1] = adFormatTypeA;
                            Logger.d(str3, objArr3);
                            creativeInfo.a(adFormatTypeA);
                            oVar.d("ad_type_upd(fndWVUndrVGroup):" + adFormatTypeA);
                        }
                        a(new p(creativeInfo, CreativeInfo.n, creativeInfoA.Y(), BrandSafetyUtils.a(childAt)));
                        i6 = 2;
                        c3 = 0;
                    }
                }
                if (!oVar.W && adNetworkDiscoveryJ.a(childAt)) {
                    Logger.d(str3, Logger.FeatureTag.AD_CAPTURE, "find WebViews in view group - native player identified : ", childAt);
                    oVar.i().l = true;
                    oVar.b(m.o, new m.a(m.P, "native"));
                }
                oVar.W = oVar.W || adNetworkDiscoveryJ.a(childAt);
            }
            i4 = i2;
            c2 = 1;
            c3 = 0;
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        String string2;
        String str;
        o oVarD;
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().p()) {
            return;
        }
        Bundle messageData = message.getMessageData();
        if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.b.contains(messageData.getString("ad_format"))) {
            Logger.d(J, "Revenue event detected : ", messageData);
            string = "revenue_event";
        } else {
            string = messageData.getString("type");
        }
        String string3 = messageData.getString("ad_format");
        String string4 = messageData.getString(BrandSafetyEvent.k);
        String string5 = messageData.getString("network_name");
        String string6 = messageData.getString("dsp_name");
        String strC = CreativeInfoManager.c(string5);
        long jB = com.safedk.android.utils.n.b(System.currentTimeMillis());
        if (!messageData.containsKey("creative_id")) {
            string2 = null;
        } else {
            string2 = messageData.getString("creative_id");
        }
        String str2 = string2;
        com.safedk.android.analytics.events.a aVar = new com.safedk.android.analytics.events.a(string, jB, string3, string5, str2, string6);
        q.a().a(aVar);
        boolean zContains = this.b.contains(string3);
        String strA = CreativeInfoManager.a(strC, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        if (zContains) {
            str = string5;
            if (str != null && str.equals(strA)) {
                Logger.d(J, "full screen type but ad network not supported (", strA, ")");
                return;
            }
        } else {
            str = string5;
        }
        String string7 = messageData.getString("id", null);
        if (string7 == null) {
            Logger.d(J, "No eventId in data bundle.");
        }
        if (!zContains) {
            return;
        }
        Logger.d(J, "Max message received, package: ", strC, ", ts (seconds): ", Long.valueOf(jB), ", message received: ", message.getMessageData(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (!"WILL_DISPLAY".equals(string)) {
            if ("revenue_event".equals(string)) {
                Logger.d(J, "REVENUE_EVENT event for package: ", strC, " placement: ", string4, " ad type: ", string3, ", event id: ", string7);
                a(string7, m.k, new m.a("typ", messageData.getString("revenue_event")));
                a(string7, messageData);
                return;
            }
            if ("DID_CLICKED".equals(string)) {
                o oVarD2 = this.I.d(string7);
                if (oVarD2 != null) {
                    Object[] objArr = new Object[2];
                    objArr[0] = "DID_CLICKED event for package: ";
                    objArr[1] = strC == null ? str : strC;
                    Logger.d(J, objArr);
                    a(string7, m.h, new m.a[0]);
                    b(oVarD2);
                    if (!TextUtils.isEmpty(oVarD2.e())) {
                        c(oVarD2, "onMessageReceived");
                        return;
                    }
                    return;
                }
                return;
            }
            if ("WILL_LOAD".equals(string)) {
                if (strC != null) {
                    Logger.d(J, "WILL_LOAD event for package: ", strC, " placement: ", string4);
                    a(string7, m.d, new m.a(m.N, str));
                    CreativeInfoManager.a(strC, string4, str2, (String) null, string3);
                    return;
                }
                return;
            }
            if ("DID_HIDE".equals(string)) {
                if (strC != null) {
                    BrandSafetyUtils.q(strC);
                    Logger.d(J, "DID_HIDE event for package: ", strC, " placement: ", string4, ", event id: ", string7);
                    o oVarD3 = this.I.d(string7);
                    if (oVarD3 != null) {
                        a(string7, m.i, new m.a[0]);
                        a(oVarD3, (String) null);
                        return;
                    }
                    return;
                }
                return;
            }
            if ("DID_LOAD".equals(string)) {
                if (strC != null) {
                    Logger.d(J, "DID_LOAD event for package: ", strC, " placement: ", string4);
                    a(string7, m.e, new m.a(m.N, str));
                    return;
                }
                return;
            }
            if ("DID_DISPLAY".equals(string)) {
                if (strC != null) {
                    Logger.d(J, "DID_DISPLAY event for package: ", strC, " placement: ", string4);
                    a(string7, m.g, new m.a[0]);
                    if (str2 != null && (oVarD = this.I.d(string7)) != null) {
                        if (oVarD.A != null && oVarD.A.containsKey("id") && oVarD.A.getString("id") != null && oVarD.A.getString("id").equals(string7)) {
                            Logger.d(J, "setting Max creative id to: ", str2, " for event id: ", string7);
                            oVarD.M = str2;
                            return;
                        } else {
                            Logger.d(J, "cannot update Max creative id. event id check failed.");
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if ("DID_FAIL_DISPLAY".equals(string)) {
                Logger.d(J, "DID_FAIL_DISPLAY event for package: ", strC, " placement: ", string4);
                a(string7, m.j, new m.a[0]);
                h(strC, string7);
                return;
            }
            return;
        }
        Logger.d(J, "Number of InterstitialInfo objects : ", Integer.valueOf(this.I.size()));
        Logger.d(J, "adInfoCollectionForUpload count: ", Integer.valueOf(this.C.size()));
        j();
        this.d++;
        if (strC != null) {
            q.a().b(aVar);
            this.Q = true;
            a(string7, m.f, new m.a[0]);
            BrandSafetyUtils.p(strC);
            a(strC, new AtomicReference<>(messageData));
            CreativeInfoManager.a(strC, string4, str2, (String) null, string3);
            a aVar2 = new a(string4, string7);
            Logger.d(J, "WILL_DISPLAY event for package: ", strC, " placement: ", string4, " ad type: ", string3, ", event id: ", string7);
            a(strC, aVar2);
        }
    }

    private void h(String str, String str2) {
        List<p> listRemove;
        o oVarD = this.I.d(str2);
        if (oVarD != null) {
            oVarD.N = true;
            if (oVarD.B == null && StatsCollector.c() != null) {
                Logger.d(J, "DID_FAIL_DISPLAY received for an impression that was not displayed, removing event from repository. impression id: ", oVarD.i().a);
                StatsCollector.c().a(oVarD.n());
                if (CreativeInfoManager.a(str, AdNetworkConfiguration.CLEAR_FULLSCREEN_PENDING_CANDIDATES_ON_DID_FAIL_DISPLAY, false) && (listRemove = this.O.remove(str)) != null) {
                    synchronized (listRemove) {
                        Iterator<p> it = listRemove.iterator();
                        while (it.hasNext()) {
                            Logger.d(J, "DID_FAIL_DISPLAY event, removed pending CI: ", it.next().a);
                        }
                    }
                }
            }
        }
    }

    private void j() {
        ArrayList<o> arrayList = new ArrayList();
        synchronized (this.I) {
            for (o oVar : this.I.values()) {
                if (oVar.N && oVar.B == null) {
                    arrayList.add(oVar);
                }
            }
        }
        for (o oVar2 : arrayList) {
            Logger.d(J, "report previous failed impression, event ID: ", oVar2.L);
            c(oVar2, "reportPreviousFailedImpressions");
            b((c) oVar2);
            a(oVar2.L);
            w(oVar2.L);
        }
    }

    private void a(String str, a aVar) {
        Logger.d(J, "match CI started, sdk = ", str, ", interstitial key = ", aVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (aVar.b != null) {
            Logger.d(J, "match CI - interstitial key: ", aVar);
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
            if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.d() != null && adNetworkDiscoveryJ.d().a(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, false)) {
                Logger.d(J, "match CI - discovery configuration: ", adNetworkDiscoveryJ.d());
                String str2 = aVar.a + "_" + aVar.b + "_" + str;
                CreativeInfo creativeInfoA = adNetworkDiscoveryJ.a((Object) str2);
                if (creativeInfoA != null) {
                    Logger.d(J, Logger.FeatureTag.CI_MATCHING, "match CI - discovery class returned a ci: ", creativeInfoA.aa());
                    if (creativeInfoA.n() == null) {
                        creativeInfoA.h(aVar.b);
                    }
                    creativeInfoA.a(BrandSafetyEvent.AdFormatType.INTER);
                    creativeInfoA.u("ad_type_upd(matchCI):" + BrandSafetyEvent.AdFormatType.INTER);
                    a(new p(creativeInfoA, CreativeInfo.n, null, str2));
                    return;
                }
                Logger.d(J, "match CI - ci not found");
                return;
            }
            Logger.d(J, "match CI - sdk not configured to allow max events based matching");
        }
    }

    public void a(String str, AtomicReference<Bundle> atomicReference) {
        if (atomicReference != null && atomicReference.get() != null) {
            Logger.d(J, "start ad monitoring - slot = ", Integer.valueOf(this.d), ", max package name = ", str, ", AppLovin data bundle is ", atomicReference.get(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            if (CreativeInfoManager.j(str) != null) {
                o oVar = new o(str, this.d, atomicReference.get());
                oVar.L = atomicReference.get().getString("id");
                synchronized (this.I) {
                    this.I.put(oVar.L, oVar);
                }
                Logger.d(J, "start ad monitoring - new interstitial info created : ", oVar);
                c(oVar);
                return;
            }
            Logger.d(J, "start ad monitoring - slot = ", Integer.valueOf(this.d), ", max package name = ", str, ", ad network is not supported");
        }
    }

    public void c(final Activity activity) {
        this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.d(InterstitialFinder.J, "start ad monitoring - activity : ", activity, ", current interstitial infos :", InterstitialFinder.this.I.toString());
                    if (activity == null) {
                        return;
                    }
                    if (!InterstitialFinder.this.I.c(activity.toString())) {
                        synchronized (InterstitialFinder.this.P) {
                            InterstitialFinder.this.P.put(activity.toString(), new WeakReference<>(activity));
                        }
                        if (!InterstitialFinder.this.Q) {
                            InterstitialFinder.this.Q = true;
                        }
                        Logger.d(InterstitialFinder.J, "start ad monitoring - activity added : ", activity.toString());
                    } else {
                        Logger.d(InterstitialFinder.J, "start ad monitoring - activity null or already registered.");
                    }
                    if (InterstitialFinder.this.t(activity.toString())) {
                        Logger.d(InterstitialFinder.J, "start ad monitoring - sdk: ", InterstitialFinder.this.I.b(), ", activity ", activity, " started but this is not the start of impression. not starting ad monitoring");
                    } else {
                        Logger.d(InterstitialFinder.J, "start ad monitoring calling 'start', activity is ", activity);
                        InterstitialFinder.this.f(activity);
                    }
                } catch (Exception e) {
                    Logger.d(InterstitialFinder.J, "start ad monitoring failed: ", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t(String str) {
        o oVarB = this.I.b(str);
        if (str != null && oVarB != null && oVarB.c() != null) {
            Logger.d(J, "instances of same activity - current activity class name = ", oVarB.p(), ",  current activity address = ", oVarB.o());
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(oVarB.c());
            if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.d() != null && adNetworkDiscoveryJ.d().a(AdNetworkConfiguration.AD_NETWORK_INTERNAL_BROWSER_OPENS_IN_SAME_ACTIVITY, false)) {
                Logger.d(J, "instances of same activity - discovery configuration = ", adNetworkDiscoveryJ.d());
                String str2 = oVarB.p() + "@" + oVarB.o();
                Logger.d(J, "instances of same activity - current activity = ", str2);
                if (!str.equals(str2)) {
                    Logger.d(J, "instances of same activity - activityClass ", str2, " is a different instance of the same activity");
                    return true;
                }
            }
        }
        return false;
    }

    private void b(o oVar) {
        Logger.d(J, "handle DID_CLICKED started ", ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (oVar == null) {
            Logger.d(J, "current activity interstitial is null");
            return;
        }
        oVar.a(true);
        Logger.d(J, "current activity interstitial setIsClicked true");
        if (oVar.e() != null) {
            Logger.d(J, "current activity interstitial already have click url");
            return;
        }
        if (oVar.aj == null) {
            Logger.d(J, "current activity interstitial doesn't have click url candidate");
            return;
        }
        if (oVar.aj.a == 0) {
            Logger.d(J, "current click url candidate has zero timestamp");
            return;
        }
        Logger.d(J, "handle DID_CLICKED checking click url candidate");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - oVar.aj.a < 20000) {
            Logger.d(J, "handle DID_CLICKED setting click url");
            Logger.d(J, "handle DID_CLICKED setting click url returned ", Boolean.valueOf(oVar.c(oVar.aj.b)));
        } else {
            Logger.d(J, "handle DID_CLICKED click url candidate's timestamp is not within the time range, currentTime :", Long.valueOf(jCurrentTimeMillis), " , currentClickUrlCandidate.ts : ", Long.valueOf(oVar.aj.a), " , diff : ", Long.valueOf(jCurrentTimeMillis - oVar.aj.a));
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.a;
    }

    public o d(Activity activity) {
        if (activity == null) {
            Logger.d(J, "get activity interstitial by activity, activity is null");
            return null;
        }
        return this.I.b(activity.toString());
    }

    public o p(String str) {
        return this.I.d(str);
    }

    public o f() {
        synchronized (this.I) {
            for (o oVar : this.I.values()) {
                if (oVar != null && !oVar.U) {
                    return oVar;
                }
            }
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b
    public c l(String str) {
        return p(str);
    }

    public o q(String str) {
        return this.I.a(str, true);
    }

    public o r(String str) {
        if (str == null) {
            Logger.d(J, "get activity interstitial by package, package is null");
            return null;
        }
        List<o> listA = this.I.a(str);
        if (listA.size() == 1) {
            Logger.d(J, "get activity interstitial by package, ci found : ", listA.get(0));
            return listA.get(0);
        }
        Logger.d(J, "there are ", Integer.valueOf(listA.size()), " interstitial infos, exiting");
        return null;
    }

    private void c(o oVar) {
        WeakReference<Activity> weakReferenceB;
        if (oVar == null) {
            return;
        }
        Activity activity = null;
        FullScreenActivitiesCollection fullScreenActivitiesCollection = this.P;
        if (fullScreenActivitiesCollection != null && (weakReferenceB = fullScreenActivitiesCollection.b(oVar.v)) != null && weakReferenceB.get() != null) {
            activity = weakReferenceB.get();
            Logger.d(J, "start - activity set to ", activity);
        }
        a(oVar, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Activity activity) {
        if (activity == null) {
            return;
        }
        String strB = BrandSafetyUtils.b(activity.getClass());
        Logger.d(J, "start - activity name = ", activity, ", sdk = ", strB, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        o oVarB = this.I.b(BrandSafetyUtils.a((Object) activity));
        Logger.d(J, "start - attempt to find by activity address, currentActivityInterstitial = ", oVarB);
        if (oVarB == null) {
            Iterator<o> it = this.I.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o next = it.next();
                Logger.d(J, "start - activity : ", activity, ", activitySdk : ", strB, ", InterstitialInfo sdk : ", next.v);
                if (strB != null && strB.equals(next.v)) {
                    oVarB = next;
                    break;
                }
            }
        }
        if (oVarB == null) {
            Iterator<o> it2 = this.I.c().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                o next2 = it2.next();
                if (com.safedk.android.utils.h.h.equals(strB) && B.contains(next2.v)) {
                    Logger.d(J, "start - activity SDK is not compatible with interstitial SDK, may be scar-admob");
                    oVarB = next2;
                    break;
                }
            }
        }
        if (oVarB != null) {
            a(oVarB, activity);
        } else {
            Logger.d(J, "start - failed to find interstitial info for activity : ", activity);
        }
    }

    private void a(o oVar, Activity activity) {
        String strA;
        String strA2;
        String strB;
        if (oVar == null) {
            return;
        }
        Set<String> set = null;
        if (activity == null) {
            strA = null;
            strA2 = null;
            strB = null;
        } else {
            strA = BrandSafetyUtils.a(activity.toString(), true);
            strA2 = BrandSafetyUtils.a(activity.toString(), false);
            strB = BrandSafetyUtils.b(activity.getClass());
        }
        Logger.d(J, "start - activity address: ", strA, ", interstitial info activity address: ", oVar.B);
        if (strA != null && strA.equals(oVar.B)) {
            boolean zA = CreativeInfoManager.a(strB, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
            k kVarM = oVar.m();
            if (!zA && kVarM != null && !TextUtils.isEmpty(kVarM.a) && a(kVarM.d, kVarM.c)) {
                Logger.d(J, "start - Not starting timer on activity ", oVar.ad, " -- impression already logged");
                return;
            } else {
                Logger.d(J, "start - Starting counter from previous value ", Integer.valueOf(oVar.s()));
                oVar.I();
            }
        } else {
            Logger.d(J, "start - activity class: ", strA2, ", interstitial info activity address: ", oVar.C);
            if (strA2 != null && strA2.equals(oVar.C)) {
                Logger.d(J, "start - current activity interstitial class name = ", oVar.C, ", activity class name = ", strA2);
            } else {
                set = oVar.X;
                if (set.contains(strA)) {
                    Logger.d(J, "start - Ignoring restart of suspected mediation ", oVar.ad);
                    return;
                } else if (oVar.B != null) {
                    set.add(oVar.B);
                }
            }
            List<p> arrayList = new ArrayList<>();
            Logger.d(J, "interstitial finder start - current activity interstitial is ", oVar);
            if (!oVar.E && !oVar.k().isEmpty()) {
                Logger.d(J, "interstitial finder start - current activity interstitial != null : ", oVar);
                List<CreativeInfo> listK = oVar.k();
                if (!listK.isEmpty()) {
                    for (CreativeInfo creativeInfo : listK) {
                        if (creativeInfo != null) {
                            Logger.d(J, "interstitial finder start - setting current activity interstitials CI: ", creativeInfo);
                            arrayList.add(new p(creativeInfo, creativeInfo.X(), creativeInfo.Y(), creativeInfo.W()));
                        } else {
                            Logger.d(J, "interstitial finder start - current CI matching method not equal, current CI: ", creativeInfo);
                        }
                    }
                } else {
                    Logger.d(J, "interstitial finder start - current CI is null");
                }
                Logger.d(J, "interstitial finder start - current activity interstitial impression reported? ", Boolean.valueOf(oVar.E));
                a(oVar, true);
            }
            if (activity != null) {
                oVar.ae = SystemClock.elapsedRealtime();
                a(activity, oVar);
                b(oVar, activity);
            }
            if (oVar.v != null) {
                Logger.d(J, "start - current Max package name: ", oVar.v);
                if (!CreativeInfoManager.a(oVar.v, AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false) && activity != null) {
                    if (!BrandSafetyUtils.d(activity.getClass())) {
                        Logger.d(J, "start - current foreground activity is not a supported ad activity");
                        return;
                    }
                    Logger.d(J, "start - checking pending ci for no activity sdk ", oVar.v);
                    arrayList = a(oVar.v, oVar);
                    for (p pVar : arrayList) {
                        Logger.d(J, "start - found pending ci(s) for no activity sdk, mi : ", pVar);
                        b(pVar, oVar);
                    }
                }
            }
            oVar.L();
            Logger.d(J, "start - no CI so adding the noCIDebug to CIDebugInfo");
            if (oVar.aq != null && oVar.aq.get() != null) {
                f(oVar);
                if (arrayList.isEmpty()) {
                    arrayList = a(strB, oVar);
                }
                oVar.aa = 0L;
            }
            if (CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
                oVar.ae = SystemClock.elapsedRealtime();
                Logger.d(J, "interstitial finder inter runs on app activity, checking for pending CIs. sdk = ", oVar.c());
                arrayList = a(oVar.c(), oVar);
                Logger.d(J, "interstitial finder inter runs on app activity, checking for pending CIs. found ", Integer.valueOf(arrayList.size()), " items");
            }
            for (p pVar2 : arrayList) {
                if (pVar2 != null && pVar2.a != null) {
                    b(pVar2, oVar);
                }
            }
            if (set != null) {
                oVar.X = set;
            }
        }
        Logger.d(J, "start - before timer, time interstitial info event id is: ", oVar.L);
        synchronized (oVar.av) {
            if (d(oVar)) {
                Logger.d(J, "start - starting timer for interstitial info with eventId ", oVar.L);
                oVar.al = this.E.scheduleWithFixedDelay(new b(oVar.L, oVar.v), 500L, 1000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    private boolean d(o oVar) {
        ScheduledFuture<?> scheduledFuture = oVar != null ? oVar.al : null;
        Object[] objArr = new Object[4];
        objArr[0] = "should start timer started, task future = ";
        objArr[1] = scheduledFuture;
        objArr[2] = ", is cancelled = ";
        objArr[3] = scheduledFuture != null ? Boolean.valueOf(scheduledFuture.isCancelled()) : null;
        Logger.d(J, objArr);
        if (oVar != null && oVar.aq != null) {
            Logger.d(J, "should start timer - inter activity is: ", oVar.aq.get());
            Logger.d(J, "should start timer - inter activity CI is: ", oVar.j());
        }
        boolean z = oVar != null && (scheduledFuture == null || scheduledFuture.isCancelled()) && !((oVar.aq == null || oVar.aq.get() == null) && (oVar.j() == null || oVar.j().f() == null));
        Logger.d(J, "should start timer returned: ", Boolean.valueOf(z));
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity, o oVar) {
        if (activity != null) {
            String[] strArr = {BrandSafetyUtils.a(activity.toString(), false), BrandSafetyUtils.a(activity.toString(), true)};
            String string = activity.toString();
            oVar.ad = string;
            oVar.aq = new WeakReference<>(activity);
            oVar.a(strArr);
            synchronized (this.P) {
                this.P.remove((Object) activity.toString());
            }
            Logger.d(J, "interstitial info activity details set : ", activity.getClass(), ", sdk = ", oVar.v, ", activity name = ", string, ", activities = ", this.P.a(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            return;
        }
        Logger.d(J, "cannot set interstitial info activity details, activity is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<p> a(String str, o oVar) {
        ArrayList arrayList = new ArrayList();
        List<p> list = this.O.get(str);
        Object[] objArr = new Object[4];
        objArr[0] = "pending ci check, number of pending CIs: ";
        objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
        objArr[2] = ", isOnUiThread = ";
        objArr[3] = Boolean.valueOf(com.safedk.android.utils.n.c());
        Logger.printFullVerboseLog(J, objArr);
        Logger.d(J, "pending ci check, pending object addresses are: ", a(list));
        if (list != null) {
            synchronized (list) {
                Iterator<p> it = list.iterator();
                while (it.hasNext()) {
                    p next = it.next();
                    Logger.d(J, "pending ci check, matching method: ", next.b, ", ci: ", next.a.aa());
                    if (a(next.a, oVar) && next.a != null) {
                        oVar.d("pcim|ts=" + System.currentTimeMillis() + "|ls=" + list.size() + ";" + next.b + "|o=" + next.a.aj() + ";" + next.a.ak());
                        it.remove();
                        Logger.d(J, "pending ci check, creative info is the pending creative info: ", next);
                        arrayList.add(next);
                    }
                }
            }
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
            if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                list.clear();
            }
        }
        return arrayList;
    }

    private boolean a(CreativeInfo creativeInfo, o oVar) {
        if (creativeInfo == null || oVar == null) {
            return false;
        }
        Logger.d(J, "verify matching - current activity interstitial: ", oVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (oVar.L != null && !TextUtils.isEmpty(creativeInfo.n()) && !oVar.L.equals(creativeInfo.n())) {
            Logger.d(J, "verify matching - incompatible event ID, ci: ", creativeInfo.n(), ", info: ", oVar.L);
            if (!CreativeInfoManager.a(oVar.v, AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false)) {
                return false;
            }
            creativeInfo.u("cim-iei=" + creativeInfo.n());
        }
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(creativeInfo.R() == null ? creativeInfo.Q() : creativeInfo.R());
        if (adNetworkDiscoveryJ != null) {
            if (adNetworkDiscoveryJ.b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                if (oVar.r() != null) {
                    String string = oVar.r().getString(BrandSafetyEvent.k);
                    String string2 = oVar.r().getString("ad_format");
                    if (creativeInfo.F() == null || (string != null && string.equals(creativeInfo.F()))) {
                        Logger.d(J, Logger.FeatureTag.CI_MATCHING, "verify matching DIRECT_CREATIVE_INFO, CI placement: ", creativeInfo.F(), ", CI format: ", creativeInfo.I());
                        return true;
                    }
                    Logger.d(J, Logger.FeatureTag.CI_MATCHING, "verify matching DIRECT_CREATIVE_INFO, verification failed for CI placement: ", creativeInfo.F(), ", CI format: ", creativeInfo.I());
                    oVar.d("verifyMatchingFailed|placement=(" + string + "," + creativeInfo.F() + ")|format=(" + string2 + "," + creativeInfo.F() + ")");
                    return false;
                }
            } else {
                return a(creativeInfo.aj(), creativeInfo.ak(), oVar);
            }
        }
        Logger.d(J, "verify matching, no InterstitialInfo or no discovery for ", creativeInfo.Q());
        return false;
    }

    private boolean a(String str, String str2, o oVar) {
        if (oVar == null) {
            return false;
        }
        Logger.d(J, "verify matching object started, event ID: ", oVar.L, ", object address: ", str2, ", webview address: ", oVar.K, ", object type: ", str, ", currentActivityInterstitial = ", oVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        boolean zA = CreativeInfoManager.a(oVar.v, AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false);
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str) || zA) {
            Logger.d(J, Logger.FeatureTag.CI_MATCHING, "verify matching object skipped, event ID: ", oVar.L, ", object address: ", str2, ", object type: ", str, ", sdkInterstitialsRunOnAppActivity: ", Boolean.valueOf(zA));
            return true;
        }
        if (oVar.x() == null || !oVar.x().contains(str2)) {
            Logger.d(J, Logger.FeatureTag.CI_MATCHING, "verify matching object failed, event ID: ", oVar.L, ", object address: ", str2, ", views hierarchy: ", oVar.x());
            return false;
        }
        Logger.d(J, Logger.FeatureTag.CI_MATCHING, "verify matching object done, event ID: ", oVar.L, ", object address: ", str2, ", views hierarchy: ", oVar.x());
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(final String str) {
        if (com.safedk.android.utils.n.c()) {
            this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.3
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.u(str);
                }
            });
        } else {
            u(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str) {
        Logger.d(J, "stop timers - canceling timer for interstitials, eventId = ", str, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        o oVarD = this.I.d(str);
        if (oVarD != null) {
            if (oVarD.s() == 0) {
                oVarD.ac = null;
            }
            if (oVarD.al != null) {
                Logger.d(J, "stop timers - calling timer cancel");
                if (!oVarD.al.cancel(true)) {
                    Logger.d(J, "stop timers - failed to call timer cancel");
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> a(String str, String str2) {
        List<CreativeInfo> listL = null;
        for (o oVar : this.I.values()) {
            if (oVar != null && !oVar.U) {
                boolean z = oVar.K != null && oVar.K.equals(str2);
                boolean z2 = oVar.m != null && oVar.m.contains(str2);
                if (z || z2) {
                    listL = oVar.l();
                }
            }
        }
        return listL;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> b(String str) {
        List<CreativeInfo> listL = null;
        for (o oVar : this.I.values()) {
            if (oVar != null && !oVar.U && oVar.c().equals(str)) {
                listL = oVar.l();
                Logger.d(J, "get CreativeInfo By Sdk Package Name returned ", listL);
            }
        }
        return listL;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public List<CreativeInfo> b(String str, String str2) {
        ArrayList arrayList;
        List<CreativeInfo> listK;
        synchronized (this.I) {
            for (o oVar : this.I.values()) {
                if (oVar != null && (listK = oVar.k()) != null && !listK.isEmpty() && listK.get(0) != null && listK.get(0).L() != null && listK.get(0).L().equals(str2)) {
                    return listK;
                }
            }
            List<p> list = this.O.get(str);
            if (list != null) {
                synchronized (list) {
                    arrayList = new ArrayList();
                    for (p pVar : list) {
                        if (pVar.a != null && pVar.a.L() != null && pVar.a.L().equals(str2)) {
                            arrayList.add(pVar.a);
                        }
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public c c(String str) {
        synchronized (this.I) {
            for (o oVar : this.I.values()) {
                if (oVar != null && oVar.m != null && oVar.m.contains(str)) {
                    return oVar;
                }
            }
            return null;
        }
    }

    public void e(final Activity activity) {
        if (com.safedk.android.utils.n.c()) {
            this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.g(activity);
                }
            });
        } else {
            g(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Activity activity) {
        try {
            Logger.d(J, "interstitial finder stop, activity = ", activity.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            o oVarB = this.I.b(activity.toString());
            if (oVarB != null) {
                if (oVarB.ad == null || activity.toString().equals(oVarB.ad)) {
                    Logger.d(J, "Stopping interstitial finder for activity ", oVarB.ad);
                    a(oVarB.L);
                    Logger.d(J, "interstitial finder, viewing time (ms) = ", Long.valueOf(oVarB.aa));
                }
            }
        } catch (Throwable th) {
            Logger.e(J, th.getMessage(), th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void e(final String str) {
        if (com.safedk.android.utils.n.c()) {
            this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.5
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.v(str);
                }
            });
        } else {
            v(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str) {
        if (str != null) {
            synchronized (this.P) {
                Logger.d(J, "Activity destroyed activity class: ", str, ", activities: ", this.P.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
                this.P.remove((Object) str);
            }
            String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str);
            o oVarB = this.I.b(str);
            if (oVarB != null) {
                if (sdkPackageByClass != null && oVarB.v != null && !sdkPackageByClass.equals(oVarB.v)) {
                    Logger.d(J, "Activity destroyed, activity SDK does not fit the WILL_DISPLAY msg: ", sdkPackageByClass);
                } else if (oVarB.ad != null && !oVarB.ad.equals(str)) {
                    Logger.d(J, "Activity destroyed, activity address (", str, " ) does not match the address of the ad's activity (", oVarB.ad, ")");
                } else {
                    oVarB.a(m.C, new m.a[0]);
                    a(oVarB, str);
                }
            }
        }
    }

    public void a(String str, Bundle bundle) {
        o oVar;
        if (this.I.containsKey(str) && (oVar = this.I.get(str)) != null) {
            if (bundle.getString("revenue_event") != null) {
                oVar.P = bundle.getString("revenue_event");
            } else {
                oVar.P = "unknown";
            }
            c(oVar, "handleRevenueEvent");
            Logger.d(J, "Revenue event set to ", bundle.getString("revenue_event"), " for eventId: ", str);
            return;
        }
        Logger.d(J, "Revenue event - no interstitial info found for event ", str, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
    }

    public void a(final o oVar, final String str) {
        Object[] objArr = new Object[6];
        objArr[0] = "Ad hidden started, activityClass=";
        objArr[1] = str == null ? AbstractJsonLexerKt.NULL : str;
        objArr[2] = ", interstitial infos=";
        objArr[3] = this.I.toString();
        objArr[4] = ", isOnUiThread = ";
        objArr[5] = Boolean.valueOf(com.safedk.android.utils.n.c());
        Logger.d(J, objArr);
        if (oVar != null) {
            if (t(str)) {
                Logger.d(J, "Ad hidden ", oVar.c(), " activity ", str, " unloaded but this is not the end of impression. not calling cleanAndReport");
                return;
            }
            c(oVar, "onAdHidden");
            oVar.U = true;
            this.E.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.6
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.b(oVar, str);
                }
            }, 3L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(o oVar, String str) {
        String str2;
        if (oVar == null) {
            Logger.d(J, "clean and report - current interstitial info is NULL, SKIPPING");
            return;
        }
        if (oVar.H()) {
            Logger.d(J, "clean and report - already run, SKIPPING");
            return;
        }
        oVar.g(true);
        try {
            char c = 6;
            Logger.d(J, "clean and report started, activity class=", str, ", eventId = ", oVar.L, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            if (str != null) {
                str2 = str;
            } else {
                String str3 = oVar.ad;
                Logger.d(J, "clean and report - activity class set to (curr intractname) ", oVar.ad);
                str2 = str3;
            }
            String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str2);
            for (l lVar : oVar.g()) {
                if (lVar.j() != null) {
                    Logger.d(J, "clean and report - activity SDK = ", sdkPackageByClass, ", CI SDK = ", lVar.j().Q(), ", interstitial activity name=", oVar.ad);
                    Logger.d(J, "clean and report - currentMaxPackageName = ", oVar.v, ", activitySdk = ", sdkPackageByClass);
                    if (oVar.v != null && !oVar.v.equals(sdkPackageByClass) && !oVar.v.equals(lVar.j().Q()) && !oVar.ak) {
                        Logger.d(J, "clean and report - skip reporting as no related WILL_DISPLAY message received, current Max package name: ", oVar.v, ", activity SDK: ", sdkPackageByClass, ", CI SDK: ", lVar.j().Q());
                        lVar.a((CreativeInfo) null);
                    }
                }
                if (lVar.c != null && lVar.c.b != null) {
                    lVar.d = lVar.c.b;
                } else if (oVar.b() != null) {
                    lVar.d = oVar.b();
                }
                Logger.d(J, "clean and report - last impression screenshot filename set to ", lVar.d);
            }
            com.safedk.android.analytics.brandsafety.creatives.g.a(e(oVar));
            if ((oVar.B != null && oVar.B.equals(BrandSafetyUtils.a(str2, true))) || CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
                for (l lVar2 : oVar.g()) {
                    if (lVar2 != null) {
                        if (lVar2.c != null && lVar2.c.b != null && oVar.b() != null) {
                            if (this.C.size() >= SafeDK.getInstance().J()) {
                                if (!c(oVar.s, lVar2.a)) {
                                    BrandSafetyUtils.d(oVar.t);
                                    oVar.ac = null;
                                    oVar.t = null;
                                }
                            } else {
                                Object[] objArr = new Object[8];
                                objArr[0] = "clean and report - image files: ";
                                objArr[1] = lVar2.c.b;
                                objArr[2] = ", ";
                                objArr[3] = oVar.t;
                                objArr[4] = ", impression ID: ";
                                objArr[5] = lVar2.a;
                                objArr[c] = ", count = ";
                                objArr[7] = Integer.valueOf(this.C.size());
                                Logger.d(J, objArr);
                                a(oVar, lVar2);
                            }
                            Logger.d(J, "clean and report - hash value: ", lVar2.c.a, " orientation: ", lVar2.c.f);
                            if (lVar2.c.a == null && !oVar.af) {
                                Logger.d(J, "clean and report - assigning last captured hash to interstitial: ", oVar.ac);
                                lVar2.c.a = oVar.ac;
                                lVar2.c.f = oVar.u;
                            }
                            this.R = lVar2.c.a;
                        }
                        if (!lVar2.e().isEmpty()) {
                            for (String str4 : lVar2.e()) {
                                Logger.d(J, "clean and report - attach resources to CI for webview/adId: ", str4);
                                com.safedk.android.analytics.brandsafety.creatives.g.a(oVar.c(), str4, lVar2);
                                if (CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true)) {
                                    try {
                                        if (lVar2.w > 0) {
                                            oVar.d("aiw" + lVar2.w);
                                        }
                                    } catch (Exception e) {
                                        Logger.e(J, "caught exception: ", e);
                                    }
                                }
                            }
                            com.safedk.android.analytics.brandsafety.creatives.g.b(lVar2.e());
                        }
                        c = 6;
                    }
                }
                oVar.ag = SystemClock.elapsedRealtime();
                oVar.aa += oVar.ag - oVar.ae;
                Logger.d(J, "clean and report - Viewing time (ms) = ", Long.valueOf(oVar.aa));
                if (CreativeInfoManager.j(oVar.v) == null) {
                    return;
                }
                Logger.d(J, "clean and report - number of CIs to report: ", Integer.valueOf(oVar.k().size()));
                c(oVar, "onAdHiddenTask");
                for (l lVar3 : oVar.g()) {
                    if (lVar3 != null && lVar3.j() != null && lVar3.j().X() != null) {
                        Logger.d(J, "clean and report - resetting CI matching method for ci ", lVar3.j());
                        lVar3.j().U();
                    }
                }
            } else {
                Logger.d(J, "clean and report - DID NOT enter unload logic, current interstitial info=", oVar);
            }
            if (str2 != null) {
                Logger.d(J, "clean and report - removing from activities : ", str2);
                synchronized (this.P) {
                    this.P.remove((Object) str2);
                }
            }
            b((c) oVar);
        } finally {
            try {
            } finally {
            }
        }
    }

    private void w(String str) {
        Logger.d(J, "clearing AppLovin bundle, eventId = ", str);
        boolean z = this.I.size() != 0;
        this.Q = z;
        Logger.d(J, "clear variables, maxAdIsActive set to ", Boolean.valueOf(z));
        if (str != null) {
            synchronized (this.I) {
                this.I.remove(str);
            }
            Logger.d(J, "clear variables, removing ", str, " from currentInterstitialInfos");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.safedk.android.analytics.brandsafety.InterstitialFinder] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    public void c(o oVar, String str) {
        String str2;
        ArrayList arrayList;
        ?? r20;
        ArrayList arrayList2;
        CreativeInfo creativeInfo;
        if (oVar == null || !oVar.Z) {
            Logger.d(J, "reporting event - info is not interstitial, don't report info");
            return;
        }
        int i = 6;
        Logger.printFullVerboseLog(J, "reporting event started, root=", str, ", info event id =", oVar.L, " , isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        boolean z = !oVar.E;
        boolean z2 = !oVar.F && oVar.d();
        CreativeInfo creativeInfo2 = null;
        if (oVar.A != null && oVar.A.containsKey("id")) {
            String string = oVar.A.getString("id");
            Logger.d(J, "reporting event - event ID: ", string);
            str2 = string;
        } else {
            Logger.d(J, "reporting event - no event ID");
            str2 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        if (oVar.k().isEmpty()) {
            arrayList3.add(a(oVar, oVar.i(), z2, str2, null));
            arrayList = arrayList3;
        } else {
            Logger.d(J, "reporting event - number of CIs: ", Integer.valueOf(oVar.k().size()));
            for (l lVar : new ArrayList(oVar.g())) {
                if (lVar.j() != null && !oVar.c().equals(lVar.j().Q())) {
                    Object[] objArr = new Object[i];
                    objArr[0] = "reporting event without CI - sdk: ";
                    objArr[1] = oVar.c();
                    objArr[2] = ", CI sdk: ";
                    objArr[3] = lVar.j().Q();
                    objArr[4] = ", CI actual sdk: ";
                    objArr[5] = lVar.j().R();
                    Logger.d(J, objArr);
                    lVar.a(creativeInfo2);
                }
                Logger.d(J, "reporting event (Check) root = ", str, ", debug info = ", oVar.B());
                List listAsList = Arrays.asList(com.safedk.android.utils.h.i, com.safedk.android.utils.h.b, com.safedk.android.utils.h.k);
                if (!TextUtils.isEmpty(oVar.B()) && str.equals("onAdHidden") && lVar.j() != null && listAsList.contains(lVar.j().Q()) && oVar.A != null && oVar.A.containsKey("ad_format") && oVar.A.getString("ad_format") != null && oVar.A.getString("ad_format").equals(BrandSafetyUtils.l)) {
                    lVar.j().u(oVar.B());
                    String string2 = q.a().c().toString();
                    Logger.printFullVerboseLog(J, "reporting event Invalid AppOpen impression detected ciDebugInfo = ", oVar.B(), " , lastMaxEvents = ", string2);
                    lVar.j().u(string2);
                }
                if (lVar.c != null) {
                    Logger.d(J, "reporting event - image uniformity: ", Float.valueOf(lVar.c.a(1000)));
                    ?? r0 = (lVar.c.a != null && !oVar.af) ? lVar.c.a + "_" + lVar.a : creativeInfo2;
                    d(oVar, r0);
                    r20 = r0;
                } else {
                    r20 = creativeInfo2;
                }
                if (!oVar.f() || !CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
                    arrayList2 = arrayList3;
                    creativeInfo = creativeInfo2;
                    arrayList2.add(a(oVar, lVar, z2, str2, r20));
                    arrayList3 = arrayList2;
                    creativeInfo2 = creativeInfo;
                    i = 6;
                } else {
                    arrayList2 = arrayList3;
                    creativeInfo = creativeInfo2;
                    arrayList2.add(a(oVar, lVar, lVar.a(), str2, r20));
                    arrayList3 = arrayList2;
                    creativeInfo2 = creativeInfo;
                    i = 6;
                }
            }
            arrayList = arrayList3;
        }
        Logger.d(J, "reporting event ", str2, ", viewingTime = ", Long.valueOf(oVar.aa));
        if (StatsCollector.c() != null) {
            StatsCollector.c().a(arrayList);
        } else {
            Logger.w(J, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z) {
            oVar.c(true);
        }
        if (z2) {
            oVar.d(true);
        }
    }

    private BrandSafetyEvent a(o oVar, l lVar, boolean z, String str, String str2) {
        Bundle bundle;
        long j;
        m mVarB = b(oVar, lVar);
        String strC = oVar.c();
        int i = oVar.z;
        String strE = oVar.d() ? oVar.e() : null;
        CreativeInfo creativeInfoJ = lVar.j();
        long jA = oVar.a();
        String str3 = oVar.C;
        String str4 = lVar.a != null ? lVar.a : "";
        String str5 = oVar.D;
        long j2 = oVar.aa;
        boolean z2 = oVar.aa > 0;
        Bundle bundle2 = oVar.A;
        BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = lVar.c != null ? lVar.c.f : null;
        boolean z3 = lVar.c != null ? lVar.c.g : false;
        if (lVar.c != null) {
            bundle = bundle2;
            j = lVar.c.c;
        } else {
            bundle = bundle2;
            j = 0;
        }
        return new BrandSafetyEvent(strC, i, str2, z, strE, creativeInfoJ, jA, str3, str4, str5, j2, z2, bundle, screenShotOrientation, z3, j, lVar.c != null ? lVar.c.a(1000) : 0.0f, oVar.y, oVar.T, SafeDK.getInstance().e(), str, oVar.M, oVar.N, oVar.P, oVar.Q, mVarB.toString(), lVar.e, lVar.f, lVar.g, lVar.m, lVar.n, lVar.o, lVar.p, lVar.q, lVar.x, lVar.r);
    }

    private void d(o oVar, String str) {
        Logger.d(J, "add CI debug info started, hashValue ", str, ", info=", oVar.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        for (l lVar : oVar.g()) {
            if (lVar.j() != null && lVar.c != null && str != null && lVar.c.a != null && lVar.c.f != null && oVar.n() != null) {
                String strA = BrandSafetyUtils.a(BrandSafetyUtils.AdType.INTERSTITIAL, lVar.c.a, oVar.c(), oVar.n(), lVar.c.f);
                if (new File(strA).exists()) {
                    if (lVar.j().W() == null || !lVar.j().W().contains("screenshot_datetime")) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        lVar.j().u("screenshot_datetime" + m.ae + jCurrentTimeMillis);
                        Logger.d(J, "add CI debug info: ", Long.valueOf(jCurrentTimeMillis));
                    } else {
                        Logger.d(J, "add CI debug info - stats repo is null or already contains this event");
                    }
                } else {
                    Logger.d(J, "add CI debug info - screenshot file path doesn't exist: ", strA);
                }
            } else {
                Logger.d(J, "add CI debug info - no creative info or hash is null");
            }
        }
    }

    public void a(o oVar) {
        if (oVar == null || com.safedk.android.utils.e.a((c) oVar)) {
            Logger.d(J, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", oVar, ", low memory");
            return;
        }
        Logger.d(J, "take screenshot - currentActivityInterstitial = ", oVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (oVar.aq == null || oVar.aq.get() == null) {
            Logger.d(J, "take screenshot - activity instance is null");
            return;
        }
        Activity activity = oVar.aq.get();
        if (oVar.J()) {
            Logger.d(J, "take screenshot - sdk Interstitials Run On App Activity = ", Boolean.valueOf(oVar.ak));
            if (oVar.aq != null && oVar.aq.get() != null && !BrandSafetyUtils.d(activity.getClass()) && !oVar.ak) {
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - The activity is not supported : ", activity.getClass());
                return;
            }
            String str = oVar.v;
            Activity activityA = com.safedk.android.utils.o.a(oVar);
            Logger.d(J, "take screenshot - activity = ", activityA);
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(oVar.v);
            try {
                Logger.d(J, "take screenshot - Run on UI thread in ", oVar.ad);
                View viewK = oVar.K();
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - screenshot view: ", viewK);
                if (!ScreenshotHelper.a(oVar)) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - cannot take screenshot using PC");
                    int iE = oVar.E();
                    if (iE > 0 && (viewK instanceof ViewGroup)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new WeakReference(viewK));
                        c((ViewGroup) viewK, arrayList);
                        Logger.d(J, "take screenshot (for screenshots) - views hierarchy : ", arrayList);
                        if (iE < arrayList.size()) {
                            viewK = (View) ((WeakReference) arrayList.get(iE)).get();
                            Logger.d(J, "take screenshot - get screenshot view, index: ", Integer.valueOf(iE), ", view: ", viewK);
                        } else {
                            oVar.G();
                            Logger.d(J, "take screenshot - reset screenshot view: ", viewK);
                        }
                    }
                }
                CreativeInfo creativeInfoJ = oVar.j();
                boolean zEquals = com.safedk.android.utils.h.h.equals((creativeInfoJ == null || creativeInfoJ.R() == null) ? oVar.c() : creativeInfoJ.R());
                if (creativeInfoJ != null) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - is video ad ? ", Boolean.valueOf(oVar.i().l), ", is multi ad ? ", Boolean.valueOf(creativeInfoJ.an()));
                }
                boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                if (!SafeDK.getInstance().I() && !zEquals) {
                    if (!oVar.i().l && adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.a((c) oVar)) {
                        oVar.i().l = true;
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - found a media player");
                    }
                    if (creativeInfoJ == null) {
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - no creative info yet");
                        return;
                    }
                    if (creativeInfoJ.an() && !zA) {
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - multi ad, sdk: ", str);
                        return;
                    }
                    if (oVar.i().l) {
                        if (oVar.i().c()) {
                            if (oVar.i().t) {
                                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ecommerce collage end card is displayed");
                                a(oVar, viewK, activityA);
                                return;
                            } else {
                                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ecommerce collage end card is not displayed yet, don't take screenshot");
                                return;
                            }
                        }
                        if (!a(oVar, viewK) && !oVar.i().k) {
                            Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - video is currently playing, isNativeVideoPlayerCompleted ? ", Boolean.valueOf(a(oVar, viewK)), ", eovEventTriggered ? ", Boolean.valueOf(oVar.i().k));
                            return;
                        }
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - video finished playing, isNativeVideoPlayerCompleted ? ", Boolean.valueOf(a(oVar, viewK)), ", eovEventTriggered ? ", Boolean.valueOf(oVar.i().k));
                        a(oVar, viewK, activityA);
                        return;
                    }
                    if (oVar.i().d() && !oVar.i().u) {
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ad has video loading screen being displayed now, don't take screenshot");
                        return;
                    } else {
                        Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - this is not a video ad - take screenshot");
                        a(oVar, viewK, activityA);
                        return;
                    }
                }
                if (SafeDK.getInstance().I()) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - SafeDK Config item 'AlwaysTakeScreenshot' is true");
                    a(oVar, viewK, activityA);
                } else if (creativeInfoJ == null) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - Admob SDK but no ci yet");
                } else if (creativeInfoJ.an() && !zA) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - multi ad, sdk: ", str);
                } else {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - Admob SDK");
                    a(oVar, viewK, activityA);
                }
            } catch (Throwable th) {
                Logger.e(J, Logger.FeatureTag.AD_CAPTURE, "Failed while taking screenshot", th);
                new CrashReporter().caughtException(th);
            }
        }
    }

    private boolean a(o oVar, View view) {
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(oVar.c());
        if (adNetworkDiscoveryJ == null || !oVar.W || !adNetworkDiscoveryJ.b(view)) {
            return false;
        }
        if (!oVar.i().k) {
            Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "is native video player completed - native video end, info:", oVar);
            oVar.e("native");
        }
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(p pVar) {
        Logger.d(J, "set CI details started, matchingInfo = ", pVar.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        CreativeInfo creativeInfo = pVar.a;
        if (creativeInfo == null) {
            return false;
        }
        creativeInfo.g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.c()));
        o oVarA = null;
        if (creativeInfo.n() != null) {
            oVarA = this.I.d(creativeInfo.n());
            Object[] objArr = new Object[4];
            objArr[0] = "set CI details, attempt to locate interstitial info by eventId ";
            objArr[1] = creativeInfo.n();
            objArr[2] = ", success? ";
            objArr[3] = Boolean.valueOf(oVarA != null);
            Logger.d(J, objArr);
        }
        if (oVarA == null && creativeInfo.ak() != null) {
            oVarA = this.I.a(creativeInfo.ak(), true);
            Object[] objArr2 = new Object[4];
            objArr2[0] = "set CI details, attempt to locate interstitial info by matching object address ";
            objArr2[1] = creativeInfo.ak();
            objArr2[2] = ", success ? ";
            objArr2[3] = Boolean.valueOf(oVarA != null);
            Logger.d(J, objArr2);
        }
        if (oVarA != null) {
            return a(pVar, oVarA);
        }
        List<o> listA = this.I.a(creativeInfo.Q());
        if (listA.size() > 0) {
            Logger.d(J, "set CI details, attempt to locate interstitial info, list size: ", Integer.valueOf(listA.size()));
            Iterator<o> it = this.I.a(creativeInfo.Q()).iterator();
            while (it.hasNext()) {
                if (a(pVar, it.next())) {
                    List<p> list = this.O.get(creativeInfo.Q());
                    if (list != null) {
                        synchronized (this.O) {
                            list.remove(pVar);
                        }
                    }
                    return true;
                }
            }
        } else {
            Logger.d(J, "set CI details, failed to locate interstitial info");
            a(pVar, creativeInfo.Q());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(p pVar, o oVar) {
        if (oVar == null) {
            return false;
        }
        CreativeInfo creativeInfo = pVar.a;
        Logger.d(J, Logger.FeatureTag.CI_MATCHING, "set CI details - ad info sdk: ", oVar.c(), ", CI sdk: ", creativeInfo.Q(), " ad info webview address: ", oVar.K, ", ci matching object address: ", creativeInfo.ak());
        if (oVar.v != null && (oVar.v.equals(creativeInfo.Q()) || oVar.v.equals(creativeInfo.R()))) {
            if (oVar.U) {
                Logger.d(J, "set CI details - ad is already finished, cannot set creative info");
                return false;
            }
            Logger.d(J, "set CI details - currentMaxPackageName: ", oVar.v);
            if (a(creativeInfo, oVar)) {
                Logger.d(J, "set CI details - setting as current CI for SDK: ", creativeInfo.Q());
                if (oVar.A != null) {
                    Logger.d(J, "set CI details - CI ad format: ", creativeInfo.I(), ", max ad type: ", oVar.A.getString("ad_format"));
                    BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(oVar.A);
                    if ((creativeInfo.I() == null || !creativeInfo.I().equals(adFormatTypeA.name())) && adFormatTypeA != null) {
                        Logger.d(J, "set CI details - updating ad format value to ", adFormatTypeA);
                        creativeInfo.a(adFormatTypeA);
                        oVar.d("ad_type_upd(sCrInfoDtls):" + adFormatTypeA);
                    }
                }
                b(creativeInfo, oVar);
                if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false) && creativeInfo.F() != null && oVar.y() != null && creativeInfo.F().contains(oVar.y())) {
                    Logger.d(J, "set CI details - replacing ci placement ", creativeInfo.F(), " with Max placement ", oVar.y());
                    creativeInfo.j(oVar.y());
                }
                try {
                    boolean zA = CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                    Object[] objArr = new Object[10];
                    objArr[0] = "set CI details - Multi ad detectMultipleAdsByWebview =  ";
                    objArr[1] = Boolean.valueOf(zA);
                    objArr[2] = ", currentActivityInterstitial.isMultiAd() = ";
                    objArr[3] = Boolean.valueOf(oVar.f());
                    objArr[4] = ", currentActivityInterstitial.getImpression() != null ?";
                    objArr[5] = Boolean.valueOf(oVar.i() != null);
                    objArr[6] = ", currentActivityInterstitial.getImpression().getCreativeInfo() != null ? ";
                    objArr[7] = Boolean.valueOf(oVar.i().j() != null);
                    objArr[8] = ", getImpressionList = ";
                    objArr[9] = oVar.g();
                    Logger.printFullVerboseLog(J, objArr);
                    if (zA && oVar.f() && oVar.i() != null && oVar.i().j() != null) {
                        Logger.d(J, "set CI details - Multi ad, current impression already has a CI. not calling setCreativeInfo.");
                        return false;
                    }
                } catch (Throwable th) {
                    Logger.d(J, "Exception in set CI details - Multi ad : ", th.getMessage(), th);
                }
                return b(pVar, oVar);
            }
        }
        a(pVar, creativeInfo.Q());
        creativeInfo.u("apci|ts=" + System.currentTimeMillis() + ";" + pVar.b + "|o=" + pVar.a.aj() + ";" + pVar.a.ak());
        b(creativeInfo, oVar);
        return false;
    }

    private void b(CreativeInfo creativeInfo, o oVar) {
        if (oVar != null) {
            synchronized (oVar.av) {
                if (oVar.al == null || oVar.al.isCancelled()) {
                    Logger.d(J, "start late scanning - task future is: ", oVar.al, ", is scanning? ", Boolean.valueOf(oVar.am), " is ad finished? ", Boolean.valueOf(oVar.U));
                    if (!oVar.am) {
                        Logger.d(J, "start late scanning - starting timer for InterstitialInfo with event id: ", oVar.w());
                        f(oVar);
                        oVar.aa = 0L;
                        oVar.al = this.E.scheduleWithFixedDelay(new b(oVar.L, oVar.v), 500L, 1000L, TimeUnit.MILLISECONDS);
                    } else {
                        Logger.d(J, "start late scanning - avoid recursive call to web view scanning");
                        creativeInfo.u("avoidRecWebScan");
                    }
                }
            }
        }
    }

    private void a(p pVar, String str) {
        if (pVar != null && pVar.a != null) {
            List<p> arrayList = this.O.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                synchronized (this.O) {
                    this.O.put(str, arrayList);
                }
            } else {
                synchronized (arrayList) {
                    for (p pVar2 : arrayList) {
                        if (pVar2.a != null && pVar2.a.equals(pVar.a)) {
                            Logger.d(J, "add CI as pending match - already in pending list: ", pVar);
                            return;
                        }
                    }
                    Logger.d(J, "add CI as pending match - number of pending candidates: ", Integer.valueOf(arrayList.size()));
                }
            }
            if (!CreativeInfoManager.a(str, AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false)) {
                Logger.d(J, Logger.FeatureTag.CI_MATCHING, "adding as pending for SDK: ", pVar.a.Q(), " matching info: ", pVar);
                synchronized (arrayList) {
                    arrayList.add(pVar);
                }
                return;
            }
            Logger.d(J, "NOT adding as pending (config based), sdk: ", str, " matching info: ", pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(p pVar, o oVar) {
        Logger.printFullVerboseLog(J, Logger.FeatureTag.CI_MATCHING, "set CI started, matching info=", pVar, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        if (pVar == null) {
            Logger.d(J, "set CI, matching info is null");
            return false;
        }
        synchronized (this.S) {
            CreativeInfo creativeInfo = pVar.a;
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(creativeInfo.Q());
            if (adNetworkDiscoveryJ != null) {
                Logger.d(J, "set CI, matching info is ", pVar);
                if (oVar != null) {
                    if (oVar.j() != null && !oVar.j().an()) {
                        adNetworkDiscoveryJ.d(creativeInfo);
                        Logger.printFullVerboseLog(J, "set CI, already matched! ignore matching attempt CI: ", creativeInfo);
                        return false;
                    }
                    creativeInfo.a(pVar.b, pVar.c, pVar.d);
                    Logger.d(J, "set CI: ", creativeInfo);
                    oVar.a(creativeInfo);
                    a(creativeInfo);
                    adNetworkDiscoveryJ.s(creativeInfo.L());
                    if (CreativeInfoManager.a(creativeInfo.Q(), AdNetworkConfiguration.NOTIFY_DISCOVERY_CLASS_ABOUT_FULL_SCREEN_MATCHING, false)) {
                        adNetworkDiscoveryJ.b(creativeInfo);
                    }
                    if (oVar.K != null) {
                        com.safedk.android.analytics.brandsafety.creatives.g.a(oVar.c(), oVar.i().b(), oVar.i());
                    }
                    if (pVar.b.startsWith(CreativeInfo.h)) {
                        oVar.u();
                    }
                    b(oVar, creativeInfo);
                    c(oVar, "setCreativeInfo");
                    l lVarI = oVar.i();
                    if (lVarI != null && lVarI.l) {
                        lVarI.k = false;
                    }
                    if (!oVar.ai && StatsReporter.b().a(creativeInfo, oVar)) {
                        oVar.ai = true;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    private void a(CreativeInfo creativeInfo) {
        List<p> list;
        if (creativeInfo != null && (list = this.O.get(creativeInfo.Q())) != null) {
            synchronized (list) {
                Iterator<p> it = list.iterator();
                while (it.hasNext()) {
                    p next = it.next();
                    if (next.a != null && next.a.n() != null && next.a.n().equals(creativeInfo.n())) {
                        Logger.d(J, "remove pending creative info - removing creative info from pending list: ", creativeInfo);
                        it.remove();
                    }
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, String str2, String str3, boolean z, String str4) {
        Logger.d(J, "set ad click URL started, sdk: ", str2, ", url: ", str, ", view address: ", str3, ", viewTag: ", str4, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str2);
        o oVarA = this.I.a(str3, false);
        if (oVarA == null && this.I.a(mainSdkPackage).size() == 1) {
            Logger.d(J, "InterstitialInfo not found by address, trying by SdkPackageName ", mainSdkPackage);
            oVarA = this.I.a(mainSdkPackage).get(0);
        }
        if (oVarA != null && oVarA.c() != null && SdksMapping.isSameSdkByPackages(oVarA.c(), mainSdkPackage)) {
            if (z) {
                oVarA.ao = true;
            }
            Logger.d(J, "set ad click URL - applying clickUrl candidate logic. url: ", str);
            if (!oVarA.d() && ((z || oVarA.aj == null) && !CreativeInfoManager.a(oVarA.c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false))) {
                Logger.d(J, "set ad click URL - current Activity Interstitial is not marked as clicked, setting click URL: ", str);
                a(oVarA, str, str4);
                return true;
            }
            if ((oVarA.aj == null && str != null) || CreativeInfoManager.a(oVarA.c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
                a(oVarA, str, str4);
            }
            Logger.d(J, "set ad click URL - diag currentClickUrlCandidate: ", oVarA.aj);
            if (oVarA.aj != null && str4 != null) {
                oVarA.aj.d = str4;
                Logger.d(J, "set ad click URL - no click URL yet, setting click url candidate tag : ", str4);
            }
            if (oVarA.e() == null) {
                Logger.d(J, "set ad click URL - no click URL yet, setting clickUrl: ", str);
                oVarA.c(str);
                return true;
            }
            Logger.d(J, "set ad click URL - click URL already set: ", oVarA.e());
            return false;
        }
        Object[] objArr = new Object[2];
        objArr[0] = "set ad click URL skipped, SDK: ";
        objArr[1] = oVarA != null ? oVarA.c() : AbstractJsonLexerKt.NULL;
        Logger.d(J, objArr);
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(String str, String str2, String str3) {
        o oVarA = this.I.a(str3, false);
        if (oVarA != null && oVarA.d() && str2 != null && str2.equals(oVarA.c()) && oVarA.aq != null && oVarA.aq.get() != null) {
            String string = oVarA.aq.get().toString();
            Logger.d(J, "set previous activity click url, click activity: ", string, ", ad activity: ", oVarA.ad);
            String strA = BrandSafetyUtils.a(string, true);
            if (strA != null && !strA.equals(oVarA.B)) {
                Logger.d(J, "set previous activity click url - detected URL for click in previous activity (not yet destroyed), url: ", str);
                if (oVarA.c(str)) {
                    c(oVarA, "setPreviousActivityClickUrl");
                }
            }
        }
    }

    private void a(final o oVar, final View view, final Activity activity) {
        try {
            if (oVar == null || activity == null) {
                Logger.d(J, "taking screenshot, currentActivityInterstitial or activity are null");
                return;
            }
            CreativeInfo creativeInfoJ = oVar.j();
            if (creativeInfoJ != null && creativeInfoJ.aq()) {
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "taking screenshot, skip website endcard");
                return;
            }
            oVar.y++;
            Logger.d(J, "taking screenshot on UIThread, view=", view, ", isOnUiThread : ", Boolean.valueOf(com.safedk.android.utils.n.c()));
            if (ScreenshotHelper.a(oVar)) {
                Runnable runnable = new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.7
                    @Override // java.lang.Runnable
                    public void run() {
                        ScreenshotHelper.a(activity, oVar, view, SafeDK.getInstance().F());
                    }
                };
                Logger.d(J, "Taking screenshot - network supports copying bitmap using PC");
                com.safedk.android.utils.l.a(this.E, runnable);
            } else {
                activity.runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.8
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.d(InterstitialFinder.J, "taking screenshot - using old method");
                        Bitmap bitmapA = ScreenshotHelper.a(view, SafeDK.getInstance().E(), oVar);
                        if (bitmapA == null) {
                            oVar.F();
                            Logger.d(InterstitialFinder.J, "taking screenshot, black screenshot detected index = ", Integer.valueOf(oVar.E()));
                        } else {
                            InterstitialFinder.this.a(bitmapA, oVar);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.e(J, "taking screenshot taking screenshot exception:", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void a(final Bitmap bitmap, final c cVar) {
        this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.9
            @Override // java.lang.Runnable
            public void run() {
                InterstitialFinder interstitialFinder = InterstitialFinder.this;
                c cVar2 = cVar;
                interstitialFinder.a((o) cVar2, cVar2.c(), bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v25 */
    public void a(o oVar, String str, Bitmap bitmap) {
        long j;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z2;
        String str8;
        int i;
        l lVar;
        int i2;
        char c;
        boolean z3;
        boolean z4;
        int i3;
        String str9;
        boolean z5;
        if (bitmap != null) {
            BrandSafetyUtils.a aVarA = BrandSafetyUtils.a(str, bitmap);
            int iA = aVarA.a();
            BrandSafetyUtils.ScreenshotValidity screenshotValidityA = BrandSafetyUtils.a(str, aVarA);
            Logger.d(J, "process screenshot, screenshot validity = ", screenshotValidityA.name());
            if (screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_BLACK || screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_VERY_HIGH) {
                String str10 = J;
                oVar.F();
                Logger.d(str10, "process screenshot, black/uniform screenshot detected, index = ", Integer.valueOf(oVar.E()));
                return;
            }
            if (screenshotValidityA == BrandSafetyUtils.ScreenshotValidity.VALID) {
                String strA = BrandSafetyUtils.a(bitmap);
                Logger.d(J, "process screenshot found interstitial, hash = ", strA);
                AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
                if (adNetworkDiscoveryJ != null && !adNetworkDiscoveryJ.a(strA, this.R)) {
                    Logger.d(J, "process screenshot skipping file, not valid for ", str);
                    oVar.d("SkippedImageHash=" + strA);
                    return;
                }
                oVar.ah = BrandSafetyUtils.b(bitmap);
                String strN = oVar.n();
                Logger.d(J, "process screenshot impressionId is ", strN);
                String strA2 = BrandSafetyUtils.a(bitmap, BrandSafetyUtils.AdType.INTERSTITIAL, strA, str, strN, oVar.ah);
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "process screenshot screenshot file created, filename = ", strA2);
                long jC = BrandSafetyUtils.c(strA2);
                float f = (iA / 1000.0f) * 100.0f;
                if (adNetworkDiscoveryJ != null && jC < adNetworkDiscoveryJ.a(oVar.j())) {
                    Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "process screenshot file size too small ", Long.valueOf(jC), " (bytes). This image will not be used");
                    BrandSafetyUtils.d(strA2);
                    return;
                }
                Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "process screenshot stored file size is ", Long.valueOf(jC), " bytes, counter is ", Integer.valueOf(oVar.y), ", uniform pixel count is ", Integer.valueOf(iA), " (", Float.valueOf(f), "%)");
                int size = this.C.size();
                if (!d(strA, strN)) {
                    if (size >= SafeDK.getInstance().J()) {
                        j = jC;
                        str2 = strA2;
                        if (!c(strA, strN)) {
                            Logger.d(J, "process screenshot no open slot for interstitial ", strA);
                            BrandSafetyUtils.d(str2);
                            str9 = null;
                            str3 = str9;
                        } else {
                            Logger.d(J, "process screenshot image ", strA, "_", strN, " is already scheduled for upload");
                        }
                    } else {
                        Logger.d(J, "process screenshot impressions to report size=", Integer.valueOf(size), ", max images to store=", Integer.valueOf(SafeDK.getInstance().J()));
                        if (oVar.ac == null) {
                            z5 = true;
                        } else if (oVar.ac.equals(strA)) {
                            z5 = false;
                        } else {
                            Logger.d(J, "process screenshot removing previous file : ", oVar.t);
                            BrandSafetyUtils.d(oVar.t);
                            z5 = true;
                        }
                        if (!z5) {
                            j = jC;
                            str2 = strA2;
                        } else {
                            Logger.d(J, "process screenshot keeping file of interstitial ", strA, ". file size is ", Long.valueOf(jC), " (bytes), orientation: ", oVar.ah);
                            j = jC;
                            str2 = strA2;
                            BrandSafetyUtils.a(oVar.t(), BrandSafetyUtils.AdType.INTERSTITIAL, strA, str, strN, oVar.ah);
                        }
                    }
                    str9 = strA;
                    str3 = str9;
                } else {
                    j = jC;
                    str2 = strA2;
                    Logger.d(J, "process screenshot not saving file for interstitial ", strA, "_", strN);
                    BrandSafetyUtils.d(str2);
                    if (d(strA, strN)) {
                        Logger.d(J, "process screenshot interstitial ", strA, "_", strN, " was already reported");
                    } else {
                        Logger.d(J, "process screenshot waiting to report stored interstitial ", oVar.ac);
                    }
                    if (oVar.ac != null) {
                        if (c(oVar.ac, oVar.n())) {
                            BrandSafetyUtils.d(oVar.t);
                        } else {
                            Logger.d(J, "process screenshot not deleting not best image ", oVar.t);
                        }
                    }
                    str3 = strA;
                }
                if (str3 == null) {
                    z = false;
                } else {
                    Logger.d(J, "process screenshot setting interstitial info data (previous hash = ", oVar.ac, ", current hash = ", str3, ")");
                    z = (oVar.ac == null || str3.equals(oVar.ac)) ? false : true;
                }
                if (oVar.ah.equals(BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED)) {
                    oVar.ah = BrandSafetyUtils.b(bitmap);
                }
                l lVarI = oVar.i();
                if (lVarI == null) {
                    str4 = m.t;
                    str5 = "processScreenshot";
                    str6 = "typ";
                    str7 = str2;
                    z2 = z;
                    str8 = J;
                    i = iA;
                    lVar = lVarI;
                } else {
                    lVarI.b(m.t, new m.a("typ", m.X));
                    Logger.d(J, "process screenshot setting image details: ", lVarI.c);
                    int i4 = oVar.y;
                    BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = oVar.ah;
                    str5 = "processScreenshot";
                    str4 = m.t;
                    str6 = "typ";
                    i = iA;
                    lVar = lVarI;
                    z2 = z;
                    str7 = str2;
                    str8 = J;
                    lVar.c = new k(str3, str2, j, iA, i4, screenShotOrientation, z2);
                    c(oVar, str5);
                }
                if (!oVar.ap) {
                    i2 = 1;
                    c = 0;
                } else {
                    i2 = 1;
                    oVar.at = true;
                    c = 0;
                    oVar.ap = false;
                    Logger.d(str8, "first candidate image sample, resetting resources collection cycle");
                }
                if (oVar.ac == null) {
                    Object[] objArr = new Object[i2];
                    objArr[c] = "process screenshot no previous hash to detect animation, keep sampling";
                    Logger.d(str8, objArr);
                    oVar.ac = str3;
                    oVar.t = str7;
                    oVar.u = oVar.ah;
                    return;
                }
                String str11 = str7;
                CreativeInfo creativeInfoJ = oVar.j();
                if (creativeInfoJ == null || !creativeInfoJ.D()) {
                    z3 = z2;
                } else {
                    z3 = z2;
                    if (z3) {
                        z4 = false;
                        Logger.d(str8, "process screenshot, shopping collage didn't finished loading");
                        if (!a(i, j) && z4) {
                            if (lVar != null) {
                                lVar.a(str4, new m.a(str6, m.Y));
                            }
                            k kVarM = oVar.m();
                            if (kVarM != null) {
                                kVarM.g = z3;
                                Logger.d(str8, "process screenshot setting interstitial is_animated field to ", Boolean.valueOf(z3));
                            }
                            if (TextUtils.isEmpty(str3)) {
                                i3 = 1;
                            } else {
                                if (oVar.ah.equals(BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED) && kVarM != null) {
                                    kVarM.f = BrandSafetyUtils.b(bitmap);
                                }
                                i3 = 1;
                                Logger.d(str8, "process screenshot - before reporting, debug info is: ", oVar.B());
                                c(oVar, str5);
                                oVar.e(true);
                            }
                            oVar.an = i3;
                            Object[] objArr2 = new Object[i3];
                            objArr2[0] = "final image sampled twice, not forcing resources collection";
                            Logger.d(str8, objArr2);
                            return;
                        }
                        oVar.ac = str3;
                        oVar.t = str11;
                        oVar.u = oVar.ah;
                        return;
                    }
                    Logger.d(str8, "process screenshot, shopping collage finished loading");
                }
                z4 = true;
                if (!a(i, j)) {
                }
                oVar.ac = str3;
                oVar.t = str11;
                oVar.u = oVar.ah;
                return;
            }
            Logger.d(J, Logger.FeatureTag.AD_CAPTURE, "process screenshot is not valid: ", screenshotValidityA.name(), ", pixel count: ", Integer.valueOf(iA), ", try again...");
            if (oVar.ab && oVar.i().k) {
                Logger.d(J, "process screenshot back from background - reset video completed indication to false");
                oVar.ab = false;
                oVar.i().k = false;
            }
        }
    }

    private boolean a(int i, int i2) {
        return i == BrandSafetyUtils.a() && i2 == BrandSafetyUtils.b();
    }

    private boolean a(int i, long j) {
        Logger.d(J, "should stop sampling started, maxUniformedPixelsCount=", Integer.valueOf(i), ", fileSize=", Long.valueOf(j), " (bytes), stopSamplingFileSize=", Long.valueOf(SafeDK.getInstance().K()));
        boolean z = BrandSafetyUtils.a(i) && j > SafeDK.getInstance().K();
        Logger.d(J, "should stop sampling returned ", Boolean.valueOf(z));
        return z;
    }

    @Override // com.safedk.android.internal.a
    public void g() {
        InterstitialInfoCollection interstitialInfoCollection = this.I;
        if (interstitialInfoCollection != null) {
            for (o oVar : interstitialInfoCollection.values()) {
                if (oVar != null && oVar.Z) {
                    oVar.a(m.z, new m.a[0]);
                    c(oVar, "onBackground");
                }
            }
        }
    }

    @Override // com.safedk.android.internal.a
    public void h() {
        ArrayList<o> arrayList;
        InterstitialInfoCollection interstitialInfoCollection = this.I;
        if (interstitialInfoCollection != null) {
            synchronized (interstitialInfoCollection) {
                arrayList = new ArrayList(this.I.values());
            }
            for (o oVar : arrayList) {
                if (oVar != null) {
                    oVar.a(m.A, new m.a[0]);
                    c(oVar, "onForeground");
                    if (!oVar.i().k) {
                        oVar.ab = true;
                    }
                }
            }
        }
    }

    private void a(List<WeakReference<WebView>> list, o oVar) {
        Iterator<WeakReference<WebView>> it = list.iterator();
        while (it.hasNext()) {
            WebView webView = it.next().get();
            if (webView != null) {
                String strA = BrandSafetyUtils.a((Class) webView.getClass());
                if (!TextUtils.isEmpty(strA) && !strA.equals(oVar.c()) && strA.equals(com.safedk.android.utils.h.h)) {
                    Logger.d(J, "identify scar-admob - webView is Admob: ", webView, ", current interstitial info: ", oVar);
                    oVar.T = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<WeakReference<WebView>> e(o oVar) {
        if (oVar == null || oVar.aq == null || oVar.aq.get() == null || oVar.am) {
            Logger.d(J, "scan for webViews activity is null, skipping");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Activity activity = oVar.aq.get();
        if (activity != null && BrandSafetyUtils.i(activity.getClass().getName())) {
            try {
                oVar.am = true;
                View viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                if (viewFindViewById != null) {
                    b((ViewGroup) viewFindViewById, arrayList);
                }
                oVar.am = false;
            } catch (Throwable th) {
                Logger.d(J, "caught exception: ", th);
            }
        }
        return arrayList;
    }

    public void a(String str, View view, long j) {
        if (CreativeInfoManager.a(str, AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
            int iHashCode = view.hashCode();
            Logger.d(J, "handle Ad Stage Switch Signal started, ", str, ",", view, ", hashCode : ", Integer.valueOf(iHashCode));
            o oVarQ = q(BrandSafetyUtils.a(view));
            if (oVarQ != null) {
                if (!oVarQ.aw.containsKey(Integer.valueOf(iHashCode)) && oVarQ.aw.size() <= oVarQ.g().size() + 1) {
                    oVarQ.aw.put(Integer.valueOf(iHashCode), Long.valueOf(j));
                    Logger.d(J, "handle Ad Stage Switch Signal added to set, ts : ", Long.valueOf(j));
                }
                Logger.d(J, "handle Ad Stage Switch Signal, current stage : ", Integer.valueOf(oVarQ.aw.size()), ", keys : ", oVarQ.aw);
                if (oVarQ.aw.size() >= oVarQ.g().size() && !oVarQ.i().k) {
                    Logger.d(J, "handle Ad Stage Switch Signal, end card detected, eov ? ", Boolean.valueOf(oVarQ.i().k));
                    if (!oVarQ.i().k) {
                        m(str);
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.d(J, "handle Ad Stage Switch Signal interstitialInfo not found ");
            return;
        }
        Logger.d(J, "handle Ad Stage Switch Signal, config does not allow this feature for this sdk. skipping.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v2 */
    public void f(final o oVar) {
        String strC;
        String str;
        String str2;
        String str3;
        String str4;
        View view;
        Object obj;
        int i;
        AdNetworkDiscovery adNetworkDiscovery;
        int i2 = "scan for webViews - exit scanning";
        if (oVar == null || oVar.aq == null || oVar.aq.get() == null || oVar.am) {
            Logger.d(J, "scan for webViews activity is null, skipping");
            return;
        }
        Activity activity = oVar.aq.get();
        Object[] objArr = new Object[6];
        objArr[0] = "scan for webViews started, activity: ";
        objArr[1] = activity == null ? AbstractJsonLexerKt.NULL : activity.toString();
        objArr[2] = ", currentActivityInterstitial.resourceMatching: ";
        objArr[3] = oVar.J;
        objArr[4] = ", isOnUiThread = ";
        objArr[5] = Boolean.valueOf(com.safedk.android.utils.n.c());
        Logger.d(J, objArr);
        if (activity == null || !BrandSafetyUtils.i(activity.getClass().getName())) {
            if (oVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT) {
                try {
                    Logger.d(J, "scan for webViews : resourceMatching DEFAULT");
                    if (oVar.j() != null) {
                        View viewF = oVar.j().f();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList2.add(BrandSafetyUtils.a(viewF));
                        arrayList3.add("h1c1:" + viewF);
                        strC = oVar.c() != null ? oVar.c() : "";
                        String str5 = strC;
                        a(oVar, strC, (ViewGroup) viewF, arrayList, arrayList2, arrayList3, 1);
                        Logger.d(J, "scan for webViews resourceMatching DEFAULT found viewHierarchy ", arrayList3);
                        if (oVar.x() != null) {
                            Logger.d(J, "scan for webViews resourceMatching DEFAULT previous ViewsHierarchy size :  ", Integer.valueOf(oVar.x().size()), " , current : ", Integer.valueOf(arrayList2.size()));
                            long jA = CreativeInfoManager.a(str5, AdNetworkConfiguration.NUMBER_OF_VIEWS_REMOVED_IN_FULL_SCREEN_AD_THAT_INDICATES_EOV, 0L);
                            if (jA > 0 && oVar.x().size() >= ((long) arrayList2.size()) + jA) {
                                Logger.d(J, "scan for webViews resourceMatching DEFAULT End of video detected");
                                a(str5, BrandSafetyUtils.a(viewF), true, "native");
                            }
                        } else {
                            oVar.a("add", new m.a(m.L, "none"));
                        }
                        oVar.a(arrayList2);
                    }
                    Logger.d(J, "scan for webViews resourceMatching DEFAULT exit scanning");
                    oVar.am = false;
                    return;
                } catch (Throwable th) {
                    try {
                        Logger.e(J, "scan for webViews resourceMatching DEFAULT exception : ", th);
                        Logger.d(J, "scan for webViews resourceMatching DEFAULT exit scanning");
                        oVar.am = false;
                        return;
                    } catch (Throwable th2) {
                        Logger.d(J, "scan for webViews resourceMatching DEFAULT exit scanning");
                        oVar.am = false;
                        throw th2;
                    }
                }
            }
            return;
        }
        try {
            oVar.am = true;
            try {
                try {
                    View viewFindViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                    AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(oVar.c());
                    strC = oVar.c() != null ? oVar.c() : "";
                    if (adNetworkDiscoveryJ == null) {
                        Logger.d(J, "scan for webViews - exit scanning");
                        oVar.am = false;
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (viewFindViewById != null) {
                        arrayList5.add(BrandSafetyUtils.a(viewFindViewById));
                        arrayList6.add("h1c1:" + viewFindViewById);
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
                        view = viewFindViewById;
                        adNetworkDiscovery = adNetworkDiscoveryJ;
                        str = "ad_format";
                        str2 = "add";
                        str4 = "none";
                        obj = "scan for webViews - exit scanning";
                        str3 = m.L;
                        i = 2;
                        a(oVar, strC, viewGroup, arrayList4, arrayList5, arrayList6, 1);
                        a(arrayList4, oVar);
                        Logger.printFullVerboseLog(J, "scan for webViews found views hierarchy : ", arrayList6);
                    } else {
                        str = "ad_format";
                        str2 = "add";
                        str3 = m.L;
                        str4 = "none";
                        view = viewFindViewById;
                        obj = "scan for webViews - exit scanning";
                        i = 2;
                        adNetworkDiscovery = adNetworkDiscoveryJ;
                    }
                    if (oVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP) {
                        String strL = oVar.j() != null ? oVar.j().L() : null;
                        Iterator<String> it = arrayList5.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            String next = it.next();
                            if (CreativeInfoManager.d.remove(next)) {
                                Object[] objArr2 = new Object[i];
                                objArr2[0] = "scan for webViews - video start received for ";
                                objArr2[1] = next;
                                Logger.d(J, objArr2);
                                oVar.i().l = true;
                                break;
                            }
                        }
                        final WeakReference<WebView> weakReferenceA = adNetworkDiscovery.a((List<WeakReference<WebView>>) arrayList4, strL);
                        if (weakReferenceA == null || weakReferenceA.get() == null) {
                            String str6 = str3;
                            Logger.d(J, "scan for webViews - WebView not found");
                            if (oVar.m == null) {
                                oVar.a(str2, new m.a(str6, str4));
                            }
                            oVar.a(arrayList5);
                        } else {
                            oVar.a(arrayList5);
                            oVar.b(arrayList4);
                            final String strA = BrandSafetyUtils.a((Object) weakReferenceA.get());
                            if (oVar.K == null) {
                                a(strA, str2, new m.a(str3, strA));
                            }
                            SafeDKWebAppInterface.a(strA);
                            if (oVar.K != null && oVar.K.equals(strA)) {
                                Logger.d(J, obj);
                                oVar.am = false;
                                return;
                            }
                            Object[] objArr3 = new Object[i];
                            objArr3[0] = "scan for webViews found ";
                            objArr3[1] = weakReferenceA.get();
                            Logger.d(J, objArr3);
                            if (this.G != null) {
                                Iterator<v> it2 = this.G.iterator();
                                while (it2.hasNext()) {
                                    it2.next().a(weakReferenceA);
                                }
                            }
                            boolean zA = CreativeInfoManager.a(oVar.c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                            Object[] objArr4 = new Object[i];
                            objArr4[0] = "scan for webViews, should detect multiple ads by web view change? ";
                            objArr4[1] = Boolean.valueOf(zA);
                            Logger.d(J, objArr4);
                            if (zA && oVar.K != null && !oVar.K.equals(strA)) {
                                e(oVar, strA);
                            }
                            oVar.K = strA;
                            oVar.i().a(strA);
                            Object[] objArr5 = new Object[i];
                            objArr5[0] = "scan for webViews address set to ";
                            objArr5[1] = strA;
                            Logger.d(J, objArr5);
                            for (l lVar : oVar.g()) {
                                CreativeInfo creativeInfoJ = lVar.j();
                                if (creativeInfoJ != null) {
                                    Object[] objArr6 = new Object[i];
                                    objArr6[0] = "scan for webViews - current ci is: ";
                                    objArr6[1] = creativeInfoJ.aa();
                                    Logger.d(J, objArr6);
                                }
                                if (arrayList5.contains(lVar.b())) {
                                    Object[] objArr7 = new Object[i];
                                    objArr7[0] = "scan for webViews attempting to collect resources for ";
                                    objArr7[1] = strA;
                                    Logger.d(J, objArr7);
                                    com.safedk.android.analytics.brandsafety.creatives.g.a(oVar.c(), strA, lVar);
                                } else if (creativeInfoJ != null) {
                                    Object[] objArr8 = new Object[4];
                                    objArr8[0] = "scan for webViews skip resources collection for address: ";
                                    objArr8[1] = strA;
                                    objArr8[i] = ", CI: ";
                                    objArr8[3] = creativeInfoJ.aa();
                                    Logger.d(J, objArr8);
                                }
                                if (creativeInfoJ == null) {
                                    Object[] objArr9 = new Object[i];
                                    objArr9[0] = "scan for webViews will check for pending CIs for package ";
                                    objArr9[1] = oVar.c();
                                    Logger.d(J, objArr9);
                                    Iterator<p> it3 = a(oVar.c(), oVar).iterator();
                                    while (it3.hasNext()) {
                                        b(it3.next(), oVar);
                                    }
                                }
                            }
                            if (adNetworkDiscovery.d() != null && adNetworkDiscovery.d().a(AdNetworkConfiguration.APP_OPEN_IMPRESSION_TRACKING_ENABLED, false) && oVar.A != null) {
                                String str7 = str;
                                if (oVar.A.containsKey(str7) && oVar.A.getString(str7).equals(BrandSafetyUtils.l)) {
                                    final AdNetworkDiscovery adNetworkDiscovery2 = adNetworkDiscovery;
                                    this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.10
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            WeakReference weakReference = weakReferenceA;
                                            if (weakReference != null && weakReference.get() != null) {
                                                List<CreativeInfo> listA = adNetworkDiscovery2.a(new WeakReference<>((View) weakReferenceA.get()), (String) null, BrandSafetyUtils.AdType.INTERSTITIAL);
                                                if (listA != null) {
                                                    for (CreativeInfo creativeInfo : listA) {
                                                        Logger.printFullVerboseLog(InterstitialFinder.J, "scan for webViews ci returned : ", creativeInfo.aa());
                                                        if (creativeInfo.n() == null) {
                                                            creativeInfo.h(oVar.L);
                                                        }
                                                        if (oVar.A != null && oVar.A.containsKey("ad_format")) {
                                                            BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(oVar.A);
                                                            creativeInfo.a(adFormatTypeA);
                                                            oVar.d("ad_type_upd(scnFrWVs):" + adFormatTypeA);
                                                            Logger.d(InterstitialFinder.J, "scan for webViews ad_format set to  : ", adFormatTypeA);
                                                        }
                                                        InterstitialFinder.this.a(new p(creativeInfo, CreativeInfo.n, null, strA));
                                                    }
                                                    return;
                                                }
                                                Logger.d(InterstitialFinder.J, "scan for webViews ci not found by View");
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    } else {
                        String str8 = str4;
                        String str9 = str3;
                        if (view != null && oVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                            WeakReference<WebView> weakReferenceA2 = adNetworkDiscovery.a((List<WeakReference<WebView>>) arrayList4, (String) null);
                            if (weakReferenceA2 == null || weakReferenceA2.get() == null) {
                                Logger.d(J, "scan for webViews (DIRECT_CREATIVE_INFO) - WebView not found");
                            } else {
                                String strA2 = BrandSafetyUtils.a((Object) weakReferenceA2.get());
                                if (oVar.K == null) {
                                    a(strA2, str2, new m.a(str9, strA2));
                                }
                                Object[] objArr10 = new Object[i];
                                objArr10[0] = "scan for webViews found (DIRECT_CREATIVE_INFO) ";
                                objArr10[1] = strA2;
                                Logger.d(J, objArr10);
                                oVar.K = strA2;
                                oVar.i().a(strA2);
                                l lVarI = oVar.i();
                                if (lVarI != null) {
                                    Object[] objArr11 = new Object[i];
                                    objArr11[0] = "scan for webViews (DIRECT_CREATIVE_INFO) attempting to collect resources for ";
                                    objArr11[1] = strA2;
                                    Logger.d(J, objArr11);
                                    com.safedk.android.analytics.brandsafety.creatives.g.a(oVar.c(), strA2, lVarI);
                                }
                                oVar.a(arrayList5);
                            }
                        } else if (oVar.J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT) {
                            if (oVar.m == null) {
                                oVar.a(str2, new m.a(str9, str8));
                            }
                            oVar.a(arrayList5);
                        }
                    }
                    Logger.d(J, obj);
                    oVar.am = false;
                    return;
                } catch (RuntimeException e) {
                    Logger.d(J, "Window/layout not ready yet, skipping.", e.getMessage());
                    Logger.d(J, "scan for webViews - exit scanning");
                    oVar.am = false;
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            i2 = 2;
        }
        try {
            Object[] objArr12 = new Object[i2];
            objArr12[0] = "scan for webViews execution: ";
            objArr12[1] = th;
            Logger.e(J, objArr12);
            Logger.d(J, "scan for webViews - exit scanning");
            oVar.am = false;
        } catch (Throwable th5) {
            Logger.d(J, "scan for webViews - exit scanning");
            oVar.am = false;
            throw th5;
        }
    }

    private void e(o oVar, String str) {
        Logger.d(J, "handle web view change, web view change detected from: ", oVar.K, ", to: ", str, ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        l lVarI = oVar.i();
        if (lVarI != null && lVarI.j() != null && !lVarI.j().an()) {
            lVarI.j().ao();
            String strH = lVarI.j().h();
            if (strH != null) {
                lVarI.j().e(strH + CreativeInfo.aI);
            }
        }
        oVar.g().add(new l(UUID.randomUUID().toString(), str));
        Logger.d(J, "handle WebView Change - new Impression info object created. number of impressions in ad : ", Integer.valueOf(oVar.g().size()));
        if (oVar.D == null) {
            oVar.D = UUID.randomUUID().toString();
        }
        oVar.af = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final o oVar, final Activity activity) {
        this.E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.2
            @Override // java.lang.Runnable
            public void run() {
                BrandSafetyUtils.AdType adTypeB;
                BrandSafetyUtils.AdType adTypeA;
                ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
                String strB = BrandSafetyUtils.b(activity.getClass());
                try {
                    if (oVar != null && oVar.k().isEmpty() && CreativeInfoManager.b(strB) == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP && oVar.A != null && oVar.A.containsKey("ad_format") && oVar.A.get("ad_format") != null && CreativeInfoManager.a(strB, AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false)) {
                        String strY = oVar.y();
                        BrandSafetyEvent.AdFormatType adFormatTypeA = BrandSafetyUtils.a(oVar.A);
                        Logger.d(InterstitialFinder.J, "try to find CI, ad format = ", adFormatTypeA, ", placement = ", strY, ", activity sdk = ", strB);
                        List<CreativeInfo> listB = InterstitialFinder.this.b(viewGroup, strB);
                        if (listB != null) {
                            Logger.d(InterstitialFinder.J, "try to find CI, updating ad format value to ", adFormatTypeA);
                            InterstitialFinder.this.a(activity, oVar);
                            for (CreativeInfo creativeInfo : listB) {
                                if (creativeInfo.I() != null && adFormatTypeA != null && (adTypeB = BrandSafetyUtils.b(creativeInfo.I())) != (adTypeA = BrandSafetyUtils.a(adFormatTypeA))) {
                                    Logger.d(InterstitialFinder.J, "try to find CI, skipping CI due to incompatible ad type - CI:", adTypeB, ", max: ", adTypeA);
                                } else {
                                    creativeInfo.a(adFormatTypeA);
                                    oVar.d("ad_type_upd(tryTFndCI):" + adFormatTypeA);
                                    creativeInfo.h(oVar.A.getString("id"));
                                    creativeInfo.j(oVar.A.getString(BrandSafetyEvent.k));
                                    Logger.d(InterstitialFinder.J, "try to find CI - ci event id : ", creativeInfo.n(), ", placement id : ", creativeInfo.F());
                                    InterstitialFinder.this.a(new p(creativeInfo, CreativeInfo.n));
                                }
                            }
                            return;
                        }
                        Logger.d(InterstitialFinder.J, "try to find CI - did not find CIs for event id: ", oVar.L);
                    }
                } catch (Throwable th) {
                    Logger.d(InterstitialFinder.J, "Exception while attempting to find CI : ", th.getMessage(), th);
                }
            }
        });
    }

    public void a(o oVar, String str, String str2) {
        oVar.aj = new h(System.currentTimeMillis(), str, null, str2);
    }

    public void g(String str, String str2) {
        Logger.d(J, "set current interstitial downstream struct started");
        List<o> listA = this.I.a(str);
        if (listA.size() == 1) {
            o oVar = listA.get(0);
            if (oVar != null) {
                List<CreativeInfo> listK = oVar.k();
                if (!listK.isEmpty() && str2 != null) {
                    for (CreativeInfo creativeInfo : listK) {
                        String strH = creativeInfo.h();
                        if (strH != null && !strH.endsWith(str2)) {
                            creativeInfo.e(strH + "/" + str2);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        Logger.d(J, "set current interstitial downstream struct, number of Infos for ", str, " is ", Integer.valueOf(listA.size()), ", cannot set downstream struct");
    }

    public void s(String str) {
        List<CreativeInfo> listK;
        Logger.d(J, "stop collecting resources started");
        List<o> listA = this.I.a(str);
        if (listA.size() == 1) {
            o oVar = listA.get(0);
            if (oVar != null && (listK = oVar.k()) != null && !listK.isEmpty()) {
                for (CreativeInfo creativeInfo : listK) {
                    String strH = creativeInfo.h();
                    if (strH != null && strH.contains(PangleCreativeInfo.E)) {
                        creativeInfo.a(true);
                    }
                }
                return;
            }
            return;
        }
        Logger.d(J, "stop collecting resources, number of Infos for ", str, " is ", Integer.valueOf(listA.size()), ", cannot stop collecting resources");
    }

    private class b implements Runnable {
        private final String b;
        private boolean c;
        private boolean d = true;
        private int e = 0;
        private boolean f = true;

        public b(String str, String str2) {
            boolean z = true;
            this.b = str;
            if (!CreativeInfoManager.a(str2, AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, false) && !CreativeInfoManager.a(str2, AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false)) {
                z = false;
            }
            this.c = z;
        }

        private void a(o oVar) {
            Object[] objArr = new Object[8];
            objArr[0] = "scan for screenshots, info ";
            objArr[1] = oVar.L;
            objArr[2] = ", isCancelled = ";
            objArr[3] = oVar.al != null ? Boolean.valueOf(oVar.al.isCancelled()) : "?";
            objArr[4] = ", isDone = ";
            objArr[5] = oVar.al != null ? Boolean.valueOf(oVar.al.isDone()) : "?";
            objArr[6] = ", isOnUiThread = ";
            objArr[7] = Boolean.valueOf(com.safedk.android.utils.n.c());
            Logger.d(InterstitialFinder.J, objArr);
            if (oVar.j() == null && oVar.aq != null && oVar.aq.get() != null && CreativeInfoManager.a(BrandSafetyUtils.b(oVar.aq.get().getClass()), AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false)) {
                Logger.d(InterstitialFinder.J, "scan for screenshots, info ", oVar.L, " calling tryToFindCI");
                InterstitialFinder.this.b(oVar, oVar.aq.get());
            }
            if (oVar.aq != null && oVar.aq.get() != null) {
                Logger.d(InterstitialFinder.J, "scan for screenshots, activity sdk is ", BrandSafetyUtils.b(oVar.aq.get().getClass()));
            }
            if (!oVar.E && oVar.y == 2) {
                InterstitialFinder.this.c(oVar, "scanForScreenshots");
            }
            if (oVar.af) {
                Logger.d(InterstitialFinder.J, "scan for screenshots, request to stop taking screenshots has been received, skipping.");
            } else {
                InterstitialFinder.this.a(oVar);
            }
            CreativeInfo creativeInfoJ = oVar.j();
            if (oVar.y != 120 && (creativeInfoJ == null || !creativeInfoJ.aq())) {
                InterstitialFinder.this.f(oVar);
                if (oVar.k().isEmpty()) {
                    Logger.d(InterstitialFinder.J, "scan for screenshots, checking for pending CIs");
                    for (p pVar : InterstitialFinder.this.a(oVar.v, oVar)) {
                        if (pVar != null && pVar.a != null) {
                            Logger.d(InterstitialFinder.J, "scan for screenshots, calling set CI");
                            InterstitialFinder.this.b(pVar, oVar);
                        }
                    }
                    return;
                }
                return;
            }
            if (creativeInfoJ == null || !creativeInfoJ.aq()) {
                Logger.d(InterstitialFinder.J, "scan for screenshots, max number of screenshots threshold reached, stop taking screenshots for event id ", this.b);
            } else {
                Logger.d(InterstitialFinder.J, "scan for screenshots, website end card detected, stop taking screenshots for event id ", this.b);
            }
            this.d = false;
        }

        private void a(o oVar, boolean z, boolean z2) {
            try {
                List<Integer> listB = com.safedk.android.internal.d.B();
                List<Integer> listD = com.safedk.android.internal.d.D();
                boolean z3 = z || listB.contains(Integer.valueOf(this.e));
                boolean z4 = z2 || listD.contains(Integer.valueOf(this.e));
                if ((z3 || z4) && com.safedk.android.utils.n.a((Reference<?>) oVar.aq)) {
                    Logger.d(InterstitialFinder.J, "inject periodic script, cycle: ", Integer.valueOf(this.e));
                    String str = oVar.v;
                    List<WeakReference<WebView>> listB2 = InterstitialFinder.this.b(com.safedk.android.analytics.brandsafety.b.a((ViewGroup) oVar.aq.get().getWindow().getDecorView().findViewById(R.id.content)));
                    AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
                    if (adNetworkDiscoveryJ != null) {
                        WeakReference<WebView> weakReferenceA = adNetworkDiscoveryJ.a(listB2, (String) null);
                        Object[] objArr = new Object[2];
                        objArr[0] = "inject periodic script, webView: ";
                        objArr[1] = weakReferenceA != null ? weakReferenceA.get() : AbstractJsonLexerKt.NULL;
                        Logger.d(InterstitialFinder.J, objArr);
                        if (com.safedk.android.utils.n.a((Reference<?>) weakReferenceA)) {
                            com.safedk.android.analytics.brandsafety.creatives.b bVarK = CreativeInfoManager.k(str);
                            String strA = BrandSafetyUtils.a((Object) weakReferenceA.get());
                            boolean z5 = weakReferenceA.get().getVisibility() == 0;
                            if (!z5) {
                                Logger.d(InterstitialFinder.J, "webView: ", weakReferenceA.get(), " is not visible - will not collect resources in this cycle");
                            }
                            if (z3 && bVarK.b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN) && z5) {
                                List<String> listX = oVar.x();
                                if (strA != null && listX != null && !listX.contains(strA)) {
                                    listX.add(strA);
                                    oVar.a(listX);
                                }
                                SafeDKWebAppInterface.a(str, weakReferenceA.get(), SafeDKWebAppInterface.b(str, strA, oVar.w()));
                            }
                            if (z4 && bVarK.b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES)) {
                                String str2 = "javascript:" + SafeDKWebAppInterface.c(str, strA);
                                if (str2 != null) {
                                    SafeDKWebAppInterface.a(str, weakReferenceA.get(), str2);
                                }
                            }
                        }
                    }
                    if (this.e >= listB.get(listB.size() - 1).intValue() && this.e >= listD.get(listD.size() - 1).intValue()) {
                        Logger.d(InterstitialFinder.J, "inject periodic script, reached or surpassed last interval: ", Integer.valueOf(this.e), " for wither eresources collection intervals or video observer intervals");
                        this.c = false;
                    }
                }
                this.e++;
            } catch (Throwable th) {
                Logger.e(InterstitialFinder.J, "interstitial finder task execution: ", th.getMessage(), th);
            }
        }

        private void b(o oVar) {
            try {
                if (com.safedk.android.utils.n.a((Reference<?>) oVar.aq)) {
                    String str = oVar.v;
                    List<WeakReference<WebView>> listB = InterstitialFinder.this.b(com.safedk.android.analytics.brandsafety.b.a((ViewGroup) oVar.aq.get().getWindow().getDecorView().findViewById(R.id.content)));
                    AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
                    if (adNetworkDiscoveryJ != null) {
                        WeakReference<WebView> weakReferenceA = adNetworkDiscoveryJ.a(listB, (String) null);
                        Object[] objArr = new Object[2];
                        objArr[0] = "inject dsp pp click detection script, webView: ";
                        objArr[1] = weakReferenceA != null ? weakReferenceA.get() : AbstractJsonLexerKt.NULL;
                        Logger.d(InterstitialFinder.J, objArr);
                        if (com.safedk.android.utils.n.a((Reference<?>) weakReferenceA)) {
                            String strA = BrandSafetyUtils.a((Object) weakReferenceA.get());
                            if (!(weakReferenceA.get().getVisibility() == 0)) {
                                Logger.d(InterstitialFinder.J, "inject dsp pp click detection script webView: ", weakReferenceA.get(), " is not visible - will not inject");
                                return;
                            }
                            SafeDKWebAppInterface.a(str, weakReferenceA.get(), SafeDKWebAppInterface.b(str, strA));
                            this.f = false;
                            Logger.d(InterstitialFinder.J, "inject dsp pp click detection script webView: ", weakReferenceA.get(), " injected");
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.e(InterstitialFinder.J, "nject dsp pp click detection interstitial finder task execution: ", th.getMessage(), th);
            }
        }

        private CreativeInfo c(o oVar) {
            Object th;
            CreativeInfo creativeInfoA;
            AdNetworkDiscovery adNetworkDiscoveryJ;
            l lVarI;
            try {
                String str = oVar.v;
                Logger.d(InterstitialFinder.J, Logger.FeatureTag.CI_MATCHING, "try periodic ci matching, sdk: ", str, ", event id: ", oVar.L);
                if (str == null || (adNetworkDiscoveryJ = CreativeInfoManager.j(str)) == null || (lVarI = oVar.i()) == null || lVarI.n == null || lVarI.n.isEmpty()) {
                    return null;
                }
                creativeInfoA = adNetworkDiscoveryJ.a(lVarI.n);
                if (creativeInfoA != null) {
                    try {
                        creativeInfoA.a(CreativeInfo.l, null, null);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return creativeInfoA;
            } catch (Throwable th3) {
                th = th3;
                creativeInfoA = null;
            }
            Logger.e(InterstitialFinder.J, "interstitial finder task execution: ", th);
            return creativeInfoA;
        }

        @Override // java.lang.Runnable
        public void run() {
            CreativeInfo creativeInfoC;
            try {
                if (this.b == null) {
                    Logger.d(InterstitialFinder.J, "interstitial finder task, event id is null, skipping.");
                    return;
                }
                o oVar = InterstitialFinder.this.I.get(this.b);
                if (oVar == null) {
                    Logger.d(InterstitialFinder.J, "interstitial finder task, did not find interstitial info for event id: ", this.b);
                    return;
                }
                if (oVar.at) {
                    Logger.d(InterstitialFinder.J, "interstitial finder task, restart periodic script injection");
                    this.e = 0;
                    this.c = CreativeInfoManager.a(oVar.v, AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true) || CreativeInfoManager.a(oVar.v, AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false);
                    oVar.at = false;
                }
                if (this.d && !oVar.an) {
                    a(oVar);
                }
                if (this.c) {
                    a(oVar, false, false);
                }
                if (this.f) {
                    b(oVar);
                }
                com.safedk.android.analytics.brandsafety.creatives.g.a((List<WeakReference<WebView>>) InterstitialFinder.this.e(oVar), oVar);
                if (oVar.j() == null && (creativeInfoC = c(oVar)) != null) {
                    creativeInfoC.g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.c()));
                    creativeInfoC.b(oVar.K, WebView.class.getCanonicalName());
                    InterstitialFinder.this.a(new p(creativeInfoC, creativeInfoC.X()), oVar);
                }
            } catch (Throwable th) {
                Logger.e(InterstitialFinder.J, "interstitial finder task execution: ", th);
            }
        }
    }

    private class a {
        String a;
        String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            a aVar = (a) o;
            boolean zEquals = this.a.equals(aVar.a);
            String str = this.b;
            if (str != null) {
                return zEquals && str.equals(aVar.b);
            }
            return zEquals;
        }

        public int hashCode() {
            if (this.b != null) {
                return this.a.hashCode() * this.b.hashCode();
            }
            return this.a.hashCode();
        }

        public String toString() {
            return "{placementId=" + this.a + ", eventId=" + this.b + "}";
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append("_");
            String str2 = this.b;
            sb.append(str2 != null ? str2 : "");
            return sb.toString();
        }
    }

    private static View a(ViewGroup viewGroup, String str) {
        Logger.d(J, "find views ", viewGroup.toString());
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.d(J, "find views child ", childAt.toString());
            if (str != null && childAt.getClass().getName().equals(str)) {
                Logger.d(J, "find views found ", str, " : ", childAt.toString());
                return childAt;
            }
            if (childAt instanceof ViewGroup) {
                return a((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<CreativeInfo> b(ViewGroup viewGroup, String str) {
        List<CreativeInfo> listA;
        Logger.d(J, "get creative info from ad view started : ", viewGroup.toString(), ", isOnUiThread = ", Boolean.valueOf(com.safedk.android.utils.n.c()));
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.d(J, "get creative info from ad view - child ", childAt.toString());
            AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(str);
            if (adNetworkDiscoveryJ != null && (listA = adNetworkDiscoveryJ.a(new WeakReference<>(childAt), (String) null, BrandSafetyUtils.AdType.INTERSTITIAL)) != null) {
                for (CreativeInfo creativeInfo : listA) {
                    creativeInfo.a((Object) childAt);
                    creativeInfo.u("ci_source_sdk_class=" + childAt.getClass().getName());
                    Logger.d(J, Logger.FeatureTag.CI_MATCHING, "get creative info from ad view - ci found, object : ", childAt.toString());
                }
                return listA;
            }
            if (childAt instanceof ViewGroup) {
                return b((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    public static void a(View view, int i) {
        Logger.d(J, "find views view : ", new String(new char[i * 2]).replace("\u0000", "-"), view.getClass().toString(), new StringBuilder().toString());
    }

    @Override // com.safedk.android.analytics.brandsafety.f
    public void b(l lVar) {
        a(lVar);
        synchronized (this.C) {
            Logger.printFullVerboseLog(J, "adInfoCollectionForUpload count = ", Integer.valueOf(this.C.size()), " : ", this.C);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean a(String str, z zVar) {
        c cVarB = b(str, zVar);
        if (cVarB instanceof o) {
            c((o) cVarB, "handleWebsiteOpened");
            return true;
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public boolean b(String str, String str2, String str3) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void c(String str, String str2, String str3) {
        o oVarA = this.I.a(str, false);
        if (oVarA == null) {
            Logger.d(J, "pass message to ad info - info is null");
            return;
        }
        if (com.safedk.android.analytics.brandsafety.b.y.equals(str3)) {
            oVarA.a(str2, true);
        } else {
            oVarA.d(str2);
        }
        Logger.d(J, "pass message to ad info - message: ", str2, " has passed to info: ", oVarA);
    }

    public boolean i() {
        synchronized (this.I) {
            Iterator<o> it = this.I.values().iterator();
            while (it.hasNext()) {
                if (!it.next().U) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.b, com.safedk.android.analytics.brandsafety.a
    public void a(c cVar, String str, boolean z) {
        if (cVar instanceof o) {
            c((o) cVar, str);
        }
    }
}
