package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;
import com.novelah.widget.GrabPointsNextOneView;
import com.novelah.widget.GrabPointsNextThreeView;
import com.novelah.widget.GrabPointsNextTwoView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ViewGrabPointsNextSuperLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final GrabPointsNextThreeView f12860L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final GrabPointsNextTwoView f12861LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final GrabPointsNextOneView f12862ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f12863;

    public static ViewGrabPointsNextSuperLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ViewGrabPointsNextSuperLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_super_layout, null, false, obj);
    }

    @NonNull
    public static ViewGrabPointsNextSuperLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGrabPointsNextSuperLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ViewGrabPointsNextSuperLayoutBinding(Object obj, View view, int i, GrabPointsNextOneView grabPointsNextOneView, FrameLayout frameLayout, GrabPointsNextThreeView grabPointsNextThreeView, GrabPointsNextTwoView grabPointsNextTwoView) {
        super(obj, view, i);
        this.f12862ill = grabPointsNextOneView;
        this.f12863 = frameLayout;
        this.f12860L11 = grabPointsNextThreeView;
        this.f12861LlIl = grabPointsNextTwoView;
    }

    public static ViewGrabPointsNextSuperLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ViewGrabPointsNextSuperLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.view_grab_points_next_super_layout, viewGroup, z, obj);
    }

    public static ViewGrabPointsNextSuperLayoutBinding IL1Iii(View view, Object obj) {
        return (ViewGrabPointsNextSuperLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.view_grab_points_next_super_layout);
    }

    public static ViewGrabPointsNextSuperLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
