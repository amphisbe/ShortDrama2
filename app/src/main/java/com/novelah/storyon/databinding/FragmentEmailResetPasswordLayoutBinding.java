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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class FragmentEmailResetPasswordLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11399I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11400IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11401ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final EditText f11402L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String f11403LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final View f28525LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11404LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28526i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11405iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28527iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11406ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final EditText f11407ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11408lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11409li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f11410;

    public static FragmentEmailResetPasswordLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentEmailResetPasswordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_reset_password_layout, null, false, obj);
    }

    @NonNull
    public static FragmentEmailResetPasswordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentEmailResetPasswordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentEmailResetPasswordLayoutBinding(Object obj, View view, int i, EditText editText, EditText editText2, EditText editText3, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.f11407ill = editText;
        this.f11410 = editText2;
        this.f11402L11 = editText3;
        this.f11404LlIl = imageView;
        this.f11400IIiI = imageView2;
        this.f11408lliiI1 = linearLayout;
        this.f28525LLL = view2;
        this.f11405iI1iI = uicompTitleBarWhiteBgBinding;
        this.f11399I1L11L = textView;
        this.f11401ILLIi = textView2;
        this.f11409li11 = textView3;
        this.f28527iIilII1 = textView4;
        this.f28526i1 = textView5;
        this.f11406ili11 = textView6;
    }

    public static FragmentEmailResetPasswordLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentEmailResetPasswordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_email_reset_password_layout, viewGroup, z, obj);
    }

    public static FragmentEmailResetPasswordLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentEmailResetPasswordLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_email_reset_password_layout);
    }

    public static FragmentEmailResetPasswordLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
