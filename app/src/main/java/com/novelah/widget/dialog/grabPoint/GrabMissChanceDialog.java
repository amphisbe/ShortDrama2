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
import com.novelah.storyon.databinding.DialogGrabMissChanceLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001d\u001a\u00020\u0005H\u0014J\b\u0010\u001e\u001a\u00020\u0005H\u0014J\n\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0005H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabMissChanceDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "periodNo", "", "investPointFormat", "", "<init>", "(Landroid/app/Activity;ILjava/lang/String;)V", "getContext", "()Landroid/app/Activity;", "getPeriodNo", "()I", "setPeriodNo", "(I)V", "getInvestPointFormat", "()Ljava/lang/String;", "setInvestPointFormat", "(Ljava/lang/String;)V", "binding", "Lcom/novelah/storyon/databinding/DialogGrabMissChanceLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/DialogGrabMissChanceLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/DialogGrabMissChanceLayoutBinding;)V", "onCreate", "", "onDismiss", "getMaxWidth", "getMaxHeight", "show", "Lcom/lxj/xpopup/core/BasePopupView;", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrabMissChanceDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabMissChanceDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabMissChanceDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,111:1\n10#2,2:112\n*S KotlinDebug\n*F\n+ 1 GrabMissChanceDialog.kt\ncom/novelah/widget/dialog/grabPoint/GrabMissChanceDialog\n*L\n45#1:112,2\n*E\n"})
public final class GrabMissChanceDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DialogGrabMissChanceLayoutBinding binding;

    @NotNull
    private final Activity context;

    @NotNull
    private String investPointFormat;
    private int periodNo;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/widget/dialog/grabPoint/GrabMissChanceDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "periodNo", "", "investPointFormat", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, int periodNo, @NotNull String investPointFormat) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.Ilil(bool).m2537IL(bool).ILil(new GrabMissChanceDialog(context, periodNo, investPointFormat)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_grab_miss_chance_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabMissChanceDialog(@NotNull Activity context, int i, @NotNull String investPointFormat) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(investPointFormat, "investPointFormat");
        this.context = context;
        this.periodNo = i;
        this.investPointFormat = investPointFormat;
    }

    @Nullable
    public final DialogGrabMissChanceLayoutBinding getBinding() {
        return this.binding;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @NotNull
    public final String getInvestPointFormat() {
        return this.investPointFormat;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.8f);
    }

    public final int getPeriodNo() {
        return this.periodNo;
    }

    public final void setBinding(@Nullable DialogGrabMissChanceLayoutBinding dialogGrabMissChanceLayoutBinding) {
        this.binding = dialogGrabMissChanceLayoutBinding;
    }

    public final void setInvestPointFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.investPointFormat = str;
    }

    public final void setPeriodNo(int i) {
        this.periodNo = i;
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
        super.onCreate();
        DialogGrabMissChanceLayoutBinding dialogGrabMissChanceLayoutBinding = (DialogGrabMissChanceLayoutBinding) DataBindingUtil.bind(getPopupImplView());
        this.binding = dialogGrabMissChanceLayoutBinding;
        if (dialogGrabMissChanceLayoutBinding != null && (textView2 = dialogGrabMissChanceLayoutBinding.f10856LlIl) != null) {
            textView2.setText(this.context.getString(R$string.key108_fd, String.valueOf(this.periodNo), this.investPointFormat));
        }
        DialogGrabMissChanceLayoutBinding dialogGrabMissChanceLayoutBinding2 = this.binding;
        if (dialogGrabMissChanceLayoutBinding2 != null && (textView = dialogGrabMissChanceLayoutBinding2.f10855L11) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.ll丨L1ii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13609ill.dismiss();
                }
            });
        }
        DialogGrabMissChanceLayoutBinding dialogGrabMissChanceLayoutBinding3 = this.binding;
        if (dialogGrabMissChanceLayoutBinding3 != null && (imageView = dialogGrabMissChanceLayoutBinding3.f10857ill) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.grabPoint.lI丨lii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13608ill.dismiss();
                }
            });
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.REFRESH_GRAB_TASK, String.class).I1I("");
    }
}
