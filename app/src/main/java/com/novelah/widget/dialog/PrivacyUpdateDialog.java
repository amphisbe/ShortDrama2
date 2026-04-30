package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.util.lLi1LL;
import com.novelah.net.request.AgreePrivacyUpdateReq;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeRepository;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.b0.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PrivacyUpdateDialog extends BaseBottomPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13544IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f13545L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13546LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public HomeRepository f13547ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Activity f13548;

    public class IL1Iii extends WebViewClient {
        public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public IL1Iii() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (PrivacyUpdateDialog.this.f13548 == null || PrivacyUpdateDialog.this.f13548.isDestroyed() || PrivacyUpdateDialog.this.f13548.isFinishing()) {
                return true;
            }
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(PrivacyUpdateDialog.this.f13548, H5Activity.INSTANCE.getIntent(PrivacyUpdateDialog.this.f13548, str));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ILL(View view) {
        this.f13545L11 = true;
        dismiss();
        Activity activity = this.f13548;
        if (activity == null || activity.isDestroyed() || this.f13548.isFinishing()) {
            return;
        }
        this.f13548.finish();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_privacy_update;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public /* synthetic */ void m8728Ll1(View view) {
        Activity activity = this.f13548;
        if (activity != null && !activity.isDestroyed() && !this.f13548.isFinishing()) {
            this.f13547ill.agreePrivacyUpdate(new AgreePrivacyUpdateReq());
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m8730lIiI(Activity activity, String str, String str2) {
        IL1Iii.C0067IL1Iii c0067IL1IiiM2545lLi1LL = new IL1Iii.C0067IL1Iii(activity).m2545lLi1LL(false);
        Boolean bool = Boolean.FALSE;
        c0067IL1IiiM2545lLi1LL.m2537IL(bool).Ilil(bool).ILil(new PrivacyUpdateDialog(activity, str, str2)).show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13548;
        if (activity == null) {
            return null;
        }
        if (androidx.activity.Ll1.IL1Iii(activity)) {
            Activity activity2 = this.f13548;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    public PrivacyUpdateDialog(Activity activity, String str, String str2) {
        super(activity);
        this.f13547ill = new HomeRepository();
        this.f13548 = activity;
        this.f13544IIiI = str;
        this.f13546LlIl = str2;
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return (int) (lLi1LL.m7382lIlii(getContext()) * 1.0f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_reject);
        TextView textView2 = (TextView) findViewById(R$id.tv_agree);
        TextView textView3 = (TextView) findViewById(R$id.tv_title);
        WebView webView = (WebView) findViewById(R$id.v_webview);
        if (!TextUtils.isEmpty(this.f13544IIiI)) {
            textView3.setText(this.f13544IIiI);
        }
        if (!TextUtils.isEmpty(this.f13546LlIl)) {
            webView.loadDataWithBaseURL(null, this.f13546LlIl, "text/html", a.R1, null);
        }
        webView.setWebViewClient(new IL1Iii());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.i丨1I1I1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13629ill.ILL(view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.iI丨1LI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13621ill.m8728Ll1(view);
            }
        });
    }
}
