package com.thinkup.network.admob;

import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.smartdigimkt.m6.a;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUBidRequestInfoListener;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.n.mo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AdMobTUInitManager extends TUInitMediation {
    private static final String m0 = "AdMobTUInitManager";
    private static volatile AdMobTUInitManager mm;
    long m;
    private boolean mn;
    long n;
    private boolean n0;
    Context o;
    long o0;
    String om;
    long oo;
    private int no = 0;
    private Map<String, Object> nm = new ConcurrentHashMap();
    volatile int on = 0;
    private boolean mo = false;

    private Bundle m(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat, boolean z) {
        AdSize adSizeO;
        Context context2;
        Context context3;
        Bundle bundle = new Bundle();
        try {
            if (map.containsKey("gdpr_consent")) {
                if (((Boolean) map.get("gdpr_consent")).booleanValue()) {
                    bundle.putString("npa", "0");
                } else {
                    bundle.putString("npa", "1");
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (this.mn) {
                bundle.putString("rdp", "1");
                if (this.on != 1 && (context3 = this.o) != null) {
                    PreferenceManager.getDefaultSharedPreferences(context3).edit().putInt("gad_rdp", 1).apply();
                    this.on = 1;
                }
            } else if (this.on == 1 && (context2 = this.o) != null) {
                PreferenceManager.getDefaultSharedPreferences(context2).edit().remove("gad_rdp").apply();
                this.on = 0;
            }
        } catch (Throwable unused2) {
        }
        if (z) {
            bundle.putString("query_info_type", "requester_type_2");
            if (adFormat == AdFormat.BANNER && (adSizeO = AdmobTUConst.o(context, map2, map)) != null) {
                bundle.putInt("adaptive_banner_w", adSizeO.getWidth());
                bundle.putInt("adaptive_banner_h", adSizeO.getHeight());
            }
        }
        int intFromMap = TUInitMediation.getIntFromMap(map, "admob_clbn_sw", 1);
        if (adFormat == AdFormat.BANNER) {
            if (intFromMap == 2) {
                bundle.putString("collapsible", "bottom");
            } else if (intFromMap == 3) {
                bundle.putString("collapsible", ViewHierarchyConstants.DIMENSION_TOP_KEY);
            }
        }
        if (map.containsKey("admob_hybrid_status")) {
            bundle.putBoolean("is_hybrid_setup", TUInitMediation.getBooleanFromMap(map, "admob_hybrid_status", false));
        }
        String stringFromMap = TUInitMediation.getStringFromMap(map, "mediation_request_id", "");
        if (!TextUtils.isEmpty(stringFromMap)) {
            bundle.putString("placement_req_id", stringFromMap);
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[Catch: all -> 0x000c, TryCatch #3 {all -> 0x000c, blocks: (B:4:0x0002, B:7:0x0008, B:10:0x000f, B:18:0x0033, B:20:0x003b, B:26:0x0049, B:27:0x004c, B:29:0x0054, B:30:0x00c1, B:31:0x00c3, B:21:0x0040), top: B:49:0x0002, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6 A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #2 {all -> 0x00ca, blocks: (B:3:0x0001, B:33:0x00c6, B:36:0x00cc, B:37:0x00cd, B:4:0x0002, B:7:0x0008, B:10:0x000f, B:18:0x0033, B:20:0x003b, B:26:0x0049, B:27:0x004c, B:29:0x0054, B:30:0x00c1, B:31:0x00c3, B:21:0x0040), top: B:48:0x0001, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.core.api.MediationInitCallback r7, java.util.Map<java.lang.String, java.lang.Object> r8, android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdMobTUInitManager.o(com.thinkup.core.api.MediationInitCallback, java.util.Map, android.content.Context):void");
    }

    public boolean isLowestFor2400() {
        try {
            return Integer.parseInt(getNetworkVersion().replace(mo.ono, "")) < 2400;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        return false;
    }

    public static AdMobTUInitManager getInstance() {
        if (mm == null) {
            synchronized (AdMobTUInitManager.class) {
                try {
                    if (mm == null) {
                        mm = new AdMobTUInitManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mm;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getAdapterVersion() {
        return "UA_6.5.36";
    }

    public String getGoogleAdManagerName() {
        return "Google Ad Manager";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public List getMetaValutStatus() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.google.android.gms.ads.APPLICATION_ID");
        return arrayList;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkName() {
        return "Admob";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkSDKClass() {
        return "com.google.android.gms.ads.MobileAdsInitProvider";
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public Map<String, Boolean> getPluginClassStatus() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("play-services-ads-*.aar", bool);
        map.put("play-services-ads-base-*.aar", bool);
        map.put("play-services-ads-lite-*.aar", bool);
        map.put("play-services-ads-identifier-*.aar", bool);
        map.put("play-services-basement-*.aar", bool);
        map.put("play-services-measurement-sdk-api-*.aar", bool);
        map.put("play-services-tasks-*.aar", bool);
        try {
            map.put("play-services-tasks-*.aar", Boolean.TRUE);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            map.put("play-services-ads-*.aar", Boolean.TRUE);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            map.put("play-services-ads-base-*.aar", Boolean.TRUE);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            map.put("play-services-ads-lite-*.aar", Boolean.TRUE);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            map.put("play-services-ads-identifier-*.aar", Boolean.TRUE);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            map.put("play-services-basement-*.aar", Boolean.TRUE);
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            map.put("play-services-measurement-sdk-api-*.aar", Boolean.TRUE);
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        return map;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public void initSDK(Context context, final Map<String, Object> map, final MediationInitCallback mediationInitCallback) {
        if (this.m == 0) {
            this.m = System.currentTimeMillis();
        }
        if (this.mo) {
            if (mediationInitCallback != null) {
                mediationInitCallback.onSuccess();
                return;
            }
            return;
        }
        this.mn = TUInitMediation.getBooleanFromMap(map, "app_ccpa_switch");
        try {
            this.n0 = TUInitMediation.getBooleanFromMap(map, "app_coppa_switch");
            RequestConfiguration requestConfiguration = MobileAds.getRequestConfiguration();
            if (requestConfiguration == null) {
                requestConfiguration = new RequestConfiguration.Builder().build();
            }
            if (this.n0) {
                MobileAds.setRequestConfiguration(requestConfiguration.toBuilder().setTagForChildDirectedTreatment(1).build());
            }
        } catch (Throwable unused) {
        }
        this.o = context.getApplicationContext();
        runOnThreadPool(new Runnable() { // from class: com.thinkup.network.admob.AdMobTUInitManager.1
            @Override // java.lang.Runnable
            public final void run() {
                AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                AdMobTUInitManager.o(adMobTUInitManager, mediationInitCallback, map, adMobTUInitManager.o);
            }
        });
    }

    public void setAdmobAppMuted(boolean z) {
        if (this.mo) {
            MobileAds.setAppMuted(z);
        } else {
            this.no = z ? 1 : 2;
        }
    }

    private AdMobTUInitManager() {
    }

    public Method getAppOpenLoadMethod() {
        if (isLowestFor2400()) {
            try {
                return AppOpenAd.class.getDeclaredMethod(a.r.v, Context.class, String.class, AdRequest.class, Integer.TYPE, AppOpenAd.AppOpenAdLoadCallback.class);
            } catch (Throwable th) {
                getNetworkVersion();
                th.getMessage();
                return null;
            }
        }
        return null;
    }

    @Override // com.thinkup.core.api.TUInitMediation
    public String getNetworkVersion() {
        return AdmobTUConst.getNetworkVersion();
    }

    public final void o(String str, Object obj) {
        this.nm.put(str, new WeakReference(obj));
    }

    public final void o(String str) {
        this.nm.remove(str);
    }

    public static void o(Map<String, Object> map, AdValue adValue) {
        if (adValue == null || map == null) {
            return;
        }
        map.put("value_micros", Long.valueOf(adValue.getValueMicros()));
        map.put("currency_code", adValue.getCurrencyCode());
        map.put("precision_type", Integer.valueOf(adValue.getPrecisionType()));
    }

    private static List<String> m(Map<String, Object> map) {
        if (!map.containsKey(AdmobTUConst.CONTENT_URLS)) {
            return null;
        }
        try {
            Object obj = map.get(AdmobTUConst.CONTENT_URLS);
            if (!(obj instanceof List)) {
                return null;
            }
            Iterator it = ((List) obj).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            return arrayList;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private static void o(Map<String, Object> map, Map<String, Object> map2, AdRequest.Builder builder) {
        try {
            List<String> listM = m(map2);
            if (listM == null || listM.size() == 0) {
                listM = o(map);
            }
            if (listM != null && listM.size() > 0) {
                if (TUSDK.isNetworkLogDebug()) {
                    listM.size();
                    for (int i = 0; i < listM.size(); i++) {
                        listM.get(i);
                    }
                }
                if (listM.size() == 1) {
                    builder.setContentUrl(listM.get(0));
                } else {
                    builder.setNeighboringContentUrls(listM);
                }
            }
            Object obj = map2.get(AdmobTUConst.CONTENT_KEYWORDS);
            if (obj instanceof List) {
                List list = (List) obj;
                if (list.isEmpty()) {
                    return;
                }
                for (Object obj2 : list) {
                    if (TUSDK.isNetworkLogDebug()) {
                        Objects.toString(obj2);
                    }
                    if (obj2 instanceof String) {
                        builder.addKeyword((String) obj2);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static List<String> o(Map<String, Object> map) {
        if (!map.containsKey("web_content_urls")) {
            return null;
        }
        try {
            Object obj = map.get("web_content_urls");
            if (!(obj instanceof JSONArray)) {
                return null;
            }
            JSONArray jSONArray = (JSONArray) obj;
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final AdRequest.Builder o(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat, boolean z) {
        AdRequest.Builder builder = new AdRequest.Builder();
        o(map, map2, builder);
        try {
            String stringFromMap = TUInitMediation.getStringFromMap(map, mo.oon.o0m, "");
            if (!TextUtils.isEmpty(stringFromMap)) {
                builder.setRequestAgent(stringFromMap);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        builder.addNetworkExtrasBundle(AdMobAdapter.class, m(context, map, map2, adFormat, z));
        return builder;
    }

    public final AdManagerAdRequest.Builder o(Context context, Map<String, Object> map, Map<String, Object> map2, AdFormat adFormat) {
        AdManagerAdRequest.Builder builder = new AdManagerAdRequest.Builder();
        builder.addNetworkExtrasBundle(AdMobAdapter.class, m(context, map, map2, adFormat, false));
        return builder;
    }

    public final void o(final Context context, final Map<String, Object> map, final Map<String, Object> map2, final AdFormat adFormat, final TUBidRequestInfoListener tUBidRequestInfoListener) {
        if (this.o0 == 0) {
            this.o0 = System.currentTimeMillis();
            this.om = TUInitMediation.getStringFromMap(map, "admob_adsource_id", "");
        }
        runOnThreadPool(new Runnable() { // from class: com.thinkup.network.admob.AdMobTUInitManager.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    QueryInfo.generate(context, adFormat, AdMobTUInitManager.this.o(context, map, map2, adFormat, true).build(), new QueryInfoGenerationCallback() { // from class: com.thinkup.network.admob.AdMobTUInitManager.2.1
                        @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                        public final void onFailure(String str) {
                            TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                            if (tUBidRequestInfoListener2 != null) {
                                tUBidRequestInfoListener2.onFailed(str);
                            }
                        }

                        @Override // com.google.android.gms.ads.query.QueryInfoGenerationCallback
                        public final void onSuccess(QueryInfo queryInfo) {
                            String query = queryInfo != null ? queryInfo.getQuery() : "";
                            if (TextUtils.isEmpty(query)) {
                                TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                                if (tUBidRequestInfoListener2 != null) {
                                    tUBidRequestInfoListener2.onFailed("Admob QueryInfo is empty.");
                                    return;
                                }
                                return;
                            }
                            AdMobTUInitManager adMobTUInitManager = AdMobTUInitManager.this;
                            if (adMobTUInitManager.oo == 0) {
                                adMobTUInitManager.oo = System.currentTimeMillis();
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            AdmobBidRequestInfo admobBidRequestInfo = new AdmobBidRequestInfo(context, query, map, map2, adFormat);
                            TUBidRequestInfoListener tUBidRequestInfoListener3 = tUBidRequestInfoListener;
                            if (tUBidRequestInfoListener3 != null) {
                                tUBidRequestInfoListener3.onSuccess(admobBidRequestInfo);
                            }
                            if (TUInitMediation.getIntFromMap(map, "admob_init_mode", 1) == 2) {
                                AdMobTUInitManager adMobTUInitManager2 = AdMobTUInitManager.getInstance();
                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                adMobTUInitManager2.initSDK(context, map, null);
                            }
                        }
                    });
                } catch (Throwable th) {
                    TUBidRequestInfoListener tUBidRequestInfoListener2 = tUBidRequestInfoListener;
                    if (tUBidRequestInfoListener2 != null) {
                        tUBidRequestInfoListener2.onFailed("Admob QueryInfo.generate() error: " + th.getMessage());
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054 A[Catch: all -> 0x000c, TryCatch #3 {all -> 0x000c, blocks: (B:4:0x0002, B:7:0x0008, B:10:0x000f, B:18:0x0033, B:20:0x003b, B:26:0x0049, B:27:0x004c, B:29:0x0054, B:30:0x00c1, B:31:0x00c3, B:21:0x0040), top: B:49:0x0002, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6 A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #2 {all -> 0x00ca, blocks: (B:3:0x0001, B:33:0x00c6, B:36:0x00cc, B:37:0x00cd, B:4:0x0002, B:7:0x0008, B:10:0x000f, B:18:0x0033, B:20:0x003b, B:26:0x0049, B:27:0x004c, B:29:0x0054, B:30:0x00c1, B:31:0x00c3, B:21:0x0040), top: B:48:0x0001, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.network.admob.AdMobTUInitManager r6, com.thinkup.core.api.MediationInitCallback r7, java.util.Map r8, android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdMobTUInitManager.o(com.thinkup.network.admob.AdMobTUInitManager, com.thinkup.core.api.MediationInitCallback, java.util.Map, android.content.Context):void");
    }
}
