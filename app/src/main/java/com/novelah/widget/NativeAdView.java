package com.novelah.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.nativeMopub.MaxNative;
import com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil;
import com.ruite.ad.utils.ReadUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class NativeAdView<T> extends LinearLayout implements LifecycleOwner {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RelativeLayout f13258IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public LifecycleRegistry f13259L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public RelativeLayout f13260LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f13261ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object f13262;

    public NativeAdView(Context context) {
        super(context);
        this.f13259L11 = new LifecycleRegistry(this);
        this.f13261ill = context;
        I1I(context);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void destory() {
    }

    private void ILil() {
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Change_Orientation_Event).mo15763IL(this, new Observer() { // from class: com.novelah.widget.丨iI丨丨LLl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f29108IL1Iii.m8593IL(obj);
            }
        });
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f13259L11;
    }

    public T getmNativeAd() {
        return (T) this.f13262;
    }

    private void I1I(Context context) {
        LayoutInflater.from(context).inflate(R$layout.item_native_ad_all_platfrom_layout, (ViewGroup) this, true);
    }

    public final void Ilil() {
        findViewById(R$id.il_native_admob).setVisibility(8);
        findViewById(R$id.il_native_pubnative).setVisibility(8);
        findViewById(R$id.il_native_one_image).setVisibility(8);
        findViewById(R$id.il_native_three_image).setVisibility(8);
        findViewById(R$id.il_native_big_image).setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_nativead_mopub_or_pangle);
        linearLayout.removeAllViews();
        linearLayout.setVisibility(8);
        this.f13260LlIl = (RelativeLayout) findViewById(R$id.rl_left_click);
        this.f13258IIiI = (RelativeLayout) findViewById(R$id.rl_right_click);
        MaxNative showNativeAds = NativeMoPubAdByOneUtil.getInstance().getShowNativeAds(getContext(), GoogleADConstant.NOVEL_UNITE_NATIVE);
        if (showNativeAds != null) {
            AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(GoogleADConstant.NOVEL_UNITE_NATIVE);
            if (AppLovinMediationProvider.MAX.equals(showNativeAds.platform)) {
                MaxNativeAdView maxNativeAdView = showNativeAds.adView;
                if (maxNativeAdView != null) {
                    try {
                        if (maxNativeAdView.getParent() != null) {
                            ((ViewGroup) showNativeAds.adView.getParent()).removeView(showNativeAds.adView);
                        }
                        linearLayout.addView(showNativeAds.adView);
                        linearLayout.setVisibility(0);
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            }
            if (PAGMConst.ADN_NAME_PANGLE.equals(showNativeAds.platform)) {
                try {
                    if (showNativeAds.pagNativeAd != null) {
                        NativePangleAdView nativePangleAdView = new NativePangleAdView(this.f13261ill);
                        nativePangleAdView.setPangleNativeAd(showNativeAds.pagNativeAd, adListPositionResponse);
                        if (nativePangleAdView.getParent() != null) {
                            ((ViewGroup) nativePangleAdView.getParent()).removeAllViews();
                        }
                        linearLayout.addView(nativePangleAdView);
                        linearLayout.setVisibility(0);
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            String str = showNativeAds.platform;
            if ("admob" == str) {
                if (showNativeAds.admobNativeAd != null && (this.f13261ill instanceof Activity)) {
                    View admobNativeView = NativeMoPubAdByOneUtil.getInstance().getAdmobNativeView((Activity) this.f13261ill, showNativeAds.admobNativeAd, Boolean.FALSE);
                    if (admobNativeView.getParent() != null) {
                        ((ViewGroup) admobNativeView.getParent()).removeAllViews();
                    }
                    linearLayout.addView(admobNativeView);
                    linearLayout.setVisibility(0);
                    return;
                }
                return;
            }
            if ("TopOn".equals(str) && showNativeAds.topOnNativeAd != null) {
                NativeTopOnAdView nativeTopOnAdView = new NativeTopOnAdView(this.f13261ill);
                nativeTopOnAdView.setTopOnNativeAd(showNativeAds.topOnNativeAd, adListPositionResponse);
                if (nativeTopOnAdView.getParent() != null) {
                    ((ViewGroup) nativeTopOnAdView.getParent()).removeView(showNativeAds.adView);
                }
                linearLayout.addView(nativeTopOnAdView);
                linearLayout.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final /* synthetic */ void m8593IL(Object obj) {
        if (ReadUtils.isHorizontal()) {
            RelativeLayout relativeLayout = this.f13260LlIl;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            RelativeLayout relativeLayout2 = this.f13258IIiI;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout3 = this.f13260LlIl;
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(8);
        }
        RelativeLayout relativeLayout4 = this.f13258IIiI;
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8594lLi1LL() {
        Ilil();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f13259L11.setCurrentState(Lifecycle.State.CREATED);
        ILil();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f13259L11.setCurrentState(Lifecycle.State.DESTROYED);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            this.f13259L11.handleLifecycleEvent(Lifecycle.Event.ON_START);
            this.f13259L11.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        } else {
            if (i != 8 && i != 4) {
                return;
            }
            this.f13259L11.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            this.f13259L11.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
    }

    public NativeAdView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13259L11 = new LifecycleRegistry(this);
        this.f13261ill = context;
        I1I(context);
    }

    public NativeAdView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13259L11 = new LifecycleRegistry(this);
        this.f13261ill = context;
        I1I(context);
    }
}
