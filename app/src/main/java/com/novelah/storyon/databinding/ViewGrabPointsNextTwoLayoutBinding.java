package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ViewGrabPointsNextTwoLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12871L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Guideline f12872ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12873;

    public static ViewGrabPointsNextTwoLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabPointsNextTwoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_two_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabPointsNextTwoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabPointsNextTwoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabPointsNextTwoLayoutBinding(Object obj, View view, int i, Guideline guideline, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.f12872ill = guideline;
        this.f12873 = imageView;
        this.f12871L11 = textView;
    }

    public static ViewGrabPointsNextTwoLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabPointsNextTwoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_two_layout, viewGroup, z, obj);
    }

    public static ViewGrabPointsNextTwoLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabPointsNextTwoLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_points_next_two_layout);
    }

    public static ViewGrabPointsNextTwoLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
