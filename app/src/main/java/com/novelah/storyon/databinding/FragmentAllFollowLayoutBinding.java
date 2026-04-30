package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentAllFollowLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f11305L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f11306ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11307;

    public static FragmentAllFollowLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAllFollowLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_all_follow_layout, null, false, obj);
    }

    @NonNull
    public static FragmentAllFollowLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentAllFollowLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentAllFollowLayoutBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11306ill = pageRefreshLayout;
        this.f11307 = recyclerView;
    }

    public static FragmentAllFollowLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAllFollowLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_all_follow_layout, viewGroup, z, obj);
    }

    public static FragmentAllFollowLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentAllFollowLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_all_follow_layout);
    }

    public static FragmentAllFollowLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
