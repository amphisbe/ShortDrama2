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
public class TaskRankRewardGoldDemeterDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public OpenBack f9882IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9883L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28174LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TaskCenterBoxListResponse.TaskGiftBox f9884LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9885ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9886lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9887;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_rank_reward_gold_demete_layout;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8248L11I(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        new IL1Iii.C0067IL1Iii(activity).ILil(new TaskRankRewardGoldDemeterDialog(activity, taskGiftBox, openBack)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9886lliiI1.setText(Html.fromHtml(this.f9885ill.getString(R$string.rank_gold_demeter, "<font color='#E61937' >" + this.f9884LlIl.localBeginTime + "~" + this.f9884LlIl.localEndTime + "</font>", "<font color='#E61937' >" + this.f9884LlIl.orderNo + "</font>", this.f9884LlIl.chatTypeName)));
        this.f28174LLL.setText(new p081LllI.IL().m2853IL(this.f9884LlIl.rewardGoldStr + " <font size='" + this.f9885ill.getResources().getDimensionPixelOffset(2131165519) + "px'>" + this.f9885ill.getString(R$string.points) + "</font>"));
    }

    public void initListener() {
        this.f9887.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.ILL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19604ill.m8249iILLL1(view);
            }
        });
        this.f9883L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.Ll丨1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19610ill.m8247IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9885ill;
        if (activity == null || activity.isDestroyed() || this.f9885ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskRankRewardGoldDemeterDialog(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        super(activity);
        this.f9885ill = activity;
        this.f9884LlIl = taskGiftBox;
        this.f9882IIiI = openBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8247IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8249iILLL1(View view) {
        OpenBack openBack;
        TaskCenterBoxListResponse.TaskGiftBox taskGiftBox;
        if (!AbstractC3169il.I1I(view.getId()) && (openBack = this.f9882IIiI) != null && (taskGiftBox = this.f9884LlIl) != null) {
            openBack.open(taskGiftBox);
            dismiss();
        }
    }

    public void initView() {
        this.f9887 = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9883L11 = (ImageView) findViewById(R$id.iv_dlg_close);
        this.f9886lliiI1 = (TextView) findViewById(R$id.tv_mute_tip);
        this.f28174LLL = (TextView) findViewById(R$id.tv_cash_num);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        if (this.f9884LlIl == null) {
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
