package com.novelah.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.example.mvvm.mmkv.MMKVUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.key.AppConstant;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class RequestPolicyDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public com.novelah.util.LlLI1 f8502L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f8503ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public ILil f8504;

    public class IL1Iii extends com.novelah.util.LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TextView f27832IL1Iii;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(long j, long j2, TextView textView) {
            super(j, j2);
            this.f27832IL1Iii = textView;
        }

        @Override // com.novelah.util.LlLI1
        public void onFinish() {
            this.f27832IL1Iii.setText(RequestPolicyDialog.this.getContext().getString(R$string.Agree));
            this.f27832IL1Iii.setBackground(ContextCompat.getDrawable(RequestPolicyDialog.this.f8503ill, R$drawable.btn_bg_policy_blue));
            this.f27832IL1Iii.setEnabled(true);
        }

        @Override // com.novelah.util.LlLI1
        public void onTick(long j) {
            this.f27832IL1Iii.setText(RequestPolicyDialog.this.getContext().getString(R$string.Agree) + "(" + (j / 1000) + ")");
        }
    }

    public interface ILil {
        void IL1Iii();
    }

    public RequestPolicyDialog(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_policy_request;
    }

    public RequestPolicyDialog(Activity activity, ILil iLil) {
        super(activity);
        this.f8503ill = activity;
        this.f8504 = iLil;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        com.novelah.util.LlLI1 llLI1 = this.f8502L11;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        super.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m7440IiL(View view) {
        dismiss();
        this.f8504.IL1Iii();
        MMKVUtils.INSTANCE.putBoolean(AppConstant.AGREE_COLLECT_PHOTO, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m7441L11I(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_ok);
        TextView textView2 = (TextView) findViewById(R$id.tv_cancel);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8489ill.m7440IiL(view);
            }
        });
        textView.setEnabled(false);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8495ill.m7441L11I(view);
            }
        });
        textView.setBackground(ContextCompat.getDrawable(this.f8503ill, R$drawable.btn_bg_policy_gray));
        IL1Iii iL1Iii = new IL1Iii(4000L, 1000L, textView);
        this.f8502L11 = iL1Iii;
        iL1Iii.start();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        return super.show();
    }
}
