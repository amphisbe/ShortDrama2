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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class FragmentFacebookGoogleLoginBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f11431I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f11432IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11433L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28536LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f11434LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f11435iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11436ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11437lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11438;

    public static FragmentFacebookGoogleLoginBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentFacebookGoogleLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_facebook_google_login, null, false, obj);
    }

    @NonNull
    public static FragmentFacebookGoogleLoginBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentFacebookGoogleLoginBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentFacebookGoogleLoginBinding(Object obj, View view, int i, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, View view2, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, View view3) {
        super(obj, view, i);
        this.f11436ill = linearLayout;
        this.f11438 = linearLayout2;
        this.f11433L11 = linearLayout3;
        this.f11434LlIl = view2;
        this.f11432IIiI = uicompTitleBarWhiteBgBinding;
        this.f11437lliiI1 = textView;
        this.f28536LLL = textView2;
        this.f11435iI1iI = view3;
    }

    public static FragmentFacebookGoogleLoginBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentFacebookGoogleLoginBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_facebook_google_login, viewGroup, z, obj);
    }

    public static FragmentFacebookGoogleLoginBinding IL1Iii(View view, Object obj) {
        return (FragmentFacebookGoogleLoginBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_facebook_google_login);
    }

    public static FragmentFacebookGoogleLoginBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
