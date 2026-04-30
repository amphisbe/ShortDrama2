package com.novelah.page.task.dialog;

import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.page.task.net.RrwardAdContinueBack;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class RewardAdContinueDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RrwardAdContinueBack f9848IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Activity f9849L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28171LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public LinearLayout f9850LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f9851iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f9852ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9853lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f9854;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_reward_ad_continue_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9853lliiI1.setText(Html.fromHtml(this.f9849L11.getString(R$string.earn_rewards_countinue, "<font color='#E61937' >" + this.f9852ill + "</font>")));
        this.f28171LLL.setText(this.f9849L11.getString(R$string.earn_rewards_countinue_do_it, this.f9854));
    }

    public void initListener() {
        this.f9850LlIl.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19603ill.m8232iILLL1(view);
            }
        });
        this.f9851iI1iI.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19605ill.m8231IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9849L11;
        if (activity == null || activity.isDestroyed() || this.f9849L11.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final /* synthetic */ void m8231IiL(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        RrwardAdContinueBack rrwardAdContinueBack = this.f9848IIiI;
        if (rrwardAdContinueBack != null) {
            rrwardAdContinueBack.exit();
        }
        dismiss();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final /* synthetic */ void m8232iILLL1(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        RrwardAdContinueBack rrwardAdContinueBack = this.f9848IIiI;
        if (rrwardAdContinueBack != null) {
            rrwardAdContinueBack.openAD();
        }
        dismiss();
    }

    public void initView() {
        this.f9850LlIl = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9853lliiI1 = (TextView) findViewById(R$id.tv_mute_tip);
        this.f28171LLL = (TextView) findViewById(R$id.tv_open);
        this.f9851iI1iI = (TextView) findViewById(R$id.tv_exit);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
    }
}
