package com.novelah.page.offerTask;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.IiL;
import com.bumptech.glide.L11I;
import com.example.mvvm.utils.AppUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.key.LiveDataConst;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.GetHomePageTaskInfoResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3166Lil;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.safedk.android.utils.Logger;
import ii1IlLLL.IL;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class OfferTaskInfoDialog extends CenterPopupView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f9140L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String[] f9141LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f9142ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public GetHomePageTaskInfoResp f9143;

    public class IL1Iii implements View.OnClickListener {
        public IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OfferTaskInfoDialog.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ void m7831iILLL1(Object obj) {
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
        return R$layout.dialog_offertask_layout;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 0, PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f9142ill;
        if (activity == null || activity.isDestroyed() || this.f9142ill.isFinishing()) {
            return null;
        }
        return super.show();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m7833il(Activity activity, String str) {
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        try {
            Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, launchIntentForPackage);
            }
        } catch (Exception unused) {
        }
    }

    public OfferTaskInfoDialog(Activity activity, GetHomePageTaskInfoResp getHomePageTaskInfoResp, String str) {
        super(activity);
        this.f9141LlIl = new String[]{"com.pointsculture.funcrush", "com.read.readtool"};
        this.f9142ill = activity;
        this.f9143 = getHomePageTaskInfoResp;
        this.f9140L11 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m7829IiL(View view) {
        if (!AbstractC3169il.I1I(view.getId()) && !TextUtils.isEmpty(this.f9140L11) && !TextUtils.isEmpty(this.f9143.getDownloadUrl())) {
            JavaToKotlinNet.INSTANCE.saveOfferTaskDoing(this.f9140L11, new J2KCallBack() { // from class: com.novelah.page.offerTask.Lil
                @Override // com.novelah.net.J2KCallBack
                public final void backT(Object obj) {
                    OfferTaskInfoDialog.m7831iILLL1(obj);
                }
            });
            AppUtils.INSTANCE.startBrowser(this.f9143.getDownloadUrl(), this.f9142ill);
            p2691lIii.IL1Iii.IL1Iii(LiveDataConst.ChangTaskState.name()).I1I(this.f9140L11);
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m7830L11I(View view) {
        if (!AbstractC3169il.I1I(view.getId()) && !TextUtils.isEmpty(this.f9143.getTaskPackageName())) {
            if (AbstractC3166Lil.I1I(this.f9142ill, this.f9143.getTaskPackageName())) {
                m7833il(this.f9142ill, this.f9143.getTaskPackageName());
                dismiss();
                return;
            }
            if (!Arrays.asList(this.f9141LlIl).contains(this.f9143.getTaskPackageName())) {
                if (Build.VERSION.SDK_INT > 29) {
                    if (!TextUtils.isEmpty(this.f9140L11) && !TextUtils.isEmpty(this.f9143.getDownloadUrl())) {
                        AppUtils.INSTANCE.startBrowser(this.f9143.getDownloadUrl(), this.f9142ill);
                        dismiss();
                        return;
                    }
                    return;
                }
                ILLIi.ILil(this.f9142ill, R$string.please_install_app);
                return;
            }
            ILLIi.ILil(this.f9142ill, R$string.please_install_app);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        String str;
        String taskDetails;
        super.onCreate();
        if (this.f9143 == null) {
            dismiss();
            return;
        }
        ImageView imageView = (ImageView) findViewById(R$id.iv_dlg_offer_close);
        ImageView imageView2 = (ImageView) findViewById(R$id.iv_offertask_icon);
        TextView textView = (TextView) findViewById(R$id.tv_offer_coin);
        TextView textView2 = (TextView) findViewById(R$id.tv_offer_info);
        TextView textView3 = (TextView) findViewById(R$id.tv_download);
        TextView textView4 = (TextView) findViewById(R$id.tv_open);
        String taskImage = "";
        if (TextUtils.isEmpty(this.f9143.getRewardGold())) {
            str = "";
        } else {
            str = this.f9143.getRewardGold() + "<font><small><small><small>" + AppUtils.INSTANCE.getString(this.f9142ill, R$string.points) + "</small></small></small></font>";
        }
        textView.setText(Html.fromHtml(str));
        if (TextUtils.isEmpty(this.f9143.getTaskDetails())) {
            taskDetails = "";
        } else {
            taskDetails = this.f9143.getTaskDetails();
        }
        textView2.setText(Html.fromHtml(taskDetails));
        imageView.setOnClickListener(new IL1Iii());
        Activity activity = this.f9142ill;
        if (activity != null && !activity.isDestroyed()) {
            L11I l11iIIlLiL = com.bumptech.glide.ILil.iIlLiL(this.f9142ill);
            if (!TextUtils.isEmpty(this.f9143.getTaskImage())) {
                taskImage = this.f9143.getTaskImage();
            }
            ((IiL) ((IiL) l11iIIlLiL.m4203ILl(taskImage).m139951(2131231472)).Lil(2131231472)).m4194iLI(imageView2);
        }
        if (!TextUtils.isEmpty(this.f9143.getTaskPackageName())) {
            if (AbstractC3166Lil.I1I(this.f9142ill, this.f9143.getTaskPackageName())) {
                textView4.setBackground(ContextCompat.getDrawable(this.f9142ill, R$drawable.shape_offer_blue_c5));
            } else if (!Arrays.asList(this.f9141LlIl).contains(this.f9143.getTaskPackageName()) && Build.VERSION.SDK_INT > 29) {
                textView4.setBackground(ContextCompat.getDrawable(this.f9142ill, R$drawable.shape_offer_blue_c5));
            } else {
                textView4.setBackground(ContextCompat.getDrawable(this.f9142ill, R$drawable.shape_offer_gray_c5));
            }
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.offerTask.lIi丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9146ill.m7829IiL(view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.offerTask.IL丨丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9137ill.m7830L11I(view);
            }
        });
    }
}
