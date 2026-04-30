package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class FragmentTypeNovelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f11563L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f11564LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11565ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11566;

    public static FragmentTypeNovelBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTypeNovelBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_type_novel, null, false, obj);
    }

    @NonNull
    public static FragmentTypeNovelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentTypeNovelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentTypeNovelBinding(Object obj, View view, int i, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11565ill = frameLayout;
        this.f11566 = pageRefreshLayout;
        this.f11563L11 = recyclerView;
    }

    public static FragmentTypeNovelBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentTypeNovelBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_type_novel, viewGroup, z, obj);
    }

    public static FragmentTypeNovelBinding IL1Iii(View view, Object obj) {
        return (FragmentTypeNovelBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_type_novel);
    }

    public static FragmentTypeNovelBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
