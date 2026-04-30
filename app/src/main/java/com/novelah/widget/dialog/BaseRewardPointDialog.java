package com.novelah.widget.dialog;

import I1IILIIL.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.mediarouter.media.MediaRouter;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.facebook.share.internal.ShareConstants;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.AppConstant;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogBaseRewardLayoutBinding;
import com.novelah.widget.NativePangleDialogAdView;
import com.novelah.widget.NativeTopOnDialogAdView;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.mrec.MrecAdByOneUtil;
import com.ruite.ad.nativeMopub.MaxNative;
import com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil;
import com.thinkup.nativead.api.NativeAd;
import com.vungle.ads.internal.protos.Sdk;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001WB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u000fH\u0014¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010#\u001a\u00020\u000fH\u0004¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u000fH\u0004¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\u000fH\u0014¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\u000fH\u0014¢\u0006\u0004\b'\u0010\u001bJ\u0017\u0010)\u001a\u00020\u000f2\b\b\u0002\u0010(\u001a\u00020\u0005¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010,\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010\u0019J\u001f\u00101\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b4\u00105R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010*R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00106\u001a\u0004\b:\u00108\"\u0004\b;\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR\"\u0010L\u001a\u00020K8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010U\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00106\u001a\u0004\bU\u00108\"\u0004\bV\u0010*¨\u0006X"}, d2 = {"Lcom/novelah/widget/dialog/BaseRewardPointDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "mContext", "", "showDouble", "showOK", "Lcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;", "callBack", "<init>", "(Landroid/content/Context;ZZLcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;)V", "", "total", "Lkotlin/Function1;", "", "onTick", "Lkotlin/Function0;", "onFinish", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "countDownCoroutines", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;)Lkotlinx/coroutines/Job;", "getImplLayoutId", "()I", "onCreate", "()V", "", "adPositionCode", "loadBanner", "(Ljava/lang/String;)V", "loadMrecAd", "initView", "initListener", "countDown", "initData", "onDismiss", "playRewardAd", "onDetachedFromWindow", "cancelable", "showLoading", "(Z)V", "dismissLoading", "getMaxWidth", "Landroidx/lifecycle/LifecycleOwner;", ShareConstants.FEED_SOURCE_PARAM, "Landroidx/lifecycle/Lifecycle$Event;", "event", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "Z", "getShowDouble", "()Z", "setShowDouble", "getShowOK", "setShowOK", "Lcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;", "getCallBack", "()Lcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;", "setCallBack", "(Lcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;)V", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/CountDownTimer;", "getCountDownTimer", "()Landroid/os/CountDownTimer;", "setCountDownTimer", "(Landroid/os/CountDownTimer;)V", "countDownTimerBanner", "getCountDownTimerBanner", "setCountDownTimerBanner", "Lcom/novelah/storyon/databinding/DialogBaseRewardLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/DialogBaseRewardLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogBaseRewardLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogBaseRewardLayoutBinding;)V", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "isCountDown", "setCountDown", "RewardCallBack", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseRewardPointDialog extends CenterPopupView implements LifecycleEventObserver {
    protected DialogBaseRewardLayoutBinding binding;

    @Nullable
    private RewardCallBack callBack;

    @Nullable
    private CountDownTimer countDownTimer;

    @Nullable
    private CountDownTimer countDownTimerBanner;
    private boolean isCountDown;

    @NotNull
    private final Context mContext;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;
    private boolean showDouble;
    private boolean showOK;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"Lcom/novelah/widget/dialog/BaseRewardPointDialog$RewardCallBack;", "", "deal", "", "playSuccess", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface RewardCallBack {

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void playSuccess(@NotNull RewardCallBack rewardCallBack) {
            }
        }

        void deal();

        void playSuccess();
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$1", f = "BaseRewardPointDialog.kt", i = {0, 0, 1, 1}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_SELECTED, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED}, m = "invokeSuspend", n = {"$this$flow", "i", "$this$flow", "i"}, s = {"L$0", "I$0", "L$0", "I$0"})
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
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.BaseRewardPointDialog.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$2", f = "BaseRewardPointDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardPointDialog$countDownCoroutines$3", f = "BaseRewardPointDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.widget.dialog.BaseRewardPointDialog$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardPointDialog$initData$1", f = "BaseRewardPointDialog.kt", i = {}, l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C31821(Continuation<? super C31821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseRewardPointDialog.this.new C31821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                BaseRewardPointDialog.this.getBinding().f10647I.setVisibility(4);
                BaseRewardPointDialog.this.getBinding().f10655ili11.setVisibility(4);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                BaseRewardPointDialog$initData$1$bean$1 baseRewardPointDialog$initData$1$bean$1 = new BaseRewardPointDialog$initData$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, baseRewardPointDialog$initData$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsRatioResp pointsRatioResp = (PointsRatioResp) obj;
            if (pointsRatioResp != null) {
                BaseRewardPointDialog.this.getBinding().f10647I.setText(BaseRewardPointDialog.this.getContext().getString(R$string.my_balance) + pointsRatioResp.getBalanceGold() + BaseRewardPointDialog.this.getContext().getString(R$string.points));
                BaseRewardPointDialog.this.getBinding().f10655ili11.setText("(≈ " + pointsRatioResp.getMonetaryUnit() + pointsRatioResp.getAmount() + ")");
                BaseRewardPointDialog.this.getBinding().f10647I.setVisibility(0);
                if (MMKVUtils.INSTANCE.getInt(AppConstant.CheckVesionAppso, 1) == 1) {
                    BaseRewardPointDialog.this.getBinding().f10655ili11.setVisibility(8);
                } else {
                    BaseRewardPointDialog.this.getBinding().f10655ili11.setVisibility(0);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ BaseRewardPointDialog(Context context, boolean z, boolean z2, RewardCallBack rewardCallBack, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : rewardCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$1(BaseRewardPointDialog baseRewardPointDialog) {
        baseRewardPointDialog.isCountDown = false;
        baseRewardPointDialog.getBinding().f10649LIl.setVisibility(8);
        baseRewardPointDialog.getBinding().f10648L11.setVisibility(0);
        return Unit.INSTANCE;
    }

    public final void countDown() {
        this.isCountDown = true;
        getBinding().f10649LIl.setVisibility(0);
        getBinding().f10648L11.setVisibility(8);
        countDownCoroutines$default(this, 3, new Function1() { // from class: com.novelah.widget.dialog.丨丨丨1丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseRewardPointDialog.countDown$lambda$0(this.f13687ill, ((Integer) obj).intValue());
            }
        }, new Function0() { // from class: com.novelah.widget.dialog.L丨lLLL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseRewardPointDialog.countDown$lambda$1(this.f13513ill);
            }
        }, null, 8, null);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_base_reward_layout;
    }

    public void initListener() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRewardPointDialog(@NotNull Context mContext, boolean z, boolean z2, @Nullable RewardCallBack rewardCallBack) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.showDouble = z;
        this.showOK = z2;
        this.callBack = rewardCallBack;
        this.isCountDown = true;
    }

    private final Job countDownCoroutines(int total, Function1<? super Integer, Unit> onTick, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), new AnonymousClass3(onTick, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(BaseRewardPointDialog baseRewardPointDialog, int i, Function1 function1, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: countDownCoroutines");
        }
        if ((i2 & 8) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(baseRewardPointDialog);
        }
        return baseRewardPointDialog.countDownCoroutines(i, function1, function0, coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playRewardAd$lambda$2(BaseRewardPointDialog baseRewardPointDialog, boolean z) {
        RewardCallBack rewardCallBack;
        if (!z || (rewardCallBack = baseRewardPointDialog.callBack) == null) {
            return;
        }
        rewardCallBack.playSuccess();
    }

    public static /* synthetic */ void showLoading$default(BaseRewardPointDialog baseRewardPointDialog, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        baseRewardPointDialog.showLoading(z);
    }

    public final void dismissLoading() {
        I1IILIIL.IL1Iii iL1Iii;
        I1IILIIL.IL1Iii iL1Iii2 = this.mmLoading;
        if (iL1Iii2 == null || iL1Iii2 == null || !iL1Iii2.isShowing() || (iL1Iii = this.mmLoading) == null) {
            return;
        }
        iL1Iii.dismiss();
    }

    @NotNull
    public final DialogBaseRewardLayoutBinding getBinding() {
        DialogBaseRewardLayoutBinding dialogBaseRewardLayoutBinding = this.binding;
        if (dialogBaseRewardLayoutBinding != null) {
            return dialogBaseRewardLayoutBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Nullable
    public final RewardCallBack getCallBack() {
        return this.callBack;
    }

    @Nullable
    public final CountDownTimer getCountDownTimer() {
        return this.countDownTimer;
    }

    @Nullable
    public final CountDownTimer getCountDownTimerBanner() {
        return this.countDownTimerBanner;
    }

    @NotNull
    public final Context getMContext() {
        return this.mContext;
    }

    public final boolean getShowDouble() {
        return this.showDouble;
    }

    public final boolean getShowOK() {
        return this.showOK;
    }

    /* JADX INFO: renamed from: isCountDown, reason: from getter */
    public final boolean getIsCountDown() {
        return this.isCountDown;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ruite.ad.AdListPositionResponse] */
    public final void loadBanner(@NotNull final String adPositionCode) {
        Intrinsics.checkNotNullParameter(adPositionCode, "adPositionCode");
        if (ADUtil.isShowAdViewByCode(adPositionCode)) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = ADUtil.getAdListPositionResponse(adPositionCode);
            CountDownTimer countDownTimer = this.countDownTimerBanner;
            if (countDownTimer != null && countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.BaseRewardPointDialog.loadBanner.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long l) {
                    if (NativeMoPubAdByOneUtil.getInstance().getNativeAds(BaseRewardPointDialog.this.getContext(), adPositionCode) != null) {
                        cancel();
                        BaseRewardPointDialog.this.getBinding().f10645IIiI.removeAllViews();
                        BaseRewardPointDialog.this.getBinding().f10650LlIl.setBackground(ContextCompat.getDrawable(BaseRewardPointDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                        MaxNative showNativeAds = NativeMoPubAdByOneUtil.getInstance().getShowNativeAds(BaseRewardPointDialog.this.getContext(), adPositionCode);
                        if (Intrinsics.areEqual(showNativeAds.MAX, showNativeAds.platform)) {
                            MaxNativeAdView maxNativeAdView = showNativeAds.adView;
                            if (maxNativeAdView != null) {
                                try {
                                    if (maxNativeAdView.getParent() != null) {
                                        ViewParent parent = showNativeAds.adView.getParent();
                                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                        ((ViewGroup) parent).removeView(showNativeAds.adView);
                                    }
                                    BaseRewardPointDialog.this.getBinding().f10645IIiI.addView(showNativeAds.adView);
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
                                    Context context = BaseRewardPointDialog.this.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    NativePangleDialogAdView nativePangleDialogAdView = new NativePangleDialogAdView(context);
                                    PAGNativeAd pAGNativeAd = showNativeAds.pagNativeAd;
                                    AdListPositionResponse element = objectRef.element;
                                    Intrinsics.checkNotNullExpressionValue(element, "element");
                                    nativePangleDialogAdView.setPangleNativeAd(pAGNativeAd, element);
                                    BaseRewardPointDialog.this.getBinding().f10645IIiI.addView(nativePangleDialogAdView);
                                    return;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(showNativeAds.AdMob, showNativeAds.platform)) {
                            if (showNativeAds.admobNativeAd != null && (BaseRewardPointDialog.this.getMContext() instanceof Activity)) {
                                BaseRewardPointDialog.this.getBinding().f10645IIiI.addView(NativeMoPubAdByOneUtil.getInstance().getAdmobNativeView((Activity) BaseRewardPointDialog.this.getMContext(), showNativeAds.admobNativeAd, Boolean.TRUE));
                                return;
                            }
                            return;
                        }
                        if (Intrinsics.areEqual(showNativeAds.TopOn, showNativeAds.platform) && showNativeAds.topOnNativeAd != null) {
                            NativeTopOnDialogAdView nativeTopOnDialogAdView = new NativeTopOnDialogAdView(BaseRewardPointDialog.this.getMContext());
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
                            BaseRewardPointDialog.this.getBinding().f10645IIiI.addView(nativeTopOnDialogAdView);
                        }
                    }
                }
            };
            this.countDownTimerBanner = countDownTimer2;
            countDownTimer2.start();
        }
    }

    public final void loadMrecAd(@NotNull final String adPositionCode) {
        Intrinsics.checkNotNullParameter(adPositionCode, "adPositionCode");
        if (ADUtil.isShowAdViewByCode(adPositionCode)) {
            CountDownTimer countDownTimer = this.countDownTimerBanner;
            if (countDownTimer != null && countDownTimer != null) {
                countDownTimer.cancel();
            }
            CountDownTimer countDownTimer2 = new CountDownTimer(MainConstant.AD_LOADING_TIME) { // from class: com.novelah.widget.dialog.BaseRewardPointDialog.loadMrecAd.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                }

                @Override // android.os.CountDownTimer
                public void onTick(long l) {
                    if (MrecAdByOneUtil.getInstance().getMrecAds(BaseRewardPointDialog.this.getContext(), adPositionCode) != null) {
                        cancel();
                        BaseRewardPointDialog.this.getBinding().f10645IIiI.removeAllViews();
                        BaseRewardPointDialog.this.getBinding().f10650LlIl.setBackground(ContextCompat.getDrawable(BaseRewardPointDialog.this.getContext(), R$drawable.shape_white_bg_r10));
                        View showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(BaseRewardPointDialog.this.getContext(), adPositionCode);
                        if (showNativeAds != null) {
                            try {
                                if (showNativeAds.getParent() != null) {
                                    ViewParent parent = showNativeAds.getParent();
                                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                    ((ViewGroup) parent).removeView(showNativeAds);
                                }
                                BaseRewardPointDialog.this.getBinding().f10645IIiI.addView(showNativeAds);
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

    public final void playRewardAd(@NotNull String adPositionCode) {
        Intrinsics.checkNotNullParameter(adPositionCode, "adPositionCode");
        AdRewardLoadingDialog.INSTANCE.showDialong(this.mContext, adPositionCode, true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.widget.dialog.丨l丨
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                BaseRewardPointDialog.playRewardAd$lambda$2(this.f29039IL1Iii, z);
            }
        });
    }

    public final void setBinding(@NotNull DialogBaseRewardLayoutBinding dialogBaseRewardLayoutBinding) {
        Intrinsics.checkNotNullParameter(dialogBaseRewardLayoutBinding, "<set-?>");
        this.binding = dialogBaseRewardLayoutBinding;
    }

    public final void setCallBack(@Nullable RewardCallBack rewardCallBack) {
        this.callBack = rewardCallBack;
    }

    public final void setCountDown(boolean z) {
        this.isCountDown = z;
    }

    public final void setCountDownTimer(@Nullable CountDownTimer countDownTimer) {
        this.countDownTimer = countDownTimer;
    }

    public final void setCountDownTimerBanner(@Nullable CountDownTimer countDownTimer) {
        this.countDownTimerBanner = countDownTimer;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit countDown$lambda$0(BaseRewardPointDialog baseRewardPointDialog, int i) {
        baseRewardPointDialog.getBinding().f10649LIl.setText(i + CmcdData.STREAMING_FORMAT_SS);
        return Unit.INSTANCE;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return getResources().getDimensionPixelSize(R$dimen.dp_300);
    }

    public final void initData() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C31821(null), 3, null);
    }

    public void initView() {
        getBinding().f10649LIl.setVisibility(0);
        getBinding().f10648L11.setVisibility(8);
        getBinding().f10644I1L11L.setVisibility(8);
        getBinding().f10657lliiI1.setVisibility(8);
        countDown();
        if (this.showDouble) {
            getBinding().f10644I1L11L.setVisibility(0);
        } else {
            getBinding().f10644I1L11L.setVisibility(8);
        }
        if (this.showOK) {
            getBinding().f10657lliiI1.setVisibility(0);
        } else {
            getBinding().f10657lliiI1.setVisibility(8);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        Object obj = this.mContext;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        setBinding(DialogBaseRewardLayoutBinding.bind(getPopupContentView()));
        initView();
        initData();
        initListener();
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
        super.onDismiss();
        CountDownTimer countDownTimer = this.countDownTimerBanner;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
