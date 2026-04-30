package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.NestedWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class FrgWebPageLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final NestedWebView f11586IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ProgressBar f11587L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeWorkBinding f11588LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11589ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f11590lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11591;

    public static FrgWebPageLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FrgWebPageLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.frg_web_page_layout, null, false, obj);
    }

    @NonNull
    public static FrgWebPageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FrgWebPageLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FrgWebPageLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, ProgressBar progressBar, UicompTitleBarWhiteBgHomeWorkBinding uicompTitleBarWhiteBgHomeWorkBinding, NestedWebView nestedWebView) {
        super(obj, view, i);
        this.f11589ill = frameLayout;
        this.f11591 = pageRefreshLayout;
        this.f11587L11 = progressBar;
        this.f11588LlIl = uicompTitleBarWhiteBgHomeWorkBinding;
        this.f11586IIiI = nestedWebView;
    }

    public static FrgWebPageLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FrgWebPageLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.frg_web_page_layout, viewGroup, z, obj);
    }

    public static FrgWebPageLayoutBinding IL1Iii(View view, Object obj) {
        return (FrgWebPageLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.frg_web_page_layout);
    }

    public static FrgWebPageLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
