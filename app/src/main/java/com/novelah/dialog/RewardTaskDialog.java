package com.novelah.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.net.response.EarnPointTaskListResp;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogRewardTaskLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.widget.TaskReadBookOrVideoEarnPoinsView;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.q0.b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 $2\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001aH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0014J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020!H\u0014J\b\u0010#\u001a\u00020!H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/novelah/dialog/RewardTaskDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "bean", "Lcom/novelah/net/response/QueryEarnPointTaskListResp;", b.b0, "Lcom/novelah/key/EarnPointTaskPosition;", "isFirstShortVideo", "", "<init>", "(Landroid/content/Context;Lcom/novelah/net/response/QueryEarnPointTaskListResp;Lcom/novelah/key/EarnPointTaskPosition;Z)V", "getBean", "()Lcom/novelah/net/response/QueryEarnPointTaskListResp;", "setBean", "(Lcom/novelah/net/response/QueryEarnPointTaskListResp;)V", "getPosition", "()Lcom/novelah/key/EarnPointTaskPosition;", "setPosition", "(Lcom/novelah/key/EarnPointTaskPosition;)V", "()Z", "setFirstShortVideo", "(Z)V", "binding", "Lcom/novelah/storyon/databinding/DialogRewardTaskLayoutBinding;", "onCreate", "", "loadData", "onShow", "onDismiss", "onDestroy", "onDetachedFromWindow", "getMaxWidth", "", "getMaxHeight", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardTaskDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardTaskDialog.kt\ncom/novelah/dialog/RewardTaskDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,224:1\n19#2,4:225\n19#2,4:229\n19#2,4:233\n10#2,2:237\n10#2,2:239\n*S KotlinDebug\n*F\n+ 1 RewardTaskDialog.kt\ncom/novelah/dialog/RewardTaskDialog\n*L\n118#1:225,4\n121#1:229,4\n124#1:233,4\n151#1:237,2\n158#1:239,2\n*E\n"})
public final class RewardTaskDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static Job job;

    @NotNull
    private QueryEarnPointTaskListResp bean;
    private DialogRewardTaskLayoutBinding binding;
    private boolean isFirstShortVideo;

    @NotNull
    private EarnPointTaskPosition position;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/novelah/dialog/RewardTaskDialog$Companion;", "", "<init>", "()V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "taskClassCode", "", b.b0, "Lcom/novelah/key/EarnPointTaskPosition;", "isFirstShortVideo", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, String str, EarnPointTaskPosition earnPointTaskPosition, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            if ((i & 8) != 0) {
                z = false;
            }
            companion.open(context, str, earnPointTaskPosition, z);
        }

        public final void open(@NotNull Context context, @NotNull String taskClassCode, @NotNull EarnPointTaskPosition position, boolean isFirstShortVideo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(taskClassCode, "taskClassCode");
            Intrinsics.checkNotNullParameter(position, "position");
            Job job = getJob();
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            setJob(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new RewardTaskDialog$Companion$open$1(taskClassCode, context, position, isFirstShortVideo, null), 3, null));
        }

        @Nullable
        public final Job getJob() {
            return RewardTaskDialog.job;
        }

        public final void setJob(@Nullable Job job) {
            RewardTaskDialog.job = job;
        }
    }

    /* JADX INFO: renamed from: com.novelah.dialog.RewardTaskDialog$loadData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.dialog.RewardTaskDialog$loadData$1", f = "RewardTaskDialog.kt", i = {}, l = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RewardTaskDialog.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                RewardTaskDialog$loadData$1$bean$1 rewardTaskDialog$loadData$1$bean$1 = new RewardTaskDialog$loadData$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, rewardTaskDialog$loadData$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsRatioResp pointsRatioResp = (PointsRatioResp) obj;
            if (pointsRatioResp != null) {
                DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding2 = RewardTaskDialog.this.binding;
                if (dialogRewardTaskLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogRewardTaskLayoutBinding2 = null;
                }
                dialogRewardTaskLayoutBinding2.f11145I1L11L.setText(pointsRatioResp.getBalanceGoldStr());
                DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding3 = RewardTaskDialog.this.binding;
                if (dialogRewardTaskLayoutBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    dialogRewardTaskLayoutBinding = dialogRewardTaskLayoutBinding3;
                }
                dialogRewardTaskLayoutBinding.f11153li11.setText(pointsRatioResp.getTodayGoldStr());
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ RewardTaskDialog(Context context, QueryEarnPointTaskListResp queryEarnPointTaskListResp, EarnPointTaskPosition earnPointTaskPosition, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, queryEarnPointTaskListResp, earnPointTaskPosition, (i & 8) != 0 ? false : z);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_reward_task_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardTaskDialog(@NotNull Context context, @NotNull QueryEarnPointTaskListResp bean, @NotNull EarnPointTaskPosition position, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(position, "position");
        this.bean = bean;
        this.position = position;
        this.isFirstShortVideo = z;
    }

    @NotNull
    public final QueryEarnPointTaskListResp getBean() {
        return this.bean;
    }

    @NotNull
    public final EarnPointTaskPosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: isFirstShortVideo, reason: from getter */
    public final boolean getIsFirstShortVideo() {
        return this.isFirstShortVideo;
    }

    public final void setBean(@NotNull QueryEarnPointTaskListResp queryEarnPointTaskListResp) {
        Intrinsics.checkNotNullParameter(queryEarnPointTaskListResp, "<set-?>");
        this.bean = queryEarnPointTaskListResp;
    }

    public final void setFirstShortVideo(boolean z) {
        this.isFirstShortVideo = z;
    }

    public final void setPosition(@NotNull EarnPointTaskPosition earnPointTaskPosition) {
        Intrinsics.checkNotNullParameter(earnPointTaskPosition, "<set-?>");
        this.position = earnPointTaskPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$2(RewardTaskDialog rewardTaskDialog, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            HomeActivity.Companion companion = HomeActivity.INSTANCE;
            Context context = rewardTaskDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.openWithTag(context, HomeActivity.Tab_Invite_Task);
            rewardTaskDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$3(RewardTaskDialog rewardTaskDialog, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(rewardTaskDialog.getContext(), com.novelah.util.llliI.I1I(rewardTaskDialog.getContext()));
            rewardTaskDialog.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    public final void loadData() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBindingBind = DialogRewardTaskLayoutBinding.bind(getPopupContentView());
        this.binding = dialogRewardTaskLayoutBindingBind;
        DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding = null;
        if (dialogRewardTaskLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRewardTaskLayoutBindingBind = null;
        }
        DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding2 = this.binding;
        if (dialogRewardTaskLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRewardTaskLayoutBinding2 = null;
        }
        dialogRewardTaskLayoutBinding2.f11154.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8513ill.dismiss();
            }
        });
        QueryEarnPointTaskListResp queryEarnPointTaskListResp = this.bean;
        if (queryEarnPointTaskListResp != null) {
            for (EarnPointTaskListResp earnPointTaskListResp : queryEarnPointTaskListResp.getList()) {
                boolean z = this.isFirstShortVideo;
                int i = R$drawable.bg_read_earn_point;
                if (z) {
                    if (Intrinsics.areEqual("richang_playlet_earn", earnPointTaskListResp.getTaskClassCode())) {
                        dialogRewardTaskLayoutBindingBind.f11146IIiI.setVisibility(0);
                        dialogRewardTaskLayoutBindingBind.f11146IIiI.setData(earnPointTaskListResp, this.position);
                    }
                    if (Intrinsics.areEqual("richang_read_earn", earnPointTaskListResp.getTaskClassCode())) {
                        dialogRewardTaskLayoutBindingBind.f11152lliiI1.setVisibility(0);
                        dialogRewardTaskLayoutBindingBind.f11152lliiI1.setData(earnPointTaskListResp, this.position);
                        TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView = dialogRewardTaskLayoutBindingBind.f11152lliiI1;
                        Context context = getContext();
                        if (queryEarnPointTaskListResp.getList().size() > 1) {
                            i = 2131231312;
                        }
                        taskReadBookOrVideoEarnPoinsView.setBackground(ContextCompat.getDrawable(context, i));
                    }
                } else {
                    if (Intrinsics.areEqual("richang_read_earn", earnPointTaskListResp.getTaskClassCode())) {
                        dialogRewardTaskLayoutBindingBind.f11146IIiI.setVisibility(0);
                        dialogRewardTaskLayoutBindingBind.f11146IIiI.setData(earnPointTaskListResp, this.position);
                    }
                    if (Intrinsics.areEqual("richang_playlet_earn", earnPointTaskListResp.getTaskClassCode())) {
                        dialogRewardTaskLayoutBindingBind.f11152lliiI1.setVisibility(0);
                        dialogRewardTaskLayoutBindingBind.f11152lliiI1.setData(earnPointTaskListResp, this.position);
                        TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2 = dialogRewardTaskLayoutBindingBind.f11152lliiI1;
                        Context context2 = getContext();
                        if (queryEarnPointTaskListResp.getList().size() > 1) {
                            i = 2131231312;
                        }
                        taskReadBookOrVideoEarnPoinsView2.setBackground(ContextCompat.getDrawable(context2, i));
                    }
                }
            }
        }
        DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding3 = this.binding;
        if (dialogRewardTaskLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRewardTaskLayoutBinding3 = null;
        }
        dialogRewardTaskLayoutBinding3.f28482LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardTaskDialog.onCreate$lambda$4$lambda$2(this.f8491ill, view);
            }
        });
        DialogRewardTaskLayoutBinding dialogRewardTaskLayoutBinding4 = this.binding;
        if (dialogRewardTaskLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogRewardTaskLayoutBinding = dialogRewardTaskLayoutBinding4;
        }
        dialogRewardTaskLayoutBinding.f11147ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardTaskDialog.onCreate$lambda$4$lambda$3(this.f8499ill, view);
            }
        });
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.CLOSE_READ_TASK_PAGE, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.RewardTaskDialog$onCreate$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.dismiss();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.RewardTaskDialog$onCreate$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.loadData();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT_MORE, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.dialog.RewardTaskDialog$onCreate$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.loadData();
            }
        });
        loadData();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        if (this.position == EarnPointTaskPosition.VIDEO_PAGE) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(1);
        }
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        if (this.position == EarnPointTaskPosition.VIDEO_PAGE) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(2);
        }
    }
}
