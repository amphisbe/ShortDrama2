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
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ActivityEmptyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final View f10247L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f10248LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10249ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10250;

    public static ActivityEmptyBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityEmptyBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_empty, null, false, obj);
    }

    @NonNull
    public static ActivityEmptyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityEmptyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityEmptyBinding(Object obj, View view, int i, FrameLayout frameLayout, LinearLayout linearLayout, View view2) {
        super(obj, view, i);
        this.f10249ill = frameLayout;
        this.f10250 = linearLayout;
        this.f10247L11 = view2;
    }

    public static ActivityEmptyBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityEmptyBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_empty, viewGroup, z, obj);
    }

    public static ActivityEmptyBinding IL1Iii(View view, Object obj) {
        return (ActivityEmptyBinding) ViewDataBinding.bind(obj, view, R$layout.activity_empty);
    }

    public static ActivityEmptyBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
