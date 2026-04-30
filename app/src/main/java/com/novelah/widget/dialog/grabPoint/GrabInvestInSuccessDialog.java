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
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogGrabInvestInSuccessLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0005H\u0014J\b\u0010\u0017\u001a\u00020\u0005H\u0014J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabInvestInSuccessDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "investPoint", "", "periodNo", "<init>", "(Landroid/app/Activity;II)V", "getContext", "()Landroid/app/Activity;", "getInvestPoint", "()I", "getPeriodNo", "binding", "Lcom/novelah/storyon/databinding/DialogGrabInvestInSuccessLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabInvestInSuccessLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabInvestInSuccessLayoutBinding;)V", "onCreate", "", "getMaxWidth", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabInvestInSuccessDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabInvestInSuccessDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestInSuccessDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,104:1\n10#2,2:105\n*S KotlinDebug\n*F\n+ 1 GrabInvestInSuccessDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabInvestInSuccessDialog\n*L\n33#1:105,2\n*E\n"})
public final class GrabInvestInSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabInvestInSuccessLayoutBinding binding;

    @NotNull
    private final Activity context;
    private final int investPoint;
    private final int periodNo;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabInvestInSuccessDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "investPoint", "", "periodNo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, int investPoint, int periodNo) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabInvestInSuccessDialog(context, investPoint, periodNo)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_invest_in_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabInvestInSuccessDialog(@NotNull Activity context, int i, int i2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.investPoint = i;
        this.periodNo = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(GrabInvestInSuccessDialog grabInvestInSuccessDialog, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.GRAB_CALENDAR, Integer.class).I1I(0);
        grabInvestInSuccessDialog.dismiss();
    }

    @Nullable
    public final DialogGrabInvestInSuccessLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    public final int getInvestPoint() {
        return this.investPoint;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    public final int getPeriodNo() {
        return this.periodNo;
    }

    public final void setBinding(@Nullable DialogGrabInvestInSuccessLayoutBinding dialogGrabInvestInSuccessLayoutBinding) {
        this.binding = dialogGrabInvestInSuccessLayoutBinding;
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
    public void onCreate() {
        ImageView imageView;
        TextView textView;
        TextView textView2;
        TextView textView3;
        super.onCreate();
        DialogGrabInvestInSuccessLayoutBinding dialogGrabInvestInSuccessLayoutBinding = (DialogGrabInvestInSuccessLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabInvestInSuccessLayoutBinding;
        if (dialogGrabInvestInSuccessLayoutBinding != null && (textView3 = dialogGrabInvestInSuccessLayoutBinding.f10834IIiI) != null) {
            textView3.setText(String.valueOf(this.investPoint));
        }
        DialogGrabInvestInSuccessLayoutBinding dialogGrabInvestInSuccessLayoutBinding2 = this.binding;
        if (dialogGrabInvestInSuccessLayoutBinding2 != null && (textView2 = dialogGrabInvestInSuccessLayoutBinding2.f10838lliiI1) != null) {
            textView2.setText(this.context.getString(R$string.key93_fd, String.valueOf(this.periodNo)));
        }
        DialogGrabInvestInSuccessLayoutBinding dialogGrabInvestInSuccessLayoutBinding3 = this.binding;
        if (dialogGrabInvestInSuccessLayoutBinding3 != null && (textView = dialogGrabInvestInSuccessLayoutBinding3.f10836LlIl) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrabInvestInSuccessDialog.onCreate$lambda$0(this.f13611ill, view);
                }
            });
        }
        DialogGrabInvestInSuccessLayoutBinding dialogGrabInvestInSuccessLayoutBinding4 = this.binding;
        if (dialogGrabInvestInSuccessLayoutBinding4 != null && (imageView = dialogGrabInvestInSuccessLayoutBinding4.f10839) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13595ill.dismiss();
                }
            });
        }
    }
}
