package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.page.recommend.widget.GuideRelativeLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentHomeBookBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f11447I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final GuideRelativeLayout f11448IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final GuideTaskView f11449L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28539LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final GuideRelativeLayout f11450LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ViewPager2 f11451iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11452ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final GuideRelativeLayout f11453lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final GuideBookHistoryView f11454;

    public static FragmentHomeBookBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentHomeBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_home_book, null, false, obj);
    }

    @NonNull
    public static FragmentHomeBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentHomeBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentHomeBookBinding(Object obj, View view, int i, FrameLayout frameLayout, GuideBookHistoryView guideBookHistoryView, GuideTaskView guideTaskView, GuideRelativeLayout guideRelativeLayout, GuideRelativeLayout guideRelativeLayout2, GuideRelativeLayout guideRelativeLayout3, LinearLayout linearLayout, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11452ill = frameLayout;
        this.f11454 = guideBookHistoryView;
        this.f11449L11 = guideTaskView;
        this.f11450LlIl = guideRelativeLayout;
        this.f11448IIiI = guideRelativeLayout2;
        this.f11453lliiI1 = guideRelativeLayout3;
        this.f28539LLL = linearLayout;
        this.f11451iI1iI = viewPager2;
    }

    public static FragmentHomeBookBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentHomeBookBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_home_book, viewGroup, z, obj);
    }

    public static FragmentHomeBookBinding IL1Iii(View view, Object obj) {
        return (FragmentHomeBookBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_home_book);
    }

    public static FragmentHomeBookBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
