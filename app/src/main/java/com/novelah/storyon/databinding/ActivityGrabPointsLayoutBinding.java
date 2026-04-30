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
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.GrabPointEmptyDataView;
import com.novelah.widget.GrabPointHisDataView;
import com.novelah.widget.GrabPointTopDataView;
import com.novelah.widget.GrabPointsNextSuperView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ActivityGrabPointsLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10266I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final GrabPointTopDataView f10267IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final StateLayout f10268ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final GrabPointEmptyDataView f10269L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final Guideline f28270LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final GrabPointHisDataView f10270LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28271i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final NestedScrollView f10271iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28272iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10272ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10273ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final GrabPointsNextSuperView f10274lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10275li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ConstraintLayout f10276;

    public static ActivityGrabPointsLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityGrabPointsLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_grab_points_layout, null, false, obj);
    }

    @NonNull
    public static ActivityGrabPointsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityGrabPointsLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityGrabPointsLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, GrabPointEmptyDataView grabPointEmptyDataView, GrabPointHisDataView grabPointHisDataView, GrabPointTopDataView grabPointTopDataView, GrabPointsNextSuperView grabPointsNextSuperView, Guideline guideline, NestedScrollView nestedScrollView, LinearLayout linearLayout, StateLayout stateLayout, UicompTitleBarWhiteBgBinding uicompTitleBarWhiteBgBinding, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.f10273ill = constraintLayout;
        this.f10276 = constraintLayout2;
        this.f10269L11 = grabPointEmptyDataView;
        this.f10270LlIl = grabPointHisDataView;
        this.f10267IIiI = grabPointTopDataView;
        this.f10274lliiI1 = grabPointsNextSuperView;
        this.f28270LLL = guideline;
        this.f10271iI1iI = nestedScrollView;
        this.f10266I1L11L = linearLayout;
        this.f10268ILLIi = stateLayout;
        this.f10275li11 = uicompTitleBarWhiteBgBinding;
        this.f28272iIilII1 = textView;
        this.f28271i1 = textView2;
        this.f10272ili11 = textView3;
    }

    public static ActivityGrabPointsLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityGrabPointsLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_grab_points_layout, viewGroup, z, obj);
    }

    public static ActivityGrabPointsLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityGrabPointsLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_grab_points_layout);
    }

    public static ActivityGrabPointsLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
