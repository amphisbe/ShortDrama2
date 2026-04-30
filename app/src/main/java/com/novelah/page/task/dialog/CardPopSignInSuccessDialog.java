package com.novelah.page.task.dialog;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.page.wordCollectTask.WordCollectTaskActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import ii1IlLLL.IL;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class CardPopSignInSuccessDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ImageView f9836IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f9837L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f9838LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9839ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public RelativeLayout f9840lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public SignInSuccessfullyResponse f9841;

    public class I1I implements View.OnClickListener {
        public I1I() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(CardPopSignInSuccessDialog.this.f9839ill);
            CardPopSignInSuccessDialog.this.dismiss();
        }
    }

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CardPopSignInSuccessDialog.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WordCollectTaskActivity.INSTANCE.open(CardPopSignInSuccessDialog.this.f9839ill);
            CardPopSignInSuccessDialog.this.dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_card_pop_sign_success;
    }

    public void initData() {
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initListener() {
        this.f9836IIiI.setOnClickListener(new IL1Iii());
        this.f9838LlIl.setOnClickListener(new ILil());
        this.f9840lliiI1.setOnClickListener(new I1I());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9839ill;
        if (activity == null || activity.isDestroyed() || this.f9839ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public CardPopSignInSuccessDialog(Activity activity, SignInSuccessfullyResponse signInSuccessfullyResponse) {
        super(activity);
        this.f9839ill = activity;
        this.f9841 = signInSuccessfullyResponse;
    }

    public void initView() {
        this.f9837L11 = (TextView) findViewById(R$id.tv_original_info);
        this.f9838LlIl = (TextView) findViewById(R$id.tv_send);
        this.f9836IIiI = (ImageView) findViewById(R$id.iv_close);
        this.f9840lliiI1 = (RelativeLayout) findViewById(R$id.rl_cover);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        String str;
        super.onCreate();
        initView();
        initListener();
        initData();
        SignInSuccessfullyResponse signInSuccessfullyResponse = this.f9841;
        if (signInSuccessfullyResponse != null && signInSuccessfullyResponse.getCardMap() != null) {
            TextView textView = this.f9837L11;
            StringBuilder sb = new StringBuilder();
            String str2 = "";
            if (TextUtils.isEmpty(this.f9841.getCardMap().cardName)) {
                str = "";
            } else {
                str = this.f9841.getCardMap().cardName;
            }
            sb.append(str);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            if (!TextUtils.isEmpty(this.f9841.getCardMap().cardDate)) {
                str2 = this.f9841.getCardMap().cardDate;
            }
            sb.append(str2);
            textView.setText(sb.toString());
            return;
        }
        dismiss();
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
