package com.novelah.widget.dialog.grabPoint;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.BillionPointsUserDetail;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabCheckInReviveLayoutBinding;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081LllI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001a\u001a\u00020\u001bH\u0014J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u001eH\u0014J\b\u0010$\u001a\u00020\u001eH\u0014J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001eH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "mDailyTaskBillionPointsReviveResp", "Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "userDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "taskDetail", "Lcom/novelah/net/response/BillionPointsDetail;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;Lcom/novelah/net/response/BillionPointsUserDetail;Lcom/novelah/net/response/BillionPointsDetail;)V", "getContext", "()Landroid/app/Activity;", "getMDailyTaskBillionPointsReviveResp", "()Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "getUserDetail", "()Lcom/novelah/net/response/BillionPointsUserDetail;", "getTaskDetail", "()Lcom/novelah/net/response/BillionPointsDetail;", "binding", "Lcom/novelah/storyon/databinding/DialogGrabCheckInReviveLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabCheckInReviveLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabCheckInReviveLayoutBinding;)V", "onCreate", "", "giveUpTask", "taskId", "", "periodId", "periodNo", "investPointFormat", "", "getMaxWidth", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabCheckInReviveDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabCheckInReviveDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,154:1\n10#2,2:155\n*S KotlinDebug\n*F\n+ 1 GrabCheckInReviveDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog\n*L\n83#1:155,2\n*E\n"})
public final class GrabCheckInReviveDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabCheckInReviveLayoutBinding binding;

    @NotNull
    private final Activity context;

    @Nullable
    private final DailyTaskBillionPointsReviveResp mDailyTaskBillionPointsReviveResp;

    @NotNull
    private final BillionPointsDetail taskDetail;

    @NotNull
    private final BillionPointsUserDetail userDetail;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "mDailyTaskBillionPointsReviveResp", "Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "userDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "taskDetail", "Lcom/novelah/net/response/BillionPointsDetail;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @Nullable DailyTaskBillionPointsReviveResp mDailyTaskBillionPointsReviveResp, @NotNull BillionPointsUserDetail userDetail, @NotNull BillionPointsDetail taskDetail) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userDetail, "userDetail");
            Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabCheckInReviveDialog(context, mDailyTaskBillionPointsReviveResp, userDetail, taskDetail)).show();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.grabPoint.GrabCheckInReviveDialog$giveUpTask$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.grabPoint.GrabCheckInReviveDialog$giveUpTask$1", f = "GrabCheckInReviveDialog.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGrabCheckInReviveDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabCheckInReviveDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog$giveUpTask$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,154:1\n10#2,2:155\n10#2,2:157\n*S KotlinDebug\n*F\n+ 1 GrabCheckInReviveDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabCheckInReviveDialog$giveUpTask$1\n*L\n94#1:155,2\n105#1:157,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $investPointFormat;
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $periodNo;
        final /* synthetic */ int $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, String str, int i2, int i3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$periodNo = i;
            this.$investPointFormat = str;
            this.$taskId = i2;
            this.$periodId = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabCheckInReviveDialog.this.new AnonymousClass1(this.$periodNo, this.$investPointFormat, this.$taskId, this.$periodId, continuation);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GrabCheckInReviveDialog$giveUpTask$1$bean$1 grabCheckInReviveDialog$giveUpTask$1$bean$1 = new GrabCheckInReviveDialog$giveUpTask$1$bean$1(this.$taskId, this.$periodId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, grabCheckInReviveDialog$giveUpTask$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            if (str != null) {
                GrabMissChanceDialog.INSTANCE.open(GrabCheckInReviveDialog.this.getContext(), this.$periodNo, this.$investPointFormat);
                GrabCheckInReviveDialog.this.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_check_in_revive_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        LinearLayout linearLayout;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        super.onCreate();
        DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding = (DialogGrabCheckInReviveLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabCheckInReviveLayoutBinding;
        DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp = this.mDailyTaskBillionPointsReviveResp;
        if (dailyTaskBillionPointsReviveResp != null) {
            if (dialogGrabCheckInReviveLayoutBinding != null && (textView6 = dialogGrabCheckInReviveLayoutBinding.f28431LLL) != null) {
                textView6.setText(this.context.getString(R$string.key102_fd, String.valueOf(dailyTaskBillionPointsReviveResp.getRequiredVideoCount() - this.mDailyTaskBillionPointsReviveResp.getWatchedVideoCount())));
            }
            DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding2 = this.binding;
            if (dialogGrabCheckInReviveLayoutBinding2 != null && (textView5 = dialogGrabCheckInReviveLayoutBinding2.f10805IIiI) != null) {
                textView5.setText(this.context.getString(R$string.key104_fd) + " " + this.mDailyTaskBillionPointsReviveResp.getWatchedVideoCount() + "/" + this.mDailyTaskBillionPointsReviveResp.getRequiredVideoCount());
            }
        } else {
            if (dialogGrabCheckInReviveLayoutBinding != null && (textView2 = dialogGrabCheckInReviveLayoutBinding.f28431LLL) != null) {
                textView2.setText(this.context.getString(R$string.key102_fd, String.valueOf(this.taskDetail.getRequiredVideoCount() - this.userDetail.getWatchedVideoCount())));
            }
            DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding3 = this.binding;
            if (dialogGrabCheckInReviveLayoutBinding3 != null && (textView = dialogGrabCheckInReviveLayoutBinding3.f10805IIiI) != null) {
                textView.setText(this.context.getString(R$string.key104_fd) + " " + this.userDetail.getWatchedVideoCount() + "/" + this.taskDetail.getRequiredVideoCount());
            }
        }
        String str = this.context.getString(R$string.key105_fd) + "<font color='#FF1345' >" + this.context.getString(R$string.key106_fd, this.userDetail.getInvestPointFormat()) + " </font>";
        DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding4 = this.binding;
        if (dialogGrabCheckInReviveLayoutBinding4 != null && (textView4 = dialogGrabCheckInReviveLayoutBinding4.f10807LlIl) != null) {
            textView4.setText(new IL().m2853IL(str));
        }
        DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding5 = this.binding;
        if (dialogGrabCheckInReviveLayoutBinding5 != null && (textView3 = dialogGrabCheckInReviveLayoutBinding5.f10807LlIl) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.IL1Iii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabCheckInReviveDialog.onCreate$lambda$2(this.f13594ill, view);
                }
            });
        }
        DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding6 = this.binding;
        if (dialogGrabCheckInReviveLayoutBinding6 != null && (linearLayout = dialogGrabCheckInReviveLayoutBinding6.f10806L11) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabCheckInReviveDialog.onCreate$lambda$3(this.f13596ill, view);
                }
            });
        }
        DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding7 = this.binding;
        if (dialogGrabCheckInReviveLayoutBinding7 == null || (imageView = dialogGrabCheckInReviveLayoutBinding7.f10808ill) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13593ill.dismiss();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabCheckInReviveDialog(@NotNull Activity context, @Nullable DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp, @NotNull BillionPointsUserDetail userDetail, @NotNull BillionPointsDetail taskDetail) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userDetail, "userDetail");
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        this.context = context;
        this.mDailyTaskBillionPointsReviveResp = dailyTaskBillionPointsReviveResp;
        this.userDetail = userDetail;
        this.taskDetail = taskDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(GrabCheckInReviveDialog grabCheckInReviveDialog, View view) {
        grabCheckInReviveDialog.giveUpTask(grabCheckInReviveDialog.taskDetail.getTaskId(), grabCheckInReviveDialog.taskDetail.getPeriodId(), grabCheckInReviveDialog.taskDetail.getPeriodNo(), grabCheckInReviveDialog.userDetail.getInvestPointFormat());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(GrabCheckInReviveDialog grabCheckInReviveDialog, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(2);
        grabCheckInReviveDialog.dismiss();
    }

    @Nullable
    public final DialogGrabCheckInReviveLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Nullable
    public final DailyTaskBillionPointsReviveResp getMDailyTaskBillionPointsReviveResp() {
        return this.mDailyTaskBillionPointsReviveResp;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    @NotNull
    public final BillionPointsDetail getTaskDetail() {
        return this.taskDetail;
    }

    @NotNull
    public final BillionPointsUserDetail getUserDetail() {
        return this.userDetail;
    }

    public final void setBinding(@Nullable DialogGrabCheckInReviveLayoutBinding dialogGrabCheckInReviveLayoutBinding) {
        this.binding = dialogGrabCheckInReviveLayoutBinding;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    private final void giveUpTask(int taskId, int periodId, int periodNo, String investPointFormat) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(periodNo, investPointFormat, taskId, periodId, null), 3, null);
    }
}
