package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class FragmentEmailLoginLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11363I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11364IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11365ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11366L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final UicompTitleBarWhiteBgBinding f28515LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11367LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11368iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f28516iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final EditText f11369ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final View f11370lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11371li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f11372;

    public static FragmentEmailLoginLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmailLoginLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_login_layout, null, false, obj);
    }

    @NonNull
    public static FragmentEmailLoginLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentEmailLoginLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentEmailLoginLayoutBinding(Object obj, View view, int i, EditText editText, EditText editText2, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f11369ill = editText;
        this.f11372 = editText2;
        this.f11366L11 = imageView;
        this.f11367LlIl = linearLayout;
        this.f11364IIiI = linearLayout2;
        this.f11370lliiI1 = view2;
        this.f28515LLL = uicompTitleBarWhiteBgBinding;
        this.f11368iI1iI = textView;
        this.f11363I1L11L = textView2;
        this.f11365ILLIi = textView3;
        this.f11371li11 = textView4;
    }

    public static FragmentEmailLoginLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEmailLoginLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_login_layout, viewGroup, z, obj);
    }

    public static FragmentEmailLoginLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentEmailLoginLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_email_login_layout);
    }

    public static FragmentEmailLoginLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
