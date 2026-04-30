package com.lxj.xpopup.impl;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.transition.MaterialFade;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LoadingPopupView extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f8214IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public View f8215L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public View f8216LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Style f8217ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public CharSequence f8218lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8219;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!LoadingPopupView.this.f8214IIiI) {
                TransitionManager.beginDelayedTransition(((CenterPopupView) LoadingPopupView.this).centerPopupContainer, new TransitionSet().setDuration(LoadingPopupView.this.getAnimationDuration()).addTransition(new MaterialFade()).addTransition(new ChangeBounds()));
            }
            if (LoadingPopupView.this.f8218lliiI1 == null || LoadingPopupView.this.f8218lliiI1.length() == 0) {
                lLi1LL.m7375L111(LoadingPopupView.this.f8219, false);
            } else {
                lLi1LL.m7375L111(LoadingPopupView.this.f8219, true);
                if (LoadingPopupView.this.f8219 != null) {
                    LoadingPopupView.this.f8219.setText(LoadingPopupView.this.f8218lliiI1);
                }
            }
            if (LoadingPopupView.this.f8217ill == Style.Spinner) {
                lLi1LL.m7375L111(LoadingPopupView.this.f8215L11, false);
                lLi1LL.m7375L111(LoadingPopupView.this.f8216LlIl, true);
            } else {
                lLi1LL.m7375L111(LoadingPopupView.this.f8215L11, true);
                lLi1LL.m7375L111(LoadingPopupView.this.f8216LlIl, false);
            }
        }
    }

    public enum Style {
        Spinner,
        ProgressBar
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m7344Ll1() {
        post(new IL1Iii());
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i != 0 ? i : R$layout._xpopup_center_impl_loading;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f8219 = (TextView) findViewById(R$id.tv_title);
        this.f8215L11 = findViewById(R$id.loadProgress);
        this.f8216LlIl = findViewById(R$id.loadview);
        getPopupImplView().setElevation(10.0f);
        if (this.bindLayoutId == 0) {
            getPopupImplView().setBackground(lLi1LL.m7374IiL(Color.parseColor("#212121"), this.popupInfo.f8117ILl));
        }
        m7344Ll1();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        this.f8214IIiI = true;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        this.f8214IIiI = false;
    }
}
