package com.novelah.page.read.commentAndErrorDialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.GetNovelParagraphCommentListResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC0675;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ParagraphCommentReportDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f9411L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Callback f9412LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public GetNovelParagraphCommentListResp.ListInfo f9413ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Activity f9414;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_report_comment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m8001Ll1(View view) {
        this.f9412LlIl.toDelete();
        dismiss();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final /* synthetic */ void m8004lIiI(View view) {
        if (this.f9413ill == null || getContext() == null) {
            return;
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), H5Activity.INSTANCE.getIntent(getContext(), AbstractC0675.ILil(MainConstant.APP_H5_COMMENT_REPORT_PAGE) + "messageId=" + this.f9413ill.getCommentId() + "&itemId=null&itemType=3&"));
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9414;
        if (activity == null || activity.isDestroyed() || this.f9414.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public ParagraphCommentReportDialog(Activity activity, GetNovelParagraphCommentListResp.ListInfo listInfo, boolean z, Callback callback) {
        super(activity);
        this.f9414 = activity;
        this.f9413ill = listInfo;
        this.f9411L11 = z;
        this.f9412LlIl = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ILL(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_root);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_comment_report);
        ImageView imageView = (ImageView) findViewById(R$id.iv_report);
        TextView textView = (TextView) findViewById(R$id.tv_report);
        TextView textView2 = (TextView) findViewById(R$id.tv_cancel_dialog);
        View viewFindViewById = findViewById(R$id.v_line);
        if (!this.f9411L11) {
            textView.setTextColor(getContext().getResources().getColor(2131099924));
            linearLayout.setBackgroundResource(2131233156);
            textView2.setTextColor(getContext().getResources().getColor(2131099805));
            viewFindViewById.setBackgroundColor(this.f9414.getResources().getColor(R$color.color333333));
            if (this.f9413ill.getCommentUserId() != null && com.example.mvvm.utils.Lil.m4426IL().equals(this.f9413ill.getCommentUserId())) {
                imageView.setImageResource(R$drawable.icon_comment_p_delete_night);
            } else {
                imageView.setImageResource(R$drawable.icon_comment_report_dialog_night);
            }
        } else {
            textView.setTextColor(getContext().getResources().getColor(R$color.color333333));
            linearLayout.setBackgroundResource(2131233083);
            textView2.setTextColor(getContext().getResources().getColor(2131099813));
            viewFindViewById.setBackgroundColor(this.f9414.getResources().getColor(2131100022));
            if (this.f9413ill.getCommentUserId() != null && com.example.mvvm.utils.Lil.m4426IL().equals(this.f9413ill.getCommentUserId())) {
                imageView.setImageResource(R$drawable.icon_comment_p_delete);
            } else {
                imageView.setImageResource(R$drawable.icon_comment_report_dialog);
            }
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.I1L丨11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9389ill.ILL(view);
            }
        });
        if (this.f9413ill.getCommentUserId() != null && com.example.mvvm.utils.Lil.m4426IL().equals(this.f9413ill.getCommentUserId())) {
            textView.setText(this.f9414.getResources().getString(R$string.delete));
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.ILL丨Ii
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9392ill.m8001Ll1(view);
                }
            });
        } else {
            textView.setText(this.f9414.getResources().getString(R$string.article_complain));
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.commentAndErrorDialog.l丨丨i11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9430ill.m8004lIiI(view);
                }
            });
        }
    }
}
