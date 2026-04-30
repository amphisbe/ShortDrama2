package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ActivityVideoInfoLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final ImageView f10542I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10543IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10544ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10545L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28375LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10546LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ConstraintLayout f10547iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10548ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final PageRefreshLayout f10549lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f10550;

    public static ActivityVideoInfoLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityVideoInfoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_video_info_layout, null, false, obj);
    }

    @NonNull
    public static ActivityVideoInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVideoInfoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityVideoInfoLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView) {
        super(obj, view, i);
        this.f10548ill = frameLayout;
        this.f10550 = frameLayout2;
        this.f10545L11 = imageView;
        this.f10546LlIl = linearLayout;
        this.f10543IIiI = linearLayout2;
        this.f10549lliiI1 = pageRefreshLayout;
        this.f28375LLL = recyclerView;
        this.f10547iI1iI = constraintLayout;
        this.f10542I1L11L = imageView2;
        this.f10544ILLIi = textView;
    }

    public static ActivityVideoInfoLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityVideoInfoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_video_info_layout, viewGroup, z, obj);
    }

    public static ActivityVideoInfoLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityVideoInfoLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_video_info_layout);
    }

    public static ActivityVideoInfoLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
