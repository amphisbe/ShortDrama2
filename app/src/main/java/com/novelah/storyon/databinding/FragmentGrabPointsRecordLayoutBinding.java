package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentGrabPointsRecordLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PageRefreshLayout f11441ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11442;

    public static FragmentGrabPointsRecordLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentGrabPointsRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_grab_points_record_layout, null, false, obj);
    }

    @NonNull
    public static FragmentGrabPointsRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentGrabPointsRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentGrabPointsRecordLayoutBinding(Object obj, View view, int i, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11441ill = pageRefreshLayout;
        this.f11442 = recyclerView;
    }

    public static FragmentGrabPointsRecordLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentGrabPointsRecordLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_grab_points_record_layout, viewGroup, z, obj);
    }

    public static FragmentGrabPointsRecordLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentGrabPointsRecordLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_grab_points_record_layout);
    }

    public static FragmentGrabPointsRecordLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
