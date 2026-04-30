package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ActivityGrabPointsRecordLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10279I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10280IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10281ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Guideline f10282L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final UicompTitleBarWhiteBgBinding f28274LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final MagicIndicator f10283LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10284iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ViewPager2 f28275iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10285ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final StateLayout f10286lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f10287li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Guideline f10288;

    public static ActivityGrabPointsRecordLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityGrabPointsRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_grab_points_record_layout, null, false, obj);
    }

    @NonNull
    public static ActivityGrabPointsRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityGrabPointsRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityGrabPointsRecordLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, MagicIndicator magicIndicator, LinearLayout linearLayout, StateLayout stateLayout, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3, TextView textView4, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f10285ill = constraintLayout;
        this.f10288 = guideline;
        this.f10282L11 = guideline2;
        this.f10283LlIl = magicIndicator;
        this.f10280IIiI = linearLayout;
        this.f10286lliiI1 = stateLayout;
        this.f28274LLL = uicompTitleBarWhiteBgBinding;
        this.f10284iI1iI = textView;
        this.f10279I1L11L = textView2;
        this.f10281ILLIi = textView3;
        this.f10287li11 = textView4;
        this.f28275iIilII1 = viewPager2;
    }

    public static ActivityGrabPointsRecordLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityGrabPointsRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_grab_points_record_layout, viewGroup, z, obj);
    }

    public static ActivityGrabPointsRecordLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityGrabPointsRecordLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_grab_points_record_layout);
    }

    public static ActivityGrabPointsRecordLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
