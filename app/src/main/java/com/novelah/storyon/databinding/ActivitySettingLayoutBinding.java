package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivitySettingLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10474IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f10475L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10476LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10477ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f10478lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f10479;

    public static ActivitySettingLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySettingLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_setting_layout, null, false, obj);
    }

    @NonNull
    public static ActivitySettingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySettingLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivitySettingLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, LinearLayout linearLayout, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding) {
        super(obj, view, i);
        this.f10477ill = frameLayout;
        this.f10479 = pageRefreshLayout;
        this.f10475L11 = recyclerView;
        this.f10476LlIl = linearLayout;
        this.f10474IIiI = uicompTitleBarWhiteBgBinding;
    }

    public static ActivitySettingLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivitySettingLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_setting_layout, viewGroup, z, obj);
    }

    public static ActivitySettingLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivitySettingLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_setting_layout);
    }

    public static ActivitySettingLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
