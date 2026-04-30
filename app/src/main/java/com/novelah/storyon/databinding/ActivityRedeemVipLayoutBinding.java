package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivityRedeemVipLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10424I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f10425IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10426ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f10427I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final PageRefreshLayout f10428L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10429LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28325LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f10430LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final ItemVipMemberBenefitsSubLayoutBinding f10431LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28326i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28327iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeBinding f10432iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28328iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10433ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10434ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f10435lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10436li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10437;

    public static ActivityRedeemVipLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityRedeemVipLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_redeem_vip_layout, null, false, obj);
    }

    @NonNull
    public static ActivityRedeemVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityRedeemVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityRedeemVipLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, LinearLayout linearLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout2, UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view2, ItemVipMemberBenefitsSubLayoutBinding itemVipMemberBenefitsSubLayoutBinding) {
        super(obj, view, i);
        this.f10434ill = frameLayout;
        this.f10437 = linearLayout;
        this.f10428L11 = pageRefreshLayout;
        this.f10430LlIl = recyclerView;
        this.f10425IIiI = relativeLayout;
        this.f10435lliiI1 = relativeLayout2;
        this.f28325LLL = linearLayout2;
        this.f10432iI1iI = uicompTitleBarWhiteBgHomeBinding;
        this.f10424I1L11L = textView;
        this.f10426ILLIi = textView2;
        this.f10436li11 = textView3;
        this.f28328iIilII1 = textView4;
        this.f28326i1 = textView5;
        this.f10433ili11 = textView6;
        this.f10429LIl = textView7;
        this.f28327iI = view2;
        this.f10431LlLiLL = itemVipMemberBenefitsSubLayoutBinding;
    }

    public static ActivityRedeemVipLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityRedeemVipLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_redeem_vip_layout, viewGroup, z, obj);
    }

    public static ActivityRedeemVipLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityRedeemVipLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_redeem_vip_layout);
    }

    public static ActivityRedeemVipLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
