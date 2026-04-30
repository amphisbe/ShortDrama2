package com.novelah.util.splashAD;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.IiL;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.novelah.net.response.OpenScreenAdvResponse;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LlLI1;
import com.ruite.ad.utils.SPUtils;
import ii1IlLLL.IL;
import java.io.File;
import p143l1IIi1.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class SplashAdDialog extends FullScreenPopupView {

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static boolean f13107li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Activity f13108I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public LlLI1 f13109ILLIi;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IL f13110iI1iI;

    public class IL1Iii extends LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ TextView f28905IL1Iii;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(long j, long j2, TextView textView) {
            super(j, j2);
            this.f28905IL1Iii = textView;
        }

        @Override // com.novelah.util.LlLI1
        public void onFinish() {
            this.f28905IL1Iii.setText(String.format(SplashAdDialog.this.f13108I1L11L.getString(R$string.skip) + " (%d)", 0));
            if (SplashAdDialog.this.f13110iI1iI != null) {
                SplashAdDialog.this.f13110iI1iI.userCancelShow();
            }
        }

        @Override // com.novelah.util.LlLI1
        public void onTick(long j) {
            this.f28905IL1Iii.setText(String.format(SplashAdDialog.this.f13108I1L11L.getString(R$string.skip) + " (%d)", Integer.valueOf((int) (j / 1000))));
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_splash_ad;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    @Override // com.lxj.xpopup.impl.FullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    public ii1IlLLL.I1I getPopupAnimator() {
        return new IL(getPopupContentView(), 100, PopupAnimation.TranslateAlphaFromRight);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13108I1L11L;
        if (activity == null || activity.isDestroyed() || this.f13108I1L11L.isFinishing()) {
            return null;
        }
        f13107li11 = true;
        return super.show();
    }

    public SplashAdDialog(Activity activity, IL il2) {
        super(activity);
        this.f13108I1L11L = activity;
        this.f13110iI1iI = il2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8556IiL(View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        IL il2 = this.f13110iI1iI;
        if (il2 != null) {
            il2.userCancelShow();
        } else {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m8557L11I(View view) {
        IL il2;
        if (!AbstractC3169il.I1I(view.getId()) && (il2 = this.f13110iI1iI) != null) {
            il2.onClick();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        LlLI1 llLI1 = this.f13109ILLIi;
        if (llLI1 != null) {
            llLI1.cancel();
        }
        f13107li11 = false;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void doAfterShow() {
        super.doAfterShow();
        IL il2 = this.f13110iI1iI;
        if (il2 != null) {
            il2.afterShow();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        int openScreenShowTime;
        Activity activity;
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_close);
        ImageView imageView = (ImageView) findViewById(R$id.iv_ad);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.util.splashAD.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13105ill.m8556IiL(view);
            }
        });
        String string = SPUtils.getString(MainConstant.Splash_AD_Cache_Img_Path, "");
        if (!string.isEmpty() && (activity = this.f13108I1L11L) != null && !activity.isDestroyed() && new File(string).exists()) {
            ((IiL) ((IiL) com.bumptech.glide.ILil.iIlLiL(this.f13108I1L11L).ILL(new File(string)).m13984iil1(true)).m13976L11I(ILL.f30920ILil)).m4194iLI(imageView);
        } else {
            this.f13110iI1iI.splashAdClose();
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.util.splashAD.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13106ill.m8557L11I(view);
            }
        });
        OpenScreenAdvResponse openScreenAdvResponse = null;
        try {
            String string2 = SPUtils.getString(MainConstant.Splash_AD_Last_Json, "");
            com.google.gson.I1I i1i = new com.google.gson.I1I();
            if (!string2.isEmpty()) {
                openScreenAdvResponse = (OpenScreenAdvResponse) i1i.m6853Ll1(string2, OpenScreenAdvResponse.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (openScreenAdvResponse != null) {
            openScreenShowTime = openScreenAdvResponse.getOpenScreenShowTime();
        } else {
            openScreenShowTime = 5;
        }
        IL1Iii iL1Iii = new IL1Iii(openScreenShowTime * 1000, 1000L, textView);
        this.f13109ILLIi = iL1Iii;
        iL1Iii.start();
    }
}
