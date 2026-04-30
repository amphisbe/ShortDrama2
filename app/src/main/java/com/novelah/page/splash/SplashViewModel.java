package com.novelah.page.splash;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.mediarouter.media.MediaRouter;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.ApiException;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.bean.BackupUrl;
import com.novelah.key.AppConstant;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.request.CheckVesionAppsoRequest;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.SaveChannelOriginalInfoRequest;
import com.novelah.net.response.CheckVesionAppsoResp;
import com.novelah.net.response.GetConfigurationBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.page.home.HomeRepository;
import com.novelah.util.AdJustUtil;
import com.novelah.util.AppsFlyerUtils;
import com.novelah.util.OriginEventUtils;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.li11;
import com.ruite.ad.NativeadsLoadUtil;
import com.ruite.ad.banner.NativeadsBannerLoadUtil;
import com.safedk.android.utils.j;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020*J\u0006\u00101\u001a\u00020(J\u0006\u00102\u001a\u00020(J\b\u00103\u001a\u00020(H\u0002J\u0014\u00104\u001a\u00020(2\n\u00105\u001a\u000606j\u0002`7H\u0002J\u0014\u00108\u001a\u00020(2\n\u00105\u001a\u000606j\u0002`7H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 ¨\u0006:"}, d2 = {"Lcom/novelah/page/splash/SplashViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "Lkotlin/Lazy;", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "toHomeActivity", "Landroidx/lifecycle/MutableLiveData;", "", "getToHomeActivity", "()Landroidx/lifecycle/MutableLiveData;", "openAd", "getOpenAd", "vmSaveChannelOriginalInfoRes", "Lcom/novelah/net/response/SaveChannelOriginalInfoRes;", "getVmSaveChannelOriginalInfoRes", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "waitChannelOriginalInfo", "getWaitChannelOriginalInfo", "()Z", "setWaitChannelOriginalInfo", "(Z)V", "waitConfigNetBack", "getWaitConfigNetBack", "setWaitConfigNetBack", "waitNovelDetailInfo", "getWaitNovelDetailInfo", "setWaitNovelDetailInfo", MainConstant.SAVECHANNELORIGINALINFOREQUEST, "", "installReferrer", "", "channelType", "isGooglePlayInstant", "isFromADSource", "", "getNovelDetailInfo", "novelId", "initConfig", "checkVesionAppso", "initConfigAgain", "getBackupUrl", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "backupException", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SplashViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean waitChannelOriginalInfo;
    private boolean waitNovelDetailInfo;

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.splash.iIi1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SplashViewModel.splashRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.splash.iIlLiL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SplashViewModel.homeRepository_delegate$lambda$1();
        }
    });
    private final MutableLiveData<Boolean> toHomeActivity = new MutableLiveData<>();
    private final MutableLiveData<Boolean> openAd = new MutableLiveData<>();
    private final MutableLiveData<SaveChannelOriginalInfoRes> vmSaveChannelOriginalInfoRes = new MutableLiveData<>();
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();
    private boolean waitConfigNetBack = true;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/novelah/page/splash/SplashViewModel$Companion;", "", "<init>", "()V", "saveConfiguration", "", j.c, "", "Lcom/novelah/net/response/GetConfigurationBean;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void saveConfiguration(List<GetConfigurationBean> configuration) {
            String configvalue;
            String configvalue2;
            Integer numValueOf;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            for (GetConfigurationBean getConfigurationBean : configuration) {
                String configkey = getConfigurationBean.getConfigkey();
                switch (configkey.hashCode()) {
                    case -1803003313:
                        if (configkey.equals(MainConstant.APP_CONFIG_NATIVE_BANNER_AD_TIMEOUT)) {
                            NativeadsLoadUtil nativeadsLoadUtil = NativeadsLoadUtil.getInstance();
                            Integer numValueOf3 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf3, "valueOf(...)");
                            nativeadsLoadUtil.setNumberOfAds(numValueOf3.intValue());
                        }
                        break;
                    case -1755477318:
                        if (configkey.equals(MainConstant.APP_CONFIG_ADPROPER_IS_EXPOSURE_DATA) && (configvalue = getConfigurationBean.getConfigvalue()) != null) {
                            if (Intrinsics.areEqual(configvalue, "1")) {
                                MMKVUtils.INSTANCE.putBoolean(MainConstant.APP_CONFIG_ADPROPER_IS_EXPOSURE_DATA, true);
                            } else {
                                MMKVUtils.INSTANCE.putBoolean(MainConstant.APP_CONFIG_ADPROPER_IS_EXPOSURE_DATA, false);
                            }
                        }
                        break;
                    case -1506711100:
                        if (configkey.equals(SpKeyConstantKt.LOGIN_METHOD_SELECTION)) {
                            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
                            Integer numValueOf4 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf4, "valueOf(...)");
                            mMKVUtils.putInt(SpKeyConstantKt.LOGIN_METHOD_SELECTION, numValueOf4.intValue());
                        }
                        break;
                    case -1472275468:
                        if (configkey.equals(MainConstant.CREATE_VISITOR_GOLD)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.CREATE_VISITOR_GOLD, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case -1401519405:
                        if (configkey.equals("commend_send_chat_min_word_limit")) {
                            MMKVUtils.INSTANCE.putInt("commend_send_chat_min_word_limit", Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -1374797209:
                        if (configkey.equals(MainConstant.AD_DELAY)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.AD_DELAY, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                            MainConstant.AD_LOADING_TIME = Integer.parseInt(getConfigurationBean.getConfigvalue()) * 1000;
                        }
                        break;
                    case -1328284544:
                        if (configkey.equals(SpKeyConstantKt.VOTE_SHORT_COOL_DOWN)) {
                            MMKVUtils mMKVUtils2 = MMKVUtils.INSTANCE;
                            Integer numValueOf5 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf5, "valueOf(...)");
                            mMKVUtils2.putInt(SpKeyConstantKt.VOTE_SHORT_COOL_DOWN, numValueOf5.intValue());
                        }
                        break;
                    case -1318528053:
                        if (configkey.equals(MainConstant.app_config_free_advert_minute)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.app_config_free_advert_minute, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -1225794825:
                        configkey.equals(MainConstant.APP_CONFIG_FLOW_AD_LOAD_NUM);
                        break;
                    case -1041507551:
                        if (configkey.equals(MainConstant.app_config_guide_add_bookshelf)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.app_config_guide_add_bookshelf, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -988872946:
                        if (configkey.equals(MainConstant.APP_CONFIG_NATIVE_AD_TIMEOUT)) {
                            NativeadsLoadUtil nativeadsLoadUtil2 = NativeadsLoadUtil.getInstance();
                            Integer numValueOf6 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf6, "valueOf(...)");
                            nativeadsLoadUtil2.setTimeOut(numValueOf6.intValue());
                        }
                        break;
                    case -899065283:
                        if (configkey.equals(MainConstant.APP_CONFIG_ADPROPER_NATIVE_BANNER_AD_TIMEOUT)) {
                            NativeadsBannerLoadUtil nativeadsBannerLoadUtil = NativeadsBannerLoadUtil.getInstance();
                            Integer numValueOf7 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf7, "valueOf(...)");
                            nativeadsBannerLoadUtil.setAdproperAdTimeOut(numValueOf7.intValue());
                        }
                        break;
                    case -800236166:
                        if (configkey.equals(MainConstant.POP_UP_PROTOCOL_CONTENT)) {
                            MMKVUtils mMKVUtils3 = MMKVUtils.INSTANCE;
                            mMKVUtils3.putString(MainConstant.POP_UP_PROTOCOL_CONTENT, getConfigurationBean.getContent());
                            mMKVUtils3.putString(MainConstant.POP_UP_PROTOCOL_CONTENT_TITLE, getConfigurationBean.getTitle());
                        }
                        break;
                    case -736171449:
                        if (configkey.equals(MainConstant.APP_REQUEST_API_DOMAIN_URL) && (configvalue2 = getConfigurationBean.getConfigvalue()) != null && configvalue2.length() > 0) {
                            li11.f28903IL1Iii = configvalue2;
                        }
                        break;
                    case -634135614:
                        if (configkey.equals(AppConstant.TRIGGER_SECONDS_BEFORE_END)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.TRIGGER_SECONDS_BEFORE_END, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -422957550:
                        if (configkey.equals(MainConstant.READTOOL_MENU_DISPLAYED)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.READTOOL_MENU_DISPLAYED, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -366528802:
                        if (configkey.equals(MainConstant.SYSTEM_PUSH_TIP_INTERVAL)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.SYSTEM_PUSH_TIP_INTERVAL, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case -259927833:
                        if (configkey.equals(MainConstant.OPEN_SCREEN_REPLAY_TIME)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.OPEN_SCREEN_REPLAY_TIME, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case -42115143:
                        if (configkey.equals(MainConstant.VIP_INCOME_REMIND)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.VIP_INCOME_REMIND, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 89086746:
                        if (configkey.equals(AppConstant.APP_CONFIG_SHORT_VIDEO_TAB)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.APP_CONFIG_SHORT_VIDEO_TAB, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 178017860:
                        if (configkey.equals(MainConstant.APP_ARTICLE_LIST_CACHE_TIME)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.APP_ARTICLE_LIST_CACHE_TIME, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 210615897:
                        if (configkey.equals(AppConstant.ALLOW_EXCHANGE)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.ALLOW_EXCHANGE, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 758572749:
                        if (configkey.equals(AppConstant.WATCH_FOLLOW_THRESHOLD)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.WATCH_FOLLOW_THRESHOLD, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 850651712:
                        if (configkey.equals(MainConstant.ADJUST_INITIALIZE) && (numValueOf = Integer.valueOf(getConfigurationBean.getConfigvalue())) != null && numValueOf.intValue() == 1) {
                            AdJustUtil.INSTANCE.initAdjust();
                        }
                        break;
                    case 1024326108:
                        if (configkey.equals(MainConstant.SHOW_SIGN_IN_WINDOW_STATE)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.SHOW_SIGN_IN_WINDOW_STATE, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 1072062086:
                        if (configkey.equals(MainConstant.RELAY_SUCCESS_REWARD_GOLD)) {
                            MMKVUtils mMKVUtils4 = MMKVUtils.INSTANCE;
                            mMKVUtils4.putString(MainConstant.RELAY_SUCCESS_REWARD_GOLD, getConfigurationBean.getConfigvalue());
                            mMKVUtils4.putString(MainConstant.RELAY_SUCCESS_REWARD_GOLD_STR, getConfigurationBean.getClickgoldStr());
                        }
                        break;
                    case 1275879194:
                        if (configkey.equals(AppConstant.MAX_PRELOAD_BYTES)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.MAX_PRELOAD_BYTES, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 1293451047:
                        if (configkey.equals(MainConstant.ARTICLE_RECOMMENT_LIST_RECOMMENT_TOPIC_COUNT)) {
                            NativeadsLoadUtil nativeadsLoadUtil3 = NativeadsLoadUtil.getInstance();
                            Integer numValueOf8 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                            Intrinsics.checkNotNullExpressionValue(numValueOf8, "valueOf(...)");
                            nativeadsLoadUtil3.setAdproperAdTimeOut(numValueOf8.intValue());
                        }
                        break;
                    case 1323157345:
                        if (configkey.equals(SpKeyConstantKt.APPSFLYER_INITIALIZE) && (numValueOf2 = Integer.valueOf(getConfigurationBean.getConfigvalue())) != null && numValueOf2.intValue() == 1) {
                            Activity topActivity = SelfActivityManager.INSTANCE.getTopActivity();
                            if (topActivity != null) {
                                AppsFlyerUtils.INSTANCE.initAppsFlyer(topActivity);
                            } else {
                                Companion companion = SplashViewModel.INSTANCE;
                                AppsFlyerUtils.INSTANCE.initAppsFlyer(App.INSTANCE.getInstance());
                            }
                        }
                        break;
                    case 1501564885:
                        if (configkey.equals(MainConstant.ARTICLE_CONTENT_LENGTH)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.ARTICLE_CONTENT_LENGTH, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 1669432212:
                        if (configkey.equals(MainConstant.APP_CONFIG_NOVEL_READ_POPUP_SHARE_INTERVAL_MINUTE)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.APP_CONFIG_NOVEL_READ_POPUP_SHARE_INTERVAL_MINUTE, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 1683845898:
                        if (configkey.equals(MainConstant.APP_CONFIG_PERMISSION_NOTIFY_INTERVAL)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.APP_CONFIG_PERMISSION_NOTIFY_INTERVAL, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 1782723055:
                        if (configkey.equals(AppConstant.NOVEL_IS_SHOW)) {
                            MMKVUtils.INSTANCE.putInt(AppConstant.NOVEL_IS_SHOW, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 1826168662:
                        if (configkey.equals(MainConstant.ARTICLE_TITLE_LENGTH)) {
                            MMKVUtils.INSTANCE.putString(MainConstant.ARTICLE_TITLE_LENGTH, getConfigurationBean.getConfigvalue());
                        }
                        break;
                    case 1845131862:
                        if (configkey.equals(MainConstant.APP_CONFIG_CORRECTION_VOTE_SHOW_PERCENT)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.APP_CONFIG_CORRECTION_VOTE_SHOW_PERCENT, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 1877743544:
                        if (configkey.equals(MainConstant.READ_PAGE)) {
                            MMKVUtils.INSTANCE.putInt(MainConstant.READ_PAGE, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                        }
                        break;
                    case 2064283071:
                        if (configkey.equals(MainConstant.SHOW_OPEN_SCREEN)) {
                            try {
                                MMKVUtils.INSTANCE.putInt(MainConstant.SHOW_OPEN_SCREEN, Integer.parseInt(getConfigurationBean.getConfigvalue()));
                            } catch (Exception unused) {
                                MMKVUtils.INSTANCE.putInt(MainConstant.SHOW_OPEN_SCREEN, 0);
                            }
                        }
                        break;
                    case 2083365627:
                        if (configkey.equals(MainConstant.APP_CONFIG_REWARD_RATIO)) {
                            try {
                                MMKVUtils mMKVUtils5 = MMKVUtils.INSTANCE;
                                Integer numValueOf9 = Integer.valueOf(getConfigurationBean.getConfigvalue());
                                Intrinsics.checkNotNullExpressionValue(numValueOf9, "valueOf(...)");
                                mMKVUtils5.putInt(MainConstant.APP_CONFIG_REWARD_RATIO, numValueOf9.intValue());
                            } catch (Exception unused2) {
                            }
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$checkVesionAppso$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$checkVesionAppso$1", f = "SplashViewModel.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SplashViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                SplashRepository splashRepository = SplashViewModel.this.getSplashRepository();
                CheckVesionAppsoRequest checkVesionAppsoRequest = new CheckVesionAppsoRequest();
                this.label = 1;
                obj = splashRepository.checkVesionAppso(checkVesionAppsoRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MMKVUtils.INSTANCE.putInt(AppConstant.CheckVesionAppso, ((CheckVesionAppsoResp) obj).getAppso());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$getBackupUrl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$getBackupUrl$1", f = "SplashViewModel.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $e;
        int label;
        final /* synthetic */ SplashViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30511(Exception exc, SplashViewModel splashViewModel, Continuation<? super C30511> continuation) {
            super(2, continuation);
            this.$e = exc;
            this.this$0 = splashViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30511(this.$e, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C30511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v8, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            BackupUrl backupUrl = null;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Bundle bundle = new Bundle();
                    bundle.putString("error", this.$e.toString());
                    App.INSTANCE.getFireBaseInstance().IL1Iii("user_network_error", bundle);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    SplashViewModel$getBackupUrl$1$string$1 splashViewModel$getBackupUrl$1$string$1 = new SplashViewModel$getBackupUrl$1$string$1(null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io2, splashViewModel$getBackupUrl$1$string$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? M6853Ll1 = new com.google.gson.I1I().m6853Ll1((String) obj, BackupUrl.class);
                objectRef.element = M6853Ll1;
                BackupUrl backupUrl2 = (BackupUrl) M6853Ll1;
                if (backupUrl2 != null) {
                    if (Intrinsics.areEqual(((BackupUrl) M6853Ll1).getSt(), "0")) {
                        backupUrl = backupUrl2;
                    }
                    if (backupUrl != null) {
                        SplashViewModel splashViewModel = this.this$0;
                        li11.f28903IL1Iii = ((BackupUrl) objectRef.element).getDm();
                        splashViewModel.initConfigAgain();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$getNovelDetailInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$getNovelDetailInfo$1", f = "SplashViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30521 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30521(String str, Continuation<? super C30521> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SplashViewModel.this.new C30521(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30521) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                SplashViewModel.this.setWaitNovelDetailInfo(true);
                SplashRepository splashRepository = SplashViewModel.this.getSplashRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.label = 1;
                obj = splashRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SplashViewModel.this.getVmNovelDetailInfoResp().setValue((GetNovelDetailInfoResp) obj);
            SplashViewModel.this.setWaitNovelDetailInfo(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1", f = "SplashViewModel.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {204, 205, 206, Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 232, 232}, m = "invokeSuspend", n = {"configurationDeferred", "wapPageMenuDeferred", "wapPageMenuDeferred", "adPositionList", "adPositionList", j.c, j.c, "listItem"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C30531 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1$2", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SplashViewModel splashViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = splashViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getOpenAd().setValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$1$6, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1$6", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Exception $e;
            int label;
            final /* synthetic */ SplashViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(SplashViewModel splashViewModel, Exception exc, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = splashViewModel;
                this.$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.this$0, this.$e, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    SplashViewModel.super.onError();
                    this.this$0.backupException(this.$e);
                    this.this$0.getToHomeActivity().setValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$1$7, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1$7", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(SplashViewModel splashViewModel, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = splashViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setWaitConfigNetBack(false);
                    this.this$0.getToHomeActivity().setValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public C30531(Continuation<? super C30531> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SplashViewModel.this.new C30531(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30531) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x0133, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8) != r0) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x0161, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r9, r1, r8) == r0) goto L68;
         */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00c4 A[Catch: all -> 0x0020, Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:13:0x0030, B:47:0x00f5, B:49:0x00fc, B:54:0x0109, B:18:0x0040, B:39:0x00c0, B:41:0x00c4, B:42:0x00d7, B:21:0x004d, B:35:0x00ab, B:24:0x0059, B:31:0x0096, B:27:0x0066), top: B:71:0x0007, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00f1  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00f5 A[Catch: all -> 0x0020, Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:13:0x0030, B:47:0x00f5, B:49:0x00fc, B:54:0x0109, B:18:0x0040, B:39:0x00c0, B:41:0x00c4, B:42:0x00d7, B:21:0x004d, B:35:0x00ab, B:24:0x0059, B:31:0x0096, B:27:0x0066), top: B:71:0x0007, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[Catch: all -> 0x0020, Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:13:0x0030, B:47:0x00f5, B:49:0x00fc, B:54:0x0109, B:18:0x0040, B:39:0x00c0, B:41:0x00c4, B:42:0x00d7, B:21:0x004d, B:35:0x00ab, B:24:0x0059, B:31:0x0096, B:27:0x0066), top: B:71:0x0007, outer: #0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 410
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashViewModel.C30531.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfigAgain$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfigAgain$1", f = "SplashViewModel.kt", i = {1, 2, 2, 2}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_PRESENTATION_DISPLAY_CHANGED, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, 267}, m = "invokeSuspend", n = {j.c, j.c, "listItem", "adPositionList"}, s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class C30551 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public C30551(Continuation<? super C30551> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SplashViewModel.this.new C30551(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30551) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashViewModel.C30551.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$saveChannelOriginalInfoRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$saveChannelOriginalInfoRequest$1", f = "SplashViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30571 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $channelType;
        final /* synthetic */ String $installReferrer;
        final /* synthetic */ int $isFromADSource;
        final /* synthetic */ String $isGooglePlayInstant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30571(String str, String str2, String str3, int i, Continuation<? super C30571> continuation) {
            super(1, continuation);
            this.$installReferrer = str;
            this.$channelType = str2;
            this.$isGooglePlayInstant = str3;
            this.$isFromADSource = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SplashViewModel.this.new C30571(this.$installReferrer, this.$channelType, this.$isGooglePlayInstant, this.$isFromADSource, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30571) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                OriginEventUtils.INSTANCE.sendEvent(OriginEventUtils.AWAKE_SESSION);
                SplashViewModel.this.setWaitChannelOriginalInfo(true);
                HomeRepository homeRepository = SplashViewModel.this.getHomeRepository();
                SaveChannelOriginalInfoRequest saveChannelOriginalInfoRequest = new SaveChannelOriginalInfoRequest(this.$installReferrer, this.$channelType, this.$isGooglePlayInstant, this.$isFromADSource);
                this.label = 1;
                obj = homeRepository.saveChannelOriginalInfo(saveChannelOriginalInfoRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SplashViewModel.this.getVmSaveChannelOriginalInfoRes().setValue((SaveChannelOriginalInfoRes) obj);
            MMKVUtils.INSTANCE.putBoolean(MainConstant.ISSAVECHANNEL, true);
            SplashViewModel.this.setWaitChannelOriginalInfo(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$getNovelDetailInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$getNovelDetailInfo$2", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SplashViewModel.this.setWaitNovelDetailInfo(false);
                SplashViewModel.this.getToHomeActivity().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$2", f = "SplashViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30542 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfig$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$2$1", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SplashViewModel splashViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = splashViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.setWaitConfigNetBack(false);
                    this.this$0.getToHomeActivity().setValue(Boxing.boxBoolean(true));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public C30542(Continuation<? super C30542> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashViewModel.this.new C30542(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30542) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SplashViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$initConfigAgain$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfigAgain$2", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30562 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30562(Continuation<? super C30562> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashViewModel.this.new C30562(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30562) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SplashViewModel.super.onError();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashViewModel$saveChannelOriginalInfoRequest$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$saveChannelOriginalInfoRequest$2", f = "SplashViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30582 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30582(Continuation<? super C30582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashViewModel.this.new C30582(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30582) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SplashViewModel.this.setWaitChannelOriginalInfo(false);
                SplashViewModel.this.getToHomeActivity().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void backupException(Exception e) {
        if (e != null) {
            String message = e.getMessage();
            if ((message == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) "Timeout", false, 2, (Object) null)) && (e instanceof ApiException)) {
                return;
            }
            getBackupUrl(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeRepository getHomeRepository() {
        return (HomeRepository) this.homeRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeRepository homeRepository_delegate$lambda$1() {
        return new HomeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initConfigAgain() {
        launch(new C30551(null), new C30562(null));
    }

    public static /* synthetic */ void saveChannelOriginalInfoRequest$default(SplashViewModel splashViewModel, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        splashViewModel.saveChannelOriginalInfoRequest(str, str2, str3, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$0() {
        return new SplashRepository();
    }

    public final void checkVesionAppso() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    public final void getNovelDetailInfo(String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launch(new C30521(novelId, null), new AnonymousClass2(null));
    }

    public final MutableLiveData<Boolean> getOpenAd() {
        return this.openAd;
    }

    public final MutableLiveData<Boolean> getToHomeActivity() {
        return this.toHomeActivity;
    }

    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    public final MutableLiveData<SaveChannelOriginalInfoRes> getVmSaveChannelOriginalInfoRes() {
        return this.vmSaveChannelOriginalInfoRes;
    }

    public final boolean getWaitChannelOriginalInfo() {
        return this.waitChannelOriginalInfo;
    }

    public final boolean getWaitConfigNetBack() {
        return this.waitConfigNetBack;
    }

    public final boolean getWaitNovelDetailInfo() {
        return this.waitNovelDetailInfo;
    }

    public final void initConfig() {
        launch(new C30531(null), new C30542(null));
    }

    public final void saveChannelOriginalInfoRequest(String installReferrer, String channelType, String isGooglePlayInstant, int isFromADSource) {
        Intrinsics.checkNotNullParameter(installReferrer, "installReferrer");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(isGooglePlayInstant, "isGooglePlayInstant");
        launch(new C30571(installReferrer, channelType, isGooglePlayInstant, isFromADSource, null), new C30582(null));
    }

    public final void setWaitChannelOriginalInfo(boolean z) {
        this.waitChannelOriginalInfo = z;
    }

    public final void setWaitConfigNetBack(boolean z) {
        this.waitConfigNetBack = z;
    }

    public final void setWaitNovelDetailInfo(boolean z) {
        this.waitNovelDetailInfo = z;
    }

    private final void getBackupUrl(Exception e) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C30511(e, this, null), 3, null);
    }
}
