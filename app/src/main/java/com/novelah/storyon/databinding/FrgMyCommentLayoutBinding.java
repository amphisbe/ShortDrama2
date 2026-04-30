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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class FrgMyCommentLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f11580L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f11581ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11582;

    public static FrgMyCommentLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FrgMyCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.frg_my_comment_layout, null, false, obj);
    }

    @NonNull
    public static FrgMyCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FrgMyCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FrgMyCommentLayoutBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11581ill = pageRefreshLayout;
        this.f11582 = recyclerView;
    }

    public static FrgMyCommentLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FrgMyCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.frg_my_comment_layout, viewGroup, z, obj);
    }

    public static FrgMyCommentLayoutBinding IL1Iii(View view, Object obj) {
        return (FrgMyCommentLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.frg_my_comment_layout);
    }

    public static FrgMyCommentLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
