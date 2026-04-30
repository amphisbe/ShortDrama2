package com.novelah.widget.dialog;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.CouponRewardsMessageResp;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.novelah.util.LoginUtil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class GetRewardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public CouponRewardsMessageResp f13430L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13431ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ImageView f13432;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_get_reward;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m8686L11I(View view) {
        if (LoginUtil.INSTANCE.isLogin(this.f13431ill)) {
            if (TextUtils.isEmpty(this.f13430L11.getDiscount())) {
                HomeActivity.INSTANCE.openWithTag(this.f13431ill, HomeActivity.Tab_Me);
            } else {
                H5Activity.INSTANCE.open(this.f13431ill, AbstractC0675.ILil(MainConstant.APP_H5_COUPON), "coupon");
            }
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13431ill;
        if (activity == null || activity.isDestroyed() || this.f13431ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m8689il(Object obj) {
        if (TextUtils.isEmpty(this.f13430L11.getDiscount())) {
            HomeActivity.INSTANCE.openWithTag(this.f13431ill, HomeActivity.Tab_Me);
        } else {
            H5Activity.INSTANCE.open(this.f13431ill, AbstractC0675.ILil(MainConstant.APP_H5_COUPON), "coupon");
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8685IiL(View view) {
        dismiss();
        throw null;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (lLi1LL.m7383llL1ii(getContext()) * 0.8f);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 0.9f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(R$id.iv_close);
        this.f13432 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LLL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13501ill.m8685IiL(view);
            }
        });
        if (this.f13430L11 == null) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_coupon);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R$id.rl_jifen);
        TextView textView = (TextView) findViewById(R$id.tv_get);
        TextView textView2 = (TextView) findViewById(R$id.tv_discount);
        TextView textView3 = (TextView) findViewById(R$id.tv_jifen);
        TextView textView4 = (TextView) findViewById(R$id.tv_date);
        if (TextUtils.isEmpty(this.f13430L11.getDiscount())) {
            relativeLayout.setVisibility(8);
            textView4.setVisibility(8);
        } else {
            relativeLayout.setVisibility(0);
            textView2.setText(this.f13430L11.getDiscount());
            textView4.setText(this.f13430L11.getOverTime());
        }
        if (TextUtils.isEmpty(this.f13430L11.getGold())) {
            relativeLayout2.setVisibility(8);
        } else {
            relativeLayout2.setVisibility(0);
            textView3.setText(this.f13430L11.getGold());
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.iI1i丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13616ill.m8686L11I(view);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Login_Success).mo15763IL(this, new Observer() { // from class: com.novelah.widget.dialog.I1L丨11L
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28985IL1Iii.m8689il(obj);
            }
        });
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
