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
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ActivityVipSubLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28396I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RecyclerView f10579I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10580IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RecyclerView f10581ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f10582I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10583L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28397L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeBinding f10584LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28398LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10585LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10586LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final RelativeLayout f28399i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28400iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final PageRefreshLayout f10587iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28401iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10588iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10589iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinearLayout f10590ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final CircleImageView f10591ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final TextView f28402l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final TextView f28403lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10592lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f10593li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f10594i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f10595;

    public static ActivityVipSubLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityVipSubLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_vip_sub_layout, null, false, obj);
    }

    @NonNull
    public static ActivityVipSubLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipSubLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityVipSubLayoutBinding(Object obj, View view, int i, CircleImageView circleImageView, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, RecyclerView recyclerView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, LinearLayout linearLayout, UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i);
        this.f10591ill = circleImageView;
        this.f10595 = relativeLayout;
        this.f10583L11 = imageView;
        this.f10585LlIl = imageView2;
        this.f10580IIiI = imageView3;
        this.f10592lliiI1 = imageView4;
        this.f28398LLL = imageView5;
        this.f10587iI1iI = pageRefreshLayout;
        this.f10579I1L11L = recyclerView;
        this.f10581ILLIi = recyclerView2;
        this.f10593li11 = relativeLayout2;
        this.f28401iIilII1 = relativeLayout3;
        this.f28399i1 = relativeLayout4;
        this.f10590ili11 = linearLayout;
        this.f10584LIl = uicompTitleBarWhiteBgHomeBinding;
        this.f28400iI = textView;
        this.f10586LlLiLL = textView2;
        this.f10582I = textView3;
        this.f10589iiIIi11 = textView4;
        this.f10588iILilI = textView5;
        this.f28396I1 = textView6;
        this.f10594i11i = textView7;
        this.f28397L1iI1 = textView8;
        this.f28403lL = textView9;
        this.f28402l1Lll = textView10;
    }

    public static ActivityVipSubLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityVipSubLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_vip_sub_layout, viewGroup, z, obj);
    }

    public static ActivityVipSubLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityVipSubLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_vip_sub_layout);
    }

    public static ActivityVipSubLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
