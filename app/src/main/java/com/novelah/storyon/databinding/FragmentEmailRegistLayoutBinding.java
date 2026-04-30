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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class FragmentEmailRegistLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11375I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11376IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11377ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final EditText f11378L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28519LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final EditText f11379LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28520i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f11380iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28521iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String f11381ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final EditText f11382ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f11383lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11384li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f11385;

    public static FragmentEmailRegistLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmailRegistLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_regist_layout, null, false, obj);
    }

    @NonNull
    public static FragmentEmailRegistLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentEmailRegistLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentEmailRegistLayoutBinding(Object obj, View view, int i, EditText editText, EditText editText2, EditText editText3, EditText editText4, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f11382ill = editText;
        this.f11385 = editText2;
        this.f11378L11 = editText3;
        this.f11379LlIl = editText4;
        this.f11376IIiI = imageView;
        this.f11383lliiI1 = imageView2;
        this.f28519LLL = linearLayout;
        this.f11380iI1iI = view2;
        this.f11375I1L11L = uicompTitleBarWhiteBgBinding;
        this.f11377ILLIi = textView;
        this.f11384li11 = textView2;
        this.f28521iIilII1 = textView3;
        this.f28520i1 = textView4;
    }

    public static FragmentEmailRegistLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEmailRegistLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_regist_layout, viewGroup, z, obj);
    }

    public static FragmentEmailRegistLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentEmailRegistLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_email_regist_layout);
    }

    public static FragmentEmailRegistLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
