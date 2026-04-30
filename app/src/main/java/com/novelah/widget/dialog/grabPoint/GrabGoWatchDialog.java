package com.novelah.widget.dialog.grabPoint;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.BillionPointsDetail;
import com.novelah.net.response.BillionPointsUserDetail;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabGoWatchLayoutBinding;
import com.smartdigimkt.o1.b;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001e\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabGoWatchDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroid/app/Activity;", AdminPermission.CONTEXT, "Lcom/novelah/net/response/BillionPointsDetail;", "taskDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "userTaskDetail", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/BillionPointsDetail;Lcom/novelah/net/response/BillionPointsUserDetail;)V", "", "countDownTime", "", "startCountDown", "(J)V", "seconds", "", "formatTime", "(J)Ljava/lang/String;", "onCreate", "()V", "onDismiss", "stopCountDown", "", "getMaxWidth", "()I", "getMaxHeight", "Lcom/lxj/xpopup/core/BasePopupView;", "show", "()Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Landroid/app/Activity;", "getContext", "()Landroid/app/Activity;", "Lcom/novelah/net/response/BillionPointsDetail;", "getTaskDetail", "()Lcom/novelah/net/response/BillionPointsDetail;", "Lcom/novelah/net/response/BillionPointsUserDetail;", "getUserTaskDetail", "()Lcom/novelah/net/response/BillionPointsUserDetail;", "Lcom/novelah/storyon/databinding/DialogGrabGoWatchLayoutBinding;", "binding", "Lcom/novelah/storyon/databinding/DialogGrabGoWatchLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabGoWatchLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabGoWatchLayoutBinding;)V", "Lcom/novelah/util/LlLI1;", "countDownTimer", "Lcom/novelah/util/LlLI1;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabGoWatchDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabGoWatchDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabGoWatchDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,188:1\n10#2,2:189\n10#2,2:191\n*S KotlinDebug\n*F\n+ 1 GrabGoWatchDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabGoWatchDialog\n*L\n51#1:189,2\n72#1:191,2\n*E\n"})
public final class GrabGoWatchDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabGoWatchLayoutBinding binding;

    @NotNull
    private final Activity context;

    @Nullable
    private com.novelah.util.LlLI1 countDownTimer;

    @NotNull
    private final BillionPointsDetail taskDetail;

    @NotNull
    private final BillionPointsUserDetail userTaskDetail;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabGoWatchDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "taskDetail", "Lcom/novelah/net/response/BillionPointsDetail;", "userTaskDetail", "Lcom/novelah/net/response/BillionPointsUserDetail;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull BillionPointsDetail taskDetail, @NotNull BillionPointsUserDetail userTaskDetail) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
            Intrinsics.checkNotNullParameter(userTaskDetail, "userTaskDetail");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabGoWatchDialog(context, taskDetail, userTaskDetail)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_go_watch_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        ImageView imageView;
        super.onCreate();
        DialogGrabGoWatchLayoutBinding dialogGrabGoWatchLayoutBinding = (DialogGrabGoWatchLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabGoWatchLayoutBinding;
        if (dialogGrabGoWatchLayoutBinding != null) {
            int taskStatus = this.userTaskDetail.getTaskStatus();
            if (taskStatus == 2) {
                dialogGrabGoWatchLayoutBinding.f28433LLL.setText(this.context.getString(R$string.key72_fd, String.valueOf(this.taskDetail.getPlayletDuration())));
                dialogGrabGoWatchLayoutBinding.f10828lliiI1.setText(this.context.getString(R$string.key73_fd));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setBackground(this.context.getDrawable(R$drawable.bg_grab_watch_btn_red));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setTextColor(this.context.getColor(2131100058));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setText(this.context.getString(R$string.key131_fd));
                dialogGrabGoWatchLayoutBinding.f10825L11.setVisibility(0);
                startCountDown(this.taskDetail.getCountDownTime());
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.iI丨LLL1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GrabGoWatchDialog.onCreate$lambda$2$lambda$0(this.f13606ill, view);
                    }
                });
            } else if (taskStatus == 4) {
                dialogGrabGoWatchLayoutBinding.f28433LLL.setText(this.context.getString(R$string.key132_fd, " " + this.userTaskDetail.getWatchedVideoCount() + "/" + this.taskDetail.getRequiredVideoCount()));
                dialogGrabGoWatchLayoutBinding.f10828lliiI1.setText(this.context.getString(R$string.key135_fd));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setBackground(this.context.getDrawable(R$drawable.bg_grab_watch_btn_red));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setTextColor(this.context.getColor(2131100058));
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setText(this.context.getString(R$string.key121_fd));
                dialogGrabGoWatchLayoutBinding.f10825L11.setVisibility(0);
                startCountDown(this.taskDetail.getCountDownTime());
                dialogGrabGoWatchLayoutBinding.f10826LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.I丨iL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GrabGoWatchDialog.onCreate$lambda$2$lambda$1(this.f13600ill, view);
                    }
                });
                if (this.taskDetail.getRemainClockDays() == 0) {
                    dialogGrabGoWatchLayoutBinding.f10828lliiI1.setText(this.context.getString(R$string.key136_fd));
                }
            }
        }
        DialogGrabGoWatchLayoutBinding dialogGrabGoWatchLayoutBinding2 = this.binding;
        if (dialogGrabGoWatchLayoutBinding2 == null || (imageView = dialogGrabGoWatchLayoutBinding2.f10829) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13603ill.dismiss();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabGoWatchDialog(@NotNull Activity context, @NotNull BillionPointsDetail taskDetail, @NotNull BillionPointsUserDetail userTaskDetail) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskDetail, "taskDetail");
        Intrinsics.checkNotNullParameter(userTaskDetail, "userTaskDetail");
        this.context = context;
        this.taskDetail = taskDetail;
        this.userTaskDetail = userTaskDetail;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatTime(long seconds) {
        long j = b.l2;
        long j2 = seconds / j;
        long j3 = 60;
        long j4 = (seconds % j) / j3;
        long j5 = seconds % j3;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j5)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$0(GrabGoWatchDialog grabGoWatchDialog, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(0);
        grabGoWatchDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1(GrabGoWatchDialog grabGoWatchDialog, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_THREE_STEP_GO, Integer.class).I1I(2);
        grabGoWatchDialog.dismiss();
    }

    private final void startCountDown(long countDownTime) {
        com.novelah.util.LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        this.countDownTimer = new com.novelah.util.LlLI1(countDownTime) { // from class: com.novelah.widget.dialog.grabPoint.GrabGoWatchDialog.startCountDown.1
            @Override // com.novelah.util.LlLI1
            public void onFinish() {
                this.dismiss();
            }

            @Override // com.novelah.util.LlLI1
            public void onTick(long millisUntilFinished) {
                TextView textView;
                long j = millisUntilFinished / ((long) 1000);
                DialogGrabGoWatchLayoutBinding binding = this.getBinding();
                if (binding == null || (textView = binding.f10825L11) == null) {
                    return;
                }
                textView.setText(this.formatTime(j));
            }
        }.start();
    }

    @Nullable
    public final DialogGrabGoWatchLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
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
    public final BillionPointsUserDetail getUserTaskDetail() {
        return this.userTaskDetail;
    }

    public final void setBinding(@Nullable DialogGrabGoWatchLayoutBinding dialogGrabGoWatchLayoutBinding) {
        this.binding = dialogGrabGoWatchLayoutBinding;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public final void stopCountDown() {
        com.novelah.util.LlLI1 llLI1 = this.countDownTimer;
        if (llLI1 != null) {
            llLI1.cancel();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        stopCountDown();
    }
}
