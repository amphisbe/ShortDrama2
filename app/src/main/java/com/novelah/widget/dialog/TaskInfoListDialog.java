package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.drake.brv.BindingAdapter;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.utils.AppUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.TaskInfo;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.lliiI1;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0014J \u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0014J\n\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020$H\u0014J\u0010\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/novelah/widget/dialog/TaskInfoListDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "response", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/GetUserFirstTaskInfoResp;)V", "getContext", "()Landroid/app/Activity;", "getResponse", "()Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "srv_task_list", "Landroidx/recyclerview/widget/RecyclerView;", "getSrv_task_list", "()Landroidx/recyclerview/widget/RecyclerView;", "setSrv_task_list", "(Landroidx/recyclerview/widget/RecyclerView;)V", "iv_close_task_dialog", "Landroid/widget/ImageView;", "getIv_close_task_dialog", "()Landroid/widget/ImageView;", "setIv_close_task_dialog", "(Landroid/widget/ImageView;)V", "tv_task_gold", "Landroid/widget/TextView;", "getTv_task_gold", "()Landroid/widget/TextView;", "setTv_task_gold", "(Landroid/widget/TextView;)V", "onCreate", "", "onShow", "moveToPosition", "mRecyclerView", "n", "", AppLovinMediationProvider.MAX, "getMaxWidth", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "change", "", "endTime", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskInfoListDialog extends CenterPopupView {
    private final Activity context;
    private ImageView iv_close_task_dialog;
    private final GetUserFirstTaskInfoResp response;
    private RecyclerView srv_task_list;
    private TextView tv_task_gold;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int onCreate$lambda$10$lambda$0(TaskInfo addType, int i) {
        Intrinsics.checkNotNullParameter(addType, "$this$addType");
        return R$layout.item_task_info_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, android.view.View] */
    public static final Unit onCreate$lambda$10$lambda$7(final TaskInfoListDialog taskInfoListDialog, final BindingAdapter.BindingViewHolder onBind) {
        String taskState;
        String taskIntro;
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        if (onBind.itemView.getTag() != null && (onBind.itemView.getTag() instanceof lliiI1)) {
            Object tag = onBind.itemView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.novelah.util.TaskTimeCount");
            ((lliiI1) tag).cancel();
            onBind.itemView.setTag(null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? model = onBind.getModel();
        objectRef.element = model;
        String taskTitle = ((TaskInfo) model).getTaskTitle();
        if (taskTitle == null || taskTitle.length() == 0) {
            ((TextView) onBind.findView(R$id.tv_task_info_title)).setText("");
        } else {
            ((TextView) onBind.findView(R$id.tv_task_info_title)).setText(((TaskInfo) objectRef.element).getTaskTitle());
        }
        onBind.findView(R$id.tv_task_info_intro).setVisibility(8);
        ((TextView) onBind.findView(R$id.tv_task_info_intro)).setText("");
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = onBind.findView(R$id.tv_task_info_right);
        TaskInfo taskInfo = (TaskInfo) objectRef.element;
        if (taskInfo != null && (taskState = taskInfo.getTaskState()) != null) {
            if (taskState.length() <= 0) {
                taskState = null;
            }
            if (taskState != null) {
                switch (taskState.hashCode()) {
                    case 49:
                        if (taskState.equals("1")) {
                            ((TextView) objectRef2.element).setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231245));
                            ((TextView) objectRef2.element).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100057));
                            ((TextView) objectRef2.element).setText(R$string.expired);
                        }
                        break;
                    case 50:
                        if (taskState.equals("2")) {
                            ((TextView) objectRef2.element).setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231246));
                            ((TextView) objectRef2.element).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100057));
                            ((TextView) objectRef2.element).setText(R$string.done);
                        }
                        break;
                    case 51:
                        if (taskState.equals("3")) {
                            ((TextView) objectRef2.element).setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231248));
                            ((TextView) objectRef2.element).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100057));
                            ((TextView) objectRef2.element).setText(R$string.start);
                            TaskInfo taskInfo2 = (TaskInfo) objectRef.element;
                            if (taskInfo2 != null && taskInfo2.getTaskIntro() != null) {
                                onBind.findView(R$id.tv_task_info_intro).setVisibility(8);
                                ((TextView) onBind.findView(R$id.tv_task_info_intro)).setText("");
                            }
                            TaskInfo taskInfo3 = (TaskInfo) objectRef.element;
                            if (taskInfo3 != null && (taskIntro = taskInfo3.getTaskIntro()) != null) {
                                String str = taskIntro.length() > 0 ? taskIntro : null;
                                if (str != null) {
                                    onBind.findView(R$id.tv_task_info_intro).setVisibility(0);
                                    ((TextView) onBind.findView(R$id.tv_task_info_intro)).setText(Html.fromHtml(str));
                                }
                            }
                        }
                        break;
                    case 52:
                        if (taskState.equals("4")) {
                            ((TextView) objectRef2.element).setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231247));
                            ((TextView) objectRef2.element).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100057));
                            long remainSecond = ((long) (((TaskInfo) objectRef.element).getRemainSecond() * 1000)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                            if (onBind.itemView.getTag() == null) {
                                lliiI1 lliii1 = new lliiI1(remainSecond, 1000L, new lliiI1.IL1Iii() { // from class: com.novelah.widget.dialog.TaskInfoListDialog$onCreate$1$2$3$myTimeCount$1
                                    @Override // com.novelah.util.lliiI1.IL1Iii
                                    public void everySecond(long millisUntilFinished, lliiI1 taskTimeCount) {
                                        if (!this.this$0.isDismiss() || taskTimeCount == null) {
                                            objectRef2.element.setText(this.this$0.change(millisUntilFinished));
                                        } else {
                                            taskTimeCount.cancel();
                                        }
                                    }

                                    @Override // com.novelah.util.lliiI1.IL1Iii
                                    public void finish() {
                                        if (this.this$0.isShow()) {
                                            objectRef2.element.setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231248));
                                            objectRef2.element.setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100057));
                                            objectRef2.element.setText(R$string.start);
                                            objectRef.element.setTaskState("3");
                                        }
                                    }
                                });
                                lliii1.start();
                                onBind.itemView.setTag(lliii1);
                            }
                        }
                        break;
                    case 53:
                        if (taskState.equals("5")) {
                            ((TextView) objectRef2.element).setBackground(ContextCompat.getDrawable(onBind.getContext(), 2131231244));
                            ((TextView) objectRef2.element).setTextColor(ContextCompat.getColor(onBind.getContext(), 2131100053));
                            ((TextView) objectRef2.element).setText("+" + ((TaskInfo) objectRef.element).getRewardGold());
                        }
                        break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_guide_task_info_list_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskInfoListDialog(Activity context, GetUserFirstTaskInfoResp response) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        this.context = context;
        this.response = response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$10(final TaskInfoListDialog taskInfoListDialog, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        Function2 function2 = new Function2() { // from class: com.novelah.widget.dialog.丨IlL1ll1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(TaskInfoListDialog.onCreate$lambda$10$lambda$0((TaskInfo) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(TaskInfo.class.getModifiers())) {
            setup.getInterfacePool().put(Reflection.typeOf(TaskInfo.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        } else {
            setup.getTypePool().put(Reflection.typeOf(TaskInfo.class), (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
        }
        setup.onBind(new Function1() { // from class: com.novelah.widget.dialog.丨IiIi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskInfoListDialog.onCreate$lambda$10$lambda$7(this.f13669ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.tv_task_info_right, new Function2() { // from class: com.novelah.widget.dialog.LIIl丨丨L
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TaskInfoListDialog.onCreate$lambda$10$lambda$9(this.f13495ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit onCreate$lambda$10$lambda$9(com.novelah.widget.dialog.TaskInfoListDialog r5, com.drake.brv.BindingAdapter.BindingViewHolder r6, int r7) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.dialog.TaskInfoListDialog.onCreate$lambda$10$lambda$9(com.novelah.widget.dialog.TaskInfoListDialog, com.drake.brv.BindingAdapter$BindingViewHolder, int):kotlin.Unit");
    }

    public final String change(long endTime) {
        int i;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        int i2 = (int) (endTime / ((long) 1000));
        int i3 = i2 % b.l2;
        int i4 = 0;
        if (i2 > 3600) {
            int i5 = i2 / b.l2;
            if (i3 == 0) {
                i3 = 0;
                i = 0;
            } else if (i3 > 60) {
                i = i3 / 60;
                i3 %= 60;
                if (i3 == 0) {
                    i3 = 0;
                }
            } else {
                i = 0;
            }
            i4 = i5;
        } else {
            int i6 = i2 / 60;
            int i7 = i2 % 60;
            i = i6;
            i3 = i7 != 0 ? i7 : 0;
        }
        if (i4 < 10) {
            objValueOf = "0" + i4;
        } else {
            objValueOf = Integer.valueOf(i4);
        }
        if (i < 10) {
            objValueOf2 = "0" + i;
        } else {
            objValueOf2 = Integer.valueOf(i);
        }
        if (i3 < 10) {
            objValueOf3 = "0" + i3;
        } else {
            objValueOf3 = Integer.valueOf(i3);
        }
        return objValueOf + ":" + objValueOf2 + ":" + objValueOf3;
    }

    @Override // android.view.View
    public final Activity getContext() {
        return this.context;
    }

    public final ImageView getIv_close_task_dialog() {
        return this.iv_close_task_dialog;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(this.context) * 0.9f);
    }

    public final GetUserFirstTaskInfoResp getResponse() {
        return this.response;
    }

    public final RecyclerView getSrv_task_list() {
        return this.srv_task_list;
    }

    public final TextView getTv_task_gold() {
        return this.tv_task_gold;
    }

    public final void setIv_close_task_dialog(ImageView imageView) {
        this.iv_close_task_dialog = imageView;
    }

    public final void setSrv_task_list(RecyclerView recyclerView) {
        this.srv_task_list = recyclerView;
    }

    public final void setTv_task_gold(TextView textView) {
        this.tv_task_gold = textView;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.context;
        if (activity == null || activity.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    private final void moveToPosition(RecyclerView mRecyclerView, int n, int max) {
        RecyclerView.LayoutManager layoutManager = mRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (n > iFindLastVisibleItemPosition) {
            if (max < iFindLastVisibleItemPosition * 2) {
                mRecyclerView.scrollToPosition(max);
            } else {
                mRecyclerView.scrollToPosition(n);
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        RecyclerView recyclerViewLinear$default;
        super.onCreate();
        this.srv_task_list = (RecyclerView) findViewById(R$id.srv_task_list);
        this.iv_close_task_dialog = (ImageView) findViewById(R$id.iv_close_task_dialog);
        this.tv_task_gold = (TextView) findViewById(R$id.tv_task_gold);
        RecyclerView recyclerView = this.srv_task_list;
        if (recyclerView != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.widget.dialog.Il丨iLL1i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TaskInfoListDialog.onCreate$lambda$10(this.f13456ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        ImageView imageView = this.iv_close_task_dialog;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13671ill.dismiss();
                }
            });
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        if (this.response.getTaskInfo() != null && !this.response.getTaskInfo().isEmpty()) {
            RecyclerView recyclerView = this.srv_task_list;
            if (recyclerView != null) {
                RecyclerUtilsKt.setModels(recyclerView, this.response.getTaskInfo());
            }
            int size = this.response.getTaskInfo().size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (Intrinsics.areEqual("3", this.response.getTaskInfo().get(i).getTaskState())) {
                    RecyclerView recyclerView2 = this.srv_task_list;
                    if (recyclerView2 != null) {
                        moveToPosition(recyclerView2, i, this.response.getTaskInfo().size() - 1);
                    }
                } else {
                    i++;
                }
            }
            if (!TextUtils.isEmpty(this.response.getAmountUnit()) && !TextUtils.isEmpty(this.response.getRewardTotalGold()) && !TextUtils.isEmpty(this.response.getAmountUnit())) {
                String str = this.response.getRewardTotalGold() + AppUtils.INSTANCE.getString(this.context, R$string.point) + m.ae + this.response.getTotalAmount() + this.response.getAmountUnit();
                TextView textView = this.tv_task_gold;
                if (textView != null) {
                    textView.setText(str);
                }
            }
        }
    }
}
