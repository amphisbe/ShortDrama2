package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.DialogNotificationLayoutBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.NotificationUtil;
import com.novelah.util.xpopUp.PopupBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0002\"#B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0005H\u0014J\b\u0010 \u001a\u00020\u0005H\u0014J\b\u0010!\u001a\u00020\u0005H\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/novelah/widget/dialog/NotificationTipDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "showPos", "", "isFirstOpenApp", "", "dismissCallBack", "Lcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;", "<init>", "(Landroid/app/Activity;IZLcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;)V", "getContext", "()Landroid/app/Activity;", "setContext", "(Landroid/app/Activity;)V", "getShowPos", "()I", "setShowPos", "(I)V", "()Z", "setFirstOpenApp", "(Z)V", "getDismissCallBack", "()Lcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;", "setDismissCallBack", "(Lcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;)V", "binding", "Lcom/novelah/storyon/databinding/DialogNotificationLayoutBinding;", "onCreate", "", "getMaxWidth", "getMaxHeight", "getImplLayoutId", "DismissCallBack", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationTipDialog extends CenterPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogNotificationLayoutBinding binding;

    @NotNull
    private Activity context;

    @Nullable
    private DismissCallBack dismissCallBack;
    private boolean isFirstOpenApp;
    private int showPos;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/widget/dialog/NotificationTipDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "showPos", "", "isFirstOpenApp", "", "dismissCallBack", "Lcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void open$default(Companion companion, Activity activity, int i, boolean z, DismissCallBack dismissCallBack, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            if ((i2 & 8) != 0) {
                dismissCallBack = null;
            }
            companion.open(activity, i, z, dismissCallBack);
        }

        public final void open(@NotNull Activity context, int showPos, boolean isFirstOpenApp, @Nullable DismissCallBack dismissCallBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = PopupBuilder.INSTANCE.Builder(context).m2546il(true);
            Boolean bool = Boolean.FALSE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).m2541iILLL1(false).ILil(new NotificationTipDialog(context, showPos, isFirstOpenApp, dismissCallBack)).show();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/novelah/widget/dialog/NotificationTipDialog$DismissCallBack;", "", "clickDismiss", "", "goSetting", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DismissCallBack {
        void clickDismiss();

        void goSetting();
    }

    public /* synthetic */ NotificationTipDialog(Activity activity, int i, boolean z, DismissCallBack dismissCallBack, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, i, z, (i2 & 8) != 0 ? null : dismissCallBack);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_notification_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationTipDialog(@NotNull Activity context, int i, boolean z, @Nullable DismissCallBack dismissCallBack) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.showPos = i;
        this.isFirstOpenApp = z;
        this.dismissCallBack = dismissCallBack;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Nullable
    public final DismissCallBack getDismissCallBack() {
        return this.dismissCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7380lIiI(this.context) * 0.9f);
    }

    public final int getShowPos() {
        return this.showPos;
    }

    /* JADX INFO: renamed from: isFirstOpenApp, reason: from getter */
    public final boolean getIsFirstOpenApp() {
        return this.isFirstOpenApp;
    }

    public final void setContext(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.context = activity;
    }

    public final void setDismissCallBack(@Nullable DismissCallBack dismissCallBack) {
        this.dismissCallBack = dismissCallBack;
    }

    public final void setFirstOpenApp(boolean z) {
        this.isFirstOpenApp = z;
    }

    public final void setShowPos(int i) {
        this.showPos = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$0(NotificationTipDialog notificationTipDialog, View view) {
        notificationTipDialog.dismiss();
        DismissCallBack dismissCallBack = notificationTipDialog.dismissCallBack;
        if (dismissCallBack != null) {
            dismissCallBack.clickDismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1(NotificationTipDialog notificationTipDialog, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            if (notificationTipDialog.isFirstOpenApp) {
                notificationTipDialog.dismiss();
                DismissCallBack dismissCallBack = notificationTipDialog.dismissCallBack;
                if (dismissCallBack != null) {
                    dismissCallBack.goSetting();
                    return;
                }
                return;
            }
            NotificationUtil notificationUtil = NotificationUtil.INSTANCE;
            if (!notificationUtil.isHasNotificationsPermission(notificationTipDialog.context)) {
                notificationUtil.goToAppSettings(notificationTipDialog.context);
                DismissCallBack dismissCallBack2 = notificationTipDialog.dismissCallBack;
                if (dismissCallBack2 != null) {
                    dismissCallBack2.goSetting();
                }
            } else if (!notificationUtil.isNotificationEnabled(notificationTipDialog.context)) {
                notificationUtil.goToAppSettings(notificationTipDialog.context);
                DismissCallBack dismissCallBack3 = notificationTipDialog.dismissCallBack;
                if (dismissCallBack3 != null) {
                    dismissCallBack3.goSetting();
                }
            } else if (!notificationUtil.isNotificationChannelEnabled(notificationTipDialog.context, "PUSH_NOTIFY_ID")) {
                notificationUtil.goToAppNotificationChannel(notificationTipDialog.context, "PUSH_NOTIFY_ID");
                DismissCallBack dismissCallBack4 = notificationTipDialog.dismissCallBack;
                if (dismissCallBack4 != null) {
                    dismissCallBack4.goSetting();
                }
            } else {
                DismissCallBack dismissCallBack5 = notificationTipDialog.dismissCallBack;
                if (dismissCallBack5 != null) {
                    dismissCallBack5.clickDismiss();
                }
            }
            notificationTipDialog.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        int i;
        Activity activity;
        int i2;
        super.onCreate();
        DialogNotificationLayoutBinding dialogNotificationLayoutBindingBind = DialogNotificationLayoutBinding.bind(getPopupContentView());
        this.binding = dialogNotificationLayoutBindingBind;
        if (dialogNotificationLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogNotificationLayoutBindingBind = null;
        }
        dialogNotificationLayoutBindingBind.f10998.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.ill1LI1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationTipDialog.onCreate$lambda$2$lambda$0(this.f13626ill, view);
            }
        });
        TextView textView = dialogNotificationLayoutBindingBind.f10997lliiI1;
        if (this.showPos == 2) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        TextView textView2 = dialogNotificationLayoutBindingBind.f10993IIiI;
        if (this.showPos == 3) {
            activity = this.context;
            i2 = R$string.key35_finovel;
        } else {
            activity = this.context;
            i2 = R$string.key40_finovel;
        }
        textView2.setText(activity.getString(i2));
        dialogNotificationLayoutBindingBind.f10995LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.lIIiIlL丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationTipDialog.onCreate$lambda$2$lambda$1(this.f13633ill, view);
            }
        });
    }
}
