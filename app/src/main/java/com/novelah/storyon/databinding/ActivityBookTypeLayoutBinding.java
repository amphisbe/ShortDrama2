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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ActivityBookTypeLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10193IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10194L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f10195LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10196ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f10197lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f10198;

    public static ActivityBookTypeLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityBookTypeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_book_type_layout, null, false, obj);
    }

    @NonNull
    public static ActivityBookTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityBookTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityBookTypeLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, LinearLayout linearLayout, RecyclerView recyclerView, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding) {
        super(obj, view, i);
        this.f10196ill = frameLayout;
        this.f10198 = pageRefreshLayout;
        this.f10194L11 = linearLayout;
        this.f10195LlIl = recyclerView;
        this.f10193IIiI = uicompTitleBarWhiteBgBinding;
    }

    public static ActivityBookTypeLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityBookTypeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_book_type_layout, viewGroup, z, obj);
    }

    public static ActivityBookTypeLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityBookTypeLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_book_type_layout);
    }

    public static ActivityBookTypeLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
