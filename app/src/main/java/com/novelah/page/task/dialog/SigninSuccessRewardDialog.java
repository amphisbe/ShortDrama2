package com.novelah.page.task.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.safedk.android.utils.Logger;
import ii1IlLLL.I1I;
import p131iI1II.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SigninSuccessRewardDialog extends CenterPopupView {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9859ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public SignInSuccessfullyResponse.ChipBean f9860;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SigninSuccessRewardDialog.this.dismiss();
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_signin_success_reward_layout;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8233iILLL1(Activity activity, IL il2, SignInSuccessfullyResponse.ChipBean chipBean) {
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(activity);
        Boolean bool = Boolean.FALSE;
        c0067IL1Iii.Ilil(bool).m2537IL(bool).iIi1(il2).ILil(new SigninSuccessRewardDialog(activity, chipBean)).show();
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new ii1IlLLL.IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9859ill;
        if (activity == null || activity.isDestroyed() || this.f9859ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public SigninSuccessRewardDialog(Activity activity, SignInSuccessfullyResponse.ChipBean chipBean) {
        super(activity);
        this.f9859ill = activity;
        this.f9860 = chipBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* synthetic */ void m8234lLi1LL(View view) {
        if (AbstractC3169il.ILil()) {
            return;
        }
        Activity activity = this.f9859ill;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, H5Activity.INSTANCE.getIntent(activity, this.f9860.url, MainConstant.INTERNAL_JUMP));
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(R$id.iv_dlg_close);
        TextView textView = (TextView) findViewById(R$id.tv_ok);
        TextView textView2 = (TextView) findViewById(R$id.tv_tips);
        String string = this.f9859ill.getString(R$string.get_reward_chips1);
        String str = " " + this.f9860.quantity + " ";
        SpannableString spannableString = new SpannableString(str);
        SpannableString spannableString2 = new SpannableString(this.f9859ill.getString(R$string.get_reward_chips2));
        spannableString.setSpan(new AbsoluteSizeSpan(24, true), 0, str.length(), 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7AE1A")), 0, str.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#F7AE1A")), 0, this.f9859ill.getString(R$string.get_reward_chips2).length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append((CharSequence) spannableString2);
        textView2.setText(spannableStringBuilder);
        textView.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19602ill.m8234lLi1LL(view);
            }
        });
        imageView.setOnClickListener(new IL1Iii());
    }
}
