package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CapsuleTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ViewGrabPointEmptyDataLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final CapsuleTextView f12804ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12805;

    public static ViewGrabPointEmptyDataLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabPointEmptyDataLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_point_empty_data_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabPointEmptyDataLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabPointEmptyDataLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabPointEmptyDataLayoutBinding(Object obj, View view, int i, CapsuleTextView capsuleTextView, ImageView imageView) {
        super(obj, view, i);
        this.f12804ill = capsuleTextView;
        this.f12805 = imageView;
    }

    public static ViewGrabPointEmptyDataLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabPointEmptyDataLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_point_empty_data_layout, viewGroup, z, obj);
    }

    public static ViewGrabPointEmptyDataLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabPointEmptyDataLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_point_empty_data_layout);
    }

    public static ViewGrabPointEmptyDataLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
