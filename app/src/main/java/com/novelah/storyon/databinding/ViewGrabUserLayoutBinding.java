package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ViewGrabUserLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12877L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final CircleImageView f12878ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f12879;

    public static ViewGrabUserLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabUserLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_user_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabUserLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabUserLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabUserLayoutBinding(Object obj, View view, int i, CircleImageView circleImageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f12878ill = circleImageView;
        this.f12879 = textView;
        this.f12877L11 = textView2;
    }

    public static ViewGrabUserLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabUserLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_user_layout, viewGroup, z, obj);
    }

    public static ViewGrabUserLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabUserLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_user_layout);
    }

    public static ViewGrabUserLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
