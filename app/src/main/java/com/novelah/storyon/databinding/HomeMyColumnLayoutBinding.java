package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class HomeMyColumnLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11617IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f11618L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28580LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11619LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RecyclerView f11620ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11621lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f11622;

    public static HomeMyColumnLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (HomeMyColumnLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.home_my_column_layout, null, false, obj);
    }

    @NonNull
    public static HomeMyColumnLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static HomeMyColumnLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public HomeMyColumnLayoutBinding(Object obj, View view, int i, RecyclerView recyclerView, RelativeLayout relativeLayout, RecyclerView recyclerView2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f11620ill = recyclerView;
        this.f11622 = relativeLayout;
        this.f11618L11 = recyclerView2;
        this.f11619LlIl = uicompTitleBarWhiteBgBinding;
        this.f11617IIiI = textView;
        this.f11621lliiI1 = textView2;
    }

    public static HomeMyColumnLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (HomeMyColumnLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.home_my_column_layout, viewGroup, z, obj);
    }

    public static HomeMyColumnLayoutBinding IL1Iii(View view, Object obj) {
        return (HomeMyColumnLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.home_my_column_layout);
    }

    public static HomeMyColumnLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
