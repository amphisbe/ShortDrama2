package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.video.adapter.SampleCoverVideo;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class LayoutViewpager2ItemBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final SampleCoverVideo f12519L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f12520LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12521ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f12522;

    public static LayoutViewpager2ItemBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (LayoutViewpager2ItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.layout_viewpager2_item, null, false, obj);
    }

    @NonNull
    public static LayoutViewpager2ItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutViewpager2ItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public LayoutViewpager2ItemBinding(Object obj, View view, int i, RelativeLayout relativeLayout, TextView textView, SampleCoverVideo sampleCoverVideo, View view2) {
        super(obj, view, i);
        this.f12521ill = relativeLayout;
        this.f12522 = textView;
        this.f12519L11 = sampleCoverVideo;
        this.f12520LlIl = view2;
    }

    public static LayoutViewpager2ItemBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (LayoutViewpager2ItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.layout_viewpager2_item, viewGroup, z, obj);
    }

    public static LayoutViewpager2ItemBinding IL1Iii(View view, Object obj) {
        return (LayoutViewpager2ItemBinding) ViewDataBinding.bind(obj, view, R$layout.layout_viewpager2_item);
    }

    public static LayoutViewpager2ItemBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
