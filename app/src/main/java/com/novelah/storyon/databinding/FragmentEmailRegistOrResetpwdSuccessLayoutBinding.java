package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentEmailRegistOrResetpwdSuccessLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11389IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11390L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28523LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11391LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f11392iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11393ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11394lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f11395;

    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_regist_or_resetpwd_success_layout, null, false, obj);
    }

    @NonNull
    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentEmailRegistOrResetpwdSuccessLayoutBinding(Object obj, View view, int i, LinearLayout linearLayout, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f11393ill = linearLayout;
        this.f11395 = view2;
        this.f11390L11 = uicompTitleBarWhiteBgBinding;
        this.f11391LlIl = textView;
        this.f11389IIiI = textView2;
        this.f11394lliiI1 = textView3;
        this.f28523LLL = textView4;
    }

    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_regist_or_resetpwd_success_layout, viewGroup, z, obj);
    }

    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentEmailRegistOrResetpwdSuccessLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_email_regist_or_resetpwd_success_layout);
    }

    public static FragmentEmailRegistOrResetpwdSuccessLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
