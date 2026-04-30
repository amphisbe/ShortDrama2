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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class FragmentRankBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f11515L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f11516ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11517;

    public static FragmentRankBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentRankBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_rank, null, false, obj);
    }

    @NonNull
    public static FragmentRankBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentRankBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentRankBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11516ill = pageRefreshLayout;
        this.f11517 = recyclerView;
    }

    public static FragmentRankBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentRankBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_rank, viewGroup, z, obj);
    }

    public static FragmentRankBinding IL1Iii(View view, Object obj) {
        return (FragmentRankBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_rank);
    }

    public static FragmentRankBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
