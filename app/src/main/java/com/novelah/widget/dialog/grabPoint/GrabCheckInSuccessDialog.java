package com.novelah.widget.dialog.grabPoint;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.DailyTaskBillionPointsClockInResp;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabCheckInSuccessLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabCheckInSuccessDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "clockInResp", "Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;)V", "getContext", "()Landroid/app/Activity;", "getClockInResp", "()Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "binding", "Lcom/novelah/storyon/databinding/DialogGrabCheckInSuccessLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabCheckInSuccessLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabCheckInSuccessLayoutBinding;)V", "onCreate", "", "getMaxWidth", "", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabCheckInSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabCheckInSuccessLayoutBinding binding;

    @NotNull
    private final DailyTaskBillionPointsClockInResp clockInResp;

    @NotNull
    private final Activity context;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabCheckInSuccessDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "clockInResp", "Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull DailyTaskBillionPointsClockInResp clockInResp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(clockInResp, "clockInResp");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabCheckInSuccessDialog(context, clockInResp)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_check_in_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        String string;
        TextView textView3;
        Activity activity;
        int i;
        super.onCreate();
        DialogGrabCheckInSuccessLayoutBinding dialogGrabCheckInSuccessLayoutBinding = (DialogGrabCheckInSuccessLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabCheckInSuccessLayoutBinding;
        if (dialogGrabCheckInSuccessLayoutBinding != null && (textView3 = dialogGrabCheckInSuccessLayoutBinding.f10815IIiI) != null) {
            if (this.clockInResp.getTomorrowEnd() == 1) {
                activity = this.context;
                i = R$string.key99_fd;
            } else {
                activity = this.context;
                i = R$string.key62_fd;
            }
            textView3.setText(activity.getString(i));
        }
        DialogGrabCheckInSuccessLayoutBinding dialogGrabCheckInSuccessLayoutBinding2 = this.binding;
        if (dialogGrabCheckInSuccessLayoutBinding2 != null && (textView2 = dialogGrabCheckInSuccessLayoutBinding2.f10817LlIl) != null) {
            if (this.clockInResp.getTomorrowEnd() == 1) {
                string = this.context.getString(R$string.key100_fd, String.valueOf(this.clockInResp.getPeriodNo()));
            } else {
                string = this.context.getString(R$string.key100_fd, String.valueOf(this.clockInResp.getPeriodNo())) + " " + this.clockInResp.getClockInCount() + "/" + this.clockInResp.getClockDays();
            }
            textView2.setText(string);
        }
        DialogGrabCheckInSuccessLayoutBinding dialogGrabCheckInSuccessLayoutBinding3 = this.binding;
        if (dialogGrabCheckInSuccessLayoutBinding3 != null && (textView = dialogGrabCheckInSuccessLayoutBinding3.f10816L11) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.I丨L
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13599ill.dismiss();
                }
            });
        }
        DialogGrabCheckInSuccessLayoutBinding dialogGrabCheckInSuccessLayoutBinding4 = this.binding;
        if (dialogGrabCheckInSuccessLayoutBinding4 == null || (imageView = dialogGrabCheckInSuccessLayoutBinding4.f10818ill) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13610ill.dismiss();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabCheckInSuccessDialog(@NotNull Activity context, @NotNull DailyTaskBillionPointsClockInResp clockInResp) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clockInResp, "clockInResp");
        this.context = context;
        this.clockInResp = clockInResp;
    }

    @Nullable
    public final DialogGrabCheckInSuccessLayoutBinding getBinding() {
        return this.binding;
    }

    @NotNull
    public final DailyTaskBillionPointsClockInResp getClockInResp() {
        return this.clockInResp;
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

    public final void setBinding(@Nullable DialogGrabCheckInSuccessLayoutBinding dialogGrabCheckInSuccessLayoutBinding) {
        this.binding = dialogGrabCheckInSuccessLayoutBinding;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }
}
