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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class FragmentOfferTaskLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f11488L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f11489LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11490ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11491;

    public static FragmentOfferTaskLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentOfferTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_offer_task_layout, null, false, obj);
    }

    @NonNull
    public static FragmentOfferTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentOfferTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentOfferTaskLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11490ill = frameLayout;
        this.f11491 = pageRefreshLayout;
        this.f11488L11 = recyclerView;
    }

    public static FragmentOfferTaskLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentOfferTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_offer_task_layout, viewGroup, z, obj);
    }

    public static FragmentOfferTaskLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentOfferTaskLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_offer_task_layout);
    }

    public static FragmentOfferTaskLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
