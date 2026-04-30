package com.novelah.page.task.dialog;

import android.app.Activity;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.smartdigimkt.b0.a;
import ii1IlLLL.I1I;
import ii1IlLLL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TaskShiWanRulesDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f9894L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f9895LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9896ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public WebView f9897;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_shiwan_rules_layou;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.ScaleAlphaFromCenter);
    }

    public void initData() {
        this.f9897.loadDataWithBaseURL(null, this.f9895LlIl, "text/html", a.R1, null);
    }

    public void initListener() {
        this.f9894L11.setOnClickListener(new View.OnClickListener() { // from class: 丨I丨I.Lil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f19609ill.m8255lLi1LL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9896ill;
        if (activity == null || activity.isDestroyed() || this.f9896ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public TaskShiWanRulesDialog(Activity activity, String str) {
        super(activity);
        this.f9896ill = activity;
        this.f9895LlIl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* synthetic */ void m8255lLi1LL(View view) {
        dismiss();
    }

    public void initView() {
        this.f9897 = (WebView) findViewById(R$id.v_webview);
        this.f9894L11 = (ImageView) findViewById(R$id.iv_close_dialog);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f9895LlIl == null) {
            dismiss();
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
