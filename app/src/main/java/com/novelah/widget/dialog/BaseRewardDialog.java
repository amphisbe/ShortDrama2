package com.novelah.widget.dialog;

import I1IILIIL.IL1Iii;
import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.facebook.share.internal.ShareConstants;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.AppConstant;
import com.novelah.net.response.BubbleListItem;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.widget.NativePangleDialogAdView;
import com.novelah.widget.NativeTopOnDialogAdView;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.mrec.MrecAdByOneUtil;
import com.ruite.ad.nativeMopub.MaxNative;
import com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil;
import com.thinkup.nativead.api.NativeAd;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081LllI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ~2\u00020\u00012\u00020\u0002:\u0002~\u007fBa\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJC\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00140\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00142\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\t2\b\b\u0002\u0010)\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010'J\u000f\u0010+\u001a\u00020\u001bH\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0014H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0004¢\u0006\u0004\b/\u0010\u0016J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u0010.J\r\u00101\u001a\u00020\u0014¢\u0006\u0004\b1\u0010.J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u0010.J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010.J\u000f\u00104\u001a\u00020\u0014H\u0014¢\u0006\u0004\b4\u0010.J\u000f\u00105\u001a\u00020\u0014H\u0014¢\u0006\u0004\b5\u0010.J\u000f\u00106\u001a\u00020\u0014H\u0014¢\u0006\u0004\b6\u0010.J\u0017\u00108\u001a\u00020\u00142\b\b\u0002\u00107\u001a\u00020\u0005¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0014¢\u0006\u0004\b:\u0010.J\u000f\u0010;\u001a\u00020\u001bH\u0014¢\u0006\u0004\b;\u0010,J\u001f\u0010@\u001a\u00020\u00142\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bC\u0010DR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u00109R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010E\u001a\u0004\bI\u0010G\"\u0004\bJ\u00109R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u00109R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010P\u001a\u0004\bS\u0010RR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010P\u001a\u0004\bT\u0010RR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010l\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010aR\u0018\u0010m\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010aR\u0018\u0010n\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010fR\u0018\u0010o\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010fR\u0018\u0010p\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010fR\u0018\u0010q\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010fR\u0018\u0010r\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010fR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010w\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010ER\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}¨\u0006\u0080\u0001"}, d2 = {"Lcom/novelah/widget/dialog/BaseRewardDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "mContext", "", "showDouble", "showOK", "closeShowAD", "Lcom/novelah/net/response/BubbleListItem;", "bubbleItem", "", "openType", "points", "content", "Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;", "callBack", "<init>", "(Landroid/content/Context;ZZZLcom/novelah/net/response/BubbleListItem;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;)V", "adPositionCode", "", "loadBanner", "(Ljava/lang/String;)V", AdminPermission.CONTEXT, "Lcom/applovin/mediation/nativeAds/MaxNativeAdView;", "createNativeAdView", "(Landroid/content/Context;)Lcom/applovin/mediation/nativeAds/MaxNativeAdView;", "", "total", "Lkotlin/Function1;", "onTick", "Lkotlin/Function0;", "onFinish", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "countDownCoroutines", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/Job;", "playRewardAd", "(Lcom/novelah/net/response/BubbleListItem;Ljava/lang/String;)V", LandscapeVideoActivity.EXTRA_ITEM, "motivationalVideo", "giveBubbleRewards", "getImplLayoutId", "()I", "onCreate", "()V", "loadMrecAd", "initView", "initListener", "countDown", "initData", "onShow", "onDismiss", "onDetachedFromWindow", "cancelable", "showLoading", "(Z)V", "dismissLoading", "getMaxWidth", "Landroidx/lifecycle/LifecycleOwner;", ShareConstants.FEED_SOURCE_PARAM, "Landroidx/lifecycle/Lifecycle$Event;", "event", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "Z", "getShowDouble", "()Z", "setShowDouble", "getShowOK", "setShowOK", "getCloseShowAD", "setCloseShowAD", "Lcom/novelah/net/response/BubbleListItem;", "getBubbleItem", "()Lcom/novelah/net/response/BubbleListItem;", "Ljava/lang/String;", "getOpenType", "()Ljava/lang/String;", "getPoints", "getContent", "Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;", "getCallBack", "()Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/CountDownTimer;", "countDownTimerBanner", "Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "nativeAdLoader", "Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "Landroid/widget/LinearLayout;", "ll_ad_view", "Landroid/widget/LinearLayout;", "ll_ad_bg_view", "ll_points", "Landroid/widget/TextView;", "tv_x2", "Landroid/widget/TextView;", "tv_title", "tv_double", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "ll_confirm", "ll_win_double", "tv_point", "tv_point1", "tv_count_down", "tv_cash_value", "tv_my_balance", "Landroid/widget/ImageView;", "iv_close", "Landroid/widget/ImageView;", "iv_awarded", "isCountDown", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;", "mBannerAd", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;", "Lcom/applovin/mediation/MaxAd;", "nativeAd", "Lcom/applovin/mediation/MaxAd;", "Companion", "RewardCallBack", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseRewardDialog extends CenterPopupView implements LifecycleEventObserver {

    @NotNull
    public static final String Bubble = "Bubble";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String inviteBox = "inviteBox";

    @NotNull
    public static final String lotteryCard = "lotteryCard";

    @NotNull
    public static final String lotteryDouble = "lotteryDouble";

    @NotNull
    public static final String lotteryPoint = "lotteryPoint";

    @NotNull
    public static final String quiz = "quiz";

    @NotNull
    public static final String rewardDouble = "rewardDouble";

    @NotNull
    public static final String sign = "sign";

    @NotNull
    public static final String taskClick = "taskClick";

    @NotNull
    public static final String taskReward = "taskReward";

    @Nullable
    private final BubbleListItem bubbleItem;

    @Nullable
    private final RewardCallBack callBack;
    private boolean closeShowAD;

    @NotNull
    private final String content;

    @Nullable
    private CountDownTimer countDownTimer;

    @Nullable
    private CountDownTimer countDownTimerBanner;
    private boolean isCountDown;

    @Nullable
    private ImageView iv_awarded;

    @Nullable
    private ImageView iv_close;

    @Nullable
    private LinearLayout ll_ad_bg_view;

    @Nullable
    private LinearLayout ll_ad_view;

    @Nullable
    private LinearLayout ll_confirm;

    @Nullable
    private LinearLayout ll_points;

    @Nullable
    private LinearLayout ll_win_double;

    @Nullable
    private PAGBannerAd mBannerAd;

    @NotNull
    private final Context mContext;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;

    @Nullable
    private MaxAd nativeAd;

    @Nullable
    private MaxNativeAdLoader nativeAdLoader;

    @NotNull
    private final String openType;

    @NotNull
    private final String points;
    private boolean showDouble;
    private boolean showOK;

    @Nullable
    private TextView tv_cash_value;

    @Nullable
    private TextView tv_count_down;

    @Nullable
    private TextView tv_double;

    @Nullable
    private TextView tv_my_balance;

    @Nullable
    private TextView tv_point;

    @Nullable
    private TextView tv_point1;

    @Nullable
    private TextView tv_title;

    @Nullable
    private TextView tv_x2;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/novelah/widget/dialog/BaseRewardDialog$Companion;", "", "<init>", "()V", BaseRewardDialog.Bubble, "", BaseRewardDialog.inviteBox, BaseRewardDialog.quiz, BaseRewardDialog.lotteryPoint, BaseRewardDialog.lotteryDouble, BaseRewardDialog.lotteryCard, "sign", BaseRewardDialog.taskReward, BaseRewardDialog.taskClick, BaseRewardDialog.rewardDouble, "showBaseRewardDialog", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "showDouble", "", "showOK", "closeShowAD", "bubbleItem", "Lcom/novelah/net/response/BubbleListItem;", "openType", "points", "content", "callBack", "Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void showBaseRewardDialog$default(Companion companion, Context context, boolean z, boolean z2, boolean z3, BubbleListItem bubbleListItem, String str, String str2, String str3, RewardCallBack rewardCallBack, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            if ((i & 8) != 0) {
                z3 = false;
            }
            if ((i & 16) != 0) {
                bubbleListItem = null;
            }
            if ((i & 64) != 0) {
                str2 = "";
            }
            if ((i & 128) != 0) {
                str3 = "";
            }
            if ((i & 256) != 0) {
                rewardCallBack = null;
            }
            companion.showBaseRewardDialog(context, z, z2, z3, bubbleListItem, str, str2, str3, rewardCallBack);
        }

        public final void showBaseRewardDialog(@NotNull Context context, boolean showDouble, boolean showOK, boolean closeShowAD, @Nullable BubbleListItem bubbleItem, @NotNull String openType, @NotNull String points, @NotNull String content, @Nullable RewardCallBack callBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(openType, "openType");
            Intrinsics.checkNotNullParameter(points, "points");
            Intrinsics.checkNotNullParameter(content, "content");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.m2537IL(bool).Ilil(bool).m2543lIlii(context.getResources().getDimensionPixelSize(R$dimen.dp_300)).ILil(new BaseRewardDialog(context, showDouble, showOK, closeShowAD, bubbleItem, openType, points, content, callBack)).show();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/novelah/widget/dialog/BaseRewardDialog$RewardCallBack;", "", "deal", "", TypedValues.TransitionType.S_FROM, "", "play", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RewardCallBack {

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void play(@NotNull RewardCallBack rewardCallBack, @NotNull String from) {
                Intrinsics.checkNotNullParameter(from, "from");
            }
        }

        void deal(@NotNull String from);

        void play(@NotNull String from);
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$1", f = "BaseRewardDialog.kt", i = {0, 0, 1, 1}, l = {697, 698}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $total;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$total = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$total, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(1000, r7) != r0) goto L7;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0054 -> B:7:0x0017). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L21
                if (r1 != r2) goto L19
                int r1 = r7.I$0
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r8)
            L17:
                r8 = r4
                goto L57
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L21:
                int r1 = r7.I$0
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L48
            L2b:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                int r1 = r7.$total
            L34:
                if (r1 <= 0) goto L5a
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                r7.L$0 = r8
                r7.I$0 = r1
                r7.label = r3
                java.lang.Object r4 = r8.emit(r4, r7)
                if (r4 != r0) goto L47
                goto L56
            L47:
                r4 = r8
            L48:
                r7.L$0 = r4
                r7.I$0 = r1
                r7.label = r2
                r5 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r8 = kotlinx.coroutines.DelayKt.delay(r5, r7)
                if (r8 != r0) goto L17
            L56:
                return r0
            L57:
                int r1 = r1 + (-1)
                goto L34
            L5a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.BaseRewardDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$2", f = "BaseRewardDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onFinish;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$onFinish = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.$onFinish, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onFinish.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$countDownCoroutines$3", f = "BaseRewardDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Integer, Unit> $onTick;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super Integer, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onTick = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onTick, continuation);
            anonymousClass3.I$0 = ((Number) obj).intValue();
            return anonymousClass3;
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onTick.invoke(Boxing.boxInt(this.I$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardDialog$giveBubbleRewards$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$giveBubbleRewards$1", f = "BaseRewardDialog.kt", i = {}, l = {798}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BubbleListItem $item;
        final /* synthetic */ String $motivationalVideo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31781(BubbleListItem bubbleListItem, String str, Continuation<? super C31781> continuation) {
            super(2, continuation);
            this.$item = bubbleListItem;
            this.$motivationalVideo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseRewardDialog.this.new C31781(this.$item, this.$motivationalVideo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                BaseRewardDialog$giveBubbleRewards$1$bean$1 baseRewardDialog$giveBubbleRewards$1$bean$1 = new BaseRewardDialog$giveBubbleRewards$1$bean$1(this.$item, this.$motivationalVideo, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, baseRewardDialog$giveBubbleRewards$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((String) obj) != null && Intrinsics.areEqual(BaseRewardDialog.this.getOpenType(), BaseRewardDialog.Bubble)) {
                BaseRewardDialog.this.setCloseShowAD(false);
                BaseRewardDialog.this.setShowDouble(false);
                BaseRewardDialog.this.setShowOK(false);
                BaseRewardDialog.this.initView();
                BaseRewardDialog.this.initData();
                if (ADUtil.isShowAdViewByCode(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE)) {
                    BaseRewardDialog.this.loadBanner(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE);
                } else {
                    BaseRewardDialog.this.loadMrecAd(GoogleADConstant.OTHER_POPUP_BELOW_MREC);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardDialog$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$initData$1", f = "BaseRewardDialog.kt", i = {}, l = {TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C31791(Continuation<? super C31791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseRewardDialog.this.new C31791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                TextView textView = BaseRewardDialog.this.tv_my_balance;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                TextView textView2 = BaseRewardDialog.this.tv_cash_value;
                if (textView2 != null) {
                    textView2.setVisibility(4);
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                BaseRewardDialog$initData$1$bean$1 baseRewardDialog$initData$1$bean$1 = new BaseRewardDialog$initData$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, baseRewardDialog$initData$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsRatioResp pointsRatioResp = (PointsRatioResp) obj;
            if (pointsRatioResp != null) {
                TextView textView3 = BaseRewardDialog.this.tv_my_balance;
                if (textView3 != null) {
                    textView3.setText(BaseRewardDialog.this.getContext().getString(R$string.my_balance) + pointsRatioResp.getBalanceGold() + BaseRewardDialog.this.getContext().getString(R$string.points));
                }
                TextView textView4 = BaseRewardDialog.this.tv_cash_value;
                if (textView4 != null) {
                    textView4.setText("(≈ " + pointsRatioResp.getMonetaryUnit() + pointsRatioResp.getAmount() + ")");
                }
                TextView textView5 = BaseRewardDialog.this.tv_my_balance;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                if (MMKVUtils.INSTANCE.getInt(AppConstant.CheckVesionAppso, 1) == 1) {
                    TextView textView6 = BaseRewardDialog.this.tv_cash_value;
                    if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                } else {
                    TextView textView7 = BaseRewardDialog.this.tv_cash_value;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ BaseRewardDialog(Context context, boolean z, boolean z2, boolean z3, BubbleListItem bubbleListItem, String str, String str2, String str3, RewardCallBack rewardCallBack, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? null : bubbleListItem, str, (i & 64) != 0 ? "" : str2, (i & 128) != 0 ? "" : str3, (i & 256) != 0 ? null : rewardCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$5(BaseRewardDialog baseRewardDialog) {
        baseRewardDialog.isCountDown = false;
        TextView textView = baseRewardDialog.tv_count_down;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = baseRewardDialog.iv_close;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showLoading$default(BaseRewardDialog baseRewardDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        baseRewardDialog.showLoading(z);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_base_reward_layout;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void initView() {
        if (this.iv_close == null) {
            this.iv_close = (ImageView) findViewById(R$id.iv_close);
            this.iv_awarded = (ImageView) findViewById(R$id.iv_awarded);
            this.tv_count_down = (TextView) findViewById(R$id.tv_count_down);
            this.tv_double = (TextView) findViewById(R$id.tv_double);
            this.tv_x2 = (TextView) findViewById(R$id.tv_x2);
            this.tv_title = (TextView) findViewById(R$id.tv_title);
            this.tv_point = (TextView) findViewById(R$id.tv_point);
            this.tv_point1 = (TextView) findViewById(R$id.tv_point1);
            this.ll_win_double = (LinearLayout) findViewById(R$id.ll_win_double);
            this.ll_points = (LinearLayout) findViewById(R$id.ll_points);
            this.ll_confirm = (LinearLayout) findViewById(R$id.ll_confirm);
            this.ll_ad_view = (LinearLayout) findViewById(R$id.ll_ad_view);
            this.ll_ad_bg_view = (LinearLayout) findViewById(R$id.ll_ad_bg_view);
            this.tv_my_balance = (TextView) findViewById(R$id.tv_my_balance);
            this.tv_cash_value = (TextView) findViewById(R$id.tv_cash_value);
        }
        TextView textView = this.tv_count_down;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.iv_close;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        LinearLayout linearLayout = this.ll_win_double;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.ll_confirm;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        countDown();
        if (this.showDouble) {
            LinearLayout linearLayout3 = this.ll_win_double;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout4 = this.ll_win_double;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        if (this.showOK) {
            LinearLayout linearLayout5 = this.ll_confirm;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout6 = this.ll_confirm;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
        }
        String str = this.openType;
        switch (str.hashCode()) {
            case -1901031934:
                if (str.equals(inviteBox)) {
                    TextView textView2 = this.tv_point;
                    if (textView2 != null) {
                        textView2.setText(this.points);
                    }
                    TextView textView3 = this.tv_title;
                    if (textView3 != null) {
                        textView3.setText(new IL().m2853IL(this.content));
                    }
                    LinearLayout linearLayout7 = this.ll_win_double;
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(8);
                    }
                    LinearLayout linearLayout8 = this.ll_confirm;
                    if (linearLayout8 != null) {
                        linearLayout8.setVisibility(0);
                    }
                    break;
                }
                break;
            case -1518011911:
                if (str.equals(lotteryCard)) {
                    TextView textView4 = this.tv_point;
                    if (textView4 != null) {
                        textView4.setText(this.points);
                    }
                    TextView textView5 = this.tv_title;
                    if (textView5 != null) {
                        textView5.setText(new IL().m2853IL(this.content));
                    }
                    TextView textView6 = this.tv_double;
                    if (textView6 != null) {
                        textView6.setText(getContext().getString(R$string.Watch_video_receive_reward));
                    }
                    LinearLayout linearLayout9 = this.ll_win_double;
                    if (linearLayout9 != null) {
                        linearLayout9.setVisibility(0);
                    }
                    LinearLayout linearLayout10 = this.ll_confirm;
                    if (linearLayout10 != null) {
                        linearLayout10.setVisibility(8);
                    }
                    LinearLayout linearLayout11 = this.ll_points;
                    if (linearLayout11 != null) {
                        linearLayout11.setVisibility(8);
                    }
                    TextView textView7 = this.tv_x2;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    break;
                }
                break;
            case 3482197:
                if (str.equals(quiz)) {
                    TextView textView8 = this.tv_point;
                    if (textView8 != null) {
                        textView8.setText(this.points);
                    }
                    TextView textView9 = this.tv_title;
                    if (textView9 != null) {
                        textView9.setText(new IL().m2853IL(this.content));
                    }
                    LinearLayout linearLayout12 = this.ll_win_double;
                    if (linearLayout12 != null) {
                        linearLayout12.setVisibility(0);
                    }
                    LinearLayout linearLayout13 = this.ll_confirm;
                    if (linearLayout13 != null) {
                        linearLayout13.setVisibility(8);
                    }
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    TextView textView10 = this.tv_point;
                    if (textView10 != null) {
                        textView10.setText(this.points);
                    }
                    TextView textView11 = this.tv_title;
                    if (textView11 != null) {
                        textView11.setText(new IL().m2853IL(this.content));
                    }
                    LinearLayout linearLayout14 = this.ll_win_double;
                    if (linearLayout14 != null) {
                        linearLayout14.setVisibility(8);
                    }
                    LinearLayout linearLayout15 = this.ll_confirm;
                    if (linearLayout15 != null) {
                        linearLayout15.setVisibility(0);
                    }
                    break;
                }
                break;
            case 154815235:
                if (str.equals(taskClick)) {
                    TextView textView12 = this.tv_title;
                    if (textView12 != null) {
                        textView12.setText(getContext().getString(R$string.Watch_videos_to_get_rewards));
                    }
                    TextView textView13 = this.tv_double;
                    if (textView13 != null) {
                        textView13.setText(getContext().getString(R$string.Watch_videos_XXX_coins, this.points));
                    }
                    LinearLayout linearLayout16 = this.ll_win_double;
                    if (linearLayout16 != null) {
                        linearLayout16.setVisibility(0);
                    }
                    LinearLayout linearLayout17 = this.ll_confirm;
                    if (linearLayout17 != null) {
                        linearLayout17.setVisibility(8);
                    }
                    LinearLayout linearLayout18 = this.ll_points;
                    if (linearLayout18 != null) {
                        linearLayout18.setVisibility(8);
                    }
                    TextView textView14 = this.tv_x2;
                    if (textView14 != null) {
                        textView14.setVisibility(8);
                    }
                    TextView textView15 = this.tv_count_down;
                    if (textView15 != null) {
                        textView15.setVisibility(8);
                    }
                    TextView textView16 = this.tv_point1;
                    if (textView16 != null) {
                        textView16.setVisibility(8);
                    }
                    ImageView imageView2 = this.iv_close;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    break;
                }
                break;
            case 198685639:
                if (str.equals(lotteryPoint)) {
                    TextView textView17 = this.tv_point;
                    if (textView17 != null) {
                        textView17.setText(this.points);
                    }
                    if (this.content.length() > 0) {
                        TextView textView18 = this.tv_title;
                        if (textView18 != null) {
                            textView18.setText(new IL().m2853IL(this.content));
                        }
                    } else {
                        TextView textView19 = this.tv_title;
                        if (textView19 != null) {
                            textView19.setVisibility(8);
                        }
                    }
                    if (!ADUtil.isShowAdViewByCode(GoogleADConstant.TURNTABLE_ACTIVE_REWARD)) {
                        LinearLayout linearLayout19 = this.ll_win_double;
                        if (linearLayout19 != null) {
                            linearLayout19.setVisibility(8);
                        }
                        LinearLayout linearLayout20 = this.ll_confirm;
                        if (linearLayout20 != null) {
                            linearLayout20.setVisibility(0);
                        }
                    } else {
                        LinearLayout linearLayout21 = this.ll_win_double;
                        if (linearLayout21 != null) {
                            linearLayout21.setVisibility(0);
                        }
                        LinearLayout linearLayout22 = this.ll_confirm;
                        if (linearLayout22 != null) {
                            linearLayout22.setVisibility(8);
                        }
                    }
                    break;
                }
                break;
            case 927693076:
                if (str.equals(taskReward)) {
                    TextView textView20 = this.tv_point;
                    if (textView20 != null) {
                        textView20.setText(this.points);
                    }
                    TextView textView21 = this.tv_double;
                    if (textView21 != null) {
                        textView21.setText(getContext().getString(R$string.get_coins, this.content));
                    }
                    TextView textView22 = this.tv_title;
                    if (textView22 != null) {
                        textView22.setVisibility(8);
                    }
                    LinearLayout linearLayout23 = this.ll_win_double;
                    if (linearLayout23 != null) {
                        linearLayout23.setVisibility(0);
                    }
                    LinearLayout linearLayout24 = this.ll_confirm;
                    if (linearLayout24 != null) {
                        linearLayout24.setVisibility(8);
                    }
                    TextView textView23 = this.tv_x2;
                    if (textView23 != null) {
                        textView23.setVisibility(8);
                    }
                    break;
                }
                break;
            case 1308186592:
                if (str.equals(rewardDouble)) {
                    TextView textView24 = this.tv_point;
                    if (textView24 != null) {
                        textView24.setText(this.points);
                    }
                    TextView textView25 = this.tv_title;
                    if (textView25 != null) {
                        textView25.setVisibility(8);
                    }
                    LinearLayout linearLayout25 = this.ll_win_double;
                    if (linearLayout25 != null) {
                        linearLayout25.setVisibility(8);
                    }
                    LinearLayout linearLayout26 = this.ll_confirm;
                    if (linearLayout26 != null) {
                        linearLayout26.setVisibility(0);
                    }
                    break;
                }
                break;
            case 1521083514:
                if (str.equals(lotteryDouble)) {
                    TextView textView26 = this.tv_point;
                    if (textView26 != null) {
                        textView26.setText(this.points);
                    }
                    TextView textView27 = this.tv_title;
                    if (textView27 != null) {
                        textView27.setText(new IL().m2853IL(this.content));
                    }
                    TextView textView28 = this.tv_double;
                    if (textView28 != null) {
                        textView28.setText(getContext().getString(R$string.Watch_video_receive_double_reward_card));
                    }
                    LinearLayout linearLayout27 = this.ll_win_double;
                    if (linearLayout27 != null) {
                        linearLayout27.setVisibility(0);
                    }
                    LinearLayout linearLayout28 = this.ll_confirm;
                    if (linearLayout28 != null) {
                        linearLayout28.setVisibility(8);
                    }
                    LinearLayout linearLayout29 = this.ll_points;
                    if (linearLayout29 != null) {
                        linearLayout29.setVisibility(8);
                    }
                    TextView textView29 = this.tv_x2;
                    if (textView29 != null) {
                        textView29.setVisibility(8);
                    }
                    break;
                }
                break;
            case 2000593068:
                if (str.equals(Bubble)) {
                    TextView textView30 = this.tv_title;
                    if (textView30 != null) {
                        textView30.setVisibility(8);
                    }
                    TextView textView31 = this.tv_point;
                    if (textView31 != null) {
                        BubbleListItem bubbleListItem = this.bubbleItem;
                        textView31.setText(String.valueOf(bubbleListItem != null ? Integer.valueOf(bubbleListItem.getRewardAmount()) : null));
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRewardDialog(@NotNull Context mContext, boolean z, boolean z2, boolean z3, @Nullable BubbleListItem bubbleListItem, @NotNull String openType, @NotNull String points, @NotNull String content, @Nullable RewardCallBack rewardCallBack) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(openType, "openType");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(content, "content");
        this.mContext = mContext;
        this.showDouble = z;
        this.showOK = z2;
        this.closeShowAD = z3;
        this.bubbleItem = bubbleListItem;
        this.openType = openType;
        this.points = points;
        this.content = content;
        this.callBack = rewardCallBack;
        this.isCountDown = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$4(BaseRewardDialog baseRewardDialog, int i) {
        TextView textView = baseRewardDialog.tv_count_down;
        if (textView != null) {
            textView.setText(i + CmcdData.STREAMING_FORMAT_SS);
        }
        return Unit.INSTANCE;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(BaseRewardDialog baseRewardDialog, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(baseRewardDialog);
        }
        return baseRewardDialog.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    private final MaxNativeAdView createNativeAdView(Context context) {
        return new MaxNativeAdView(new MaxNativeAdViewBinder.Builder(R$layout.item_native_ad_applovin_max).setTitleTextViewId(R$id.native_title).setBodyTextViewId(R$id.native_text).setAdvertiserTextViewId(R$id.advertiser_textView).setIconImageViewId(R$id.native_icon_image).setMediaContentViewGroupId(R$id.native_main_image).setOptionsContentViewGroupId(R$id.ad_options_view).setCallToActionButtonId(R$id.native_cta).build(), context);
    }

    public static /* synthetic */ void giveBubbleRewards$default(BaseRewardDialog baseRewardDialog, BubbleListItem bubbleListItem, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "N";
        }
        baseRewardDialog.giveBubbleRewards(bubbleListItem, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void initListener$lambda$0(BaseRewardDialog baseRewardDialog, View view) {
        if (baseRewardDialog.isCountDown) {
            return;
        }
        String str = baseRewardDialog.openType;
        switch (str.hashCode()) {
            case -1901031934:
                if (str.equals(inviteBox)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack = baseRewardDialog.callBack;
                    if (rewardCallBack != null) {
                        rewardCallBack.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case -1518011911:
                if (str.equals(lotteryCard)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack2 = baseRewardDialog.callBack;
                    if (rewardCallBack2 != null) {
                        rewardCallBack2.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 3482197:
                if (str.equals(quiz)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack3 = baseRewardDialog.callBack;
                    if (rewardCallBack3 != null) {
                        rewardCallBack3.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack4 = baseRewardDialog.callBack;
                    if (rewardCallBack4 != null) {
                        rewardCallBack4.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 154815235:
                if (str.equals(taskClick)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack5 = baseRewardDialog.callBack;
                    if (rewardCallBack5 != null) {
                        rewardCallBack5.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 198685639:
                if (str.equals(lotteryPoint)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack6 = baseRewardDialog.callBack;
                    if (rewardCallBack6 != null) {
                        rewardCallBack6.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 927693076:
                if (str.equals(taskReward)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack7 = baseRewardDialog.callBack;
                    if (rewardCallBack7 != null) {
                        rewardCallBack7.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 1308186592:
                if (str.equals(rewardDouble)) {
                    baseRewardDialog.dismiss();
                    break;
                }
                break;
            case 1521083514:
                if (str.equals(lotteryDouble)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack8 = baseRewardDialog.callBack;
                    if (rewardCallBack8 != null) {
                        rewardCallBack8.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 2000593068:
                if (str.equals(Bubble)) {
                    baseRewardDialog.dismiss();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void initListener$lambda$2(BaseRewardDialog baseRewardDialog, View view) {
        BubbleListItem bubbleListItem;
        if (baseRewardDialog.isCountDown) {
            return;
        }
        String str = baseRewardDialog.openType;
        switch (str.hashCode()) {
            case -1518011911:
                if (str.equals(lotteryCard)) {
                    baseRewardDialog.playRewardAd(null, GoogleADConstant.TURNTABLE_ACTIVE_REWARD);
                    break;
                }
                break;
            case 3482197:
                if (str.equals(quiz)) {
                    baseRewardDialog.playRewardAd(null, GoogleADConstant.TASK_EVALUATION);
                    break;
                }
                break;
            case 154815235:
                if (str.equals(taskClick)) {
                    baseRewardDialog.playRewardAd(null, GoogleADConstant.ACTIVE_TOP_REWARD);
                    break;
                }
                break;
            case 198685639:
                if (str.equals(lotteryPoint)) {
                    baseRewardDialog.playRewardAd(null, GoogleADConstant.TURNTABLE_ACTIVE_REWARD);
                    break;
                }
                break;
            case 927693076:
                if (str.equals(taskReward)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack = baseRewardDialog.callBack;
                    if (rewardCallBack != null) {
                        rewardCallBack.play(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 1521083514:
                if (str.equals(lotteryDouble)) {
                    baseRewardDialog.playRewardAd(null, GoogleADConstant.TURNTABLE_ACTIVE_REWARD);
                    break;
                }
                break;
            case 2000593068:
                if (str.equals(Bubble) && (bubbleListItem = baseRewardDialog.bubbleItem) != null) {
                    baseRewardDialog.playRewardAd(bubbleListItem, GoogleADConstant.BUBBLE_READWARD_VIDEO);
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void initListener$lambda$3(BaseRewardDialog baseRewardDialog, View view) {
        if (baseRewardDialog.isCountDown) {
            return;
        }
        String str = baseRewardDialog.openType;
        switch (str.hashCode()) {
            case -1901031934:
                if (str.equals(inviteBox)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack = baseRewardDialog.callBack;
                    if (rewardCallBack != null) {
                        rewardCallBack.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case -1518011911:
                if (str.equals(lotteryCard)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack2 = baseRewardDialog.callBack;
                    if (rewardCallBack2 != null) {
                        rewardCallBack2.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 3482197:
                if (str.equals(quiz)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack3 = baseRewardDialog.callBack;
                    if (rewardCallBack3 != null) {
                        rewardCallBack3.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 3530173:
                if (str.equals("sign")) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack4 = baseRewardDialog.callBack;
                    if (rewardCallBack4 != null) {
                        rewardCallBack4.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 198685639:
                if (str.equals(lotteryPoint)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack5 = baseRewardDialog.callBack;
                    if (rewardCallBack5 != null) {
                        rewardCallBack5.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 927693076:
                if (str.equals(taskReward)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack6 = baseRewardDialog.callBack;
                    if (rewardCallBack6 != null) {
                        rewardCallBack6.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
            case 1308186592:
                if (str.equals(rewardDouble)) {
                    baseRewardDialog.dismiss();
                    break;
                }
                break;
            case 1521083514:
                if (str.equals(lotteryDouble)) {
                    baseRewardDialog.dismiss();
                    RewardCallBack rewardCallBack7 = baseRewardDialog.callBack;
                    if (rewardCallBack7 != null) {
                        rewardCallBack7.deal(baseRewardDialog.openType);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ruite.ad.AdListPositionResponse] */
    public final void loadBanner(final String adPositionCode) {
        if (!Intrinsics.areEqual(this.openType, taskClick) && ADUtil.isShowAdViewByCode(adPositionCode)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ADUtil.getAdListPositionResponse(adPositionCode);
            CountDownTimer countDownTimer = this.countDownTimerBanner;
            if (countDownTimer != null && countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.BaseRewardDialog.loadBanner.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long l) {
                    LinearLayout linearLayout;
                    LinearLayout linearLayout2;
                    if (NativeMoPubAdByOneUtil.getInstance().getNativeAds(BaseRewardDialog.this.getContext(), adPositionCode) != null) {
                        cancel();
                        LinearLayout linearLayout3 = BaseRewardDialog.this.ll_ad_view;
                        if (linearLayout3 != null) {
                            linearLayout3.removeAllViews();
                        }
                        LinearLayout linearLayout4 = BaseRewardDialog.this.ll_ad_bg_view;
                        if (linearLayout4 != null) {
                            linearLayout4.setBackground(ContextCompat.getDrawable(BaseRewardDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                        }
                        MaxNative showNativeAds = NativeMoPubAdByOneUtil.getInstance().getShowNativeAds(BaseRewardDialog.this.getContext(), adPositionCode);
                        if (Intrinsics.areEqual(showNativeAds.MAX, showNativeAds.platform)) {
                            MaxNativeAdView maxNativeAdView = showNativeAds.adView;
                            if (maxNativeAdView != null) {
                                try {
                                    if (maxNativeAdView.getParent() != null) {
                                        ViewParent parent = showNativeAds.adView.getParent();
                                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                        ((ViewGroup) parent).removeView(showNativeAds.adView);
                                    }
                                    LinearLayout linearLayout5 = BaseRewardDialog.this.ll_ad_view;
                                    if (linearLayout5 != null) {
                                        linearLayout5.addView(showNativeAds.adView);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(showNativeAds.PANGLE, showNativeAds.platform)) {
                            if (showNativeAds.pagNativeAd != null) {
                                try {
                                    Context context = BaseRewardDialog.this.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    NativePangleDialogAdView nativePangleDialogAdView = new NativePangleDialogAdView(context);
                                    PAGNativeAd pAGNativeAd = showNativeAds.pagNativeAd;
                                    AdListPositionResponse element = objectRef.element;
                                    Intrinsics.checkNotNullExpressionValue(element, "element");
                                    nativePangleDialogAdView.setPangleNativeAd(pAGNativeAd, element);
                                    LinearLayout linearLayout6 = BaseRewardDialog.this.ll_ad_view;
                                    if (linearLayout6 != null) {
                                        linearLayout6.addView(nativePangleDialogAdView);
                                        return;
                                    }
                                    return;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(showNativeAds.AdMob, showNativeAds.platform)) {
                            if (showNativeAds.admobNativeAd != null && (BaseRewardDialog.this.getMContext() instanceof Activity)) {
                                View admobNativeView = NativeMoPubAdByOneUtil.getInstance().getAdmobNativeView((Activity) BaseRewardDialog.this.getMContext(), showNativeAds.admobNativeAd, Boolean.TRUE);
                                if (BaseRewardDialog.this.ll_ad_view != null && (linearLayout2 = BaseRewardDialog.this.ll_ad_view) != null) {
                                    linearLayout2.removeAllViews();
                                }
                                if (BaseRewardDialog.this.ll_ad_view != null && (linearLayout = BaseRewardDialog.this.ll_ad_view) != null) {
                                    linearLayout.addView(admobNativeView);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(showNativeAds.TopOn, showNativeAds.platform) && showNativeAds.topOnNativeAd != null) {
                            NativeTopOnDialogAdView nativeTopOnDialogAdView = new NativeTopOnDialogAdView(BaseRewardDialog.this.getMContext());
                            NativeAd topOnNativeAd = showNativeAds.topOnNativeAd;
                            Intrinsics.checkNotNullExpressionValue(topOnNativeAd, "topOnNativeAd");
                            AdListPositionResponse element2 = objectRef.element;
                            Intrinsics.checkNotNullExpressionValue(element2, "element");
                            nativeTopOnDialogAdView.setTopOnNativeAd(topOnNativeAd, element2);
                            if (nativeTopOnDialogAdView.getParent() != null) {
                                ViewParent parent2 = nativeTopOnDialogAdView.getParent();
                                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ((ViewGroup) parent2).removeView(showNativeAds.adView);
                            }
                            LinearLayout linearLayout7 = BaseRewardDialog.this.ll_ad_view;
                            if (linearLayout7 != null) {
                                linearLayout7.addView(nativeTopOnDialogAdView);
                            }
                        }
                    }
                }
            };
            this.countDownTimerBanner = countDownTimer2;
            countDownTimer2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void playRewardAd$lambda$7(BaseRewardDialog baseRewardDialog, BubbleListItem bubbleListItem, boolean z) {
        if (z) {
            String str = baseRewardDialog.openType;
            switch (str.hashCode()) {
                case -1518011911:
                    if (str.equals(lotteryCard)) {
                        baseRewardDialog.dismiss();
                        RewardCallBack rewardCallBack = baseRewardDialog.callBack;
                        if (rewardCallBack != null) {
                            rewardCallBack.play(baseRewardDialog.openType);
                        }
                        break;
                    }
                    break;
                case 3482197:
                    if (str.equals(quiz)) {
                        TextView textView = baseRewardDialog.tv_title;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        LinearLayout linearLayout = baseRewardDialog.ll_win_double;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        LinearLayout linearLayout2 = baseRewardDialog.ll_confirm;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        baseRewardDialog.countDown();
                        if (ADUtil.isShowAdViewByCode(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE)) {
                            baseRewardDialog.loadBanner(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE);
                        } else {
                            baseRewardDialog.loadMrecAd(GoogleADConstant.OTHER_POPUP_BELOW_MREC);
                        }
                        baseRewardDialog.initData();
                        RewardCallBack rewardCallBack2 = baseRewardDialog.callBack;
                        if (rewardCallBack2 != null) {
                            rewardCallBack2.play(baseRewardDialog.openType);
                        }
                        break;
                    }
                    break;
                case 154815235:
                    if (str.equals(taskClick)) {
                        baseRewardDialog.dismiss();
                        RewardCallBack rewardCallBack3 = baseRewardDialog.callBack;
                        if (rewardCallBack3 != null) {
                            rewardCallBack3.play(baseRewardDialog.openType);
                        }
                        break;
                    }
                    break;
                case 198685639:
                    if (str.equals(lotteryPoint)) {
                        baseRewardDialog.dismiss();
                        RewardCallBack rewardCallBack4 = baseRewardDialog.callBack;
                        if (rewardCallBack4 != null) {
                            rewardCallBack4.play(baseRewardDialog.openType);
                        }
                        break;
                    }
                    break;
                case 1521083514:
                    if (str.equals(lotteryDouble)) {
                        baseRewardDialog.dismiss();
                        RewardCallBack rewardCallBack5 = baseRewardDialog.callBack;
                        if (rewardCallBack5 != null) {
                            rewardCallBack5.play(baseRewardDialog.openType);
                        }
                        break;
                    }
                    break;
                case 2000593068:
                    if (str.equals(Bubble) && bubbleListItem != null) {
                        baseRewardDialog.giveBubbleRewards(bubbleListItem, "Y");
                    }
                    break;
            }
        }
    }

    public final void countDown() {
        if (Intrinsics.areEqual(this.openType, taskClick)) {
            this.isCountDown = false;
            return;
        }
        this.isCountDown = true;
        TextView textView = this.tv_count_down;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.iv_close;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        countDownCoroutines$default(this, 3, new Function1() { // from class: com.novelah.widget.dialog.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseRewardDialog.countDown$lambda$4(this.f13617ill, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.novelah.widget.dialog.iIlLiL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseRewardDialog.countDown$lambda$5(this.f13620ill);
            }
        }, null, 8, null);
    }

    public final void dismissLoading() {
        I1IILIIL.IL1Iii iL1Iii;
        I1IILIIL.IL1Iii iL1Iii2 = this.mmLoading;
        if (iL1Iii2 == null || iL1Iii2 == null || !iL1Iii2.isShowing() || (iL1Iii = this.mmLoading) == null) {
            return;
        }
        iL1Iii.dismiss();
    }

    @Nullable
    public final BubbleListItem getBubbleItem() {
        return this.bubbleItem;
    }

    @Nullable
    public final RewardCallBack getCallBack() {
        return this.callBack;
    }

    public final boolean getCloseShowAD() {
        return this.closeShowAD;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final Context getMContext() {
        return this.mContext;
    }

    @NotNull
    public final String getOpenType() {
        return this.openType;
    }

    @NotNull
    public final String getPoints() {
        return this.points;
    }

    public final boolean getShowDouble() {
        return this.showDouble;
    }

    public final boolean getShowOK() {
        return this.showOK;
    }

    public final void initListener() {
        ImageView imageView = this.iv_close;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseRewardDialog.initListener$lambda$0(this.f13442ill, view);
                }
            });
        }
        LinearLayout linearLayout = this.ll_win_double;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨lL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseRewardDialog.initListener$lambda$2(this.f13677ill, view);
                }
            });
        }
        LinearLayout linearLayout2 = this.ll_confirm;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.I11L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseRewardDialog.initListener$lambda$3(this.f13441ill, view);
                }
            });
        }
    }

    public final void loadMrecAd(@NotNull final String adPositionCode) {
        Intrinsics.checkNotNullParameter(adPositionCode, "adPositionCode");
        if (!Intrinsics.areEqual(this.openType, taskClick) && ADUtil.isShowAdViewByCode(adPositionCode)) {
            CountDownTimer countDownTimer = this.countDownTimerBanner;
            if (countDownTimer != null && countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.BaseRewardDialog.loadMrecAd.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long l) {
                    if (MrecAdByOneUtil.getInstance().getMrecAds(BaseRewardDialog.this.getContext(), adPositionCode) != null) {
                        cancel();
                        LinearLayout linearLayout = BaseRewardDialog.this.ll_ad_view;
                        if (linearLayout != null) {
                            linearLayout.removeAllViews();
                        }
                        LinearLayout linearLayout2 = BaseRewardDialog.this.ll_ad_view;
                        if (linearLayout2 != null) {
                            linearLayout2.setBackground(ContextCompat.getDrawable(BaseRewardDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                        }
                        View showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(BaseRewardDialog.this.getContext(), adPositionCode);
                        if (showNativeAds != null) {
                            try {
                                if (showNativeAds.getParent() != null) {
                                    ViewParent parent = showNativeAds.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                    ((ViewGroup) parent).removeView(showNativeAds);
                                }
                                LinearLayout linearLayout3 = BaseRewardDialog.this.ll_ad_view;
                                if (linearLayout3 != null) {
                                    linearLayout3.addView(showNativeAds);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            };
            this.countDownTimerBanner = countDownTimer2;
            countDownTimer2.start();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getTargetState() == Lifecycle.State.CREATED) {
            CountDownTimer countDownTimer = this.countDownTimer;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            dismissLoading();
        }
        if (event.getTargetState() == Lifecycle.State.DESTROYED) {
            CountDownTimer countDownTimer2 = this.countDownTimer;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            dismissLoading();
        }
    }

    public final void setCloseShowAD(boolean z) {
        this.closeShowAD = z;
    }

    public final void setShowDouble(boolean z) {
        this.showDouble = z;
    }

    public final void setShowOK(boolean z) {
        this.showOK = z;
    }

    public final void showLoading(boolean cancelable) {
        I1IILIIL.IL1Iii IL1Iii2;
        I1IILIIL.IL1Iii iL1Iii = this.mmLoading;
        if (iL1Iii == null) {
            IL1Iii.C0001IL1Iii c0001IL1IiiILil = new IL1Iii.C0001IL1Iii(getContext()).Ilil(false).I1I(cancelable).ILil(cancelable);
            Intrinsics.checkNotNullExpressionValue(c0001IL1IiiILil, "setCancelOutside(...)");
            IL1Iii2 = c0001IL1IiiILil.IL1Iii();
        } else {
            Intrinsics.checkNotNull(iL1Iii);
            iL1Iii.dismiss();
            IL1Iii2 = this.mmLoading;
        }
        this.mmLoading = IL1Iii2;
        if (IL1Iii2 != null) {
            IL1Iii2.show();
        }
    }

    private final void giveBubbleRewards(BubbleListItem item, String motivationalVideo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C31781(item, motivationalVideo, null), 3, null);
    }

    private final void playRewardAd(final BubbleListItem bubbleItem, String adPositionCode) {
        if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
            return;
        }
        AdRewardLoadingDialog.INSTANCE.showDialong(this.mContext, adPositionCode, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.widget.dialog.llliI
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                BaseRewardDialog.playRewardAd$lambda$7(this.f29029IL1Iii, bubbleItem, z);
            }
        });
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return getResources().getDimensionPixelSize(R$dimen.dp_300);
    }

    public final void initData() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C31791(null), 3, null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        Object obj = this.mContext;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        initView();
        initListener();
        initData();
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE)) {
            loadBanner(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE);
        } else {
            loadMrecAd(GoogleADConstant.OTHER_POPUP_BELOW_MREC);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        MaxNativeAdLoader maxNativeAdLoader;
        super.onDismiss();
        CountDownTimer countDownTimer = this.countDownTimerBanner;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        PAGBannerAd pAGBannerAd = this.mBannerAd;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
        }
        MaxAd maxAd = this.nativeAd;
        if (maxAd != null && (maxNativeAdLoader = this.nativeAdLoader) != null) {
            maxNativeAdLoader.destroy(maxAd);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
