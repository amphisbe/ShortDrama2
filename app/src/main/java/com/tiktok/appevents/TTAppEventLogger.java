package com.tiktok.appevents;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.unity.TTUnityBridge;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTHandlerUtil;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TTAppEventLogger {
    public static final String NETWORK_IS_TURNED_OFF = "SDK can't send tracking events to server, it will be cached locally, and will be sent in batches only after startTracking";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_CONFIG_IS_NOT_FETCHED = "Skip flushing because global config is not fetched";
    static final String SKIP_FLUSHING_BECAUSE_GLOBAL_SWITCH_IS_TURNED_OFF = "Skip flushing because global switch is turned off";
    static final String TAG = "com.tiktok.appevents.TTAppEventLogger";
    static final int THRESHOLD = 100;
    private static int TIME_BUFFER = 0;
    public static boolean autoTrackPaymentEnable = true;
    public static boolean autoTrackRetentionEnable = true;
    static int totalDumped;
    final TTAutoEventsManager autoEventsManager;
    int counter;
    final List<TTConst.AutoEvents> disabledEvents;
    Lifecycle lifecycle;
    final boolean lifecycleTrackEnable;
    static ScheduledExecutorService eventLoop = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static ScheduledExecutorService timerService = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    static boolean metricsEnabled = true;
    private static final TTLifecycleListener mLifecycleListener = new TTLifecycleListener();
    int flushId = 0;
    ScheduledFuture<?> future = null;
    ScheduledFuture<?> timeFuture = null;
    private final Runnable batchFlush = new Runnable() { // from class: com.tiktok.appevents.LlLI1
        @Override // java.lang.Runnable
        public final void run() {
            TTAppEventLogger.I1I(this.f14182ill);
        }
    };
    Handler uiThreadHandler = new Handler(Looper.getMainLooper());
    private Runnable heartRunnable = new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                TTAppEventLogger.this.startHeart();
                if (!TTActivityLifecycleCallbacksListener.isBackground() && TikTokBusinessSdk.isGlobalConfigFetched().booleanValue() && TikTokBusinessSdk.isSystemActivated()) {
                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("session_activity", TTUtil.getMetaWithTS(Long.valueOf(System.currentTimeMillis())), null);
                }
            } catch (Throwable unused) {
            }
        }
    };
    TTLogger logger = new TTLogger(TAG, TikTokBusinessSdk.getLogLevel());

    public enum FlushReason {
        THRESHOLD,
        TIMER,
        START_UP,
        FORCE_FLUSH,
        IDENTIFY,
        LOGOUT
    }

    public void flush(FlushReason flushReason) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(TAG);
        int i = 0;
        if (!TikTokBusinessSdk.isGlobalConfigFetched().booleanValue()) {
            this.logger.info(SKIP_FLUSHING_BECAUSE_GLOBAL_CONFIG_IS_NOT_FETCHED, new Object[0]);
            return;
        }
        if (!TikTokBusinessSdk.isSystemActivated()) {
            this.logger.info(SKIP_FLUSHING_BECAUSE_GLOBAL_SWITCH_IS_TURNED_OFF, new Object[0]);
            return;
        }
        try {
            if (TikTokBusinessSdk.getNetworkSwitch()) {
                this.logger.debug("Start flush, version %d reason is %s", Integer.valueOf(this.flushId), flushReason.name());
                TTAppEventPersist fromDisk = TTAppEventStorage.readFromDisk();
                fromDisk.addEvents(TTAppEventsQueue.exportAllEvents());
                int size = fromDisk.getAppEvents().size() + TTEdpAppEventsQueue.size();
                try {
                    List<TTAppEvent> listReportAppEvent = TTRequest.reportAppEvent(TTRequestBuilder.getBasePayloadWithTs(), fromDisk.getAppEvents(), false);
                    TTRequest.reportAppEvent(TTRequestBuilder.getBasePayloadWithTs(), TTEdpAppEventsQueue.exportAllEvents(), true);
                    if (!listReportAppEvent.isEmpty()) {
                        this.logger.debug("Failed to send %d events, will save to disk", Integer.valueOf(listReportAppEvent.size()));
                        TTAppEventStorage.persist(listReportAppEvent);
                    }
                    this.logger.debug("END flush, version %d reason is %s", Integer.valueOf(this.flushId), flushReason.name());
                    this.flushId++;
                    i = size;
                } catch (Throwable th) {
                    th = th;
                    i = size;
                    TTEdpAppEventsQueue.clearAll();
                    TTCrashHandler.handleCrash(TAG, th, 2);
                }
            } else {
                this.logger.info(NETWORK_IS_TURNED_OFF, new Object[0]);
                TTAppEventStorage.persist(null);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (i != 0) {
            try {
                monitorMetric("flush", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("type", flushReason.name()).put("interval", TIME_BUFFER).put("size", i), null);
            } catch (Exception unused) {
            }
        }
        addToQ(new Runnable() { // from class: com.tiktok.appevents.ILil
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.initCrashReporter();
            }
        });
    }

    public void stopScheduler() {
        try {
            ScheduledFuture<?> scheduledFuture = this.future;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.future = null;
            }
            ScheduledFuture<?> scheduledFuture2 = this.timeFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.timeFuture = null;
            }
        } catch (Throwable th) {
            this.logger.error(th, "stop scheduler exception", new Object[0]);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, null, false);
    }

    public static /* synthetic */ void ILL(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3 = TTRequestBuilder.getHealthMonitorBase();
        } catch (Exception unused) {
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("type", "metric");
            jSONObject4.put("name", str);
            if (jSONObject != null) {
                jSONObject4.put("meta", jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject4.put("extra", jSONObject2);
            }
            jSONObject3.put("monitor", jSONObject4);
        } catch (Exception unused2) {
        }
        TTCrashHandler.retryLater(jSONObject3);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static /* synthetic */ void m9054L11I(TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        try {
            JSONObject jSONObject = new JSONObject(TTRequest.fetchDeferredDeeplinkWithCompletion());
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optJSONObject("data").optString("ddl");
            if (iOptInt != 0 || TextUtils.isEmpty(strOptString)) {
                fetchDeferredDeeplinkCompletion.completion("", new ErrorData(iOptInt, jSONObject.optString("message", "")));
            } else {
                fetchDeferredDeeplinkCompletion.completion(strOptString, null);
            }
        } catch (Throwable unused) {
            fetchDeferredDeeplinkCompletion.completion("", new ErrorData(-2, ErrorData.TT_DDL_MSG_HTTP_ERROR));
        }
    }

    private void activateSdk() {
        this.autoEventsManager.trackOnAppOpenEvents();
        startScheduler();
        flush(FlushReason.START_UP);
        TTEDPEventTrack.trackFirstAppLaunch();
    }

    private void addToLater(Runnable runnable, int i) {
        try {
            eventLoop.schedule(runnable, i, TimeUnit.SECONDS);
        } catch (Throwable th) {
            onExecuteFailed(runnable, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addToTask(final TTAppEvent tTAppEvent, final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable final JSONObject jSONObject, final String str2, final boolean z) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m9052IiL(this.f14174ill, tTAppEvent, z, jSONObject, tTAppEventType, str, str2);
            }
        });
    }

    private void doStartScheduler(final int i, boolean z) {
        try {
            if (this.future == null) {
                this.future = eventLoop.scheduleAtFixedRate(this.batchFlush, z ? 0L : i, i, TimeUnit.SECONDS);
            }
            if (this.timeFuture != null || TikTokBusinessSdk.nextTimeFlushListener == null) {
                return;
            }
            this.counter = i;
            this.timeFuture = timerService.scheduleAtFixedRate(new Runnable() { // from class: com.tiktok.appevents.Lil
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.m9051IL(this.f14180ill, i);
                }
            }, 0L, 1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            TikTokBusinessSdk.setSdkGlobalSwitch(Boolean.FALSE);
        }
    }

    public void addToQ(Runnable runnable) {
        try {
            eventLoop.execute(runnable);
        } catch (Throwable th) {
            onExecuteFailed(runnable, th);
        }
    }

    public void clearAll() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.IL丨丨l
            @Override // java.lang.Runnable
            public final void run() {
                this.f14179ill.clearAllImmediately();
            }
        });
    }

    public void fetchDeferredDeeplinkWithCompletion(final TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.Ll丨1
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m9054L11I(fetchDeferredDeeplinkCompletion);
            }
        });
    }

    public void fetchGlobalConfig(int i) {
        addToLater(new Runnable() { // from class: com.tiktok.appevents.lI丨lii
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.m9056lLi1LL(this.f14188ill);
            }
        }, i);
    }

    public void flushWithReason(final FlushReason flushReason) {
        this.logger.debug(flushReason.name() + " triggered flush", new Object[0]);
        addToQ(new Runnable() { // from class: com.tiktok.appevents.iIi1
            @Override // java.lang.Runnable
            public final void run() {
                this.f14184ill.flush(flushReason);
            }
        });
    }

    public void forceFlush() {
        flushWithReason(FlushReason.FORCE_FLUSH);
    }

    public boolean identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        TTUserInfo tTUserInfo = TTUserInfo.sharedInstance;
        if (tTUserInfo.isIdentified()) {
            this.logger.warn("SDK is already identified, if you want to switch to anotheruser account, plz call TiktokBusinessSDK.logout() first and then identify", new Object[0]);
            return false;
        }
        tTUserInfo.setIdentified();
        if (!TextUtils.isEmpty(str)) {
            tTUserInfo.setExternalId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tTUserInfo.setExternalUserName(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            tTUserInfo.setPhoneNumber(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            tTUserInfo.setEmail(str4);
        }
        trackEvent(TTAppEvent.TTAppEventType.identify, null, null, null, false);
        flushWithReason(FlushReason.IDENTIFY);
        return true;
    }

    public void initConfig(long j, final TikTokBusinessSdk.TTInitCallback tTInitCallback, final AtomicBoolean atomicBoolean) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.I1I
            @Override // java.lang.Runnable
            public final void run() {
                this.f14170ill.startHeart();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initAppSessionId();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.l丨Li1LL
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initInstallReferrer();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.updateSensigInfo();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.I丨iL
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initUserAgent();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.L丨1丨1丨I
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.丨il
            @Override // java.lang.Runnable
            public final void run() {
                TTEdpAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.ILL
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.ILil(tTInitCallback, atomicBoolean);
            }
        });
        fetchGlobalConfig(0);
        monitorMetric("init_start", TTUtil.getMetaWithTS(Long.valueOf(j)), null);
    }

    public void monitorMetric(@NonNull final String str, @Nullable final JSONObject jSONObject, @Nullable final JSONObject jSONObject2) {
        if (metricsEnabled) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.ll丨L1ii
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.ILL(str, jSONObject, jSONObject2);
                }
            });
        }
    }

    public void persistEvents() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.I11li1
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventStorage.persist(null);
            }
        });
    }

    public void persistMonitor() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.iIlLiL
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.persistToFile();
            }
        });
    }

    public void restartScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, true);
        }
    }

    public void startScheduler() {
        int i = TIME_BUFFER;
        if (i != 0) {
            doStartScheduler(i, false);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject, String str2) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, false);
    }

    public void trackEdp(String str, @Nullable JSONObject jSONObject, String str2) {
        trackEvent(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, true);
    }

    public TTAppEventLogger(boolean z, List<TTConst.AutoEvents> list, int i, boolean z2) {
        this.lifecycleTrackEnable = z;
        this.disabledEvents = list;
        TIME_BUFFER = i;
        this.counter = i;
        this.lifecycle = ProcessLifecycleOwner.get().getLifecycle();
        if (z2) {
            metricsEnabled = false;
        }
        final TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener = new TTActivityLifecycleCallbacksListener(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TTAppEventLogger.this.lifecycle.addObserver(tTActivityLifecycleCallbacksListener);
                    }
                });
            }
            TikTokBusinessSdk.getApplicationContext().registerActivityLifecycleCallbacks(mLifecycleListener);
        } catch (Throwable unused) {
        }
        this.autoEventsManager = new TTAutoEventsManager(this);
    }

    public static /* synthetic */ void I1I(TTAppEventLogger tTAppEventLogger) {
        tTAppEventLogger.getClass();
        tTAppEventLogger.flush(FlushReason.TIMER);
    }

    public static /* synthetic */ void ILil(TikTokBusinessSdk.TTInitCallback tTInitCallback, AtomicBoolean atomicBoolean) {
        try {
            if (!TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
                atomicBoolean.set(true);
                if (tTInitCallback != null) {
                    tTInitCallback.success();
                    return;
                }
                return;
            }
            if (tTInitCallback != null) {
                tTInitCallback.fail(-2, TTConst.ERROR_MESSAGE_INVALID_ID);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void Ilil(TTAppEventLogger tTAppEventLogger, List list) {
        tTAppEventLogger.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TTPurchaseInfo tTPurchaseInfo = (TTPurchaseInfo) it.next();
                JSONObject purchaseProps = TTInAppPurchaseManager.getPurchaseProps(tTPurchaseInfo);
                if (purchaseProps != null) {
                    tTAppEventLogger.track(TTContentsEventConstants.ContentsEventName.EVENT_NAME_PURCHASE, purchaseProps, tTPurchaseInfo.getEventId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ void m9051IL(TTAppEventLogger tTAppEventLogger, int i) {
        tTAppEventLogger.getClass();
        TikTokBusinessSdk.nextTimeFlushListener.timeLeft(tTAppEventLogger.counter);
        if (tTAppEventLogger.counter == 0) {
            tTAppEventLogger.counter = i;
        }
        tTAppEventLogger.counter--;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ void m9052IiL(TTAppEventLogger tTAppEventLogger, TTAppEvent tTAppEvent, boolean z, JSONObject jSONObject, TTAppEvent.TTAppEventType tTAppEventType, String str, String str2) {
        tTAppEventLogger.getClass();
        if (tTAppEvent == null) {
            if (z) {
                try {
                    jSONObject.put("track_source", "edp");
                } catch (Throwable unused) {
                    return;
                }
            }
            tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject.toString(), str2, TikTokBusinessSdk.getTTAppIds());
        }
        if (z) {
            TTEdpAppEventsQueue.addEvent(tTAppEvent);
        } else {
            TTAppEventsQueue.addEvent(tTAppEvent);
        }
        if (TTAppEventsQueue.size() + TTEdpAppEventsQueue.size() > 100) {
            tTAppEventLogger.flush(FlushReason.THRESHOLD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllImmediately() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        TTAppEventStorage.clearAll();
    }

    public static List<TTAppEvent> getSuccessfulEvents() {
        return TTRequest.getSuccessfullySentRequests();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m9056lLi1LL(TTAppEventLogger tTAppEventLogger) {
        tTAppEventLogger.getClass();
        try {
            try {
                tTAppEventLogger.logger.info("Fetching global config....", new Object[0]);
                JSONObject businessSDKConfig = TTRequest.getBusinessSDKConfig();
                if (businessSDKConfig == null) {
                    tTAppEventLogger.logger.info("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                } else {
                    JSONObject jSONObject = (JSONObject) businessSDKConfig.get("business_sdk_config");
                    boolean z = jSONObject.getBoolean(EDPConfig.ConfigConst.ENABLE_SDK);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    String string = jSONObject.getString("available_version");
                    String string2 = jSONObject.getString("domain");
                    boolean zOptBoolean = jSONObject.optBoolean("enable_debug_mode", false);
                    TikTokBusinessSdk.setSdkGlobalSwitch(boolValueOf);
                    tTAppEventLogger.logger.debug("enable_sdk=" + boolValueOf, new Object[0]);
                    if (!z) {
                        tTAppEventLogger.logger.info("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                        tTAppEventLogger.clearAllImmediately();
                    }
                    if (zOptBoolean) {
                        TikTokBusinessSdk.enableDebugMode();
                    } else {
                        TikTokBusinessSdk.disableDebugMode();
                    }
                    TikTokBusinessSdk.setApiAvailableVersion(string);
                    TikTokBusinessSdk.setApiTrackDomain(string2);
                    tTAppEventLogger.logger.debug("available_version=" + string, new Object[0]);
                    TikTokBusinessSdk.setGlobalConfigFetched();
                    autoTrackRetentionEnable = jSONObject.optBoolean("auto_track_Retention_enable");
                    autoTrackPaymentEnable = jSONObject.optBoolean("auto_track_Payment_enable");
                    TTUnityBridge.setConfigCallback(businessSDKConfig);
                    EDPConfig.optConfig(jSONObject.optJSONObject(EDPConfig.ConfigConst.EDP_NATIVE_SDK_CONFIG));
                    if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                        return;
                    }
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            } catch (JSONException e) {
                e.printStackTrace();
                tTAppEventLogger.logger.warn("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            } catch (Exception e2) {
                tTAppEventLogger.logger.warn("Errors occurred during initGlobalConfig because of " + e2.getMessage(), new Object[0]);
                e2.printStackTrace();
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.isActivatedLogicRun) {
                    return;
                }
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            }
        } catch (Throwable th) {
            if (TikTokBusinessSdk.isSystemActivated() && !TikTokBusinessSdk.isActivatedLogicRun) {
                TikTokBusinessSdk.isActivatedLogicRun = true;
                tTAppEventLogger.activateSdk();
            }
            throw th;
        }
    }

    private void onExecuteFailed(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.logger.error(th, "Runnable execute error", new Object[0]);
        }
    }

    private void trackEvent(final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable JSONObject jSONObject, final String str2, final boolean z) {
        if (TikTokBusinessSdk.isSystemActivated() && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            try {
                if ("enhanced_data_postback".equals(jSONObject.optString("monitor_type", ""))) {
                    TTEDPEventTrack.trackUnityEvent(str, jSONObject);
                    return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            final JSONObject jSONObject2 = jSONObject;
            if (TikTokBusinessSdk.isEnableDebugMode().booleanValue()) {
                this.uiThreadHandler.post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z) {
                                jSONObject2.put("track_source", "edp");
                            }
                            TTAppEvent tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject2.toString(), str2, TikTokBusinessSdk.getTTAppIds());
                            tTAppEvent.setScreenShot();
                            TTAppEventLogger.this.addToTask(tTAppEvent, null, null, null, null, z);
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else {
                addToTask(null, tTAppEventType, str, jSONObject2, str2, z);
            }
        }
    }

    public void closeHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.heartRunnable);
    }

    public void destroy() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        stopScheduler();
    }

    public void logout() {
        TTUserInfo.reset(TikTokBusinessSdk.getApplicationContext(), true);
        flushWithReason(FlushReason.LOGOUT);
    }

    public void startHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.heartRunnable);
        TTHandlerUtil.getInstance().postDelayed(this.heartRunnable, 60000L);
    }

    public void trackPurchase(final List<TTPurchaseInfo> list) {
        if (!TikTokBusinessSdk.isSystemActivated()) {
            this.logger.info("Global switch is off, ignore track purchase", new Object[0]);
        } else {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.lIi丨I
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.Ilil(this.f14186ill, list);
                }
            });
        }
    }
}
