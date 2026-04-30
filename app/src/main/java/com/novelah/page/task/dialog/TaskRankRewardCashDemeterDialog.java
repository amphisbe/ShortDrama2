package com.novelah.page.task.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.page.task.net.OpenBack;
import com.novelah.page.task.net.TaskCenterBoxListResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TaskRankRewardCashDemeterDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public OpenBack f9868IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9869L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28172LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TaskCenterBoxListResponse.TaskGiftBox f9870LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f9871iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9872ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9873lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9874;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_rank_reward_cash_demete_layout;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8240L11I(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        new IL1Iii.C0067IL1Iii(activity).ILil(new TaskRankRewardCashDemeterDialog(activity, taskGiftBox, openBack)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9873lliiI1.setText(Html.fromHtml(this.f9872ill.getString(R$string.rank_gold_demeter, "<font color='#E61937' >" + this.f9870LlIl.localBeginTime + "~" + this.f9870LlIl.localEndTime + "</font>", "<font color='#E61937' >" + this.f9870LlIl.orderNo + "</font>", this.f9870LlIl.chatTypeName)));
        this.f28172LLL.setText(this.f9870LlIl.monetaryUnit + this.f9870LlIl.rewardAmount);
        this.f9871iI1iI.setText("≈" + this.f9870LlIl.rewardGold + this.f9872ill.getString(R$string.points));
    }

    public void initListener() {
        this.f9874.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19612ill.m8241iILLL1(view);
            }
        });
        this.f9869L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19608ill.m8239IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9872ill;
        if (activity == null || activity.isDestroyed() || this.f9872ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskRankRewardCashDemeterDialog(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        super(activity);
        this.f9872ill = activity;
        this.f9870LlIl = taskGiftBox;
        this.f9868IIiI = openBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8239IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8241iILLL1(View view) {
        OpenBack openBack;
        TaskCenterBoxListResponse.TaskGiftBox taskGiftBox;
        if (!AbstractC3169il.I1I(view.getId()) && (openBack = this.f9868IIiI) != null && (taskGiftBox = this.f9870LlIl) != null) {
            openBack.open(taskGiftBox);
            dismiss();
        }
    }

    public void initView() {
        this.f9874 = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9869L11 = (ImageView) findViewById(R$id.iv_dlg_close);
        this.f9873lliiI1 = (TextView) findViewById(R$id.tv_mute_tip);
        this.f28172LLL = (TextView) findViewById(R$id.tv_cash_num);
        this.f9871iI1iI = (TextView) findViewById(R$id.tv_rank_gold);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        if (this.f9870LlIl == null) {
            dismiss();
        } else {
            initData();
        }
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
