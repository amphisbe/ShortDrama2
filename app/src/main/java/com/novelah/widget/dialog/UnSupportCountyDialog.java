package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogUnsupportCountyLayoutBinding;
import com.novelah.util.AbstractC3169il;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/novelah/widget/dialog/UnSupportCountyDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "getContext", "()Landroid/app/Activity;", "setContext", "binding", "Lcom/novelah/storyon/databinding/DialogUnsupportCountyLayoutBinding;", "onCreate", "", "getMaxHeight", "", "getImplLayoutId", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnSupportCountyDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogUnsupportCountyLayoutBinding binding;

    @NotNull
    private Activity context;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/widget/dialog/UnSupportCountyDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).m2546il(true);
            Boolean bool = Boolean.TRUE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).ILil(new UnSupportCountyDialog(context)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_unsupport_county_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnSupportCountyDialog(@NotNull Activity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.9f);
    }

    public final void setContext(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.context = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1(UnSupportCountyDialog unSupportCountyDialog, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        unSupportCountyDialog.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogUnsupportCountyLayoutBinding dialogUnsupportCountyLayoutBindingBind = DialogUnsupportCountyLayoutBinding.bind(getPopupContentView());
        this.binding = dialogUnsupportCountyLayoutBindingBind;
        if (dialogUnsupportCountyLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogUnsupportCountyLayoutBindingBind = null;
        }
        dialogUnsupportCountyLayoutBindingBind.f11231.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨丨Li丨i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13685ill.dismiss();
            }
        });
        dialogUnsupportCountyLayoutBindingBind.f11229LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.i丨丨Ll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnSupportCountyDialog.onCreate$lambda$2$lambda$1(this.f13631ill, view);
            }
        });
    }
}
