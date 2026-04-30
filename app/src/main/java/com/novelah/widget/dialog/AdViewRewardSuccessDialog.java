package com.novelah.widget.dialog;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class AdViewRewardSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13347L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13348ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f13349;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdViewRewardSuccessDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_ad_viewing_rewards_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_ok);
        TextView textView2 = (TextView) findViewById(R$id.tv_reward_gold);
        if (this.f13349) {
            textView2.setText(this.f13348ill.getString(R$string.view_reward_tips, this.f13347L11));
        } else {
            textView2.setText(this.f13348ill.getString(R$string.view_reward_success, this.f13347L11));
        }
        textView.setOnClickListener(new IL1Iii());
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13348ill;
        if (activity == null || activity.isDestroyed() || this.f13348ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public AdViewRewardSuccessDialog(Activity activity, String str, boolean z) {
        super(activity);
        this.f13348ill = activity;
        this.f13347L11 = str;
        this.f13349 = z;
    }
}
