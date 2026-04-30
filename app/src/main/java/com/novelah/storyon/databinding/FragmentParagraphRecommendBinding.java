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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class FragmentParagraphRecommendBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11494I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11495IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f11496ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final PageRefreshLayout f11497L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28558LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11498LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11499iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11500ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11501lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11502;

    public static FragmentParagraphRecommendBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentParagraphRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_paragraph_recommend, null, false, obj);
    }

    @NonNull
    public static FragmentParagraphRecommendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentParagraphRecommendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentParagraphRecommendBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f11500ill = imageView;
        this.f11502 = imageView2;
        this.f11497L11 = pageRefreshLayout;
        this.f11498LlIl = relativeLayout;
        this.f11495IIiI = relativeLayout2;
        this.f11501lliiI1 = relativeLayout3;
        this.f28558LLL = recyclerView;
        this.f11499iI1iI = textView;
        this.f11494I1L11L = textView2;
    }

    public static FragmentParagraphRecommendBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentParagraphRecommendBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_paragraph_recommend, viewGroup, z, obj);
    }

    public static FragmentParagraphRecommendBinding IL1Iii(View view, Object obj) {
        return (FragmentParagraphRecommendBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_paragraph_recommend);
    }

    public static FragmentParagraphRecommendBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
