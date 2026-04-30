package com.novelah.page.video.dialog.comment;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.PlayLetComment;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.DialogReportPlayletCommentLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/video/dialog/comment/ReportPlayLetCommentDialog;", "Lcom/novelah/widget/dialog/BaseBottomPopupView;", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playLetComment", "Lcom/novelah/net/response/PlayLetComment;", "callback", "Lcom/novelah/page/video/dialog/comment/Callback;", "<init>", "(Landroid/app/Activity;Lcom/novelah/net/response/PlayLetComment;Lcom/novelah/page/video/dialog/comment/Callback;)V", "getContext", "()Landroid/app/Activity;", "getPlayLetComment", "()Lcom/novelah/net/response/PlayLetComment;", "setPlayLetComment", "(Lcom/novelah/net/response/PlayLetComment;)V", "getCallback", "()Lcom/novelah/page/video/dialog/comment/Callback;", "setCallback", "(Lcom/novelah/page/video/dialog/comment/Callback;)V", "binding", "Lcom/novelah/storyon/databinding/DialogReportPlayletCommentLayoutBinding;", "onCreate", "", "getMaxWidth", "", "getImplLayoutId", "dismiss", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReportPlayLetCommentDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private DialogReportPlayletCommentLayoutBinding binding;

    @NotNull
    private Callback callback;

    @NotNull
    private final Activity context;

    @NotNull
    private PlayLetComment playLetComment;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/page/video/dialog/comment/ReportPlayLetCommentDialog$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/app/Activity;", "playLetComment", "Lcom/novelah/net/response/PlayLetComment;", "callback", "Lcom/novelah/page/video/dialog/comment/Callback;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void open(@NotNull Activity context, @NotNull PlayLetComment playLetComment, @NotNull Callback callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(playLetComment, "playLetComment");
            Intrinsics.checkNotNullParameter(callback, "callback");
            new IL1Iii.C0067IL1Iii(context).ILil(new ReportPlayLetCommentDialog(context, playLetComment, callback)).show();
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_report_playlet_comment_layout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportPlayLetCommentDialog(@NotNull Activity context, @NotNull PlayLetComment playLetComment, @NotNull Callback callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playLetComment, "playLetComment");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.playLetComment = playLetComment;
        this.callback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$0(ReportPlayLetCommentDialog reportPlayLetCommentDialog, View view) {
        String str = AbstractC0675.ILil(MainConstant.APP_H5_COMMENT_REPORT_PAGE) + "messageId=" + reportPlayLetCommentDialog.playLetComment.getEpisodesCommentId() + "&itemId=" + reportPlayLetCommentDialog.playLetComment.getPlayletId() + "&itemType=5&";
        Activity activity = reportPlayLetCommentDialog.context;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, str));
        reportPlayLetCommentDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$1(ReportPlayLetCommentDialog reportPlayLetCommentDialog, View view) {
        Activity activity = reportPlayLetCommentDialog.context;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, AbstractC0675.ILil(MainConstant.APP_H5_REPORT_PUBLISHER) + "fromType=2&itemId=" + reportPlayLetCommentDialog.playLetComment.getUserId() + "&itemName=" + reportPlayLetCommentDialog.playLetComment.getNickName() + "&playletId=" + reportPlayLetCommentDialog.playLetComment.getPlayletId() + "&commentId=" + reportPlayLetCommentDialog.playLetComment.getEpisodesCommentId() + "&"));
        reportPlayLetCommentDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4$lambda$2(ReportPlayLetCommentDialog reportPlayLetCommentDialog, View view) {
        reportPlayLetCommentDialog.callback.toDelete();
        reportPlayLetCommentDialog.dismiss();
    }

    @NotNull
    public final Callback getCallback() {
        return this.callback;
    }

    @Override // android.view.View
    @NotNull
    public final Activity getContext() {
        return this.context;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(this.context) * 1.0f);
    }

    @NotNull
    public final PlayLetComment getPlayLetComment() {
        return this.playLetComment;
    }

    public final void setCallback(@NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.callback = callback;
    }

    public final void setPlayLetComment(@NotNull PlayLetComment playLetComment) {
        Intrinsics.checkNotNullParameter(playLetComment, "<set-?>");
        this.playLetComment = playLetComment;
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        DialogReportPlayletCommentLayoutBinding dialogReportPlayletCommentLayoutBindingBind = DialogReportPlayletCommentLayoutBinding.bind(getPopupContentView());
        this.binding = dialogReportPlayletCommentLayoutBindingBind;
        if (dialogReportPlayletCommentLayoutBindingBind == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogReportPlayletCommentLayoutBindingBind = null;
        }
        dialogReportPlayletCommentLayoutBindingBind.f11120LlIl.setText(this.playLetComment.getNickName() + " : " + this.playLetComment.getContent());
        if (this.playLetComment.isSelf()) {
            dialogReportPlayletCommentLayoutBindingBind.f11122lliiI1.setVisibility(8);
            dialogReportPlayletCommentLayoutBindingBind.f28479LLL.setVisibility(8);
            dialogReportPlayletCommentLayoutBindingBind.f11118IIiI.setVisibility(0);
        } else {
            dialogReportPlayletCommentLayoutBindingBind.f11122lliiI1.setVisibility(0);
            dialogReportPlayletCommentLayoutBindingBind.f28479LLL.setVisibility(0);
            dialogReportPlayletCommentLayoutBindingBind.f11118IIiI.setVisibility(8);
        }
        dialogReportPlayletCommentLayoutBindingBind.f11122lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReportPlayLetCommentDialog.onCreate$lambda$4$lambda$0(this.f10037ill, view);
            }
        });
        dialogReportPlayletCommentLayoutBindingBind.f28479LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.I11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReportPlayLetCommentDialog.onCreate$lambda$4$lambda$1(this.f10012ill, view);
            }
        });
        dialogReportPlayletCommentLayoutBindingBind.f11118IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.llliI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReportPlayLetCommentDialog.onCreate$lambda$4$lambda$2(this.f10034ill, view);
            }
        });
        dialogReportPlayletCommentLayoutBindingBind.f11119L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.dialog.comment.丨l丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f10038ill.dismiss();
            }
        });
    }
}
