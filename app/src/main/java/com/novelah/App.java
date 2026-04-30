package com.novelah;

import I11li1.C1153il;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import com.android.billingclient.api.ProductDetails;
import com.anjlab.android.iab.v3.PurchaseData;
import com.anjlab.android.iab.v3.PurchaseInfo;
import com.anjlab.android.iab.v3.PurchaseState;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.mediation.MaxAd;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.drake.brv.utils.BRV;
import com.drake.statelayout.StateConfig;
import com.example.mvvm.base.ActivityPlusImpl;
import com.example.mvvm.base.ActivityPlusUtil;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.baseNet.LoginState;
import com.example.mvvm.baseNet.NetHelper;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IiL;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.example.mvvm.utils.iILLL1;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.ResponseInfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.lLi1LL;
import com.google.firebase.messaging.FirebaseMessaging;
import com.lzx.starrysky.StarrySkyInstall;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SaveIncentiveVideoRewardRequest;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.page.common.NewsRefreshHeadView;
import com.novelah.page.deeplink.DeepLinkActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.pay.PayUtil;
import com.novelah.page.pay.entity.CheckInAppPurchaseRequest;
import com.novelah.page.pay.entity.ReportAppPurchaseRequest;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.entity.QueryCardClassInfoReq;
import com.novelah.page.splash.SplashActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AndroidVideoCache;
import com.novelah.util.AppsFlyerUtils;
import com.novelah.util.LoginUtil;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.TiktokUtil;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.openad.AdCallback;
import com.ruite.ad.openad.AppOpenManager;
import com.ruite.ad.openad.PangleOpenAdManager;
import com.ruite.ad.reward.RewardADConstant;
import com.ruite.ad.reward.RewardListener;
import com.ruite.ad.utils.ADPlatformInitUtils;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.smartdigimkt.q0.b;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p001I1ILII1.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J2\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u001dJ\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002J\u001c\u0010%\u001a\u00020\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0018\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\rH\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u0019H\u0016J\u0012\u0010.\u001a\u00020\u001d2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0014\u00101\u001a\u0004\u0018\u00010\u00192\b\u00102\u001a\u0004\u0018\u000103H\u0002J\b\u00104\u001a\u00020\u001dH\u0016J\u0010\u00105\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u000106R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u00068"}, d2 = {"Lcom/novelah/App;", "Landroid/app/Application;", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "Lcom/ruite/ad/openad/AdCallback;", "<init>", "()V", "purchaseData", "Lcom/anjlab/android/iab/v3/PurchaseData;", "getPurchaseData", "()Lcom/anjlab/android/iab/v3/PurchaseData;", "setPurchaseData", "(Lcom/anjlab/android/iab/v3/PurchaseData;)V", "skuDetails", "Lcom/android/billingclient/api/ProductDetails;", "getSkuDetails", "()Lcom/android/billingclient/api/ProductDetails;", "setSkuDetails", "(Lcom/android/billingclient/api/ProductDetails;)V", "registerReceiver", "Landroid/content/Intent;", "receiver", "Landroid/content/BroadcastReceiver;", b.P0, "Landroid/content/IntentFilter;", "broadcastPermission", "", "scheduler", "Landroid/os/Handler;", "onCreate", "", "initPssdk", "initRefreshHeader", AdminPermission.CONTEXT, "Landroid/content/Context;", "requestTryCoupon", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "sendFbEvent", "checkInAppPurchase", "req", "Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;", "skuDetail", "reportAppPurchase", "Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;", "initPurchaseHandler", "getCommunicatorId", "onMessageReceived", "message", "Lcom/applovin/communicator/AppLovinCommunicatorMessage;", "getJson", TJAdUnitConstants.String.BUNDLE, "Landroid/os/Bundle;", "close", "openVodByUri", "Landroid/app/Activity;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/novelah/App\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,980:1\n10#2,2:981\n1#3:983\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/novelah/App\n*L\n819#1:981,2\n*E\n"})
public final class App extends Application implements AppLovinCommunicatorSubscriber, AdCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static AppOpenManager appOpenManager;

    @Nullable
    private static PangleOpenAdManager appPangleOpenManager;
    private static int count;
    public static FirebaseAnalytics fireBaseInstance;
    public static C1153il.llL1ii handler;
    public static App instance;
    private static boolean isHotStart;
    private static long lastTime;

    @Nullable
    private static AppEventsLogger logger;
    private static boolean showCopy;
    private static boolean showShare;
    private static boolean tempIgnoreSplashAD;

    @Nullable
    private static Uri uri;

    @Nullable
    private PurchaseData purchaseData;

    @Nullable
    private ProductDetails skuDetails;

    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00104\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001b\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\u001eR\"\u00107\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010K\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010\u001b\u001a\u0004\bL\u0010\u0006\"\u0004\bM\u0010\u001eR\"\u0010N\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010\u001b\u001a\u0004\bO\u0010\u0006\"\u0004\bP\u0010\u001eR$\u0010R\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006X"}, d2 = {"Lcom/novelah/App$Companion;", "", "<init>", "()V", "", "isNewUser", "()Z", "", "action", "Landroid/os/Bundle;", "getAnalyticsBundle", "(Ljava/lang/String;)Landroid/os/Bundle;", "", "lastTime", "J", "getLastTime", "()J", "setLastTime", "(J)V", "LI11li1/丨il$ll丨L1ii;", "handler", "LI11li1/丨il$ll丨L1ii;", "getHandler", "()LI11li1/丨il$ll丨L1ii;", "setHandler", "(LI11li1/丨il$ll丨L1ii;)V", "tempIgnoreSplashAD", "Z", "getTempIgnoreSplashAD", "setTempIgnoreSplashAD", "(Z)V", "Lcom/ruite/ad/openad/AppOpenManager;", "appOpenManager", "Lcom/ruite/ad/openad/AppOpenManager;", "getAppOpenManager", "()Lcom/ruite/ad/openad/AppOpenManager;", "setAppOpenManager", "(Lcom/ruite/ad/openad/AppOpenManager;)V", "Lcom/ruite/ad/openad/PangleOpenAdManager;", "appPangleOpenManager", "Lcom/ruite/ad/openad/PangleOpenAdManager;", "getAppPangleOpenManager", "()Lcom/ruite/ad/openad/PangleOpenAdManager;", "setAppPangleOpenManager", "(Lcom/ruite/ad/openad/PangleOpenAdManager;)V", "Lcom/novelah/App;", "instance", "Lcom/novelah/App;", "getInstance", "()Lcom/novelah/App;", "setInstance", "(Lcom/novelah/App;)V", "isHotStart", "setHotStart", "", "count", "I", "getCount", "()I", "setCount", "(I)V", "Landroid/net/Uri;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "fireBaseInstance", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getFireBaseInstance", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setFireBaseInstance", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "showShare", "getShowShare", "setShowShare", "showCopy", "getShowCopy", "setShowCopy", "Lcom/facebook/appevents/AppEventsLogger;", "logger", "Lcom/facebook/appevents/AppEventsLogger;", "getLogger", "()Lcom/facebook/appevents/AppEventsLogger;", "setLogger", "(Lcom/facebook/appevents/AppEventsLogger;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final Bundle getAnalyticsBundle(@Nullable String action) {
            Bundle bundle = new Bundle();
            bundle.putString("Action", action);
            return bundle;
        }

        @NotNull
        public final FirebaseAnalytics getFireBaseInstance() {
            FirebaseAnalytics firebaseAnalytics = App.fireBaseInstance;
            if (firebaseAnalytics != null) {
                return firebaseAnalytics;
            }
            Intrinsics.throwUninitializedPropertyAccessException("fireBaseInstance");
            return null;
        }

        @NotNull
        public final C1153il.llL1ii getHandler() {
            C1153il.llL1ii lll1ii = App.handler;
            if (lll1ii != null) {
                return lll1ii;
            }
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            return null;
        }

        @NotNull
        public final App getInstance() {
            App app = App.instance;
            if (app != null) {
                return app;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        public final void setFireBaseInstance(@NotNull FirebaseAnalytics firebaseAnalytics) {
            Intrinsics.checkNotNullParameter(firebaseAnalytics, "<set-?>");
            App.fireBaseInstance = firebaseAnalytics;
        }

        public final void setHandler(@NotNull C1153il.llL1ii lll1ii) {
            Intrinsics.checkNotNullParameter(lll1ii, "<set-?>");
            App.handler = lll1ii;
        }

        public final void setInstance(@NotNull App app) {
            Intrinsics.checkNotNullParameter(app, "<set-?>");
            App.instance = app;
        }

        @Nullable
        public final AppOpenManager getAppOpenManager() {
            return App.appOpenManager;
        }

        @Nullable
        public final PangleOpenAdManager getAppPangleOpenManager() {
            return App.appPangleOpenManager;
        }

        public final int getCount() {
            return App.count;
        }

        public final long getLastTime() {
            return App.lastTime;
        }

        @Nullable
        public final AppEventsLogger getLogger() {
            return App.logger;
        }

        public boolean getShowCopy() {
            return App.showCopy;
        }

        public boolean getShowShare() {
            return App.showShare;
        }

        public final boolean getTempIgnoreSplashAD() {
            return App.tempIgnoreSplashAD;
        }

        @Nullable
        public final Uri getUri() {
            return App.uri;
        }

        public final boolean isHotStart() {
            return App.isHotStart;
        }

        public final boolean isNewUser() {
            if (String.valueOf(getInstance().getPackageManager().getPackageInfo(AppUtils.INSTANCE.appPackageName(getInstance()), 0).firstInstallTime).compareTo("2021-03-12") <= 0) {
                return false;
            }
            return true;
        }

        public final void setAppOpenManager(@Nullable AppOpenManager appOpenManager) {
            App.appOpenManager = appOpenManager;
        }

        public final void setAppPangleOpenManager(@Nullable PangleOpenAdManager pangleOpenAdManager) {
            App.appPangleOpenManager = pangleOpenAdManager;
        }

        public final void setCount(int i) {
            App.count = i;
        }

        public final void setHotStart(boolean z) {
            App.isHotStart = z;
        }

        public final void setLastTime(long j) {
            App.lastTime = j;
        }

        public final void setLogger(@Nullable AppEventsLogger appEventsLogger) {
            App.logger = appEventsLogger;
        }

        public void setShowCopy(boolean z) {
            App.showCopy = z;
        }

        public void setShowShare(boolean z) {
            App.showShare = z;
        }

        public final void setTempIgnoreSplashAD(boolean z) {
            App.tempIgnoreSplashAD = z;
        }

        public final void setUri(@Nullable Uri uri) {
            App.uri = uri;
        }
    }

    /* JADX INFO: renamed from: com.novelah.App$checkInAppPurchase$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.App$checkInAppPurchase$1", f = "App.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInAppPurchaseRequest $req;
        final /* synthetic */ ProductDetails $skuDetail;
        int label;
        final /* synthetic */ App this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProductDetails productDetails, CheckInAppPurchaseRequest checkInAppPurchaseRequest, App app, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$skuDetail = productDetails;
            this.$req = checkInAppPurchaseRequest;
            this.this$0 = app;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$skuDetail, this.$req, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                App$checkInAppPurchase$1$bean$1 app$checkInAppPurchase$1$bean$1 = new App$checkInAppPurchase$1$bean$1(this.$req, this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, app$checkInAppPurchase$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((Unit) obj) != null) {
                ProductDetails productDetails = this.$skuDetail;
                AppsFlyerUtils appsFlyerUtils = AppsFlyerUtils.INSTANCE;
                Companion companion = App.INSTANCE;
                appsFlyerUtils.sendPurchase(companion.getInstance(), productDetails);
                TiktokUtil.INSTANCE.sendPurchase(companion.getInstance(), productDetails);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.App$reportAppPurchase$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.App$reportAppPurchase$1", f = "App.kt", i = {}, l = {596}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ReportAppPurchaseRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25391(ReportAppPurchaseRequest reportAppPurchaseRequest, Continuation<? super C25391> continuation) {
            super(2, continuation);
            this.$req = reportAppPurchaseRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25391(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                App$reportAppPurchase$1$bean$1 app$reportAppPurchase$1$bean$1 = new App$reportAppPurchase$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, app$reportAppPurchase$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestTryCoupon(AppCompatActivity activity) {
    }

    public final void initPssdk() {
    }

    @Override // android.app.Application
    public void onCreate() {
        Logger.d("SafeDK|SafeDK: App> Lcom/novelah/App;->onCreate()V");
        DexBridge.appClassOnCreateBefore(this);
        safedk_App_onCreate_e906b3485f4a2e61e3124e7ba7bc273f(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @Nullable
    public Intent registerReceiver(@Nullable BroadcastReceiver receiver, @Nullable IntentFilter filter) {
        return Build.VERSION.SDK_INT >= 26 ? super.registerReceiver(receiver, filter, 4) : super.registerReceiver(receiver, filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getJson(Bundle bundle) throws JSONException {
        if (bundle == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        jSONObject.put("ad_source", AppLovinMediationProvider.MAX);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("nameValuePairs", jSONObject.toString());
        return jSONObject2.toString();
    }

    private final void initPurchaseHandler() {
        INSTANCE.setHandler(new C1153il.llL1ii() { // from class: com.novelah.App.initPurchaseHandler.1
            @Override // I11li1.C1153il.llL1ii
            public void onBillingError(int p0, Throwable p1) {
                LogUtil.INSTANCE.e("onBillingError");
                if (p0 == 1) {
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.Show_Order_Continue_Dialog, String.class).I1I("");
                }
                PurchaseData purchaseData = App.this.getPurchaseData();
                String str = purchaseData != null ? purchaseData.f3735L11 : null;
                PurchaseData purchaseData2 = App.this.getPurchaseData();
                String str2 = purchaseData2 != null ? purchaseData2.f24699LLL : null;
                PurchaseData purchaseData3 = App.this.getPurchaseData();
                String str3 = purchaseData3 != null ? purchaseData3.f3738ill : null;
                PayUtil payUtil = PayUtil.INSTANCE;
                ReportAppPurchaseRequest reportAppPurchaseRequest = new ReportAppPurchaseRequest(str, str2, str3, payUtil.getPriceCurrencyCode(App.this.getSkuDetails()), payUtil.getFormattedPrice(App.this.getSkuDetails()));
                if (p0 == -3) {
                    reportAppPurchaseRequest.remark = "SERVICE_TIMEOUT";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                    return;
                }
                if (p0 == -2) {
                    reportAppPurchaseRequest.remark = "FEATURE_NOT_SUPPORTED";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                    return;
                }
                if (p0 == -1) {
                    reportAppPurchaseRequest.remark = "SERVICE_DISCONNECTED";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                    return;
                }
                if (p0 == 1) {
                    reportAppPurchaseRequest.remark = "USER_CANCELED";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                    return;
                }
                if (p0 == 2) {
                    reportAppPurchaseRequest.remark = "SERVICE_UNAVAILABLE";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                    return;
                }
                if (p0 == 3) {
                    reportAppPurchaseRequest.remark = "BILLING_UNAVAILABLE";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                } else if (p0 == 4) {
                    reportAppPurchaseRequest.remark = "ITEM_UNAVAILABLE";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                } else {
                    if (p0 != 6) {
                        return;
                    }
                    reportAppPurchaseRequest.remark = "ERROR";
                    App.this.reportAppPurchase(reportAppPurchaseRequest);
                }
            }

            @Override // I11li1.C1153il.llL1ii
            public void onProductPurchased(String p0, PurchaseInfo purchaseInfo) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                LogUtil.INSTANCE.e("onProductPurchased");
                App.this.setPurchaseData(purchaseInfo != null ? purchaseInfo.f3742LlIl : null);
                PurchaseData purchaseData = App.this.getPurchaseData();
                if ((purchaseData != null ? purchaseData.f3734IIiI : null) == PurchaseState.PurchasedSuccessfully) {
                    p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
                    PurchaseData purchaseData2 = App.this.getPurchaseData();
                    String str = purchaseData2 != null ? purchaseData2.f3735L11 : null;
                    final App app = App.this;
                    Ilil2.m16441L11I(str, new C1153il.iIi1() { // from class: com.novelah.App$initPurchaseHandler$1$onProductPurchased$1
                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsError(String p02) {
                        }

                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsResponse(List<ProductDetails> p02) {
                            App app2 = app;
                            p254lL.ILil Ilil3 = p254lL.ILil.Ilil();
                            PurchaseData purchaseData3 = app.getPurchaseData();
                            app2.setSkuDetails(Ilil3.m16439IiL(purchaseData3 != null ? purchaseData3.f3735L11 : null));
                            PurchaseData purchaseData4 = app.getPurchaseData();
                            String str2 = purchaseData4 != null ? purchaseData4.f3735L11 : null;
                            PurchaseData purchaseData5 = app.getPurchaseData();
                            String str3 = purchaseData5 != null ? purchaseData5.f24699LLL : null;
                            PurchaseData purchaseData6 = app.getPurchaseData();
                            String str4 = purchaseData6 != null ? purchaseData6.f3738ill : null;
                            PayUtil payUtil = PayUtil.INSTANCE;
                            CheckInAppPurchaseRequest checkInAppPurchaseRequest = new CheckInAppPurchaseRequest(str2, str3, str4, payUtil.getPriceCurrencyCode(app.getSkuDetails()), payUtil.getFormattedPrice(app.getSkuDetails()));
                            ProductDetails skuDetails = app.getSkuDetails();
                            if (skuDetails != null) {
                                app.checkInAppPurchase(checkInAppPurchaseRequest, skuDetails);
                            }
                        }
                    });
                }
            }

            @Override // I11li1.C1153il.llL1ii
            public void onPurchaseHistoryRestored() {
                LogUtil.INSTANCE.e("onPurchaseHistoryRestored");
            }

            @Override // I11li1.C1153il.llL1ii
            public void onBillingInitialized() {
                p254lL.ILil Ilil2 = p254lL.ILil.Ilil();
                final App app = App.this;
                Ilil2.m16437ILl(new C1153il.lIlii() { // from class: com.novelah.App$initPurchaseHandler$1$onBillingInitialized$1
                    @Override // I11li1.C1153il.lIlii
                    public void onPurchasesError() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.ArrayList] */
                    @Override // I11li1.C1153il.lIlii
                    public void onPurchasesSuccess() {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new ArrayList(p254lL.ILil.Ilil().m16443lIiI());
                        p254lL.ILil Ilil3 = p254lL.ILil.Ilil();
                        ArrayList arrayList = (ArrayList) objectRef.element;
                        final App app2 = app;
                        Ilil3.ILL(arrayList, new C1153il.iIi1() { // from class: com.novelah.App$initPurchaseHandler$1$onBillingInitialized$1$onPurchasesSuccess$1
                            @Override // I11li1.C1153il.iIi1
                            public void onSkuDetailsError(String p0) {
                            }

                            @Override // I11li1.C1153il.iIi1
                            public void onSkuDetailsResponse(List<ProductDetails> p0) {
                                ArrayList<String> arrayList2 = objectRef.element;
                                App app3 = app2;
                                for (String str : arrayList2) {
                                    PurchaseInfo purchaseInfoM16445il = p254lL.ILil.Ilil().m16445il(str);
                                    app3.setPurchaseData(purchaseInfoM16445il != null ? purchaseInfoM16445il.f3742LlIl : null);
                                    app3.setSkuDetails(p254lL.ILil.Ilil().m16439IiL(str));
                                    PurchaseData purchaseData = app3.getPurchaseData();
                                    String str2 = purchaseData != null ? purchaseData.f3735L11 : null;
                                    PurchaseData purchaseData2 = app3.getPurchaseData();
                                    String str3 = purchaseData2 != null ? purchaseData2.f24699LLL : null;
                                    PurchaseData purchaseData3 = app3.getPurchaseData();
                                    String str4 = purchaseData3 != null ? purchaseData3.f3738ill : null;
                                    PayUtil payUtil = PayUtil.INSTANCE;
                                    CheckInAppPurchaseRequest checkInAppPurchaseRequest = new CheckInAppPurchaseRequest(str2, str3, str4, payUtil.getPriceCurrencyCode(app3.getSkuDetails()), payUtil.getFormattedPrice(app3.getSkuDetails()));
                                    ProductDetails skuDetails = app3.getSkuDetails();
                                    if (skuDetails != null) {
                                        app3.checkInAppPurchase(checkInAppPurchaseRequest, skuDetails);
                                    }
                                }
                            }
                        });
                    }
                });
                JavaToKotlinNet.INSTANCE.queryCardClassInfo(new QueryCardClassInfoReq(), new J2KCallBackWithT<BuyPointResponse>() { // from class: com.novelah.App$initPurchaseHandler$1$onBillingInitialized$2
                    @Override // com.novelah.net.J2KCallBackWithT
                    public void backT(BuyPointResponse any) {
                        if (any == null) {
                            return;
                        }
                        ReadActivity.INSTANCE.setServer(any);
                        ArrayList arrayList = new ArrayList();
                        for (BuyPointResponse.BuyPoint buyPoint : any.cardList) {
                            if (!TextUtils.isEmpty(buyPoint.paymentPlatformProductCode)) {
                                arrayList.add(buyPoint.paymentPlatformProductCode);
                            }
                        }
                        p254lL.ILil.Ilil().ILL(arrayList, new C1153il.iIi1() { // from class: com.novelah.App$initPurchaseHandler$1$onBillingInitialized$2$backT$1
                            @Override // I11li1.C1153il.iIi1
                            public void onSkuDetailsError(String s) {
                                Intrinsics.checkNotNullParameter(s, "s");
                            }

                            @Override // I11li1.C1153il.iIi1
                            public void onSkuDetailsResponse(List<ProductDetails> list) {
                            }
                        });
                    }
                });
                LogUtil.INSTANCE.e("onBillingInitialized");
            }
        });
    }

    private final void initRefreshHeader(final Context context) {
        ClassicsFooter.f14019lIIiIlL = "";
        ClassicsFooter.f14020i11LL = "";
        ClassicsFooter.f14018iIl1il = context.getString(R$string.novelloading);
        ClassicsFooter.f29237LI11 = context.getString(R$string.support_recycler_load_more_message);
        ClassicsFooter.f29239LiL1 = "";
        ClassicsFooter.f29240Liil1L1l = context.getString(R$string.support_recycler_load_error);
        ClassicsFooter.f29238LL = context.getString(R$string.support_recycler_more_not);
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new p001I1ILII1.I1I() { // from class: com.novelah.I1I
            @Override // p001I1ILII1.I1I
            public final RefreshHeader IL1Iii(Context context2, RefreshLayout refreshLayout) {
                return App.initRefreshHeader$lambda$3(context, context2, refreshLayout);
            }
        });
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new p001I1ILII1.ILil() { // from class: com.novelah.I丨L
            @Override // p001I1ILII1.ILil
            public final RefreshFooter IL1Iii(Context context2, RefreshLayout refreshLayout) {
                return App.initRefreshHeader$lambda$4(context, context2, refreshLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RefreshHeader initRefreshHeader$lambda$3(Context context, Context context2, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(context2, "<unused var>");
        Intrinsics.checkNotNullParameter(refreshLayout, "<unused var>");
        return new NewsRefreshHeadView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RefreshFooter initRefreshHeader$lambda$4(Context context, Context context2, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(context2, "<unused var>");
        Intrinsics.checkNotNullParameter(refreshLayout, "<unused var>");
        return new ClassicsFooter(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(Context context, RefreshLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        layout.setEnableFooterFollowWhenNoMoreData(true);
        layout.setEnableLoadMoreWhenContentNotFull(true);
    }

    public static void safedk_App_onCreate_e906b3485f4a2e61e3124e7ba7bc273f(App p0) {
        String path;
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            if (!Intrinsics.areEqual(processName, p0.getPackageName())) {
                WebView.setDataDirectorySuffix(processName);
            }
        }
        super.onCreate();
        Companion companion = INSTANCE;
        companion.setInstance(p0);
        LogUtil.INSTANCE.init(false);
        p217L1I1Ll.ILil.m15765IiL().m15768lLi1LL().IL1Iii(false);
        p0.registerActivityLifecycleCallbacks(new ActivityLife());
        SelfActivityManager.INSTANCE.register(p0);
        NetHelper.INSTANCE.setmContext(companion.getInstance()).setRuitAllDataKey("czx9NOVI").setRuitKey("czx9NOVI").setRuitBackKey("czx9NOVI").setLoginState(new LoginState() { // from class: com.novelah.App.onCreate.1
            @Override // com.example.mvvm.baseNet.LoginState
            public void is9998(String updateMsg, String updateTime) {
                Intrinsics.checkNotNullParameter(updateMsg, "updateMsg");
                Intrinsics.checkNotNullParameter(updateTime, "updateTime");
            }

            @Override // com.example.mvvm.baseNet.LoginState
            public void is9999(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                H5Activity.Companion companion2 = H5Activity.INSTANCE;
                Context applicationContext = App.this.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                companion2.open(applicationContext, url);
                LoginUtil.INSTANCE.logout(App.INSTANCE.getInstance());
            }
        });
        SmartRefreshLayout.setDefaultRefreshInitializer(new IL() { // from class: com.novelah.IL1Iii
            @Override // p001I1ILII1.IL
            public final void IL1Iii(Context context, RefreshLayout refreshLayout) {
                App.onCreate$lambda$0(context, refreshLayout);
            }
        });
        StateConfig.setEmptyLayout(R$layout.empty_view);
        StateConfig.setErrorLayout(R$layout.error_view);
        StateConfig.setLoadingLayout(R$layout.loading_view);
        StateConfig.setRetryIds(R$id.rl_root);
        lLi1LL.iIi1(p0);
        companion.setFireBaseInstance(FirebaseAnalytics.getInstance(p0));
        FirebaseMessaging.LlLI1().m6773LlLLL(true);
        MMKVUtils.INSTANCE.init(companion.getInstance());
        SPUtils.init(companion.getInstance());
        p092iIL.IL1Iii.IL1Iii(p0);
        FacebookSdk.setAutoInitEnabled(true);
        ADPlatformInitUtils.initPangle(p0.getApplicationContext(), new ADPlatformInitUtils.SdkInitListener() { // from class: com.novelah.ILil
            @Override // com.ruite.ad.utils.ADPlatformInitUtils.SdkInitListener
            public final void onSdkInitialized() {
                App.onCreate$lambda$2();
            }
        });
        p035IlL.ILil.ILil();
        logger = AppEventsLogger.INSTANCE.newLogger(p0);
        BRV.INSTANCE.setModelId(2);
        ActivityPlusUtil.INSTANCE.setActivityPlusListener(new ActivityPlusImpl() { // from class: com.novelah.App.onCreate.5
            @Override // com.example.mvvm.base.ActivityPlusImpl, com.example.mvvm.base.ActivityPlusListener
            public void observeExtraKey(final BaseActivity<?> activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Bus bus = Bus.INSTANCE;
                final App app = App.this;
                p2691lIii.IL1Iii.ILil(BusKeyKt.OPEN_VOD_BY_URI, Object.class).mo15763IL(activity, new Observer() { // from class: com.novelah.App$onCreate$5$observeExtraKey$$inlined$observe$1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(T t) {
                        if (activity.getIsFront()) {
                            app.openVodByUri(activity);
                        }
                    }
                });
                final App app2 = App.this;
                p2691lIii.IL1Iii.ILil(BusKeyKt.Request_Try_Coupon, Object.class).mo15763IL(activity, new Observer() { // from class: com.novelah.App$onCreate$5$observeExtraKey$$inlined$observe$2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(T t) {
                        if (activity.getIsFront()) {
                            app2.requestTryCoupon(activity);
                        }
                    }
                });
                p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(activity, new Observer() { // from class: com.novelah.App$onCreate$5$observeExtraKey$$inlined$observe$3
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(T t) {
                        if (activity.getIsFront()) {
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new App$onCreate$5$observeExtraKey$3$1(null), 3, null);
                        }
                    }
                });
            }
        });
        ContextWrapper contextWrapperIL1Iii = iILLL1.IL1Iii(p0, IiL.I1I());
        Intrinsics.checkNotNullExpressionValue(contextWrapperIL1Iii, "wrap(...)");
        p0.initRefreshHeader(contextWrapperIL1Iii);
        ADManage.getInstance().setRewardListener(new RewardListener() { // from class: com.novelah.App.onCreate.6
            @Override // com.ruite.ad.reward.RewardListener
            public void logAdmobAdRevenue(String adUnitId, ResponseInfo responseInfo, AdValue adValue, String adFormat) {
                Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                Intrinsics.checkNotNullParameter(adFormat, "adFormat");
                TiktokUtil.INSTANCE.logAdmobAdRevenue(adUnitId, responseInfo, adValue, adFormat);
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void logMaxAdRevenue(MaxAd maxAd) {
                Intrinsics.checkNotNullParameter(maxAd, "maxAd");
                TiktokUtil.INSTANCE.logMaxAdRevenue(App.INSTANCE.getInstance(), maxAd);
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void logPangleAdRevenue(PAGRevenueInfo pagRevenueInfo) {
                TiktokUtil.INSTANCE.logPangleAdRevenue(pagRevenueInfo);
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void showAdNotAvailableDialog() {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil("TaskCenterNoAd", String.class).I1I("");
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void uploadAdValueInfo(JSONObject adValue) {
                if (adValue != null) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new App$onCreate$6$uploadAdValueInfo$1$1(adValue, null), 3, null);
                }
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void uploadInfo(String rewardAmount, String placementId, String placementName, String platformName, String adPosition) {
                final String str;
                SaveIncentiveVideoRewardRequest saveIncentiveVideoRewardRequest;
                Intrinsics.checkNotNullParameter(rewardAmount, "rewardAmount");
                Intrinsics.checkNotNullParameter(placementId, "placementId");
                Intrinsics.checkNotNullParameter(placementName, "placementName");
                Intrinsics.checkNotNullParameter(platformName, "platformName");
                Intrinsics.checkNotNullParameter(adPosition, "adPosition");
                if (TextUtils.isEmpty(adPosition)) {
                    return;
                }
                if (!Intrinsics.areEqual(GoogleADConstant.ACTIVE_TOP_REWARD, adPosition) || RewardADConstant.rewardADShowCount <= 0) {
                    str = adPosition;
                    saveIncentiveVideoRewardRequest = new SaveIncentiveVideoRewardRequest(Lil.m4426IL(), rewardAmount, placementId, placementName, platformName, adPosition);
                } else {
                    str = adPosition;
                    saveIncentiveVideoRewardRequest = new SaveIncentiveVideoRewardRequest(Lil.m4426IL(), rewardAmount, placementId, placementName, platformName, str, String.valueOf(RewardADConstant.rewardADShowGold));
                }
                JavaToKotlinNet.INSTANCE.saveIncentiveVideoReward(saveIncentiveVideoRewardRequest, new J2KCallBack() { // from class: com.novelah.App$onCreate$6$uploadInfo$1
                    @Override // com.novelah.net.J2KCallBack
                    public void backT(Object any) {
                        if (RewardADConstant.rewardADShowCount == 0 && Intrinsics.areEqual(GoogleADConstant.ACTIVE_TOP_REWARD, str)) {
                            Bus bus = Bus.INSTANCE;
                            p2691lIii.IL1Iii.ILil("TaskCenterGETAPPSTATE", String.class).I1I("");
                        }
                    }
                });
            }

            @Override // com.ruite.ad.reward.RewardListener
            public void uploadPlayLetAdValueInfo(JSONObject adValue) {
                Intrinsics.checkNotNullParameter(adValue, "adValue");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new App$onCreate$6$uploadPlayLetAdValueInfo$1(adValue, null), 3, null);
            }
        });
        StarrySkyInstall cache = StarrySkyInstall.init(p0).setOpenCache(true).setAutoManagerFocus(false).setCache(new AndroidVideoCache(p0));
        File externalCacheDir = p0.getExternalCacheDir();
        if (externalCacheDir == null || (path = externalCacheDir.getPath()) == null) {
            path = "";
        }
        cache.setCacheDestFileDir(path).apply();
        p0.initPurchaseHandler();
        AppLovinCommunicator.getInstance(p0.getApplicationContext()).subscribe(p0, "max_revenue_events");
    }

    private final void sendFbEvent(PurchaseData purchaseData, ProductDetails skuDetails) {
        if (SPUtils.getBoolean(MainConstant.KEY_DEEPLINK_FROM_FACEBOOK, false) && 1 == MMKVUtils.INSTANCE.getInt(MainConstant.purchase_event_control, 1)) {
            Bundle bundle = new Bundle();
            bundle.putString(AppEventsConstants.EVENT_PARAM_CURRENCY, "SGD");
            bundle.putString(AppEventsConstants.EVENT_PARAM_CONTENT_TYPE, skuDetails != null ? skuDetails.getTitle() : null);
            bundle.putString(AppEventsConstants.EVENT_PARAM_CONTENT_ID, purchaseData != null ? purchaseData.f3735L11 : null);
            try {
                BuyPointResponse buyPointResponse = HomeActivity.INSTANCE.getBuyPointResponse();
                String str = "";
                if (buyPointResponse == null) {
                    buyPointResponse = ReadActivity.INSTANCE.getServer();
                }
                if (buyPointResponse != null) {
                    Iterator<BuyPointResponse.BuyPoint> it = buyPointResponse.cardList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BuyPointResponse.BuyPoint next = it.next();
                        if (StringsKt.equals$default(purchaseData != null ? purchaseData.f3735L11 : null, next.paymentPlatformProductCode, false, 2, null)) {
                            str = next.originalPrice;
                            break;
                        }
                    }
                }
                AppEventsLogger appEventsLogger = logger;
                if (appEventsLogger != null) {
                    appEventsLogger.logEvent(AppEventsConstants.EVENT_NAME_PURCHASED, Double.parseDouble(str), bundle);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                e.printStackTrace();
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    @Override // com.ruite.ad.openad.AdCallback
    public void close() {
        Activity topActivity;
        PangleOpenAdManager pangleOpenAdManager;
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.APP_OPEN_AD_CLOSE, Integer.class).I1I(0);
        if (!ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO) || (topActivity = SelfActivityManager.INSTANCE.getTopActivity()) == null || (pangleOpenAdManager = appPangleOpenManager) == null) {
            return;
        }
        pangleOpenAdManager.loadAd(topActivity, GoogleADConstant.APP_OPEN_GO);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    @NotNull
    public String getCommunicatorId() {
        return "points";
    }

    @Nullable
    public final PurchaseData getPurchaseData() {
        return this.purchaseData;
    }

    @Nullable
    public final ProductDetails getSkuDetails() {
        return this.skuDetails;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(@Nullable AppLovinCommunicatorMessage message) {
        if (message == null || !Intrinsics.areEqual("max_revenue_events", message.getTopic())) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new App$onMessageReceived$1$1(message, this, null), 3, null);
    }

    public final void openVodByUri(@Nullable Activity activity) {
        Uri uri2;
        Activity topActivity = activity == null ? SelfActivityManager.INSTANCE.getTopActivity() : activity;
        if (topActivity == null || (activity instanceof DeepLinkActivity) || (activity instanceof SplashActivity) || (uri2 = uri) == null) {
            return;
        }
        String queryParameter = uri2.getQueryParameter("playletId");
        String queryParameter2 = uri2.getQueryParameter("playletEpisodesId");
        String queryParameter3 = uri2.getQueryParameter("playletChannel");
        uri2.getQueryParameter("content_id");
        uri = null;
        if (queryParameter == null || queryParameter3 == null) {
            return;
        }
        if (queryParameter2 != null) {
            if (Intrinsics.areEqual(queryParameter3, "fameink")) {
                VideoActivity.INSTANCE.open(topActivity, Long.parseLong(queryParameter), Long.parseLong(queryParameter2));
            }
        } else if (Intrinsics.areEqual(queryParameter3, "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, topActivity, Long.parseLong(queryParameter), false, 4, null);
        }
    }

    public final void setPurchaseData(@Nullable PurchaseData purchaseData) {
        this.purchaseData = purchaseData;
    }

    public final void setSkuDetails(@Nullable ProductDetails productDetails) {
        this.skuDetails = productDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkInAppPurchase(CheckInAppPurchaseRequest req, ProductDetails skuDetail) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(skuDetail, req, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportAppPurchase(ReportAppPurchaseRequest req) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25391(req, null), 3, null);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    @Nullable
    public Intent registerReceiver(@Nullable BroadcastReceiver receiver, @Nullable IntentFilter filter, @Nullable String broadcastPermission, @Nullable Handler scheduler) {
        if (Build.VERSION.SDK_INT >= 26) {
            return super.registerReceiver(receiver, filter, broadcastPermission, scheduler, 4);
        }
        return super.registerReceiver(receiver, filter, broadcastPermission, scheduler);
    }
}
