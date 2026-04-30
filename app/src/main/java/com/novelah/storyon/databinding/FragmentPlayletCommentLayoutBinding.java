package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class FragmentPlayletCommentLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11504I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11505IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11506ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11507L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28561LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11508LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11509iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11510ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11511lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f11512li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11513;

    public static FragmentPlayletCommentLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentPlayletCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_playlet_comment_layout, null, false, obj);
    }

    @NonNull
    public static FragmentPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentPlayletCommentLayoutBinding(Object obj, View view, int i, ImageView imageView, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.f11510ill = imageView;
        this.f11513 = pageRefreshLayout;
        this.f11507L11 = relativeLayout;
        this.f11508LlIl = relativeLayout2;
        this.f11505IIiI = relativeLayout3;
        this.f11511lliiI1 = relativeLayout4;
        this.f28561LLL = recyclerView;
        this.f11509iI1iI = textView;
        this.f11504I1L11L = textView2;
        this.f11506ILLIi = textView3;
    }

    public static FragmentPlayletCommentLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentPlayletCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_playlet_comment_layout, viewGroup, z, obj);
    }

    public static FragmentPlayletCommentLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentPlayletCommentLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_playlet_comment_layout);
    }

    public static FragmentPlayletCommentLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
