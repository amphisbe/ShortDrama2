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
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.novelah.storyon.R$layout;
import com.novelah.widget.DragView;
import com.novelah.widget.FloatAwardView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ActivityHomeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f28278I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10301I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10302IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f10303ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final View f10304I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final DragView f10305L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final View f10306LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28279LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FloatAwardView f10307LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final View f10308LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28280i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28281iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f10309iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28282iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final ViewPager2 f10310iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f10311iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10312ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final BottomNavigationView f10313ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10314lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f10315li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RelativeLayout f10316;

    public static ActivityHomeBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_home, null, false, obj);
    }

    @NonNull
    public static ActivityHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityHomeBinding(Object obj, View view, int i, BottomNavigationView bottomNavigationView, RelativeLayout relativeLayout, DragView dragView, FloatAwardView floatAwardView, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout2, TextView textView, TextView textView2, View view2, View view3, View view4, View view5, View view6, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10313ill = bottomNavigationView;
        this.f10316 = relativeLayout;
        this.f10305L11 = dragView;
        this.f10307LlIl = floatAwardView;
        this.f10302IIiI = imageView;
        this.f10314lliiI1 = imageView2;
        this.f28279LLL = imageView3;
        this.f10309iI1iI = linearLayout;
        this.f10301I1L11L = linearLayout2;
        this.f10303ILLIi = linearLayout3;
        this.f10315li11 = linearLayout4;
        this.f28282iIilII1 = relativeLayout2;
        this.f28280i1 = textView;
        this.f10312ili11 = textView2;
        this.f10306LIl = view2;
        this.f28281iI = view3;
        this.f10308LlLiLL = view4;
        this.f10304I = view5;
        this.f10311iiIIi11 = view6;
        this.f10310iILilI = viewPager2;
    }

    public static ActivityHomeBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityHomeBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_home, viewGroup, z, obj);
    }

    public static ActivityHomeBinding IL1Iii(View view, Object obj) {
        return (ActivityHomeBinding) ViewDataBinding.bind(obj, view, R$layout.activity_home);
    }

    public static ActivityHomeBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
