package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ActivityH5Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10291IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final PageRefreshLayout f10292L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final WebView f28277LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ProgressBar f10293LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f10294iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10295ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeBinding f10296lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10297;

    public static ActivityH5Binding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityH5Binding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_h5, null, false, obj);
    }

    @NonNull
    public static ActivityH5Binding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityH5Binding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityH5Binding(Object obj, View view, int i, FrameLayout frameLayout, LinearLayout linearLayout, PageRefreshLayout pageRefreshLayout, ProgressBar progressBar, LinearLayout linearLayout2, UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding, WebView webView) {
        super(obj, view, i);
        this.f10295ill = frameLayout;
        this.f10297 = linearLayout;
        this.f10292L11 = pageRefreshLayout;
        this.f10293LlIl = progressBar;
        this.f10291IIiI = linearLayout2;
        this.f10296lliiI1 = uicompTitleBarWhiteBgHomeBinding;
        this.f28277LLL = webView;
    }

    public static ActivityH5Binding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityH5Binding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_h5, viewGroup, z, obj);
    }

    public static ActivityH5Binding IL1Iii(View view, Object obj) {
        return (ActivityH5Binding) ViewDataBinding.bind(obj, view, R$layout.activity_h5);
    }

    public static ActivityH5Binding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
