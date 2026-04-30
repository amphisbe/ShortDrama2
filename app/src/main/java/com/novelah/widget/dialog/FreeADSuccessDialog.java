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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class FreeADSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13427ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13428;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FreeADSuccessDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_free_ad_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13427ill;
        if (activity == null || activity.isDestroyed() || this.f13427ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public FreeADSuccessDialog(Activity activity, int i) {
        super(activity);
        this.f13427ill = activity;
        this.f13428 = i + "";
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_ok);
        ((TextView) findViewById(R$id.tv_reward_gold)).setText(this.f13427ill.getString(R$string.now_free_of_ad, this.f13428));
        textView.setOnClickListener(new IL1Iii());
    }
}
