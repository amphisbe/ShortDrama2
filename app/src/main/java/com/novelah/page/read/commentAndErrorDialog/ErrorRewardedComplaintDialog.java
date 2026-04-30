package com.novelah.page.read.commentAndErrorDialog;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.response.ChapterBean;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LoginUtil;
import com.novelah.widget.dialog.BaseBottomPopupView;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ErrorRewardedComplaintDialog extends BaseBottomPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f9383L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f9384LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9385ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ChapterBean f9386;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_error_rewarded_complaint_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9385ill;
        if (activity == null || activity.isDestroyed() || this.f9385ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public ErrorRewardedComplaintDialog(Activity activity, int i, ChapterBean chapterBean, int i2) {
        super(activity);
        this.f9385ill = activity;
        this.f9383L11 = i;
        this.f9386 = chapterBean;
        this.f9384LlIl = i2;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7372ILl(getContext()) * 1.0f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int id = view.getId();
        if (id != 2131362738) {
            if (id == 2131364400) {
                dismiss();
                return;
            }
            return;
        }
        if (this.f9386 == null || !LoginUtil.INSTANCE.isLogin(this.f9385ill)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_REPORT_PAGE));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("type=");
        if (this.f9384LlIl == 0) {
            str = "1";
        } else {
            str = "2";
        }
        sb2.append(str);
        sb.append(sb2.toString());
        sb.append("&novelId=" + this.f9386.getNovelId());
        sb.append("&novelChapterId=" + this.f9386.getNovelChapterId());
        if (this.f9383L11 != -1 && this.f9386.getParagraphList() != null && this.f9386.getParagraphList().size() > this.f9383L11) {
            sb.append("&paragraphId=" + this.f9386.getParagraphList().get(this.f9383L11).getParagraphId());
        }
        sb.append("&correctionId=" + this.f9384LlIl + "&");
        String string = sb.toString();
        Activity activity = this.f9385ill;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, string));
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_cancle_dialog);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_complaint);
        textView.setOnClickListener(this);
        linearLayout.setOnClickListener(this);
    }

    @Override // com.novelah.widget.dialog.BaseBottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }
}
