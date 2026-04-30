package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ActivityErrorRewardedLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10253I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgHomeBinding f10254IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10255ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10256L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28266LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10257LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final View f28267i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10258iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28268iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f10259ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final EditText f10260ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10261lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10262li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f10263;

    public static ActivityErrorRewardedLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityErrorRewardedLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_error_rewarded_layout, null, false, obj);
    }

    @NonNull
    public static ActivityErrorRewardedLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityErrorRewardedLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityErrorRewardedLayoutBinding(Object obj, View view, int i, EditText editText, RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view2) {
        super(obj, view, i);
        this.f10260ill = editText;
        this.f10263 = relativeLayout;
        this.f10256L11 = linearLayout;
        this.f10257LlIl = linearLayout2;
        this.f10254IIiI = uicompTitleBarWhiteBgHomeBinding;
        this.f10261lliiI1 = textView;
        this.f28266LLL = textView2;
        this.f10258iI1iI = textView3;
        this.f10253I1L11L = textView4;
        this.f10255ILLIi = textView5;
        this.f10262li11 = textView6;
        this.f28268iIilII1 = textView7;
        this.f28267i1 = view2;
    }

    public static ActivityErrorRewardedLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityErrorRewardedLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_error_rewarded_layout, viewGroup, z, obj);
    }

    public static ActivityErrorRewardedLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityErrorRewardedLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_error_rewarded_layout);
    }

    public static ActivityErrorRewardedLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
