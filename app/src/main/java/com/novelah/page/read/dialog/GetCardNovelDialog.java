package com.novelah.page.read.dialog;

import android.app.Activity;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.page.read.entity.IssueCardItem;
import com.novelah.page.wordCollectTask.WordCollectTaskActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import ii1IlLLL.IL;
import p251l.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class GetCardNovelDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public TextView f9441IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f9442L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ImageView f28056LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f9443LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public RelativeLayout f9444iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9445ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9446lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public IssueCardItem f9447;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(GetCardNovelDialog.this.f9445ill);
            GetCardNovelDialog.this.dismiss();
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GetCardNovelDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(GetCardNovelDialog.this.f9445ill);
            GetCardNovelDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_novel_get_card;
    }

    public void initData() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#E6000000"));
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f9447 == null) {
            dismiss();
            return;
        }
        lLi1LL lli1ll = new lLi1LL(-16262, -5189);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9445ill.getString(R$string.congrats_get_card));
        spannableStringBuilder.setSpan(lli1ll, 0, spannableStringBuilder.length(), 33);
        this.f9446lliiI1.setText(spannableStringBuilder);
        this.f9441IIiI.setText(this.f9445ill.getString(R$string.check_out_my_card, this.f9447.cardTitle).replaceAll("#", " "));
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initListener() {
        this.f28056LLL.setOnClickListener(new IL1Iii());
        this.f9443LlIl.setOnClickListener(new ILil());
        this.f9444iI1iI.setOnClickListener(new I1I());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        LlIILI.IL1Iii.m2535lLi1LL(Color.parseColor("#9F000000"));
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9445ill;
        if (activity == null || activity.isDestroyed() || this.f9445ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public GetCardNovelDialog(Activity activity, IssueCardItem issueCardItem) {
        super(activity);
        this.f9445ill = activity;
        this.f9447 = issueCardItem;
    }

    public void initView() {
        this.f9446lliiI1 = (TextView) findViewById(R$id.tv_title);
        this.f9441IIiI = (TextView) findViewById(R$id.tv_activity);
        this.f9442L11 = (TextView) findViewById(R$id.tv_original_info);
        this.f9443LlIl = (TextView) findViewById(R$id.tv_send);
        this.f28056LLL = (ImageView) findViewById(R$id.iv_close);
        this.f9444iI1iI = (RelativeLayout) findViewById(R$id.rl_cover);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
