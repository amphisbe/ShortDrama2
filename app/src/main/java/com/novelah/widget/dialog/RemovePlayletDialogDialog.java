package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.example.mvvm.bus.Bus;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.smartdigimkt.o1.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u0017H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/novelah/widget/dialog/RemovePlayletDialogDialog;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Landroid/view/View$OnClickListener;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "callBack", "Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;", "<init>", "(Landroid/app/Activity;Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;)V", "getContext", "()Landroid/app/Activity;", "setContext", "(Landroid/app/Activity;)V", "getCallBack", "()Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;", "setCallBack", "(Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;)V", "cancel_tv", "Landroid/widget/TextView;", "ok_tv", "getImplLayoutId", "", "onCreate", "", "onClick", "v", "Landroid/view/View;", "onShow", "onDismiss", "CallBack", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemovePlayletDialogDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemovePlayletDialogDialog.kt\ncom/novelah/widget/dialog/RemovePlayletDialogDialog\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,82:1\n10#2,2:83\n10#2,2:85\n*S KotlinDebug\n*F\n+ 1 RemovePlayletDialogDialog.kt\ncom/novelah/widget/dialog/RemovePlayletDialogDialog\n*L\n55#1:83,2\n60#1:85,2\n*E\n"})
public final class RemovePlayletDialogDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private CallBack callBack;

    @Nullable
    private TextView cancel_tv;

    @NotNull
    private Activity context;

    @Nullable
    private TextView ok_tv;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;", "", b.P3, "", "ok", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CallBack {
        void cancel();

        void ok();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "callBack", "Lcom/novelah/widget/dialog/RemovePlayletDialogDialog$CallBack;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @Nullable CallBack callBack) {
            Intrinsics.checkNotNullParameter(context, "context");
            IL1Iii.C0067IL1Iii c0067IL1IiiM2546il = new IL1Iii.C0067IL1Iii(context).m2546il(true);
            Boolean bool = Boolean.TRUE;
            c0067IL1IiiM2546il.m2537IL(bool).Ilil(bool).ILil(new RemovePlayletDialogDialog(context, callBack)).show();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_remove_playlet_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemovePlayletDialogDialog(@NotNull Activity context, @Nullable CallBack callBack) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.callBack = callBack;
    }

    @Nullable
    public final CallBack getCallBack() {
        return this.callBack;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == 2131362040) {
            dismiss();
            CallBack callBack = this.callBack;
            if (callBack != null) {
                callBack.cancel();
                return;
            }
            return;
        }
        if (id != 2131363261) {
            return;
        }
        dismiss();
        CallBack callBack2 = this.callBack;
        if (callBack2 != null) {
            callBack2.ok();
        }
    }

    public final void setCallBack(@Nullable CallBack callBack) {
        this.callBack = callBack;
    }

    public final void setContext(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.context = activity;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.cancel_tv = (TextView) findViewById(R$id.cancel_tv);
        this.ok_tv = (TextView) findViewById(R$id.ok_tv);
        TextView textView = this.cancel_tv;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.ok_tv;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(1);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(2);
    }
}
