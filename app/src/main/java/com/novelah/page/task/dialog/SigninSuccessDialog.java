package com.novelah.page.task.dialog;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.key.LiveDataConst;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC3169il;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class SigninSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f9855L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9856ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f9857;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractC3169il.I1I(view.getId())) {
                return;
            }
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.TaskCenterSignInEnd.name()).I1I(null);
            SigninSuccessDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_signin_success_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9856ill;
        if (activity == null || activity.isDestroyed() || this.f9856ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_ok);
        TextView textView2 = (TextView) findViewById(R$id.tv_sign_gold);
        TextView textView3 = (TextView) findViewById(R$id.tv_tips);
        textView2.setText(this.f9857);
        if (!TextUtils.isEmpty(this.f9855L11)) {
            textView3.setText(new p081LllI.IL().m2853IL(this.f9855L11));
        }
        textView.setOnClickListener(new IL1Iii());
    }
}
