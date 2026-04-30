package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class FragmentViewHistoryBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11569I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final PageRefreshLayout f11570IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f11571ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11572L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28573LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11573LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11574iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11575ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11576lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11577;

    public static FragmentViewHistoryBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentViewHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_view_history, null, false, obj);
    }

    @NonNull
    public static FragmentViewHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentViewHistoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentViewHistoryBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f11575ill = imageView;
        this.f11577 = imageView2;
        this.f11572L11 = linearLayout;
        this.f11573LlIl = linearLayout2;
        this.f11570IIiI = pageRefreshLayout;
        this.f11576lliiI1 = relativeLayout;
        this.f28573LLL = recyclerView;
        this.f11574iI1iI = textView;
        this.f11569I1L11L = textView2;
    }

    public static FragmentViewHistoryBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentViewHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_view_history, viewGroup, z, obj);
    }

    public static FragmentViewHistoryBinding IL1Iii(View view, Object obj) {
        return (FragmentViewHistoryBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_view_history);
    }

    public static FragmentViewHistoryBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
