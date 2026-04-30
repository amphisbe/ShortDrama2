package com.novelah.widget.dialog;

import android.app.Activity;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class CollectCardExplainDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ImageView f13369L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13370LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13371ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13372;

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_collect_card_explain;
    }

    public void initData() {
        this.f13372.setText(Html.fromHtml(this.f13370LlIl));
    }

    public void initListener() {
        this.f13369L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.丨丨LLlI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13684ill.m8666lLi1LL(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13371ill;
        if (activity == null || activity.isDestroyed() || this.f13371ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    public CollectCardExplainDialog(Activity activity, String str) {
        super(activity);
        this.f13371ill = activity;
        this.f13370LlIl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* synthetic */ void m8666lLi1LL(View view) {
        dismiss();
    }

    public void initView() {
        this.f13372 = (TextView) findViewById(R$id.tv_html);
        this.f13369L11 = (ImageView) findViewById(R$id.iv_close_dialog);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        initView();
        initListener();
        initData();
        if (this.f13370LlIl == null) {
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
