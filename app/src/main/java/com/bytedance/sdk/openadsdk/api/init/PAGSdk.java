package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import androidx.core.content.pm.AbstractC0078;
import androidx.core.content.pm.i1;
import com.bytedance.adsdk.ugeno.Czi.gq;
import com.bytedance.sdk.component.Ofk.LQ;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.Ofk.cHk;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.component.pFY;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.component.utils.pFY;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.Wm.pFY.Czi;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.bwT.gb;
import com.bytedance.sdk.openadsdk.common.jK;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id.Rct;
import com.bytedance.sdk.openadsdk.core.kf;
import com.bytedance.sdk.openadsdk.core.oD;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.core.settings.id;
import com.bytedance.sdk.openadsdk.mediation.Czi.gb;
import com.bytedance.sdk.openadsdk.multipro.ax;
import com.bytedance.sdk.openadsdk.multipro.pFY;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.fw;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static gb gb;
    private static long pFY;

    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (jK.gb()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            UF.jK(new Ofk("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.13
                @Override // java.lang.Runnable
                public void run() {
                    ZMn.pFY(context);
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.pFY(pAGBiddingRequest));
                    com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(false);
                }
            });
        }
    }

    private static void gq(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            bwT.gb((String) null);
            gq.gb((String) null);
        } else {
            bwT.gb(initConfig.getPackageName());
            gq.gb(initConfig.getPackageName());
        }
        ZMn.pFY(context);
        if (initConfig.isSupportMultiProcess()) {
            pFY.gb();
        } else {
            pFY.pFY();
        }
        Rct.gb();
        com.bytedance.sdk.openadsdk.core.Is.pFY.gb(context);
    }

    private static void jK(Context context, InitConfig initConfig) {
        if (id.gb()) {
            cHk.ax(-1);
            com.bytedance.sdk.component.Ofk.jK.gb(new LQ() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7
                @Override // com.bytedance.sdk.component.Ofk.LQ
                public com.bytedance.sdk.component.Ofk.id createThreadFactory(int i, String str) {
                    return new com.bytedance.sdk.component.Ofk.id(i, str) { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.7.1
                        @Override // com.bytedance.sdk.component.Ofk.id, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            if (com.bytedance.sdk.component.Ofk.id.sCrashHappened) {
                                return null;
                            }
                            int iAh = Db.Bt().Ah();
                            if (iAh < -524288 || iAh >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.gb, runnable, this.pFY, iAh);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i2 = this.ax;
                            if (i2 > 10 || i2 <= 0) {
                                this.ax = 5;
                            }
                            thread.setPriority(this.ax);
                            return thread;
                        }
                    };
                }
            });
            ax.gb(context);
            com.bytedance.sdk.openadsdk.Czi.pFY.ax();
            pn.pFY.set(true);
            try {
                com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gb(new com.bytedance.sdk.openadsdk.id.gb());
            } catch (Exception e) {
                CJb.ax("TTAD.PAGSdk", e.getMessage());
            }
            ax(initConfig);
            ax(context, initConfig);
            com.bykv.vk.openvk.gb.gb.gb.ax.gb(context, null);
            com.bykv.vk.openvk.gb.gb.gb.ax.gb(2);
            com.bykv.vk.openvk.gb.gb.gb.ax.gb(initConfig.isSupportMultiProcess());
            com.bykv.vk.openvk.gb.gb.gb.ax.gb(com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().cHk());
        }
    }

    static {
        try {
            com.bytedance.sdk.component.pFY.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
                @Override // com.bytedance.sdk.component.pFY.gb
                public ExecutorService getExecutorService() {
                    return UF.jK();
                }

                @Override // com.bytedance.sdk.component.pFY.gb
                public HandlerThread getSafeHandlerThread(String str, int i) {
                    return com.bytedance.sdk.component.utils.Ofk.gb(str, i);
                }
            });
            UF.gb(new Ofk("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(false);
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            pn.gb(System.currentTimeMillis());
            pn.pFY();
            com.bytedance.sdk.component.id.cHk.setWebViewProvider(new cHk.ax() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // com.bytedance.sdk.component.id.cHk.ax
                public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i == 0 ? new com.bytedance.sdk.component.id.jK(context, attributeSet) : new com.bytedance.sdk.component.id.jK(context, attributeSet, i);
                    } catch (Exception unused) {
                        return i == 0 ? new com.bytedance.sdk.component.id.jK(context, attributeSet) : new com.bytedance.sdk.component.id.jK(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
        pFY = 0L;
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && pn.gq() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    private static void ax(Context context, InitConfig initConfig) {
        pn.gb = true;
        oD.gb().gb(initConfig.getAppId()).pFY(initConfig.getGdpr()).jK(initConfig.getPA()).gq(initConfig.getAppIconId()).gb(initConfig.getTitleBarTheme()).ax(initConfig.getAdxId());
        com.bytedance.sdk.openadsdk.core.id.Wm();
        if (initConfig instanceof PAGConfig) {
            oD.gb().ax(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (pFY(initConfig)) {
                oD.gb().gb();
                fw.gb();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.id.gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        pFY = SystemClock.elapsedRealtime();
        ZMn.pFY(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (pn.gq() == 3) {
                        ax(initConfig);
                        return;
                    }
                }
            }
        }
        if (jK.gb()) {
            pFY(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (isInitSuccess()) {
            jK();
            ax(initConfig);
            return;
        }
        if (initConfig == null) {
            pFY(4000, "PAGConfig is null, please check.");
            return;
        }
        if (TextUtils.isEmpty(initConfig.getAppId())) {
            pFY(4000, "AppId is Empty, please check.");
            return;
        }
        pn.gb(3);
        int pa = initConfig.getPA();
        if (pa < -1 || pa > 1) {
            pFY(10004, com.bytedance.sdk.openadsdk.core.Ofk.gb(10004));
            return;
        }
        if (context == null) {
            pFY(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        gq(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            com.bytedance.sdk.openadsdk.core.id.gb(new com.bytedance.sdk.openadsdk.core.Db() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                @Override // com.bytedance.sdk.openadsdk.core.Db
                public void fail(int i, String str) {
                    PAGSdk.pFY(i, str);
                }

                public void success() {
                    PAGSdk.jK();
                }
            });
            try {
                bwT.gb(ZMn.gb(), "tt_ad_logo_txt");
                if (bwT.gq(context, "tt_ad_logo") == 0) {
                    gb(initConfig, pAGInitCallback);
                    return;
                }
                if (isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        jK();
                        return;
                    }
                    return;
                }
                final com.bytedance.sdk.openadsdk.jK.gb gbVar = new com.bytedance.sdk.openadsdk.jK.gb();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.5
                    @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str, boolean z) {
                        if (z) {
                            try {
                                if (com.bytedance.sdk.openadsdk.mediation.gb.gb(str)) {
                                    if (PAGSdk.gb == null) {
                                        gb unused = PAGSdk.gb = new gb();
                                    }
                                    return PAGSdk.gb;
                                }
                            } catch (Throwable unused2) {
                                return gbVar;
                            }
                        }
                        return gbVar;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    pFY(context, initConfig);
                } else {
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().gb(new com.bytedance.sdk.openadsdk.multipro.aidl.pFY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6
                        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pFY
                        public void onServiceConnected() {
                            pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    PAGSdk.pFY(context, initConfig);
                                }
                            });
                        }
                    });
                    com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().ax();
                }
            } catch (Throwable unused) {
                gb(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            pFY(4000, "Internal Error, setting exception. ");
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && ZMn.gq().YM() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.kf.ax.gb().gb(jSONObject);
        }
    }

    private static void cHk(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        UF.gb(new Ofk("init_sync") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8
            @Override // java.lang.Runnable
            public void run() {
                pn.gb(initConfig.getData());
                com.bytedance.sdk.openadsdk.eo.gb.gb(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.eo.gb.gb();
                com.bytedance.sdk.openadsdk.ZMn.ax.gb();
                com.bytedance.sdk.openadsdk.ZMn.ax.pFY();
                new YM();
                com.bytedance.sdk.component.adexpress.gb.pFY.cHk.gb(com.bytedance.sdk.openadsdk.utils.CJb.gb() * 10);
                com.bytedance.sdk.openadsdk.gq.gb.gq.gb(context, initConfig.isSupportMultiProcess());
                kf.gb().pFY();
                com.bytedance.sdk.openadsdk.core.LQ.ax.gb();
                com.bytedance.sdk.openadsdk.bwT.gb.gb(new gb.InterfaceC0241gb() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.1
                    public void onGdprChanged(int i) {
                        PAGConfig.setGDPRConsent(i);
                    }
                });
                Db.gq = Db.ax(context);
                Czi.pFY();
                com.bykv.vk.openvk.gb.gb.pFY.gb.gb(ZMn.gq().jtD());
                com.bykv.vk.openvk.gb.gb.pFY.gb.gb(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.cHk chkGq = ZMn.gq();
                if (!chkGq.we()) {
                    synchronized (chkGq) {
                        try {
                            if (!chkGq.we()) {
                                chkGq.pFY();
                                chkGq.lK();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.Is();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.Ofk.cHk.gb(true);
                com.bytedance.sdk.component.Ofk.cHk.gb(new com.bytedance.sdk.openadsdk.kf.pFY.gb());
                DeviceUtils.gb(context);
                DeviceUtils.Is(context);
                DeviceUtils.Rct(context);
                com.bytedance.sdk.openadsdk.kf.gb.gb();
                com.bytedance.sdk.openadsdk.core.settings.gq.gb();
                com.bytedance.sdk.openadsdk.kf.ax.gq();
                iwK.id(context);
                com.bytedance.sdk.openadsdk.gq.ax.gb();
                PAGSdk.gq();
                com.bytedance.sdk.openadsdk.core.LQ.ax.pFY();
                com.bytedance.sdk.openadsdk.core.gq.gb.gb().pFY();
                com.bytedance.sdk.component.Ofk.ax.ax.gb(pn.pFY());
                com.bytedance.sdk.component.utils.pFY.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.8.2
                    @Override // com.bytedance.sdk.component.utils.pFY.gb
                    public boolean isEnableAsyncStartActivity() {
                        return com.bytedance.sdk.openadsdk.eo.gb.gb("start_activity_async", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.pFY.gb
                    public boolean isStartActivityBySubThread() {
                        return com.bytedance.sdk.openadsdk.eo.gb.gb("start_act_asy", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.pFY.gb
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return UF.id();
                    }
                });
                iwK.ax();
            }
        });
    }

    public static void closeMultiWebViewFileLock() {
        ax.gb();
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getSDKVersion() {
        if (oD.gb() != null) {
            return oD.gb().ax();
        }
        return "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.12
            @Override // java.lang.Runnable
            public void run() {
                PAGSdk.pFY(context, pAGConfig, pAGInitCallback);
            }
        });
        pn.Ofk();
    }

    public static boolean isInitSuccess() {
        if (pn.gq() == 1) {
            return true;
        }
        return false;
    }

    public static boolean onlyVerityPlayable(String str, int i, String str2, String str3, String str4) {
        if (oD.gb() != null) {
            return oD.gb().gb(str, i, str2, str3, str4);
        }
        return false;
    }

    public static void setAabPackageName(String str) {
        if (!TextUtils.isEmpty(str)) {
            bwT.gb(str);
            gq.gb(str);
        }
    }

    private static void setSdkDisable(boolean z) {
        jK.gb(z);
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (jK.gb()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            UF.jK(new Ofk("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.14
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                    com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(false);
                }
            });
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (jK.gb()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            UF.jK(new Ofk("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.15
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                    com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().gb(false);
                }
            });
        }
    }

    private static void gb(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        pn.gb(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                pFY(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                pFY(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    public static String getBiddingToken(Context context) {
        if (jK.gb()) {
            return null;
        }
        ZMn.pFY(context);
        return getBiddingToken();
    }

    private static void gb(final Context context, final boolean z, final InitConfig initConfig, final long j, final long j2) {
        com.bytedance.sdk.openadsdk.kf.ax.gb();
        com.bytedance.sdk.openadsdk.kf.ax.gb("pangle_sdk_init", true, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zAx = com.bytedance.sdk.openadsdk.core.id.pFY().ax();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j2);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.pFY(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zAx);
                    jSONObject.put("minSdkVersion", iwK.Czi(context));
                    jSONObject.put("targetSdkVersion", iwK.cHk(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    com.bytedance.sdk.openadsdk.core.id.pFY().pFY(false);
                    String str = (String) pn.pFY(initConfig.getData()).first;
                    if (TextUtils.isEmpty(str)) {
                        str = "panglem";
                    }
                    jSONObject.put("mediation", str);
                    String strPFY = com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY();
                    if (TextUtils.isEmpty(strPFY)) {
                        final com.bytedance.sdk.component.Ofk.Czi czi = new com.bytedance.sdk.component.Ofk.Czi(new gb.CallableC0233gb(), 5, 2);
                        UF.gb(new Ofk("pag_gaid") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                czi.run();
                            }
                        });
                        strPFY = (String) czi.get(60L, TimeUnit.SECONDS);
                    }
                    jSONObject.put("gaid", strPFY);
                } catch (Exception e) {
                    CJb.gb("TTAD.PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("pangle_sdk_init").pFY(jSONObject.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void gq() {
        ShortcutManager shortcutManagerIL1Iii;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context contextGb = ZMn.gb();
                if (contextGb == null || (shortcutManagerIL1Iii = i1.IL1Iii(contextGb.getSystemService(AbstractC0078.IL1Iii()))) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.id.pFY().gb(shortcutManagerIL1Iii.isRequestPinShortcutSupported());
            } catch (Throwable unused) {
            }
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (jK.gb()) {
            return null;
        }
        ZMn.pFY(context);
        return getBiddingToken(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void jK() {
        pn.gb(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.bytedance.sdk.openadsdk.ZMn.ax.pFY(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.10
                @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                    com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                    gbVar.pFY("init");
                    return gbVar;
                }
            });
        } catch (Throwable th2) {
            CJb.ax(th2.getMessage(), new Object[0]);
        }
    }

    public static String getBiddingToken(String str) {
        if (jK.gb()) {
            return null;
        }
        if (ZMn.gb() == null || oD.gb() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return oD.gb().gb(pAGBiddingRequest);
    }

    private static void ax(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.id.pFY().ax(initConfig.getData());
        }
        pn.gb(initConfig);
        com.bytedance.sdk.openadsdk.core.id.pFY().ax(pFY(initConfig));
    }

    public static String getBiddingToken() {
        if (jK.gb()) {
            return null;
        }
        return (ZMn.gb() == null || oD.gb() == null) ? "" : oD.gb().gb((PAGBiddingRequest) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Context context, InitConfig initConfig) {
        long j;
        try {
        } catch (Throwable th) {
            th.getMessage();
            CJb.ax("TTAD.PAGSdk", th.getMessage());
            long jElapsedRealtime = SystemClock.elapsedRealtime() - pFY;
            pFY(4000, th.getMessage());
            j = jElapsedRealtime;
        }
        if (isInitSuccess()) {
            jK();
            return;
        }
        jK(context, initConfig);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - pFY;
        jK();
        cHk(context, initConfig);
        j = jElapsedRealtime2;
        gb(context, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - pFY, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean pFY(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(int i, String str) {
        pn.gb(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                try {
                    Iterator<PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i, str);
                        }
                    }
                    com.bytedance.sdk.openadsdk.ZMn.ax.ax(new com.bytedance.sdk.openadsdk.ZMn.gq() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.11
                        @Override // com.bytedance.sdk.openadsdk.ZMn.gq
                        public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
                            com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.ZMn.pFY.gb();
                            gbVar.pFY("init");
                            return gbVar;
                        }
                    });
                } finally {
                }
            }
        } catch (Throwable th) {
            CJb.ax(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String pFY(PAGBiddingRequest pAGBiddingRequest) {
        if (jK.gb()) {
            return null;
        }
        return (ZMn.gb() == null || oD.gb() == null) ? "" : oD.gb().gb(pAGBiddingRequest);
    }
}
