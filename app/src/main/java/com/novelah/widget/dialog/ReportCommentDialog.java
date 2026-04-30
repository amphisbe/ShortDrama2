package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.ArticleCommentResponse;
import com.novelah.net.response.Author;
import com.novelah.net.response.Content;
import com.novelah.net.response.HotComment;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.novelah.util.EventUtils;
import com.novelah.util.LoginUtil;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ReportCommentDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Activity f13549IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Author f13550L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Content f13551LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ArticleCommentResponse f13552ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public HotComment f13553;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReportCommentDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ReportCommentDialog.this.f13550L11 != null) {
                if (ReportCommentDialog.this.f13551LlIl == null) {
                    if (LoginUtil.INSTANCE.isLogin(ReportCommentDialog.this.f13549IIiI)) {
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ReportCommentDialog.this.getContext(), H5Activity.INSTANCE.getIntent(ReportCommentDialog.this.getContext(), AbstractC0675.ILil(MainConstant.APP_H5_REPORT_AN_INTERMEDIATE_PAGE) + "messageId=" + ReportCommentDialog.this.f13550L11.getAuthonId() + "&itemId=" + ReportCommentDialog.this.f13550L11.getAuthonId() + "&itemType=1&authorId=" + ReportCommentDialog.this.f13550L11.getAuthonId() + "&"));
                        ReportCommentDialog.this.dismiss();
                    }
                } else if (LoginUtil.INSTANCE.isLogin(ReportCommentDialog.this.f13549IIiI)) {
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(ReportCommentDialog.this.f13549IIiI, H5Activity.INSTANCE.getIntent(ReportCommentDialog.this.f13549IIiI, AbstractC0675.ILil(MainConstant.APP_H5_REPORT_AN_INTERMEDIATE_PAGE) + "novelId=" + ReportCommentDialog.this.f13551LlIl.getNovelId() + "&novelChapter=&"));
                    ReportCommentDialog.this.dismiss();
                }
            } else if (LoginUtil.INSTANCE.isLogin(ReportCommentDialog.this.f13549IIiI) && ReportCommentDialog.this.f13552ill != null && ReportCommentDialog.this.getContext() != null) {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ReportCommentDialog.this.getContext(), H5Activity.INSTANCE.getIntent(ReportCommentDialog.this.getContext(), AbstractC0675.ILil(MainConstant.APP_H5_COMMENT_REPORT_PAGE) + "messageId=" + ReportCommentDialog.this.f13552ill.getCommendId() + "&itemId=" + ReportCommentDialog.this.f13552ill.getArticleId() + "&itemType=1&"));
                ReportCommentDialog.this.dismiss();
            }
            if (ReportCommentDialog.this.f13553 == null || ReportCommentDialog.this.getContext() == null || !LoginUtil.INSTANCE.isLogin(ReportCommentDialog.this.f13549IIiI)) {
                return;
            }
            int i = ReportCommentDialog.this.f13553.commentType.equals(EventUtils.NOVEL) ? 1 : 3;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ReportCommentDialog.this.getContext(), H5Activity.INSTANCE.getIntent(ReportCommentDialog.this.getContext(), AbstractC0675.ILil(MainConstant.APP_H5_COMMENT_REPORT_PAGE) + "messageId=" + ReportCommentDialog.this.f13553.getCommendId() + "&itemId=" + ReportCommentDialog.this.f13553.getNovelId() + "&itemType=" + i + "&"));
            ReportCommentDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_report_comment_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13549IIiI;
        if (activity == null || activity.isDestroyed() || this.f13549IIiI.isFinishing()) {
            return null;
        }
        return super.show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_comment_report);
        ((TextView) findViewById(R$id.tv_cancel_dialog)).setOnClickListener(new IL1Iii());
        linearLayout.setOnClickListener(new ILil());
    }
}
