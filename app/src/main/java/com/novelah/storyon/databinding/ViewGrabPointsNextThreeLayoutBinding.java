package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ViewGrabPointsNextThreeLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Guideline f12866ill;

    public static ViewGrabPointsNextThreeLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabPointsNextThreeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_three_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabPointsNextThreeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabPointsNextThreeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabPointsNextThreeLayoutBinding(Object obj, View view, int i, Guideline guideline) {
        super(obj, view, i);
        this.f12866ill = guideline;
    }

    public static ViewGrabPointsNextThreeLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabPointsNextThreeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_three_layout, viewGroup, z, obj);
    }

    public static ViewGrabPointsNextThreeLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabPointsNextThreeLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_points_next_three_layout);
    }

    public static ViewGrabPointsNextThreeLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
