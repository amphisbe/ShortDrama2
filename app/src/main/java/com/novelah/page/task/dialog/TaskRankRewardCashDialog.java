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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TaskRankRewardCashDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public OpenBack f9875IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9876L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28173LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TaskCenterBoxListResponse.TaskGiftBox f9877LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public TextView f9878iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9879ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9880lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9881;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_rank_reward_cash_layout;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8244L11I(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        new IL1Iii.C0067IL1Iii(activity).ILil(new TaskRankRewardCashDialog(activity, taskGiftBox, openBack)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9880lliiI1.setText(Html.fromHtml(this.f9879ill.getString(R$string.rank_gold_no_demeter, "<font color='#E61937' >" + this.f9877LlIl.localBeginTime + "~" + this.f9877LlIl.localEndTime + "</font>", "<font color='#E61937' >" + this.f9877LlIl.orderNo + "</font>")));
        this.f28173LLL.setText(this.f9877LlIl.monetaryUnit + this.f9877LlIl.rewardAmount);
        this.f9878iI1iI.setText("≈" + this.f9877LlIl.rewardGold + this.f9879ill.getString(R$string.points));
    }

    public void initListener() {
        this.f9881.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19611ill.m8245iILLL1(view);
            }
        });
        this.f9876L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.丨il
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19615ill.m8243IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9879ill;
        if (activity == null || activity.isDestroyed() || this.f9879ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskRankRewardCashDialog(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        super(activity);
        this.f9879ill = activity;
        this.f9877LlIl = taskGiftBox;
        this.f9875IIiI = openBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8243IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8245iILLL1(View view) {
        OpenBack openBack;
        TaskCenterBoxListResponse.TaskGiftBox taskGiftBox;
        if (!AbstractC3169il.I1I(view.getId()) && (openBack = this.f9875IIiI) != null && (taskGiftBox = this.f9877LlIl) != null) {
            openBack.open(taskGiftBox);
            dismiss();
        }
    }

    public void initView() {
        this.f9881 = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9876L11 = (ImageView) findViewById(R$id.iv_dlg_close);
        this.f9880lliiI1 = (TextView) findViewById(R$id.tv_mute_tip);
        this.f28173LLL = (TextView) findViewById(R$id.tv_cash_num);
        this.f9878iI1iI = (TextView) findViewById(R$id.tv_rank_gold);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        if (this.f9877LlIl == null) {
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
