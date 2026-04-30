package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ActivityLandscapeVideoBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final FrameLayout f10318I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10319IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f10320ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10321L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final ImageView f10322LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28286LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10323LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28287i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28288iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f10324iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28289iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10325ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f10326ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f10327lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10328li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10329;

    public static ActivityLandscapeVideoBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityLandscapeVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_landscape_video, null, false, obj);
    }

    @NonNull
    public static ActivityLandscapeVideoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityLandscapeVideoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityLandscapeVideoBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, FrameLayout frameLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ImageView imageView4, TextView textView5) {
        super(obj, view, i);
        this.f10326ill = imageView;
        this.f10329 = imageView2;
        this.f10321L11 = imageView3;
        this.f10323LlIl = linearLayout;
        this.f10319IIiI = linearLayout2;
        this.f10327lliiI1 = linearLayout3;
        this.f28286LLL = linearLayout4;
        this.f10324iI1iI = linearLayout5;
        this.f10318I1L11L = frameLayout;
        this.f10320ILLIi = relativeLayout;
        this.f10328li11 = textView;
        this.f28289iIilII1 = textView2;
        this.f28287i1 = textView3;
        this.f10325ili11 = textView4;
        this.f10322LIl = imageView4;
        this.f28288iI = textView5;
    }

    public static ActivityLandscapeVideoBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityLandscapeVideoBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_landscape_video, viewGroup, z, obj);
    }

    public static ActivityLandscapeVideoBinding IL1Iii(View view, Object obj) {
        return (ActivityLandscapeVideoBinding) ViewDataBinding.bind(obj, view, R$layout.activity_landscape_video);
    }

    public static ActivityLandscapeVideoBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
