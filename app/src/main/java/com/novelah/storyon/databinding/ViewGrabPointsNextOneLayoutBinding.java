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
public abstract class ViewGrabPointsNextOneLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12853L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12854LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Guideline f12855ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12856;

    public static ViewGrabPointsNextOneLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabPointsNextOneLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_one_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabPointsNextOneLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabPointsNextOneLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabPointsNextOneLayoutBinding(Object obj, View view, int i, Guideline guideline, ImageView imageView, ImageView imageView2, TextView textView) {
        super(obj, view, i);
        this.f12855ill = guideline;
        this.f12856 = imageView;
        this.f12853L11 = imageView2;
        this.f12854LlIl = textView;
    }

    public static ViewGrabPointsNextOneLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabPointsNextOneLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_one_layout, viewGroup, z, obj);
    }

    public static ViewGrabPointsNextOneLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabPointsNextOneLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_points_next_one_layout);
    }

    public static ViewGrabPointsNextOneLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
