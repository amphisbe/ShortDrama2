package com.novelah.widget;

import I1IILIIL.IL1Iii;
import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.facebook.share.internal.ShareConstants;
import com.novelah.key.BusKeyKt;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.net.response.EarnPointTaskListResp;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.net.response.ReceiveEarnPointRewardResp;
import com.novelah.net.response.RewardListListResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ItemTaskcenterReadBookVideoPointLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.SelfActivityManager;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.EarnPointAdRewardDialog;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.reward.RewardInterface;
import com.smartdigimkt.q0.b;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\b\b\u0002\u0010%\u001a\u00020\r¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0014¢\u0006\u0004\b*\u0010)J\u001f\u0010/\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00102\u0006\u00102\u001a\u000201¢\u0006\u0004\b5\u00104R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\"\u00109\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/novelah/widget/TaskReadBookOrVideoEarnPoinsView;", "Landroid/widget/RelativeLayout;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", AdminPermission.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/novelah/net/response/EarnPointTaskListResp;", LandscapeVideoActivity.EXTRA_ITEM, "", "hasRewardWaitingCollection", "(Lcom/novelah/net/response/EarnPointTaskListResp;)Z", "", "getRewardWaitingCollectio", "(Lcom/novelah/net/response/EarnPointTaskListResp;)V", "Lcom/novelah/net/response/RewardListListResp;", "bean", "isExtraReward", "receiveEarnPointReward", "(Lcom/novelah/net/response/EarnPointTaskListResp;Lcom/novelah/net/response/RewardListListResp;Z)V", "goWatch", "", "getAdPositionCode", "(Lcom/novelah/net/response/EarnPointTaskListResp;Z)Ljava/lang/String;", "adPositionCode", "Lcom/ruite/ad/reward/RewardInterface;", "callBack", "playRewardAd", "(Ljava/lang/String;Lcom/ruite/ad/reward/RewardInterface;)V", "Lcom/novelah/key/EarnPointTaskPosition;", b.b0, "setData", "(Lcom/novelah/net/response/EarnPointTaskListResp;Lcom/novelah/key/EarnPointTaskPosition;)V", "cancelable", "showLoading", "(Z)V", "dismissLoading", "()V", "onDetachedFromWindow", "Landroidx/lifecycle/LifecycleOwner;", ShareConstants.FEED_SOURCE_PARAM, "Landroidx/lifecycle/Lifecycle$Event;", "event", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Landroid/widget/ImageView;", "imageView", "startFrameAnimation", "(Landroid/widget/ImageView;)V", "stopFrameAnimation", "Lcom/novelah/storyon/databinding/ItemTaskcenterReadBookVideoPointLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/ItemTaskcenterReadBookVideoPointLayoutBinding;", "mPosition", "Lcom/novelah/key/EarnPointTaskPosition;", "getMPosition", "()Lcom/novelah/key/EarnPointTaskPosition;", "setMPosition", "(Lcom/novelah/key/EarnPointTaskPosition;)V", "LI1IILIIL/IL1Iii;", "mmLoading", "LI1IILIIL/IL1Iii;", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/CountDownTimer;", "getCountDownTimer", "()Landroid/os/CountDownTimer;", "setCountDownTimer", "(Landroid/os/CountDownTimer;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskReadBookOrVideoEarnPoinsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskReadBookOrVideoEarnPoinsView.kt\ncom/novelah/widget/TaskReadBookOrVideoEarnPoinsView\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,875:1\n257#2,6:876\n360#3,7:882\n360#3,7:889\n360#3,7:898\n10#4,2:896\n*S KotlinDebug\n*F\n+ 1 TaskReadBookOrVideoEarnPoinsView.kt\ncom/novelah/widget/TaskReadBookOrVideoEarnPoinsView\n*L\n136#1:876,6\n407#1:882,7\n515#1:889,7\n398#1:898,7\n630#1:896,2\n*E\n"})
public final class TaskReadBookOrVideoEarnPoinsView extends RelativeLayout implements LifecycleEventObserver {

    @NotNull
    private final ItemTaskcenterReadBookVideoPointLayoutBinding binding;

    @Nullable
    private CountDownTimer countDownTimer;
    public EarnPointTaskPosition mPosition;

    @Nullable
    private I1IILIIL.IL1Iii mmLoading;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EarnPointTaskPosition.values().length];
            try {
                iArr[EarnPointTaskPosition.TASK_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EarnPointTaskPosition.HOME_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EarnPointTaskPosition.NOVEL_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EarnPointTaskPosition.VIDEO_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1", f = "TaskReadBookOrVideoEarnPoinsView.kt", i = {0, 1, 1, 1}, l = {529, 540}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "it", "qBean"}, s = {"L$0", "L$0", "L$4", "L$5"})
    @SourceDebugExtension({"SMAP\nTaskReadBookOrVideoEarnPoinsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskReadBookOrVideoEarnPoinsView.kt\ncom/novelah/widget/TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,875:1\n10#2,2:876\n10#2,2:878\n10#2,2:880\n10#2,2:882\n*S KotlinDebug\n*F\n+ 1 TaskReadBookOrVideoEarnPoinsView.kt\ncom/novelah/widget/TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1\n*L\n528#1:876,2\n539#1:878,2\n554#1:880,2\n568#1:882,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RewardListListResp $bean;
        final /* synthetic */ boolean $isExtraReward;
        final /* synthetic */ EarnPointTaskListResp $item;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        final /* synthetic */ TaskReadBookOrVideoEarnPoinsView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EarnPointTaskListResp earnPointTaskListResp, RewardListListResp rewardListListResp, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = earnPointTaskListResp;
            this.$bean = rewardListListResp;
            this.this$0 = taskReadBookOrVideoEarnPoinsView;
            this.$isExtraReward = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$item, this.$bean, this.this$0, this.$isExtraReward, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object objWithContext;
            TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView;
            EarnPointTaskListResp earnPointTaskListResp;
            Ref.ObjectRef objectRef;
            ReceiveEarnPointRewardResp receiveEarnPointRewardResp;
            boolean z;
            RewardListListResp rewardListListResp;
            Ref.ObjectRef objectRef2;
            T t;
            T t2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$receiveEarnPointRewardReq$1 taskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$receiveEarnPointRewardReq$1 = new TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$receiveEarnPointRewardReq$1(this.$item, this.$bean, null);
                this.L$0 = coroutineScope;
                this.label = 1;
                objWithContext = BuildersKt.withContext(io2, taskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$receiveEarnPointRewardReq$1, this);
                if (objWithContext != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.Z$0;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$6;
                objectRef2 = (Ref.ObjectRef) this.L$5;
                receiveEarnPointRewardResp = (ReceiveEarnPointRewardResp) this.L$4;
                rewardListListResp = (RewardListListResp) this.L$3;
                earnPointTaskListResp = (EarnPointTaskListResp) this.L$2;
                taskReadBookOrVideoEarnPoinsView = (TaskReadBookOrVideoEarnPoinsView) this.L$1;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef3;
                t = obj;
                objectRef.element = t;
                t2 = objectRef2.element;
                if (((QueryEarnPointTaskListResp) t2) != null && ((QueryEarnPointTaskListResp) t2).getList().size() > 0) {
                    taskReadBookOrVideoEarnPoinsView.setData(((QueryEarnPointTaskListResp) objectRef2.element).getList().get(0), taskReadBookOrVideoEarnPoinsView.getMPosition());
                }
                String loadingState2 = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
                String adPositionCode = taskReadBookOrVideoEarnPoinsView.getAdPositionCode(earnPointTaskListResp, z);
                EarnPointAdRewardDialog.Companion companion = EarnPointAdRewardDialog.INSTANCE;
                Context context = taskReadBookOrVideoEarnPoinsView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                companion.showEarnPointAdRewardDialog(context, earnPointTaskListResp.getTaskId(), rewardListListResp.getRewardId(), rewardListListResp.getRewardGold(), receiveEarnPointRewardResp.getMulRewardGold(), receiveEarnPointRewardResp.getMulRemainNum(), !Intrinsics.areEqual("richang_read_earn", earnPointTaskListResp.getTaskClassCode()) ? 1 : 0, adPositionCode);
                return Unit.INSTANCE;
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
            ReceiveEarnPointRewardResp receiveEarnPointRewardResp2 = (ReceiveEarnPointRewardResp) objWithContext;
            if (receiveEarnPointRewardResp2 == null) {
                String loadingState3 = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState3, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            taskReadBookOrVideoEarnPoinsView = this.this$0;
            earnPointTaskListResp = this.$item;
            boolean z2 = this.$isExtraReward;
            RewardListListResp rewardListListResp2 = this.$bean;
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT, String.class).I1I("");
            objectRef = new Ref.ObjectRef();
            CoroutineDispatcher io3 = Dispatchers.getIO();
            TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1 taskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1 = new TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1(earnPointTaskListResp, null);
            this.L$0 = coroutineScope;
            this.L$1 = taskReadBookOrVideoEarnPoinsView;
            this.L$2 = earnPointTaskListResp;
            this.L$3 = rewardListListResp2;
            this.L$4 = receiveEarnPointRewardResp2;
            this.L$5 = objectRef;
            this.L$6 = objectRef;
            this.Z$0 = z2;
            this.label = 2;
            Object objWithContext2 = BuildersKt.withContext(io3, taskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1, this);
            if (objWithContext2 != coroutine_suspended) {
                receiveEarnPointRewardResp = receiveEarnPointRewardResp2;
                z = z2;
                rewardListListResp = rewardListListResp2;
                objectRef2 = objectRef;
                t = objWithContext2;
                objectRef.element = t;
                t2 = objectRef2.element;
                if (((QueryEarnPointTaskListResp) t2) != null) {
                    taskReadBookOrVideoEarnPoinsView.setData(((QueryEarnPointTaskListResp) objectRef2.element).getList().get(0), taskReadBookOrVideoEarnPoinsView.getMPosition());
                }
                String loadingState22 = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState22, Boolean.class).I1I(Boxing.boxBoolean(false));
                String adPositionCode2 = taskReadBookOrVideoEarnPoinsView.getAdPositionCode(earnPointTaskListResp, z);
                EarnPointAdRewardDialog.Companion companion2 = EarnPointAdRewardDialog.INSTANCE;
                Context context2 = taskReadBookOrVideoEarnPoinsView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                companion2.showEarnPointAdRewardDialog(context2, earnPointTaskListResp.getTaskId(), rewardListListResp.getRewardId(), rewardListListResp.getRewardGold(), receiveEarnPointRewardResp.getMulRewardGold(), receiveEarnPointRewardResp.getMulRemainNum(), !Intrinsics.areEqual("richang_read_earn", earnPointTaskListResp.getTaskClassCode()) ? 1 : 0, adPositionCode2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TaskReadBookOrVideoEarnPoinsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void playRewardAd(String adPositionCode, RewardInterface callBack) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Object] */
    public static final Unit setData$lambda$4$lambda$3(final TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, C31741 c31741, final EarnPointTaskListResp earnPointTaskListResp, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        switch (onBind.getItemViewType()) {
            case R$layout.item_taskcenter_read_book_point_box_layout /* 2131558786 */:
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = onBind.getModel();
                RelativeLayout relativeLayout = (RelativeLayout) onBind.findView(R$id.rl_get_point);
                ImageView imageView = (ImageView) onBind.findView(R$id.iv_point_box);
                ProgressBar progressBar = (ProgressBar) onBind.findView(R$id.pro_box_bottom);
                TextView textView = (TextView) onBind.findView(R$id.tv_now_point);
                AppCompatTextView appCompatTextView = (AppCompatTextView) onBind.findView(R$id.tv_get_points);
                TextView textView2 = (TextView) onBind.findView(R$id.tv_task_points);
                int state = ((RewardListListResp) objectRef.element).getState();
                if (state == 0) {
                    imageView.setImageResource(R$drawable.ic_points_watch_task);
                    relativeLayout.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_fff6e9));
                    progressBar.setVisibility(4);
                    textView.setVisibility(4);
                    appCompatTextView.setVisibility(4);
                    textView2.setVisibility(0);
                    textView2.setText(String.valueOf(((RewardListListResp) objectRef.element).getRewardGold()));
                    textView2.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.colorB55D32));
                } else if (state == 1) {
                    imageView.setImageResource(R$drawable.ic_points_watch_task);
                    relativeLayout.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_fff6e9));
                    progressBar.setVisibility(0);
                    progressBar.setMax(((RewardListListResp) objectRef.element).getRewardGold());
                    progressBar.setProgress(((RewardListListResp) objectRef.element).getCurPartTotalGold() < 0 ? 0 : ((RewardListListResp) objectRef.element).getCurPartTotalGold());
                    textView.setVisibility(0);
                    String strValueOf = String.valueOf(((RewardListListResp) objectRef.element).getCurPartTotalGold());
                    String strValueOf2 = String.valueOf(((RewardListListResp) objectRef.element).getRewardGold());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    String str = strValueOf + "/";
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-40447), 0, str.length(), 33);
                    spannableStringBuilder.append((CharSequence) strValueOf2);
                    textView.setText(spannableStringBuilder);
                    appCompatTextView.setVisibility(4);
                    textView2.setVisibility(4);
                } else if (state == 2) {
                    imageView.setImageResource(R$drawable.ic_points_watch_task);
                    relativeLayout.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_ff9a67_ff8043));
                    progressBar.setVisibility(4);
                    textView.setVisibility(4);
                    textView2.setVisibility(0);
                    textView2.setText(String.valueOf(((RewardListListResp) objectRef.element).getRewardGold()));
                    textView2.setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100058));
                    appCompatTextView.setVisibility(0);
                    appCompatTextView.setText(R$string.key1_finovel);
                    appCompatTextView.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_taskcenter_go_claim_item_white));
                    appCompatTextView.setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100058));
                } else if (state == 3) {
                    imageView.setImageResource(R$drawable.ic_points_watch_task_earn);
                    relativeLayout.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_fffbf5));
                    progressBar.setVisibility(4);
                    textView.setVisibility(4);
                    textView2.setVisibility(0);
                    textView2.setText(String.valueOf(((RewardListListResp) objectRef.element).getRewardGold()));
                    textView2.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.color_D2D2D2));
                    appCompatTextView.setVisibility(0);
                    appCompatTextView.setText(R$string.key13_finovel);
                    appCompatTextView.setBackground(null);
                    appCompatTextView.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.color_D2D2D2));
                }
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.丨i1丨1i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TaskReadBookOrVideoEarnPoinsView.setData$lambda$4$lambda$3$lambda$2(objectRef, taskReadBookOrVideoEarnPoinsView, earnPointTaskListResp, view);
                    }
                });
                break;
            case R$layout.item_taskcenter_read_book_video_point_box_layout /* 2131558787 */:
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = onBind.getModel();
                int modelPosition = onBind.getModelPosition();
                View viewFindView = onBind.findView(R$id.v_left);
                View viewFindView2 = onBind.findView(R$id.v_right);
                RelativeLayout relativeLayout2 = (RelativeLayout) onBind.findView(R$id.rl_get_point);
                ImageView imageView2 = (ImageView) onBind.findView(R$id.iv_point_box);
                ProgressBar progressBar2 = (ProgressBar) onBind.findView(R$id.pro_box_bottom);
                TextView textView3 = (TextView) onBind.findView(R$id.tv_now_point);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) onBind.findView(R$id.tv_get_points);
                TextView textView4 = (TextView) onBind.findView(R$id.tv_task_points);
                taskReadBookOrVideoEarnPoinsView.stopFrameAnimation(imageView2);
                int state2 = ((RewardListListResp) objectRef2.element).getState();
                if (state2 == 0) {
                    imageView2.setImageResource(R$drawable.ic_box_watch_task);
                    progressBar2.setVisibility(4);
                    textView3.setVisibility(4);
                    appCompatTextView2.setVisibility(4);
                    textView4.setVisibility(0);
                    textView4.setText(String.valueOf(((RewardListListResp) objectRef2.element).getRewardGold()));
                    textView4.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.colorB55D32));
                } else if (state2 == 1) {
                    imageView2.setImageResource(R$drawable.ic_box_watch_task);
                    progressBar2.setVisibility(0);
                    progressBar2.setMax(((RewardListListResp) objectRef2.element).getRewardGold());
                    progressBar2.setProgress(((RewardListListResp) objectRef2.element).getCurPartTotalGold() < 0 ? 0 : ((RewardListListResp) objectRef2.element).getCurPartTotalGold());
                    textView3.setVisibility(0);
                    String strValueOf3 = String.valueOf(((RewardListListResp) objectRef2.element).getCurPartTotalGold());
                    String strValueOf4 = String.valueOf(((RewardListListResp) objectRef2.element).getRewardGold());
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String str2 = strValueOf3 + "/";
                    spannableStringBuilder2.append((CharSequence) str2);
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(-40447), 0, str2.length(), 33);
                    spannableStringBuilder2.append((CharSequence) strValueOf4);
                    textView3.setText(spannableStringBuilder2);
                    appCompatTextView2.setVisibility(4);
                    textView4.setVisibility(4);
                } else if (state2 == 2) {
                    imageView2.setImageResource(R$drawable.ic_points_watch_task_box);
                    progressBar2.setVisibility(4);
                    textView3.setVisibility(4);
                    textView4.setVisibility(0);
                    textView4.setText(String.valueOf(((RewardListListResp) objectRef2.element).getRewardGold()));
                    textView4.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.colorB55D32));
                    appCompatTextView2.setVisibility(0);
                    appCompatTextView2.setText(R$string.key1_finovel);
                    appCompatTextView2.setBackground(ContextCompat.getDrawable(onBind.getContext(), R$drawable.bg_taskcenter_go_claim_item));
                    appCompatTextView2.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.colorB55D32));
                    taskReadBookOrVideoEarnPoinsView.startFrameAnimation(imageView2);
                } else if (state2 == 3) {
                    imageView2.setImageResource(R$drawable.ic_points_watch_task_earn_video);
                    progressBar2.setVisibility(4);
                    textView3.setVisibility(4);
                    textView4.setVisibility(0);
                    textView4.setText(String.valueOf(((RewardListListResp) objectRef2.element).getRewardGold()));
                    textView4.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.color_D2D2D2));
                    appCompatTextView2.setVisibility(0);
                    appCompatTextView2.setText(R$string.key13_finovel);
                    appCompatTextView2.setBackground(null);
                    appCompatTextView2.setTextColor(ContextCompat.getColor(onBind.getContext(), R$color.color_D2D2D2));
                }
                if (modelPosition == 0) {
                    viewFindView.setVisibility(4);
                    viewFindView2.setVisibility(0);
                } else {
                    List<Object> models = c31741.getModels();
                    if (models == null || modelPosition + 1 != models.size()) {
                        viewFindView.setVisibility(0);
                        viewFindView2.setVisibility(0);
                    } else {
                        viewFindView.setVisibility(0);
                        viewFindView2.setVisibility(4);
                    }
                }
                relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.iI丨Li丨lI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TaskReadBookOrVideoEarnPoinsView.setData$lambda$4$lambda$3$lambda$1(objectRef2, taskReadBookOrVideoEarnPoinsView, earnPointTaskListResp, view);
                    }
                });
                break;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void showLoading$default(TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        taskReadBookOrVideoEarnPoinsView.showLoading(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.recyclerview.widget.RecyclerView$Adapter, com.drake.brv.BindingAdapter, com.novelah.widget.TaskReadBookOrVideoEarnPoinsView$setData$1] */
    public final void setData(@NotNull final EarnPointTaskListResp item, @NotNull EarnPointTaskPosition position) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(position, "position");
        setMPosition(position);
        this.binding.f12321LlLiLL.setText(item.getTaskTitle());
        this.binding.f12324iiIIi11.setText(item.getTaskIntro());
        this.binding.f28727iIilII1.setText("+" + item.getTotalReward());
        boolean zHasRewardWaitingCollection = hasRewardWaitingCollection(item);
        boolean zAreEqual = Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode());
        int i = R$drawable.bg_taskcenter_go_watch;
        if (zAreEqual) {
            TextView textView = this.binding.f12319LIl;
            Context context = getContext();
            textView.setText(zHasRewardWaitingCollection ? context.getString(R$string.key10_finovel) : context.getString(R$string.key14_finovel));
            this.binding.f12319LIl.setBackground(ContextCompat.getDrawable(getContext(), zHasRewardWaitingCollection ? 2131231256 : 2131231259));
            this.binding.f12319LIl.setTextColor(ContextCompat.getColor(getContext(), zHasRewardWaitingCollection ? 2131100058 : 2131099875));
            this.binding.f12326ill.setImageResource(R$drawable.icon_gold);
            this.binding.f12329.setImageResource(R$drawable.icon_gold);
        } else {
            TextView textView2 = this.binding.f12319LIl;
            Context context2 = getContext();
            textView2.setText(zHasRewardWaitingCollection ? context2.getString(R$string.key10_finovel) : context2.getString(R$string.key9_finovel));
            this.binding.f12319LIl.setBackground(ContextCompat.getDrawable(getContext(), zHasRewardWaitingCollection ? 2131231256 : 2131231259));
            this.binding.f12319LIl.setTextColor(ContextCompat.getColor(getContext(), zHasRewardWaitingCollection ? 2131100058 : 2131099875));
            this.binding.f12326ill.setImageResource(R$drawable.icon_gold_video);
            this.binding.f12329.setImageResource(R$drawable.icon_gold_video);
        }
        RecyclerView recyclerWatchTask = this.binding.f12322iI1iI;
        Intrinsics.checkNotNullExpressionValue(recyclerWatchTask, "recyclerWatchTask");
        RecyclerView recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerWatchTask, 0, false, false, false, 14, null);
        final ?? r10 = new BindingAdapter() { // from class: com.novelah.widget.TaskReadBookOrVideoEarnPoinsView.setData.1
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public void onViewRecycled(BindingAdapter.BindingViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewRecycled(holder);
                TaskReadBookOrVideoEarnPoinsView.this.stopFrameAnimation((ImageView) holder.findView(R$id.iv_point_box));
            }
        };
        Function2 function2 = new Function2() { // from class: com.novelah.widget.LI丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(TaskReadBookOrVideoEarnPoinsView.setData$lambda$4$lambda$0(item, (RewardListListResp) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(RewardListListResp.class.getModifiers())) {
            r10.getInterfacePool().put(Reflection.typeOf(RewardListListResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            r10.getTypePool().put(Reflection.typeOf(RewardListListResp.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        r10.onBind(new Function1() { // from class: com.novelah.widget.iI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReadBookOrVideoEarnPoinsView.setData$lambda$4$lambda$3(this.f13742ill, r10, item, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        recyclerViewLinear$default.setAdapter(r10);
        RecyclerView recyclerWatchTask2 = this.binding.f12322iI1iI;
        Intrinsics.checkNotNullExpressionValue(recyclerWatchTask2, "recyclerWatchTask");
        RecyclerUtilsKt.setModels(recyclerWatchTask2, item.getRewardList());
        this.binding.f12319LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TaskReadBookOrVideoEarnPoinsView.setData$lambda$6(item, this, view);
            }
        });
        Iterator<RewardListListResp> it = item.getRewardList().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (it.next().getState() == 2) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 > 0) {
            this.binding.f12322iI1iI.smoothScrollToPosition(i2);
        }
        final RewardListListResp extraReward = item.getExtraReward();
        if (extraReward == null) {
            this.binding.f12314I1L11L.setVisibility(8);
            return;
        }
        this.binding.f12314I1L11L.setVisibility(0);
        this.binding.f12317I.setText(item.getTaskSubTitle());
        this.binding.f12323iILilI.setText(item.getTaskSubIntro());
        this.binding.f28725i1.setText("+" + extraReward.getRewardGold());
        ViewGroup.LayoutParams layoutParams = this.binding.f12316ILLIi.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(0, 0, 0, 0);
        this.binding.f12316ILLIi.setLayoutParams(layoutParams2);
        this.binding.f12318L11.setImageResource(Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode()) ? R$drawable.icon_gold : R$drawable.icon_gold_video);
        this.binding.f12325ili11.setText(extraReward.getCurPartTotalGold() + "/" + extraReward.getRewardGold());
        if (Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode())) {
            this.binding.f28726iI.setText(2 == extraReward.getState() ? getContext().getString(R$string.key10_finovel) : getContext().getString(R$string.key14_finovel));
        } else {
            this.binding.f28726iI.setText(2 == extraReward.getState() ? getContext().getString(R$string.key10_finovel) : getContext().getString(R$string.key9_finovel));
        }
        TextView textView3 = this.binding.f28726iI;
        Context context3 = getContext();
        if (2 == extraReward.getState()) {
            i = 2131231256;
        }
        textView3.setBackground(ContextCompat.getDrawable(context3, i));
        this.binding.f28726iI.setTextColor(ContextCompat.getColor(getContext(), 2 == extraReward.getState() ? 2131100058 : 2131099875));
        this.binding.f28724LLL.setMax(extraReward.getRewardGold());
        this.binding.f28724LLL.setProgress(extraReward.getCurPartTotalGold() > extraReward.getRewardGold() ? extraReward.getRewardGold() : extraReward.getCurPartTotalGold());
        this.binding.f12316ILLIi.post(new Runnable() { // from class: com.novelah.widget.I丨
            @Override // java.lang.Runnable
            public final void run() {
                TaskReadBookOrVideoEarnPoinsView.setData$lambda$10$lambda$8(this.f13209ill);
            }
        });
        this.binding.f28726iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TaskReadBookOrVideoEarnPoinsView.setData$lambda$10$lambda$9(extraReward, this, item, view);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TaskReadBookOrVideoEarnPoinsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void goWatch(EarnPointTaskListResp item) {
        if (Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode())) {
            int i = WhenMappings.$EnumSwitchMapping$0[getMPosition().ordinal()];
            if (i == 1) {
                SelfActivityManager selfActivityManager = SelfActivityManager.INSTANCE;
                if (selfActivityManager.isActivityExist(ReadActivity.class)) {
                    selfActivityManager.jumpToActivity(ReadActivity.class);
                } else {
                    HomeActivity.Companion companion = HomeActivity.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    companion.openWithTag(context, HomeActivity.Tab_Book_City);
                }
            } else if (i == 2) {
                HomeActivity.Companion companion2 = HomeActivity.INSTANCE;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                companion2.openWithTag(context2, HomeActivity.Tab_Book_City);
            } else if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[getMPosition().ordinal()];
            if (i2 == 1) {
                SelfActivityManager selfActivityManager2 = SelfActivityManager.INSTANCE;
                if (selfActivityManager2.isActivityExist(VideoActivity.class)) {
                    selfActivityManager2.jumpToActivity(VideoActivity.class);
                } else {
                    HomeActivity.Companion companion3 = HomeActivity.INSTANCE;
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    companion3.openWithTag(context3, HomeActivity.Tab_Short);
                }
            } else if (i2 == 2) {
                HomeActivity.Companion companion4 = HomeActivity.INSTANCE;
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                companion4.openWithTag(context4, HomeActivity.Tab_Short);
            } else if (i2 != 3 && i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.CLOSE_READ_TASK_PAGE, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$10$lambda$8(TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView) {
        ViewGroup.LayoutParams layoutParams = taskReadBookOrVideoEarnPoinsView.binding.f12316ILLIi.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins((int) ((taskReadBookOrVideoEarnPoinsView.binding.f12328li11.getWidth() - taskReadBookOrVideoEarnPoinsView.binding.f12316ILLIi.getWidth()) * (taskReadBookOrVideoEarnPoinsView.binding.f28724LLL.getProgress() / taskReadBookOrVideoEarnPoinsView.binding.f28724LLL.getMax())), 0, 0, 0);
        taskReadBookOrVideoEarnPoinsView.binding.f12316ILLIi.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setData$lambda$4$lambda$0(EarnPointTaskListResp earnPointTaskListResp, RewardListListResp addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return Intrinsics.areEqual("richang_read_earn", earnPointTaskListResp.getTaskClassCode()) ? R$layout.item_taskcenter_read_book_point_box_layout : R$layout.item_taskcenter_read_book_video_point_box_layout;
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
    public final CountDownTimer getCountDownTimer() {
        return this.countDownTimer;
    }

    @NotNull
    public final EarnPointTaskPosition getMPosition() {
        EarnPointTaskPosition earnPointTaskPosition = this.mPosition;
        if (earnPointTaskPosition != null) {
            return earnPointTaskPosition;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPosition");
        return null;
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

    public final void setCountDownTimer(@Nullable CountDownTimer countDownTimer) {
        this.countDownTimer = countDownTimer;
    }

    public final void setMPosition(@NotNull EarnPointTaskPosition earnPointTaskPosition) {
        Intrinsics.checkNotNullParameter(earnPointTaskPosition, "<set-?>");
        this.mPosition = earnPointTaskPosition;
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

    public final void startFrameAnimation(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imageView, PropertyValuesHolder.ofKeyframe("rotation", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -5.0f), Keyframe.ofFloat(0.2f, 5.0f), Keyframe.ofFloat(0.3f, -5.0f), Keyframe.ofFloat(0.4f, 5.0f), Keyframe.ofFloat(0.5f, -5.0f), Keyframe.ofFloat(0.6f, 5.0f), Keyframe.ofFloat(0.7f, -5.0f), Keyframe.ofFloat(0.8f, 5.0f), Keyframe.ofFloat(0.9f, -5.0f), Keyframe.ofFloat(1.0f, 0.0f)), PropertyValuesHolder.ofKeyframe("ScaleX", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.2f), Keyframe.ofFloat(0.2f, 1.2f), Keyframe.ofFloat(0.3f, 1.2f), Keyframe.ofFloat(0.4f, 1.2f), Keyframe.ofFloat(0.5f, 1.2f), Keyframe.ofFloat(0.6f, 1.2f), Keyframe.ofFloat(0.7f, 1.2f), Keyframe.ofFloat(0.8f, 1.2f), Keyframe.ofFloat(0.9f, 1.2f), Keyframe.ofFloat(1.0f, 1.0f)), PropertyValuesHolder.ofKeyframe("ScaleY", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.2f), Keyframe.ofFloat(0.2f, 1.2f), Keyframe.ofFloat(0.3f, 1.2f), Keyframe.ofFloat(0.4f, 1.2f), Keyframe.ofFloat(0.5f, 1.2f), Keyframe.ofFloat(0.6f, 1.2f), Keyframe.ofFloat(0.7f, 1.2f), Keyframe.ofFloat(0.8f, 1.2f), Keyframe.ofFloat(0.9f, 1.2f), Keyframe.ofFloat(1.0f, 1.0f)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(2000L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.start();
        imageView.setTag(objectAnimatorOfPropertyValuesHolder);
    }

    public final void stopFrameAnimation(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Object tag = imageView.getTag();
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        if (animator != null) {
            animator.cancel();
        }
        imageView.setTag(null);
    }

    public /* synthetic */ TaskReadBookOrVideoEarnPoinsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdPositionCode(EarnPointTaskListResp item, boolean isExtraReward) {
        int i = WhenMappings.$EnumSwitchMapping$0[getMPosition().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (!isExtraReward) {
                            return GoogleADConstant.SHORT_PLAY_DETAILS_REWARD;
                        }
                        return GoogleADConstant.SHORT_PLAY_DETAILS_EXTRA_REWARD;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!isExtraReward) {
                    return GoogleADConstant.NOVEL_DETAILS_REWARD;
                }
                return GoogleADConstant.NOVEL_DETAILS_EXTRA_REWARD;
            }
            if (Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode())) {
                if (!isExtraReward) {
                    return GoogleADConstant.NOVEL_HOME_REWARD;
                }
                return GoogleADConstant.NOVEL_HOME_EXTRA_REWARD;
            }
            if (!isExtraReward) {
                return GoogleADConstant.SHORT_PLAY_HOME_REWARD;
            }
            return GoogleADConstant.SHORT_PLAY_HOME_EXTRA_REWARD;
        }
        if (Intrinsics.areEqual("richang_read_earn", item.getTaskClassCode())) {
            if (!isExtraReward) {
                return GoogleADConstant.NOVEL_TASK_REWARD;
            }
            return GoogleADConstant.NOVEL_TASK_EXTRA_REWARD;
        }
        if (!isExtraReward) {
            return GoogleADConstant.SHORT_PLAY_TASK_REWARD;
        }
        return GoogleADConstant.SHORT_PLAY_TASK_EXTRA_REWARD;
    }

    private final void getRewardWaitingCollectio(EarnPointTaskListResp item) {
        Iterator<RewardListListResp> it = item.getRewardList().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().getState() == 2) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            receiveEarnPointReward(item, item.getRewardList().get(i), false);
        }
    }

    private final boolean hasRewardWaitingCollection(EarnPointTaskListResp item) {
        if (item.getRewardList().size() > 0) {
            Iterator<RewardListListResp> it = item.getRewardList().iterator();
            while (it.hasNext()) {
                if (it.next().getState() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void receiveEarnPointReward(EarnPointTaskListResp item, RewardListListResp bean, boolean isExtraReward) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(item, bean, this, isExtraReward, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$10$lambda$9(final RewardListListResp rewardListListResp, final TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, final EarnPointTaskListResp earnPointTaskListResp, View view) {
        if (rewardListListResp.getState() == 2) {
            AdRewardLoadingDialog.Companion companion = AdRewardLoadingDialog.INSTANCE;
            Context context = taskReadBookOrVideoEarnPoinsView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.showDialong(context, taskReadBookOrVideoEarnPoinsView.getAdPositionCode(earnPointTaskListResp, true), true, new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.widget.TaskReadBookOrVideoEarnPoinsView$setData$4$2$1
                @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
                public void dismissAd(boolean isSuccess) {
                    if (isSuccess) {
                        this.this$0.receiveEarnPointReward(earnPointTaskListResp, rewardListListResp, true);
                    }
                }
            });
            return;
        }
        taskReadBookOrVideoEarnPoinsView.goWatch(earnPointTaskListResp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setData$lambda$4$lambda$3$lambda$1(Ref.ObjectRef objectRef, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, EarnPointTaskListResp earnPointTaskListResp, View view) {
        if (!AbstractC3169il.I1I(view.getId()) && ((RewardListListResp) objectRef.element).getState() == 2) {
            taskReadBookOrVideoEarnPoinsView.getRewardWaitingCollectio(earnPointTaskListResp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setData$lambda$4$lambda$3$lambda$2(Ref.ObjectRef objectRef, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, EarnPointTaskListResp earnPointTaskListResp, View view) {
        if (!AbstractC3169il.I1I(view.getId()) && ((RewardListListResp) objectRef.element).getState() == 2) {
            taskReadBookOrVideoEarnPoinsView.getRewardWaitingCollectio(earnPointTaskListResp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$6(EarnPointTaskListResp earnPointTaskListResp, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, View view) {
        Iterator<RewardListListResp> it = earnPointTaskListResp.getRewardList().iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().getState() == 2) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            taskReadBookOrVideoEarnPoinsView.getRewardWaitingCollectio(earnPointTaskListResp);
        } else {
            taskReadBookOrVideoEarnPoinsView.goWatch(earnPointTaskListResp);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TaskReadBookOrVideoEarnPoinsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = (ItemTaskcenterReadBookVideoPointLayoutBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R$layout.item_taskcenter_read_book_video_point_layout, this, true);
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
    }
}
