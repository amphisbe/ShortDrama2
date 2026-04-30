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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class LayoutOnlyRecycleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f12512L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f12513ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f12514;

    public static LayoutOnlyRecycleBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (LayoutOnlyRecycleBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.layout_only_recycle, null, false, obj);
    }

    @NonNull
    public static LayoutOnlyRecycleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutOnlyRecycleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public LayoutOnlyRecycleBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f12513ill = pageRefreshLayout;
        this.f12514 = recyclerView;
    }

    public static LayoutOnlyRecycleBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutOnlyRecycleBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.layout_only_recycle, viewGroup, z, obj);
    }

    public static LayoutOnlyRecycleBinding IL1Iii(View view, Object obj) {
        return (LayoutOnlyRecycleBinding) ViewDataBinding.bind(obj, view, R$layout.layout_only_recycle);
    }

    public static LayoutOnlyRecycleBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
