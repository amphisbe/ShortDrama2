package com.bytedance.sdk.openadsdk.core.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.applovin.impl.AbstractC1805ILI;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.Is;
import com.bytedance.sdk.openadsdk.core.settings.Rct;
import com.bytedance.sdk.openadsdk.core.settings.TTSdkSettings;
import com.bytedance.sdk.openadsdk.core.settings.jK;
import com.bytedance.sdk.openadsdk.gq.gb.pn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.d0.b;
import com.smartdigimkt.d2.a;
import com.vungle.ads.internal.model.Cookie;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Db implements Is.gb, cHk {
    private static String OR;
    private int BPf;
    private boolean CJb;
    private Set<String> Is;
    final jK.pFY<ConcurrentHashMap<String, Integer>> Ofk;
    private final Runnable Wm;
    private final AtomicBoolean YM;
    private volatile boolean ZMn;
    private final BroadcastReceiver bwT;
    jK.pFY<boolean[]> cHk;
    private int fw;
    jK.pFY<pn> id;
    private jK.pFY<JSONObject> ixo;
    private final LQ kf;
    private final Set<String> lK;
    private final jK.pFY<Map<String, Integer>> lw;
    private final com.bytedance.sdk.openadsdk.core.settings.gb pn;
    private final jK.pFY<Set<String>> rpe;
    public static final String gb = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{"bus_con_collect", iwK.OR()});
    public static final String pFY = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{"bus_con", iwK.OR(), iwK.ixo(), "timeout"});
    public static final String ax = AbstractC1805ILI.IL1Iii("_", new CharSequence[]{"bus_con", iwK.OR(), iwK.ixo(), "alpha"});
    private static final String LQ = iwK.ED();
    private static final com.bytedance.sdk.component.Ofk.Ofk Rct = new com.bytedance.sdk.component.Ofk.Ofk("TemplateReInitTask") { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.adexpress.gb.pFY.jK.pFY().id();
            com.bytedance.sdk.component.adexpress.gb.pFY.jK.pFY().pFY(false);
            com.bytedance.sdk.component.adexpress.gb.pFY.pFY.pFY();
            com.bytedance.sdk.component.adexpress.gb.pFY.jK.pFY().ax();
        }
    };
    public static String gq = "";
    public static String jK = Cookie.IABTCF_TC_STRING;
    private static boolean Db = false;
    private static final ConcurrentLinkedQueue<Rct.gb> eo = new ConcurrentLinkedQueue<>();
    private static final Ofk ED = new Ofk();
    static final ConcurrentHashMap<String, Integer> Czi = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.Db$11, reason: invalid class name */
    public class AnonymousClass11 extends BroadcastReceiver {
        private final Runnable pFY = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.11.1
            @Override // java.lang.Runnable
            public void run() {
                UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("LoadLocalData") { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.11.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Db.this.pFY();
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };

        public AnonymousClass11() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            if (intent == null) {
                return;
            }
            UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("setting_receiver") { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.11.2
                @Override // java.lang.Runnable
                public void run() {
                    String action = intent.getAction();
                    if ("_tryFetRemoDat".equals(action)) {
                        Db.this.gb(intent.getIntExtra("_source", 0), intent.getBooleanExtra("_force", false));
                    } else if ("_dataChanged".equals(action)) {
                        com.bytedance.sdk.component.utils.id.gb().removeCallbacks(AnonymousClass11.this.pFY);
                        com.bytedance.sdk.component.utils.id.gb().postDelayed(AnonymousClass11.this.pFY, 10000L);
                    }
                }
            });
        }
    }

    public static final class gb {
        static final Db gb = new Db();
    }

    private static int ax(boolean z) {
        return z ? 20 : 5;
    }

    @Nullable
    private static SharedPreferences gq(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean BPf() {
        return this.kf.gb("landingpage_new_style", -1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public long CJb() {
        return this.kf.gb("duration", 10000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void Czi() {
        this.kf.gb().gb("tt_sdk_settings").gb("ab_test_param").gb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Db() {
        EHN();
        return this.fw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public Czi ED() {
        return (Czi) this.kf.gb("insert_js_config", Czi.gb, new jK.pFY<Czi>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Czi pFY(String str) {
                return new Czi(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public Set<String> Is() {
        return EHN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int LQ() {
        return this.kf.gb("splash_video_load_strategy", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String OR() {
        return this.kf.gb("settings_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Ofk() {
        return this.kf.gb("if_both_open", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Rct() {
        EHN();
        return this.BPf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Wm() {
        int iGb = this.kf.gb("fetch_tpl_timeout_ctrl", 3000);
        if (iGb <= 0) {
            return 3000;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean YM() {
        return this.kf.gb("ad_revenue_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int ZMn() {
        return this.kf.gb("loadedCallbackOpportunity", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String bwT() {
        return this.kf.gb("playableLoadH5Url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public long cHk() {
        return this.kf.gb("data_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int eo() {
        return this.kf.gb(AppLovinMediationProvider.MAX, 50);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String fw() {
        return this.kf.gb("ab_test_param", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String id() {
        return this.kf.gb("ab_test_version", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String ixo() {
        return this.kf.gb("ads_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    @Nullable
    public JSONObject jK() {
        return (JSONObject) this.kf.gb("digest", null, jK.gb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean kf() {
        return this.kf.gb("support_gzip", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void lK() {
        String strSMs = SMs();
        if (TextUtils.isEmpty(strSMs)) {
            return;
        }
        if (strSMs.equals("zh-Hant")) {
            com.bytedance.sdk.component.utils.Rct.gb(ZMn.gb(), a.S, "tw");
        } else {
            com.bytedance.sdk.component.utils.Rct.gb(ZMn.gb(), strSMs, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            CJb.ax("TTAD.SdkSettings", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int lw() {
        int iGb = this.kf.gb("fetch_tpl_second", 0);
        if (iGb <= 0) {
            return 0;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean pn() {
        return this.kf.gb("allow_blind_mode_request_ad", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int rpe(String str) {
        Integer num;
        Map map = (Map) this.kf.gb("perf_con_applog_rate", null, this.lw);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String[] xQf() {
        Set<String> set;
        try {
            set = this.Is;
        } catch (Throwable unused) {
        }
        if (set == null || set.size() == 0) {
            JSONArray jSONArray = new JSONArray(this.kf.gb("gecko_hosts", (String) null));
            if (jSONArray.length() != 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.Is.add(jSONArray.getString(i));
                }
            }
            Set<String> setGb = LQ.gb(this.Is);
            this.Is = setGb;
            if (setGb != null) {
                if (setGb.size() == 0) {
                }
            }
            return null;
        }
        return (String[]) this.Is.toArray(new String[0]);
    }

    private Db() {
        this.Is = Collections.synchronizedSet(new HashSet());
        this.pn = new com.bytedance.sdk.openadsdk.core.settings.gb();
        this.kf = new LQ(new Rct.gb() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.6
            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void gb() {
                Rct.gb[] gbVarArr;
                boolean unused = Db.Db = true;
                if (Db.eo == null || Db.eo.size() == 0 || (gbVarArr = (Rct.gb[]) Db.eo.toArray()) == null) {
                    return;
                }
                for (Rct.gb gbVar : gbVarArr) {
                    gbVar.gb();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.Rct.gb
            public void pFY() {
                if (Db.eo != null && !Db.eo.isEmpty()) {
                    Iterator it = Db.eo.iterator();
                    while (it.hasNext()) {
                        ((Rct.gb) it.next()).pFY();
                    }
                }
            }
        });
        this.YM = new AtomicBoolean(false);
        this.ZMn = false;
        this.fw = 5000;
        this.BPf = 10;
        this.cHk = new jK.pFY<boolean[]>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.10
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public boolean[] pFY(String str) {
                try {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    return new boolean[]{jSONObjectJsonObjectInit.optInt("adn", 0) == 1, jSONObjectJsonObjectInit.optInt("mediation", 1) == 1};
                } catch (Exception e) {
                    e.getMessage();
                    return null;
                }
            }
        };
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        this.bwT = anonymousClass11;
        this.Wm = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.12
            @Override // java.lang.Runnable
            public void run() {
                Db.this.gq(2);
                Db.this.BbD();
            }
        };
        this.Ofk = new jK.pFY<ConcurrentHashMap<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.13
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public ConcurrentHashMap<String, Integer> pFY(String str) {
                if (TextUtils.isEmpty(str)) {
                    return Db.Czi;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
                try {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = jSONObjectJsonObjectInit.optInt(next, 100);
                        if (!TextUtils.isEmpty(next) && iOptInt >= 0 && iOptInt <= 100) {
                            concurrentHashMap.put(next, Integer.valueOf(iOptInt));
                        }
                    }
                } catch (JSONException e) {
                    e.getMessage();
                }
                return concurrentHashMap;
            }
        };
        this.lw = new jK.pFY<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> pFY(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    HashMap map = new HashMap(jSONObjectJsonObjectInit.length());
                    Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObjectJsonObjectInit.optInt(next, 100);
                            if (iOptInt >= 0 && iOptInt <= 100) {
                                map.put(next, Integer.valueOf(iOptInt));
                            } else {
                                map.put(next, 100);
                            }
                        }
                    }
                    return map;
                } catch (Exception e) {
                    CJb.ax("get applog rate from sp failed:" + e.getMessage(), new Object[0]);
                    return null;
                }
            }
        };
        this.lK = new HashSet();
        this.rpe = new jK.pFY<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.3
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public Set<String> pFY(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                        int iOptInt = jSONObjectJsonObjectInit.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            Db.this.BPf = iOptInt;
                        }
                        int iOptInt2 = jSONObjectJsonObjectInit.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            Db.this.fw = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObjectJsonObjectInit.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.getMessage();
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList("click", "show", "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.ixo = new jK.pFY<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.4
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public JSONObject pFY(String str) {
                JSONObject jSONObjectJsonObjectInit;
                try {
                    jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                } catch (Throwable th) {
                    CJb.ax("TTAD.SdkSettings", th.getMessage());
                    jSONObjectJsonObjectInit = null;
                }
                if (jSONObjectJsonObjectInit == null) {
                    return new JSONObject();
                }
                return jSONObjectJsonObjectInit;
            }
        };
        this.id = new jK.pFY<pn>() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.jK.pFY
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public pn pFY(String str) {
                pn pnVar = new pn();
                try {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    pnVar.gb(jSONObjectJsonObjectInit.optInt("enable_strategy", 0) == 1);
                    pnVar.gb(gb(jSONObjectJsonObjectInit.optJSONObject("default")));
                    JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            pnVar.gb(next, gb(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                } catch (Exception unused) {
                }
                return pnVar;
            }

            private pn.gb gb(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new pn.gb(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
        try {
            Context contextGb = ZMn.gb();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("_dataChanged");
            if (Build.VERSION.SDK_INT >= 33) {
                contextGb.registerReceiver(anonymousClass11, intentFilter, 4);
            } else {
                contextGb.registerReceiver(anonymousClass11, intentFilter);
            }
        } catch (Exception e) {
            CJb.gb("TTAD.SdkSettings", "", e);
        }
    }

    private Set<String> EHN() {
        return (Set) this.kf.gb("perf_con_applog_send", this.lK, this.rpe);
    }

    public static String HSF() {
        if (OR == null) {
            String strPFY = com.bytedance.sdk.openadsdk.core.ax.gb().pFY("settings_host_from_meta", "");
            OR = strPFY;
            if (strPFY == null) {
                OR = "";
            }
        }
        return OR;
    }

    public static boolean Id() {
        return Db;
    }

    public static void OR(String str) {
        if (str == null) {
            str = "";
        }
        String strHSF = HSF();
        if (strHSF == null || !strHSF.equals(str)) {
            com.bytedance.sdk.openadsdk.core.ax.gb().gb("settings_host_from_meta", str);
            OR = str;
            Bt().gb(8, true);
        }
    }

    private String SMs() {
        return this.kf.gb("force_language", "");
    }

    public static String ax(Context context) {
        SharedPreferences sharedPreferencesGq;
        return (context == null || (sharedPreferencesGq = gq(context)) == null) ? "" : sharedPreferencesGq.getString(jK, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Ah() {
        return this.kf.gb("perf_con_thread_stack_size", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean BPf(String str) {
        return lw(str).eo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Bn() {
        return this.kf.gb("read_video_from_cache", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int CJb(String str) {
        return lw(str).lK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int ChH() {
        int iGb = this.kf.gb("perf_con_webview_cache_count", 0);
        if (iGb < 0) {
            return 0;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public long Cp() {
        return this.kf.gb("perf_con_adlog_expire_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Czi(String str) {
        return str == null || lw(str).pn == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Dy() {
        int iGb = this.pn.gb("perf_con_apm", 100);
        if (iGb == 0) {
            return false;
        }
        return iGb < 0 || iGb >= 100 || iGb > ((int) (Math.random() * 100.0d));
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int ED(String str) {
        return lw(str).ixo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean FR() {
        return this.kf.gb("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int HMo() {
        return this.kf.gb("blank_detect_rate", 30);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean HzY() {
        return this.kf.gb("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Irz() {
        return this.kf.gb("privacy_app_reg", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Is(String str) {
        try {
            return lw(str).bwT != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public JSONObject JCb() {
        return (JSONObject) this.kf.gb("perf_con_thread_pool_config", new JSONObject(), this.ixo);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int KY() {
        return this.kf.gb("perf_con_close_button_delay_check_time", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int KiD() {
        return this.kf.gb("bus_con_behavior_count", 300);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String Kj() {
        return this.kf.gb("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    public long Kq() {
        return this.kf.gb("last_req_time", 0L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int LQ(String str) {
        return lw(str).Rct;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Lb() {
        int iGb = this.kf.gb("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iGb != Integer.MAX_VALUE) {
            return iGb;
        }
        int iWm = iwK.Wm();
        if (iWm == 1 || iWm == 2) {
            return 2;
        }
        return iWm != 3 ? 0 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean MIe() {
        return this.kf.gb(gb, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int MW() {
        return this.kf.gb("ivrv_downward", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Ofk(String str) {
        if (str == null) {
            return 1500;
        }
        return lw(str).YM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void PeT() {
        jK.gb gbVarGb = this.kf.gb();
        gbVarGb.gb("settings_url", "");
        gbVarGb.gb();
        OR("");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean QLD() {
        return this.kf.gb("privacy_debug_unlock", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public Set<String> SJ() {
        return (Set) this.kf.gb("perf_con_drop2rt_skip_label_list", Collections.EMPTY_SET, jK.pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean TXb() {
        return this.kf.gb("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int UF() {
        return this.kf.gb("isGdprUser", -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean UZV() {
        return this.kf.gb("perf_con_is_new_net_thread", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean WM() {
        return this.kf.gb("perf_con_use_new_thread_pool", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Wm(String str) {
        return ZMn.gq().lw(str).kf == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Xia() {
        return this.kf.gb("vbtt", 5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String Xr() {
        return this.kf.gb("bus_con_check_clz", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean YM(String str) {
        return str == null || DeviceUtils.LQ(ZMn.gb()) == 0 || lw(str).Db == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public JSONObject ZMn(String str) {
        JSONObject jSONObjectJsonObjectInit;
        JSONObject jSONObject = null;
        try {
            jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(this.kf.gb("core_settings", ""));
        } catch (JSONException e) {
            e = e;
        }
        try {
            jSONObjectJsonObjectInit.put("ad_slot_setting", lw(str).nU);
            return jSONObjectJsonObjectInit;
        } catch (JSONException e2) {
            e = e2;
            jSONObject = jSONObjectJsonObjectInit;
            CJb.ax("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
            return jSONObject;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean bWe() {
        return this.kf.gb("bus_con_video_keep_screen_on", 1) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean bwT(String str) {
        return lw(str).oD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int cHk(String str) {
        return lw(str).fw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int cP() {
        int iGb = this.kf.gb("perf_con_webview_cache_count_v3", 0);
        if (iGb < 0) {
            return 0;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String eE() {
        return this.kf.gb("target_region", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int eff() {
        return this.kf.gb(pFY, 10000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int eo(String str) {
        return lw(str).rpe;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int fOT() {
        int iGb = this.kf.gb("bus_con_auto_click_delay", 3000);
        if (iGb <= 0) {
            return 3000;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int fw(String str) {
        return lw(str).CJb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gX() {
        return this.kf.gb("perf_con_drawable_code", 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gq() {
        return this.kf.gb("max_tpl_cnts", 100);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean ib() {
        return this.kf.gb("bus_con_url_check", 1) != 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int id(String str) {
        return lw(str).Is;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean iwK() {
        int iGb = this.kf.gb("privacy_ad_enable", Integer.MAX_VALUE);
        if (iGb == 1) {
            return true;
        }
        if (iGb == 0) {
            return false;
        }
        int iWm = iwK.Wm();
        return iWm == 1 || iWm == 2 || iWm == 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean ixo(String str) {
        Set set;
        if (TextUtils.isEmpty(str) || (set = (Set) this.kf.gb("token_adx_ids", Collections.EMPTY_SET, jK.pFY)) == null || set.size() == 0) {
            return false;
        }
        return set.contains(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean jK(String str) {
        return lw(str).Czi == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean jnv() {
        return this.kf.gb("bus_con_dislike_report_raw", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public JSONObject jtD() {
        return (JSONObject) this.kf.gb("video_cache_config", null, jK.gb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean kf(String str) {
        return lw(str).ED == 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String lm() {
        return this.kf.gb("dual_event_url", (String) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    @NonNull
    public pFY lw(String str) {
        return ax.gb(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String nU() {
        return this.kf.gb("dyn_draw_engine_url", LQ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String oD() {
        return this.kf.gb("policy_url", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public float osh() {
        return this.kf.gb(ax, 1.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int pn(String str) {
        return lw(str).LQ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String pst() {
        return this.kf.gb("app_log_url", "");
    }

    public long rQe() {
        long jGb = this.kf.gb("req_inter_min", 600000L);
        if (jGb < 0 || jGb > 86400000) {
            return 600000L;
        }
        return jGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean sF() {
        return this.kf.gb("bus_con_adshow_check_enable", true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean sNp() {
        return this.kf.gb("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int tR() {
        return this.kf.gb("bus_con_send_log_type", 1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean td() {
        return this.kf.gb("global_rate", 1.0f) == 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String vA() {
        return this.kf.gb("dc", "TX");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int wQM() {
        int iGb = this.kf.gb("bus_con_token_thread_count", 4);
        if (iGb <= 0 || iGb > 30) {
            return 4;
        }
        return iGb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean we() {
        return this.ZMn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean xw() {
        return this.kf.gb("token_enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public long xz() {
        return this.kf.gb("bus_con_obj_ref_max_alive_t", 2147483647L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public pn yF() {
        return (pn) this.kf.gb("perf_con_track_url_strategy", pn.gb, this.id);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public Set<String> yw() {
        return (Set) this.kf.gb("privacy_fields_allowed", Collections.EMPTY_SET, jK.pFY);
    }

    public static cHk Bt() {
        if (ZMn.gb() == null) {
            ApmHelper.reportCustomError(b.a, b.a, new IllegalStateException(b.a));
            return ED;
        }
        return gb.gb;
    }

    public static void hZZ() {
        Context contextGb;
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax() && (contextGb = ZMn.gb()) != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextGb.getPackageName());
                intent.setAction("_dataChanged");
                contextGb.sendBroadcast(intent);
            } catch (Throwable th) {
                CJb.gb("TTAD.SdkSettings", "", th);
            }
        }
    }

    private static void pFY(int i, boolean z) {
        Context contextGb = ZMn.gb();
        if (contextGb != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(contextGb.getPackageName());
                intent.setAction("_tryFetRemoDat");
                intent.putExtra("_force", z);
                intent.putExtra("_source", i);
                contextGb.sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public void BbD() {
        if (!Is.gb()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.pn.pFY().removeCallbacks(this.Wm);
        com.bytedance.sdk.openadsdk.core.pn.pFY().postDelayed(this.Wm, rQe());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean Db(String str) {
        return Rct(str) != 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int Rct(String str) {
        return lw(String.valueOf(str)).Ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean VsY() {
        if (!com.bytedance.sdk.component.adexpress.gq.pFY.gb(ZMn.gb())) {
            return false;
        }
        return this.kf.gb("support_rtl", false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gb() {
        File file;
        try {
            ax.gb();
            this.kf.ax();
            this.pn.ax();
            Context contextGb = ZMn.gb();
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                file = new File(contextGb.getDataDir(), "shared_prefs");
            } else {
                file = new File(contextGb.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String strReplace = file2.getName().replace(".xml", "");
                if (i >= 24) {
                    contextGb.deleteSharedPreferences(strReplace);
                } else {
                    contextGb.getSharedPreferences(strReplace, 0).edit().clear().apply();
                    com.bytedance.sdk.component.utils.Czi.ax(file2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean gq(String str) {
        int i = lw(str).jK;
        if (i != 1) {
            return i == 2 && fw.ax(ZMn.gb()) != 0;
        }
        return fw.gq(ZMn.gb());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public String ax() {
        return this.kf.gb("aes_key", "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean rpe() {
        return this.kf.pFY();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean ax(String str) {
        return lw(str).OR;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gq(@TTSdkSettings.FETCH_REQUEST_SOURCE int i) {
        gb(i, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int ax(int i) {
        return lw(String.valueOf(i)).id;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean lK(@NonNull String str) {
        Set set = (Set) this.kf.gb("privacy_fields_allowed", Collections.EMPTY_SET, jK.pFY);
        if (set.isEmpty()) {
            int iWm = iwK.Wm();
            if (iWm != 1) {
                if (iWm != 2 && iWm != 3) {
                    return false;
                }
                if (!"mcc".equals(str) && !"mnc".equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return set.contains(str);
    }

    public static int pFY(Context context) {
        SharedPreferences sharedPreferencesGq;
        if (context == null || (sharedPreferencesGq = gq(context)) == null) {
            return -2;
        }
        int i = sharedPreferencesGq.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE);
        int i2 = sharedPreferencesGq.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
            return -2;
        }
        return sharedPreferencesGq.getInt(Cookie.IABTCF_GDPR_APPLIES, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    @WorkerThread
    public synchronized void pFY() {
        SystemClock.elapsedRealtime();
        boolean z = this.ZMn;
        this.pn.gb(this.ZMn);
        this.kf.gb(this.ZMn);
        ax.gb(!z);
        this.ZMn = true;
        SystemClock.elapsedRealtime();
        if (!z) {
            com.bytedance.sdk.openadsdk.core.pn.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.7
                @Override // java.lang.Runnable
                public void run() {
                    if (Is.gb()) {
                        Db.this.gq(1);
                        Db.this.BbD();
                    } else {
                        com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().pFY();
                    }
                }
            }, 1000L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gb(JSONObject jSONObject, jK.gb gbVar) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        LQ lq = this.kf;
        String str = LQ;
        String strGb = lq.gb("dyn_draw_engine_url", str);
        final String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strGb) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strGb)) {
            com.bytedance.sdk.openadsdk.core.pn.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.Db.8
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(Db.this.kf.gb("dyn_draw_engine_url", Db.LQ), strOptString)) {
                        com.bytedance.sdk.component.adexpress.gb.pFY.jK.pFY().ax();
                    }
                }
            }, 5000L);
        }
        gbVar.gb("dyn_draw_engine_url", strOptString);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void pFY(JSONObject jSONObject, jK.gb gbVar) {
        if (jSONObject.has("is_gdpr_user")) {
            int iOptInt = jSONObject.optInt("is_gdpr_user", -1);
            gbVar.gb("isGdprUser", (iOptInt == -1 || iOptInt == 1 || iOptInt == 0) ? iOptInt : -1);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gb(String str) {
        if (str == null) {
            return 0;
        }
        return ZMn.gq().lw(str).BPf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean pFY(String str) {
        return lw(str).ax == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gb(String str, int i) {
        Integer num;
        Map map = (Map) this.kf.gb("perf_con_stats_rate", Czi, this.Ofk);
        return (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) ? i : num.intValue();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int pFY(int i) {
        return lw(String.valueOf(i)).pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gb(String str, boolean z) {
        if (str == null) {
            return ax(z);
        }
        int i = lw(str).lw;
        return i != -1 ? i : ax(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public int gb(int i) {
        return lw(String.valueOf(i)).MW;
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gb(long j) {
        this.kf.gb().gb("last_req_time", j).gb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gb(@TTSdkSettings.FETCH_REQUEST_SOURCE int i, boolean z) {
        if (!com.bytedance.sdk.openadsdk.core.pn.jK() && i != 1 && i != 2) {
            if (z) {
                this.CJb = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.id.pFY().gq())) {
                return;
            }
            if (this.CJb) {
                this.CJb = false;
                if (!z) {
                    z = true;
                }
            }
            long jKq = Kq();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jRQe = rQe();
            long j = jCurrentTimeMillis - jKq;
            if (z || j >= jRQe) {
                if (!Is.gb()) {
                    pFY(i, z);
                } else if (this.YM.compareAndSet(false, true)) {
                    UF.pFY((com.bytedance.sdk.component.Ofk.Ofk) new Is(this, this.kf, this.pn));
                    com.bytedance.sdk.openadsdk.core.pn.pFY().removeCallbacks(this.Wm);
                }
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("settings request error", "settings", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.Is.gb
    public void gb(boolean z) {
        this.YM.set(false);
        BbD();
        if (z) {
            HashMap map = new HashMap();
            Set<String> setYw = yw();
            if (setYw != null && !setYw.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setYw);
            }
            String strFw = iwK.fw();
            if (!TextUtils.isEmpty(strFw)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strFw);
            }
            map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, eE());
            com.bytedance.sdk.openadsdk.core.LQ.pFY.pFY().gb(map);
            hZZ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public void gb(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("_tryFetRemoDat");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.bwT, intentFilter, 4);
            } else {
                context.registerReceiver(this.bwT, intentFilter);
            }
        } catch (Exception e) {
            CJb.gb("TTAD.SdkSettings", "", e);
        }
        if (we()) {
            gq(1);
            BbD();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.cHk
    public boolean gb(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        if (cryptDataScene != PangleEncryptConstant.CryptDataScene.GET_ADS && cryptDataScene != PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN) {
            if (cryptDataScene == PangleEncryptConstant.CryptDataScene.APP_LOG) {
                return this.kf.gb("perf_con_crypt_V4_applog", false);
            }
            return this.kf.gb("perf_con_crypt_V4", false);
        }
        return this.kf.gb("perf_con_crypt_V4_get_ad", false);
    }

    public static void gb(Rct.gb gbVar) {
        ConcurrentLinkedQueue<Rct.gb> concurrentLinkedQueue = eo;
        if (concurrentLinkedQueue.contains(gbVar)) {
            return;
        }
        concurrentLinkedQueue.add(gbVar);
    }
}
