package com.novelah.widget.dialog;

import android.app.Activity;
import android.os.Handler;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class RewardPointDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13562ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13563;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RewardPointDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_reward_point_layout;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13562ill;
        if (activity == null || activity.isDestroyed() || this.f13562ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public RewardPointDialog(Activity activity, String str) {
        super(activity);
        this.f13562ill = activity;
        this.f13563 = str;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        ((TextView) findViewById(R$id.tv_reward_point)).setText("+ " + this.f13563);
        new Handler().postDelayed(new IL1Iii(), 1000L);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }
}
