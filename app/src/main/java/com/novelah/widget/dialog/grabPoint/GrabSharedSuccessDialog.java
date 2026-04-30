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
import com.novelah.net.response.BillionPointsDialogDetail;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabSharedSuccessLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0016H\u0014J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabSharedSuccessDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "dialogDetail", "Lcom/novelah/net/response/BillionPointsDialogDetail;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/BillionPointsDialogDetail;)V", "getContext", "()Landroid/app/Activity;", "getDialogDetail", "()Lcom/novelah/net/response/BillionPointsDialogDetail;", "binding", "Lcom/novelah/storyon/databinding/DialogGrabSharedSuccessLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabSharedSuccessLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabSharedSuccessLayoutBinding;)V", "onCreate", "", "onDismiss", "getMaxWidth", "", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabSharedSuccessDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabSharedSuccessDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabSharedSuccessDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,115:1\n10#2,2:116\n*S KotlinDebug\n*F\n+ 1 GrabSharedSuccessDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabSharedSuccessDialog\n*L\n51#1:116,2\n*E\n"})
public final class GrabSharedSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabSharedSuccessLayoutBinding binding;

    @NotNull
    private final Activity context;

    @NotNull
    private final BillionPointsDialogDetail dialogDetail;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabSharedSuccessDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "dialogDetail", "Lcom/novelah/net/response/BillionPointsDialogDetail;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull BillionPointsDialogDetail dialogDetail) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dialogDetail, "dialogDetail");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabSharedSuccessDialog(context, dialogDetail)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_shared_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        ImageView imageView;
        TextView textView;
        super.onCreate();
        DialogGrabSharedSuccessLayoutBinding dialogGrabSharedSuccessLayoutBinding = (DialogGrabSharedSuccessLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabSharedSuccessLayoutBinding;
        if (dialogGrabSharedSuccessLayoutBinding != null) {
            dialogGrabSharedSuccessLayoutBinding.f28438LLL.setText(this.context.getString(R$string.key58_fd, String.valueOf(this.dialogDetail.getPeriodNo())));
            dialogGrabSharedSuccessLayoutBinding.f10876lliiI1.setText(this.dialogDetail.getReceivePointFormat());
            dialogGrabSharedSuccessLayoutBinding.f10873LlIl.setText(this.context.getString(R$string.key98_fd, this.dialogDetail.getInvestPointFormat()));
        }
        DialogGrabSharedSuccessLayoutBinding dialogGrabSharedSuccessLayoutBinding2 = this.binding;
        if (dialogGrabSharedSuccessLayoutBinding2 != null && (textView = dialogGrabSharedSuccessLayoutBinding2.f10871IIiI) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.I11li1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13592ill.dismiss();
                }
            });
        }
        DialogGrabSharedSuccessLayoutBinding dialogGrabSharedSuccessLayoutBinding3 = this.binding;
        if (dialogGrabSharedSuccessLayoutBinding3 == null || (imageView = dialogGrabSharedSuccessLayoutBinding3.f10877) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13612ill.dismiss();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabSharedSuccessDialog(@NotNull Activity context, @NotNull BillionPointsDialogDetail dialogDetail) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogDetail, "dialogDetail");
        this.context = context;
        this.dialogDetail = dialogDetail;
    }

    @Nullable
    public final DialogGrabSharedSuccessLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @NotNull
    public final BillionPointsDialogDetail getDialogDetail() {
        return this.dialogDetail;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    public final void setBinding(@Nullable DialogGrabSharedSuccessLayoutBinding dialogGrabSharedSuccessLayoutBinding) {
        this.binding = dialogGrabSharedSuccessLayoutBinding;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    @Nullable
    public BasePopupView show() {
        if (this.context.isDestroyed() || this.context.isFinishing()) {
            return null;
        }
        return super.show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_NEXT_ROUND, String.class).I1I("");
    }
}
