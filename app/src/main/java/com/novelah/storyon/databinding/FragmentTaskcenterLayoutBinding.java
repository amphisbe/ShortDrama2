package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class FragmentTaskcenterLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final PageRefreshLayout f11553IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11554L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28571LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11555LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11556ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RecyclerView f11557lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11558;

    public static FragmentTaskcenterLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentTaskcenterLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_taskcenter_layout, null, false, obj);
    }

    @NonNull
    public static FragmentTaskcenterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentTaskcenterLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentTaskcenterLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, RelativeLayout relativeLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11556ill = imageView;
        this.f11558 = imageView2;
        this.f11554L11 = linearLayout;
        this.f11555LlIl = relativeLayout;
        this.f11553IIiI = pageRefreshLayout;
        this.f11557lliiI1 = recyclerView;
    }

    public static FragmentTaskcenterLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentTaskcenterLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_taskcenter_layout, viewGroup, z, obj);
    }

    public static FragmentTaskcenterLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentTaskcenterLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_taskcenter_layout);
    }

    public static FragmentTaskcenterLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
