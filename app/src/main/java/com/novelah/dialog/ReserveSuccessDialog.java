package com.novelah.dialog;

import LlIILI.IL1Iii;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogReserveSuccessLayoutBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0014J\b\u0010\u0010\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/novelah/dialog/ReserveSuccessDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/novelah/storyon/databinding/DialogReserveSuccessLayoutBinding;", "onCreate", "", "onDestroy", "onDetachedFromWindow", "getMaxWidth", "", "getMaxHeight", "getImplLayoutId", "dismiss", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReserveSuccessDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveSuccessDialog.kt\ncom/novelah/dialog/ReserveSuccessDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,82:1\n10#2,2:83\n*S KotlinDebug\n*F\n+ 1 ReserveSuccessDialog.kt\ncom/novelah/dialog/ReserveSuccessDialog\n*L\n37#1:83,2\n*E\n"})
public final class ReserveSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogReserveSuccessLayoutBinding binding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/dialog/ReserveSuccessDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).iIlLiL(Color.parseColor("#A6000000")).m2546il(true);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).ILil(new ReserveSuccessDialog(context)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_reserve_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReserveSuccessDialog(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1(ReserveSuccessDialog reserveSuccessDialog, View view) {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.ADD_CALENDAR, String.class).I1I("");
        reserveSuccessDialog.dismiss();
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
        DialogReserveSuccessLayoutBinding dialogReserveSuccessLayoutBindingBind = DialogReserveSuccessLayoutBinding.bind(getPopupContentView());
        this.binding = dialogReserveSuccessLayoutBindingBind;
        if (dialogReserveSuccessLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        DialogReserveSuccessLayoutBinding dialogReserveSuccessLayoutBinding = this.binding;
        DialogReserveSuccessLayoutBinding dialogReserveSuccessLayoutBinding2 = null;
        if (dialogReserveSuccessLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogReserveSuccessLayoutBinding = null;
        }
        dialogReserveSuccessLayoutBinding.f11128.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8512ill.dismiss();
            }
        });
        DialogReserveSuccessLayoutBinding dialogReserveSuccessLayoutBinding3 = this.binding;
        if (dialogReserveSuccessLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogReserveSuccessLayoutBinding2 = dialogReserveSuccessLayoutBinding3;
        }
        dialogReserveSuccessLayoutBinding2.f11125L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReserveSuccessDialog.onCreate$lambda$2$lambda$1(this.f8509ill, view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.lxj.xpopup.core.BasePopupView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
