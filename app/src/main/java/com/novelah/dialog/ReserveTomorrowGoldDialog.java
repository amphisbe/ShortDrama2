package com.novelah.dialog;

import LlIILI.IL1Iii;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.page.reserveTomorrow.ReserveTomorrowActivity;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogReserveTomorrowGoldLayoutBinding;
import com.novelah.util.llL1ii;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005R\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\b\u0010\u0016\u001a\u00020\u0014H\u0014J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0014R\u001e\u0010\u0004\u001a\u00060\u0005R\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/novelah/dialog/ReserveTomorrowGoldDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "bean", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse$DailyTaskItem;", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse;", "<init>", "(Landroid/content/Context;Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse$DailyTaskItem;)V", "getBean", "()Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse$DailyTaskItem;", "setBean", "(Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse$DailyTaskItem;)V", "binding", "Lcom/novelah/storyon/databinding/DialogReserveTomorrowGoldLayoutBinding;", "onCreate", "", "onDestroy", "onDetachedFromWindow", "getMaxWidth", "", "getMaxHeight", "getImplLayoutId", "dismiss", "onShow", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReserveTomorrowGoldDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private QueryUserMyDailyTaskWapResponse.DailyTaskItem bean;
    private DialogReserveTomorrowGoldLayoutBinding binding;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tR\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/novelah/dialog/ReserveTomorrowGoldDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse$DailyTaskItem;", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Context context, @NotNull QueryUserMyDailyTaskWapResponse.DailyTaskItem item) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(item, "item");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).iIlLiL(Color.parseColor("#D9000000")).m2546il(true);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).ILil(new ReserveTomorrowGoldDialog(context, item)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_reserve_tomorrow_gold_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReserveTomorrowGoldDialog(@NotNull Context context, @NotNull QueryUserMyDailyTaskWapResponse.DailyTaskItem bean) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.bean = bean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3$lambda$2(ReserveTomorrowGoldDialog reserveTomorrowGoldDialog, View view) {
        ReserveTomorrowActivity.Companion companion = ReserveTomorrowActivity.INSTANCE;
        Context context = reserveTomorrowGoldDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.open(context);
        reserveTomorrowGoldDialog.dismiss();
    }

    @NotNull
    public final QueryUserMyDailyTaskWapResponse.DailyTaskItem getBean() {
        return this.bean;
    }

    public final void setBean(@NotNull QueryUserMyDailyTaskWapResponse.DailyTaskItem dailyTaskItem) {
        Intrinsics.checkNotNullParameter(dailyTaskItem, "<set-?>");
        this.bean = dailyTaskItem;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        MMKVUtils.INSTANCE.putString(SpKeyConstantKt.SHOW_RESERVE_TOMORROW_DIALOG, llL1ii.ILil());
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBindingBind = DialogReserveTomorrowGoldLayoutBinding.bind(getPopupContentView());
        this.binding = dialogReserveTomorrowGoldLayoutBindingBind;
        if (dialogReserveTomorrowGoldLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding = this.binding;
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding2 = null;
        if (dialogReserveTomorrowGoldLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogReserveTomorrowGoldLayoutBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dialogReserveTomorrowGoldLayoutBinding.f11131LlIl, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(3000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
        if (Intrinsics.areEqual(AppUtils.INSTANCE.getAppLanguage(), MainConstant.ar_AR)) {
            DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding3 = this.binding;
            if (dialogReserveTomorrowGoldLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogReserveTomorrowGoldLayoutBinding3 = null;
            }
            dialogReserveTomorrowGoldLayoutBinding3.f11134lliiI1.setScaleX(-1.0f);
        }
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding4 = this.binding;
        if (dialogReserveTomorrowGoldLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogReserveTomorrowGoldLayoutBinding4 = null;
        }
        dialogReserveTomorrowGoldLayoutBinding4.f11129IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8496ill.dismiss();
            }
        });
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding5 = this.binding;
        if (dialogReserveTomorrowGoldLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogReserveTomorrowGoldLayoutBinding5 = null;
        }
        dialogReserveTomorrowGoldLayoutBinding5.f11132iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveTomorrowGoldDialog.onCreate$lambda$3$lambda$2(this.f8500ill, view);
            }
        });
        DialogReserveTomorrowGoldLayoutBinding dialogReserveTomorrowGoldLayoutBinding6 = this.binding;
        if (dialogReserveTomorrowGoldLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogReserveTomorrowGoldLayoutBinding2 = dialogReserveTomorrowGoldLayoutBinding6;
        }
        dialogReserveTomorrowGoldLayoutBinding2.f28480LLL.setText(this.bean.gold);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
