package com.novelah.widget.dialog;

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
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.BusKeyKt;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.SaveChapterQuestionDoubleReq;
import com.novelah.net.response.AnswerResponse;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.page.read.ReadActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.widget.NativePangleDialogAdView;
import com.novelah.widget.NativeTopOnDialogAdView;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 M2\u00020\u0001:\u0001MB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u00107\u001a\u00020\tH\u0014J\b\u00108\u001a\u000209H\u0014J\u0010\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u0002092\u0006\u0010;\u001a\u00020<H\u0004J\u0006\u0010>\u001a\u000209J\u0006\u0010?\u001a\u000209J\u0006\u0010@\u001a\u000209J\u0006\u0010A\u001a\u000209J\b\u0010B\u001a\u000209H\u0014J\b\u0010C\u001a\u000209H\u0014J<\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\t2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002090H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002090J2\b\b\u0002\u0010K\u001a\u00020LH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/novelah/widget/dialog/AnswerRewardDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "mContext", "Landroid/content/Context;", "showDouble", "", "showOK", "closeShowAD", "questionId", "", "answerResponse", "Lcom/novelah/net/response/AnswerResponse;", "<init>", "(Landroid/content/Context;ZZZILcom/novelah/net/response/AnswerResponse;)V", "getMContext", "()Landroid/content/Context;", "getShowDouble", "()Z", "getShowOK", "getCloseShowAD", "setCloseShowAD", "(Z)V", "getQuestionId", "()I", "setQuestionId", "(I)V", "getAnswerResponse", "()Lcom/novelah/net/response/AnswerResponse;", "setAnswerResponse", "(Lcom/novelah/net/response/AnswerResponse;)V", "ll_ad_view", "Landroid/widget/LinearLayout;", "tv_double", "Landroid/widget/TextView;", "tv_x2", "tv_count_down", "tv_button", "iv_close", "Landroid/widget/ImageView;", "tv_point", "tv_title", "ll_confirm", "ll_win_double", "tv_cash_value", "tv_my_balance", "isCountDown", "mBannerAd", "Lcom/bytedance/sdk/openadsdk/api/banner/PAGBannerAd;", "countDownTimerBanner", "Landroid/os/CountDownTimer;", "nativeAdLoader", "Lcom/applovin/mediation/nativeAds/MaxNativeAdLoader;", "nativeAd", "Lcom/applovin/mediation/MaxAd;", "ll_ad_bg_view", "getImplLayoutId", "onCreate", "", "loadBanner", "adPositionCode", "", "loadMrecAd", "initView", "initListener", "countDown", "initData", "onShow", "onDismiss", "countDownCoroutines", "Lkotlinx/coroutines/Job;", "total", "onTick", "Lkotlin/Function1;", "onFinish", "Lkotlin/Function0;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerRewardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AnswerResponse answerResponse;
    private boolean closeShowAD;
    private CountDownTimer countDownTimerBanner;
    private boolean isCountDown;
    private ImageView iv_close;
    private LinearLayout ll_ad_bg_view;
    private LinearLayout ll_ad_view;
    private LinearLayout ll_confirm;
    private LinearLayout ll_win_double;
    private PAGBannerAd mBannerAd;
    private final Context mContext;
    private MaxAd nativeAd;
    private MaxNativeAdLoader nativeAdLoader;
    private int questionId;
    private final boolean showDouble;
    private final boolean showOK;
    private TextView tv_button;
    private TextView tv_cash_value;
    private TextView tv_count_down;
    private TextView tv_double;
    private TextView tv_my_balance;
    private TextView tv_point;
    private TextView tv_title;
    private TextView tv_x2;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/novelah/widget/dialog/AnswerRewardDialog$Companion;", "", "<init>", "()V", "showBaseRewardDialog", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "showDouble", "", "showOK", "closeShowAD", "questionId", "", "answerResponse", "Lcom/novelah/net/response/AnswerResponse;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void showBaseRewardDialog$default(Companion companion, Context context, boolean z, boolean z2, boolean z3, int i, AnswerResponse answerResponse, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            if ((i2 & 8) != 0) {
                z3 = false;
            }
            companion.showBaseRewardDialog(context, z, z2, z3, i, answerResponse);
        }

        public final void showBaseRewardDialog(Context context, boolean showDouble, boolean showOK, boolean closeShowAD, int questionId, AnswerResponse answerResponse) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(answerResponse, "answerResponse");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.m2537IL(bool).Ilil(bool).ILil(new AnswerRewardDialog(context, showDouble, showOK, closeShowAD, questionId, answerResponse)).show();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$1", f = "AnswerRewardDialog.kt", i = {0, 0, 1, 1}, l = {473, 474}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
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
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.AnswerRewardDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$2", f = "AnswerRewardDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.AnswerRewardDialog$countDownCoroutines$3", f = "AnswerRewardDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.widget.dialog.AnswerRewardDialog$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.AnswerRewardDialog$initData$1", f = "AnswerRewardDialog.kt", i = {}, l = {TTAdConstant.IMAGE_LIST_CODE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C31751(Continuation<? super C31751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerRewardDialog.this.new C31751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                TextView textView = AnswerRewardDialog.this.tv_my_balance;
                if (textView != null) {
                    textView.setVisibility(4);
                }
                TextView textView2 = AnswerRewardDialog.this.tv_cash_value;
                if (textView2 != null) {
                    textView2.setVisibility(4);
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnswerRewardDialog$initData$1$bean$1 answerRewardDialog$initData$1$bean$1 = new AnswerRewardDialog$initData$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, answerRewardDialog$initData$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsRatioResp pointsRatioResp = (PointsRatioResp) obj;
            if (pointsRatioResp != null) {
                TextView textView3 = AnswerRewardDialog.this.tv_my_balance;
                if (textView3 != null) {
                    textView3.setText(AnswerRewardDialog.this.getContext().getString(R$string.my_balance) + pointsRatioResp.getBalanceGold() + AnswerRewardDialog.this.getContext().getString(R$string.points));
                }
                TextView textView4 = AnswerRewardDialog.this.tv_cash_value;
                if (textView4 != null) {
                    textView4.setText("(≈ " + pointsRatioResp.getMonetaryUnit() + pointsRatioResp.getAmount() + ")");
                }
                TextView textView5 = AnswerRewardDialog.this.tv_my_balance;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
                TextView textView6 = AnswerRewardDialog.this.tv_cash_value;
                if (textView6 != null) {
                    textView6.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnswerRewardDialog(Context context, boolean z, boolean z2, boolean z3, int i, AnswerResponse answerResponse, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        AnswerResponse answerResponse2;
        int i3;
        boolean z4;
        z = (i2 & 2) != 0 ? false : z;
        z2 = (i2 & 4) != 0 ? false : z2;
        if ((i2 & 8) != 0) {
            answerResponse2 = answerResponse;
            i3 = i;
            z4 = false;
        } else {
            answerResponse2 = answerResponse;
            i3 = i;
            z4 = z3;
        }
        this(context, z, z2, z4, i3, answerResponse2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$7(AnswerRewardDialog answerRewardDialog) {
        answerRewardDialog.isCountDown = false;
        TextView textView = answerRewardDialog.tv_count_down;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = answerRewardDialog.iv_close;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public final void countDown() {
        this.isCountDown = true;
        TextView textView = this.tv_count_down;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.iv_close;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        countDownCoroutines$default(this, 3, new Function1() { // from class: com.novelah.widget.dialog.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnswerRewardDialog.countDown$lambda$6(this.f13507ill, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.novelah.widget.dialog.LlLI1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnswerRewardDialog.countDown$lambda$7(this.f13509ill);
            }
        }, null, 8, null);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_base_reward_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerRewardDialog(Context mContext, boolean z, boolean z2, boolean z3, int i, AnswerResponse answerResponse) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(answerResponse, "answerResponse");
        this.mContext = mContext;
        this.showDouble = z;
        this.showOK = z2;
        this.closeShowAD = z3;
        this.questionId = i;
        this.answerResponse = answerResponse;
        this.isCountDown = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$6(AnswerRewardDialog answerRewardDialog, int i) {
        TextView textView = answerRewardDialog.tv_count_down;
        if (textView != null) {
            textView.setText(i + CmcdData.STREAMING_FORMAT_SS);
        }
        return Unit.INSTANCE;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(AnswerRewardDialog answerRewardDialog, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(answerRewardDialog);
        }
        return answerRewardDialog.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$2(AnswerRewardDialog answerRewardDialog, View view) {
        if (answerRewardDialog.isCountDown) {
            return;
        }
        if (answerRewardDialog.closeShowAD) {
            answerRewardDialog.dismiss();
        } else {
            answerRewardDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$3(AnswerRewardDialog answerRewardDialog, View view) {
        if (answerRewardDialog.isCountDown) {
            return;
        }
        if (answerRewardDialog.answerResponse.rewardGold != 0) {
            ReadActivity.INSTANCE.setFlag(2);
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RewardEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f17239IL));
        } else {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            companion.setFlag(4);
            companion.setQuestionId(answerRewardDialog.questionId);
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.RewardEvent).I1I(new p168lilIL.I1I(p168lilIL.I1I.f31384Ilil));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$4(AnswerRewardDialog answerRewardDialog, View view) {
        if (answerRewardDialog.isCountDown) {
            return;
        }
        answerRewardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$5(AnswerRewardDialog answerRewardDialog, View view) {
        if (answerRewardDialog.isCountDown) {
            return;
        }
        answerRewardDialog.dismiss();
    }

    public final AnswerResponse getAnswerResponse() {
        return this.answerResponse;
    }

    public final boolean getCloseShowAD() {
        return this.closeShowAD;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final int getQuestionId() {
        return this.questionId;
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
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnswerRewardDialog.initListener$lambda$2(this.f13454ill, view);
                }
            });
        }
        LinearLayout linearLayout = this.ll_win_double;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.Ll丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnswerRewardDialog.initListener$lambda$3(this.f13511ill, view);
                }
            });
        }
        LinearLayout linearLayout2 = this.ll_confirm;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lIi丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnswerRewardDialog.initListener$lambda$4(this.f13634ill, view);
                }
            });
        }
        TextView textView = this.tv_button;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.IL丨丨l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AnswerRewardDialog.initListener$lambda$5(this.f13455ill, view);
                }
            });
        }
    }

    public final void loadMrecAd(final String adPositionCode) {
        Intrinsics.checkNotNullParameter(adPositionCode, "adPositionCode");
        if (ADUtil.isShowAdViewByCode(adPositionCode)) {
            CountDownTimer countDownTimer = this.countDownTimerBanner;
            if (countDownTimer != null && countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.AnswerRewardDialog.loadMrecAd.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long l) {
                    if (MrecAdByOneUtil.getInstance().getMrecAds(AnswerRewardDialog.this.getContext(), adPositionCode) != null) {
                        cancel();
                        LinearLayout linearLayout = AnswerRewardDialog.this.ll_ad_view;
                        if (linearLayout != null) {
                            linearLayout.removeAllViews();
                        }
                        LinearLayout linearLayout2 = AnswerRewardDialog.this.ll_ad_view;
                        if (linearLayout2 != null) {
                            linearLayout2.setBackground(ContextCompat.getDrawable(AnswerRewardDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                        }
                        View showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(AnswerRewardDialog.this.getContext(), adPositionCode);
                        if (showNativeAds != null) {
                            try {
                                if (showNativeAds.getParent() != null) {
                                    ViewParent parent = showNativeAds.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                    ((ViewGroup) parent).removeView(showNativeAds);
                                }
                                LinearLayout linearLayout3 = AnswerRewardDialog.this.ll_ad_view;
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

    public final void setAnswerResponse(AnswerResponse answerResponse) {
        Intrinsics.checkNotNullParameter(answerResponse, "<set-?>");
        this.answerResponse = answerResponse;
    }

    public final void setCloseShowAD(boolean z) {
        this.closeShowAD = z;
    }

    public final void setQuestionId(int i) {
        this.questionId = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.ruite.ad.AdListPositionResponse] */
    public final void loadBanner(final String adPositionCode) {
        if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ADUtil.getAdListPositionResponse(adPositionCode);
        CountDownTimer countDownTimer = this.countDownTimerBanner;
        if (countDownTimer != null && countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.AnswerRewardDialog.loadBanner.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long l) {
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                if (NativeMoPubAdByOneUtil.getInstance().getNativeAds(AnswerRewardDialog.this.getContext(), adPositionCode) != null) {
                    cancel();
                    LinearLayout linearLayout3 = AnswerRewardDialog.this.ll_ad_view;
                    if (linearLayout3 != null) {
                        linearLayout3.removeAllViews();
                    }
                    LinearLayout linearLayout4 = AnswerRewardDialog.this.ll_ad_bg_view;
                    if (linearLayout4 != null) {
                        linearLayout4.setBackground(ContextCompat.getDrawable(AnswerRewardDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                    }
                    MaxNative showNativeAds = NativeMoPubAdByOneUtil.getInstance().getShowNativeAds(AnswerRewardDialog.this.getContext(), adPositionCode);
                    if (Intrinsics.areEqual(showNativeAds.MAX, showNativeAds.platform)) {
                        MaxNativeAdView maxNativeAdView = showNativeAds.adView;
                        if (maxNativeAdView != null) {
                            try {
                                if (maxNativeAdView.getParent() != null) {
                                    ViewParent parent = showNativeAds.adView.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                    ((ViewGroup) parent).removeView(showNativeAds.adView);
                                }
                                LinearLayout linearLayout5 = AnswerRewardDialog.this.ll_ad_view;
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
                                Context context = AnswerRewardDialog.this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                NativePangleDialogAdView nativePangleDialogAdView = new NativePangleDialogAdView(context);
                                PAGNativeAd pAGNativeAd = showNativeAds.pagNativeAd;
                                AdListPositionResponse element = objectRef.element;
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                nativePangleDialogAdView.setPangleNativeAd(pAGNativeAd, element);
                                LinearLayout linearLayout6 = AnswerRewardDialog.this.ll_ad_view;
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
                        if (showNativeAds.admobNativeAd != null && (AnswerRewardDialog.this.getMContext() instanceof Activity)) {
                            View admobNativeView = NativeMoPubAdByOneUtil.getInstance().getAdmobNativeView((Activity) AnswerRewardDialog.this.getMContext(), showNativeAds.admobNativeAd, Boolean.TRUE);
                            if (AnswerRewardDialog.this.ll_ad_view != null && (linearLayout2 = AnswerRewardDialog.this.ll_ad_view) != null) {
                                linearLayout2.removeAllViews();
                            }
                            if (AnswerRewardDialog.this.ll_ad_view != null && (linearLayout = AnswerRewardDialog.this.ll_ad_view) != null) {
                                linearLayout.addView(admobNativeView);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(showNativeAds.TopOn, showNativeAds.platform) && showNativeAds.topOnNativeAd != null) {
                        NativeTopOnDialogAdView nativeTopOnDialogAdView = new NativeTopOnDialogAdView(AnswerRewardDialog.this.getMContext());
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
                        LinearLayout linearLayout7 = AnswerRewardDialog.this.ll_ad_view;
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

    public final void initData() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C31751(null), 3, null);
    }

    public final void initView() {
        this.ll_ad_bg_view = (LinearLayout) findViewById(R$id.ll_ad_bg_view);
        this.ll_ad_view = (LinearLayout) findViewById(R$id.ll_ad_view);
        this.tv_double = (TextView) findViewById(R$id.tv_double);
        this.tv_x2 = (TextView) findViewById(R$id.tv_x2);
        this.tv_button = (TextView) findViewById(R$id.tv_button);
        this.tv_title = (TextView) findViewById(R$id.tv_title);
        this.iv_close = (ImageView) findViewById(R$id.iv_close);
        this.tv_point = (TextView) findViewById(R$id.tv_point);
        this.ll_confirm = (LinearLayout) findViewById(R$id.ll_confirm);
        this.ll_win_double = (LinearLayout) findViewById(R$id.ll_win_double);
        this.tv_my_balance = (TextView) findViewById(R$id.tv_my_balance);
        this.tv_cash_value = (TextView) findViewById(R$id.tv_cash_value);
        this.tv_count_down = (TextView) findViewById(R$id.tv_count_down);
        countDown();
        if (this.answerResponse.rewardGold != 0) {
            TextView textView = this.tv_title;
            if (textView != null) {
                textView.setText(R$string.congratulations_you_got_it_right);
            }
            LinearLayout linearLayout = this.ll_confirm;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.ll_win_double;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView2 = this.tv_point;
            if (textView2 != null) {
                textView2.setText(String.valueOf(this.answerResponse.rewardGold));
            }
        } else {
            TextView textView3 = this.tv_point;
            if (textView3 != null) {
                textView3.setText("0");
            }
            TextView textView4 = this.tv_title;
            if (textView4 != null) {
                textView4.setText(R$string.sorry_wrong_answer);
            }
            TextView textView5 = this.tv_x2;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            if (this.answerResponse.count == 0) {
                LinearLayout linearLayout3 = this.ll_confirm;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                LinearLayout linearLayout4 = this.ll_win_double;
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(0);
                }
                TextView textView6 = this.tv_double;
                if (textView6 != null) {
                    textView6.setText(R$string.watch_video_re_answer);
                }
            } else {
                LinearLayout linearLayout5 = this.ll_confirm;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(0);
                }
                LinearLayout linearLayout6 = this.ll_win_double;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(8);
                }
                TextView textView7 = this.tv_button;
                if (textView7 != null) {
                    textView7.setText(R$string.continue_btn);
                }
            }
        }
        if (getContext() instanceof ComponentActivity) {
            Bus bus = Bus.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Double_Reward_Event, Integer.class).mo15763IL((ComponentActivity) context, new Observer() { // from class: com.novelah.widget.dialog.AnswerRewardDialog$initView$$inlined$observe$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t) {
                    ((Number) t).intValue();
                    JavaToKotlinNet.INSTANCE.saveChapterQuestionDouble(new SaveChapterQuestionDoubleReq(this.this$0.getAnswerResponse().rewardRecordId), null);
                    TextView textView8 = this.this$0.tv_title;
                    if (textView8 != null) {
                        textView8.setText(R$string.congratulations_the_reward_has_doubled);
                    }
                    TextView textView9 = this.this$0.tv_point;
                    if (textView9 != null) {
                        textView9.setText(String.valueOf(this.this$0.getAnswerResponse().rewardGold));
                    }
                    LinearLayout linearLayout7 = this.this$0.ll_confirm;
                    if (linearLayout7 != null) {
                        linearLayout7.setVisibility(0);
                    }
                    LinearLayout linearLayout8 = this.this$0.ll_win_double;
                    if (linearLayout8 != null) {
                        linearLayout8.setVisibility(8);
                    }
                    if (ADUtil.isShowAdViewByCode(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE)) {
                        this.this$0.loadBanner(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE);
                    } else {
                        this.this$0.loadMrecAd(GoogleADConstant.OTHER_POPUP_BELOW_MREC);
                    }
                    this.this$0.countDown();
                    this.this$0.initData();
                }
            });
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            p2691lIii.IL1Iii.ILil(BusKeyKt.AnswerReLifeEvent, p168lilIL.ILil.class).mo15763IL((ComponentActivity) context2, new Observer() { // from class: com.novelah.widget.dialog.AnswerRewardDialog$initView$$inlined$observe$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t) {
                    this.this$0.dismiss();
                }
            });
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE)) {
            loadBanner(GoogleADConstant.OTHER_POPUP_BELOW_NATIVE);
        } else {
            loadMrecAd(GoogleADConstant.OTHER_POPUP_BELOW_MREC);
        }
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
