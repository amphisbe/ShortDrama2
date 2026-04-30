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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemFollowTypeLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final View f11801L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final TextView f11802ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f11803;

    public static ItemFollowTypeLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemFollowTypeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_follow_type_layout, null, false, obj);
    }

    @NonNull
    public static ItemFollowTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemFollowTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemFollowTypeLayoutBinding(Object obj, View view, int i, TextView textView, TextView textView2, View view2) {
        super(obj, view, i);
        this.f11802ill = textView;
        this.f11803 = textView2;
        this.f11801L11 = view2;
    }

    public static ItemFollowTypeLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemFollowTypeLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_follow_type_layout, viewGroup, z, obj);
    }

    public static ItemFollowTypeLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemFollowTypeLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_follow_type_layout);
    }

    public static ItemFollowTypeLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
