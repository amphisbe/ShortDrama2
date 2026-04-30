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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TaskRankRewardGoldDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public OpenBack f9888IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9889L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public TextView f28175LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TaskCenterBoxListResponse.TaskGiftBox f9890LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9891ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public TextView f9892lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f9893;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_rank_reward_gold_no_demete_layout;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8252L11I(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        new IL1Iii.C0067IL1Iii(activity).ILil(new TaskRankRewardGoldDialog(activity, taskGiftBox, openBack)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9892lliiI1.setText(Html.fromHtml(this.f9891ill.getString(R$string.rank_gold_no_demeter, "<font color='#E61937' >" + this.f9890LlIl.localBeginTime + "~" + this.f9890LlIl.localEndTime + "</font>", "<font color='#E61937' >" + this.f9890LlIl.orderNo + "</font>")));
        this.f28175LLL.setText(new p081LllI.IL().m2853IL(this.f9890LlIl.rewardGoldStr + " <font size='" + this.f9891ill.getResources().getDimensionPixelOffset(2131165519) + "px'>" + this.f9891ill.getString(R$string.points) + "</font>"));
    }

    public void initListener() {
        this.f9893.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19613ill.m8253iILLL1(view);
            }
        });
        this.f9889L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.IL丨丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19606ill.m8251IiL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9891ill;
        if (activity == null || activity.isDestroyed() || this.f9891ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskRankRewardGoldDialog(Activity activity, TaskCenterBoxListResponse.TaskGiftBox taskGiftBox, OpenBack openBack) {
        super(activity);
        this.f9891ill = activity;
        this.f9890LlIl = taskGiftBox;
        this.f9888IIiI = openBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8251IiL(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public /* synthetic */ void m8253iILLL1(View view) {
        OpenBack openBack;
        TaskCenterBoxListResponse.TaskGiftBox taskGiftBox;
        if (!AbstractC3169il.I1I(view.getId()) && (openBack = this.f9888IIiI) != null && (taskGiftBox = this.f9890LlIl) != null) {
            openBack.open(taskGiftBox);
            dismiss();
        }
    }

    public void initView() {
        this.f9893 = (LinearLayout) findViewById(R$id.ll_do_it);
        this.f9889L11 = (ImageView) findViewById(R$id.iv_dlg_close);
        this.f9892lliiI1 = (TextView) findViewById(R$id.tv_mute_tip);
        this.f28175LLL = (TextView) findViewById(R$id.tv_cash_num);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        if (this.f9890LlIl == null) {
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
