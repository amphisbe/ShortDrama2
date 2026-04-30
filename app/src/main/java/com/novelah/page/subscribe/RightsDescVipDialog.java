package com.novelah.page.subscribe;

import LlIILI.IL1Iii;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogRightsDescVipLayoutBinding;
import com.novelah.util.BookCountUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u000f\u001a\u00020\rH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/novelah/page/subscribe/RightsDescVipDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/novelah/storyon/databinding/DialogRightsDescVipLayoutBinding;", "onCreate", "", "onDestroy", "onDetachedFromWindow", "getMaxWidth", "", "getMaxHeight", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightsDescVipDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightsDescVipDialog.kt\ncom/novelah/page/subscribe/RightsDescVipDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,73:1\n257#2,2:74\n*S KotlinDebug\n*F\n+ 1 RightsDescVipDialog.kt\ncom/novelah/page/subscribe/RightsDescVipDialog\n*L\n36#1:74,2\n*E\n"})
public final class RightsDescVipDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogRightsDescVipLayoutBinding binding;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/subscribe/RightsDescVipDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            new IL1Iii.C0067IL1Iii(context).m2546il(true).ILil(new RightsDescVipDialog(context)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_rights_desc_vip_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBindingBind = DialogRightsDescVipLayoutBinding.bind(getPopupContentView());
        this.binding = dialogRightsDescVipLayoutBindingBind;
        if (dialogRightsDescVipLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBinding = this.binding;
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBinding2 = null;
        if (dialogRightsDescVipLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRightsDescVipLayoutBinding = null;
        }
        dialogRightsDescVipLayoutBinding.f11164.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.subscribe.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9794ill.dismiss();
            }
        });
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBinding3 = this.binding;
        if (dialogRightsDescVipLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRightsDescVipLayoutBinding3 = null;
        }
        TextView textView = dialogRightsDescVipLayoutBinding3.f11163li11;
        Context context = getContext();
        BookCountUtil bookCountUtil = BookCountUtil.INSTANCE;
        textView.setText(context.getString(R$string.key47, bookCountUtil.getBookCountStr()));
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBinding4 = this.binding;
        if (dialogRightsDescVipLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogRightsDescVipLayoutBinding4 = null;
        }
        dialogRightsDescVipLayoutBinding4.f28485iIilII1.setText(getContext().getString(R$string.key51, bookCountUtil.getPlayletCountStr()));
        DialogRightsDescVipLayoutBinding dialogRightsDescVipLayoutBinding5 = this.binding;
        if (dialogRightsDescVipLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogRightsDescVipLayoutBinding2 = dialogRightsDescVipLayoutBinding5;
        }
        RelativeLayout rlShort = dialogRightsDescVipLayoutBinding2.f11160iI1iI;
        Intrinsics.checkNotNullExpressionValue(rlShort, "rlShort");
        rlShort.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightsDescVipDialog(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 0.9f);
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
