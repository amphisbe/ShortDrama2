package com.novelah.page.task.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TaskNewRewardGoldDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9862ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f9863;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_new_task_reward_gold_layout;
    }

    public static void Ilil(Activity activity, String str) {
        new IL1Iii.C0067IL1Iii(activity).m2538IiL(Boolean.FALSE).ILil(new TaskNewRewardGoldDialog(activity, str)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9862ill;
        if (activity == null || activity.isDestroyed() || this.f9862ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskNewRewardGoldDialog(Activity activity, String str) {
        super(activity);
        this.f9862ill = activity;
        this.f9863 = str;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        ((TextView) findViewById(R$id.tv_gold)).setText("+" + this.f9863);
        delayDismiss(2000L);
    }
}
