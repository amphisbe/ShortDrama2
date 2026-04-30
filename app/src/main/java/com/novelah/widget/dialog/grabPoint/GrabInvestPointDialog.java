package com.novelah.widget.dialog.grabPoint;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.DailyTaskBillionPointsInvestPointListResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabInvestPointLayoutBinding;
import com.novelah.widget.NoScrollGridLayoutManager;
import com.novelah.widget.dialog.BaseBottomPopupView;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0019H\u0014J(\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0014J\b\u0010 \u001a\u00020\u0013H\u0014J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\u0013H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "mDailyTaskBillionPointsInvestPointListResp", "Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;)V", "getContext", "()Landroid/app/Activity;", "getMDailyTaskBillionPointsInvestPointListResp", "()Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;", "binding", "Lcom/novelah/storyon/databinding/DialogGrabInvestPointLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabInvestPointLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabInvestPointLayoutBinding;)V", "selIndex", "", "getSelIndex", "()I", "setSelIndex", "(I)V", "onCreate", "", "joinTask", "taskId", "periodId", "investPoint", "periodNo", "getMaxWidth", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabInvestPointDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabInvestPointDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog\n+ 2 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n*L\n1#1,160:1\n257#2,6:161\n*S KotlinDebug\n*F\n+ 1 GrabInvestPointDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog\n*L\n67#1:161,6\n*E\n"})
public final class GrabInvestPointDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabInvestPointLayoutBinding binding;

    @NotNull
    private final Activity context;

    @NotNull
    private final DailyTaskBillionPointsInvestPointListResp mDailyTaskBillionPointsInvestPointListResp;
    private int selIndex;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "mDailyTaskBillionPointsInvestPointListResp", "Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull DailyTaskBillionPointsInvestPointListResp mDailyTaskBillionPointsInvestPointListResp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(mDailyTaskBillionPointsInvestPointListResp, "mDailyTaskBillionPointsInvestPointListResp");
            new IL1Iii.C0067IL1Iii(context).ILil(new GrabInvestPointDialog(context, mDailyTaskBillionPointsInvestPointListResp)).show();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.dialog.grabPoint.GrabInvestPointDialog$joinTask$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.widget.dialog.grabPoint.GrabInvestPointDialog$joinTask$1", f = "GrabInvestPointDialog.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGrabInvestPointDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabInvestPointDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog$joinTask$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,160:1\n10#2,2:161\n10#2,2:163\n10#2,2:165\n*S KotlinDebug\n*F\n+ 1 GrabInvestPointDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestPointDialog$joinTask$1\n*L\n101#1:161,2\n112#1:163,2\n114#1:165,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $investPoint;
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $periodNo;
        final /* synthetic */ int $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, int i3, int i4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$investPoint = i;
            this.$periodNo = i2;
            this.$taskId = i3;
            this.$periodId = i4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabInvestPointDialog.this.new AnonymousClass1(this.$investPoint, this.$periodNo, this.$taskId, this.$periodId, continuation);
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
                GrabInvestPointDialog$joinTask$1$bean$1 grabInvestPointDialog$joinTask$1$bean$1 = new GrabInvestPointDialog$joinTask$1$bean$1(this.$taskId, this.$periodId, this.$investPoint, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, grabInvestPointDialog$joinTask$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            if (str != null) {
                p2691lIii.IL1Iii.ILil(BusKeyKt.REFRESH_GRAB_TASK, String.class).I1I("");
                GrabInvestInSuccessDialog.INSTANCE.open(GrabInvestPointDialog.this.getContext(), this.$investPoint, this.$periodNo);
                GrabInvestPointDialog.this.dismiss();
            } else {
                GrabInvestPointDialog.this.dismiss();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_invest_point_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        TextView textView;
        TextView textView2;
        ConstraintLayout constraintLayout;
        TextView textView3;
        super.onCreate();
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding = (DialogGrabInvestPointLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabInvestPointLayoutBinding;
        if (dialogGrabInvestPointLayoutBinding != null && (textView3 = dialogGrabInvestPointLayoutBinding.f10849lliiI1) != null) {
            textView3.setText(this.mDailyTaskBillionPointsInvestPointListResp.getBalanceGoldFormat());
        }
        BillionPointsDetail taskDetail = this.mDailyTaskBillionPointsInvestPointListResp.getTaskDetail();
        if (taskDetail != null) {
            DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding2 = this.binding;
            if (dialogGrabInvestPointLayoutBinding2 != null && (constraintLayout = dialogGrabInvestPointLayoutBinding2.f10848ill) != null) {
                constraintLayout.setVisibility(0);
            }
            DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding3 = this.binding;
            if (dialogGrabInvestPointLayoutBinding3 != null && (textView2 = dialogGrabInvestPointLayoutBinding3.f10847iI1iI) != null) {
                textView2.setText(this.context.getString(R$string.key112_fd, String.valueOf(taskDetail.getPlayletDuration())));
            }
        }
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding4 = this.binding;
        if (dialogGrabInvestPointLayoutBinding4 != null && (textView = dialogGrabInvestPointLayoutBinding4.f10844IIiI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.Lil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabInvestPointDialog.onCreate$lambda$2(this.f13601ill, view);
                }
            });
        }
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding5 = this.binding;
        if (dialogGrabInvestPointLayoutBinding5 != null && (recyclerView4 = dialogGrabInvestPointLayoutBinding5.f10846LlIl) != null) {
            RecyclerUtilsKt.setup(recyclerView4, new Function2() { // from class: com.novelah.widget.dialog.grabPoint.LlLI1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GrabInvestPointDialog.onCreate$lambda$6(this.f13602ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding6 = this.binding;
        if (dialogGrabInvestPointLayoutBinding6 != null && (recyclerView3 = dialogGrabInvestPointLayoutBinding6.f10846LlIl) != null) {
            recyclerView3.setLayoutManager(new NoScrollGridLayoutManager(this.context, 3));
        }
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding7 = this.binding;
        if (dialogGrabInvestPointLayoutBinding7 != null && (recyclerView2 = dialogGrabInvestPointLayoutBinding7.f10846LlIl) != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
        DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding8 = this.binding;
        if (dialogGrabInvestPointLayoutBinding8 == null || (recyclerView = dialogGrabInvestPointLayoutBinding8.f10846LlIl) == null) {
            return;
        }
        BillionPointsDetail taskDetail2 = this.mDailyTaskBillionPointsInvestPointListResp.getTaskDetail();
        RecyclerUtilsKt.setModels(recyclerView, taskDetail2 != null ? taskDetail2.getInvestPointList() : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabInvestPointDialog(@NotNull Activity context, @NotNull DailyTaskBillionPointsInvestPointListResp mDailyTaskBillionPointsInvestPointListResp) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mDailyTaskBillionPointsInvestPointListResp, "mDailyTaskBillionPointsInvestPointListResp");
        this.context = context;
        this.mDailyTaskBillionPointsInvestPointListResp = mDailyTaskBillionPointsInvestPointListResp;
        this.selIndex = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(GrabInvestPointDialog grabInvestPointDialog, View view) {
        BillionPointsDetail taskDetail;
        int i;
        DailyTaskBillionPointsInvestPointListResp dailyTaskBillionPointsInvestPointListResp = grabInvestPointDialog.mDailyTaskBillionPointsInvestPointListResp;
        if (dailyTaskBillionPointsInvestPointListResp == null || (taskDetail = dailyTaskBillionPointsInvestPointListResp.getTaskDetail()) == null || (i = grabInvestPointDialog.selIndex) < 0 || i >= taskDetail.getInvestPointList().size()) {
            return;
        }
        grabInvestPointDialog.joinTask(taskDetail.getTaskId(), taskDetail.getPeriodId(), taskDetail.getInvestPointList().get(grabInvestPointDialog.selIndex).intValue(), taskDetail.getPeriodNo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6(final GrabInvestPointDialog grabInvestPointDialog, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.widget.dialog.grabPoint.Ll丨1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Integer) obj).intValue();
                ((Integer) obj2).intValue();
                return Integer.valueOf(R$layout.item_grab_invest_points_list);
            }
        };
        boolean zIsInterface = Modifier.isInterface(Integer.class.getModifiers());
        Class cls = Integer.TYPE;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(cls), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(cls), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.widget.dialog.grabPoint.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GrabInvestPointDialog.onCreate$lambda$6$lambda$4(this.f13607ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_root, new Function2() { // from class: com.novelah.widget.dialog.grabPoint.IL丨丨l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return GrabInvestPointDialog.onCreate$lambda$6$lambda$5(this.f13597ill, setup, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$4(GrabInvestPointDialog grabInvestPointDialog, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        int iIntValue = ((Number) onBind.getModel()).intValue();
        TextView textView = (TextView) onBind.findView(R$id.tv_gold);
        LinearLayout linearLayout = (LinearLayout) onBind.findView(R$id.rl_root);
        ImageView imageView = (ImageView) onBind.findView(R$id.iv_grab_gold);
        textView.setText(String.valueOf(iIntValue));
        if (grabInvestPointDialog.selIndex == onBind.getModelPosition()) {
            linearLayout.setBackground(onBind.getContext().getDrawable(R$drawable.bg_invest_point_item_gold));
            imageView.setVisibility(0);
        } else {
            linearLayout.setBackground(onBind.getContext().getDrawable(2131231308));
            imageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5(GrabInvestPointDialog grabInvestPointDialog, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        ((Number) onClick.getModel()).intValue();
        grabInvestPointDialog.selIndex = onClick.getModelPosition();
        bindingAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    @Nullable
    public final DialogGrabInvestPointLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @NotNull
    public final DailyTaskBillionPointsInvestPointListResp getMDailyTaskBillionPointsInvestPointListResp() {
        return this.mDailyTaskBillionPointsInvestPointListResp;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    public final int getSelIndex() {
        return this.selIndex;
    }

    public final void setBinding(@Nullable DialogGrabInvestPointLayoutBinding dialogGrabInvestPointLayoutBinding) {
        this.binding = dialogGrabInvestPointLayoutBinding;
    }

    public final void setSelIndex(int i) {
        this.selIndex = i;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    private final void joinTask(int taskId, int periodId, int investPoint, int periodNo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(investPoint, periodNo, taskId, periodId, null), 3, null);
    }
}
