package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class DialogSelectResolutionLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11169L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11170ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f11171;

    public static DialogSelectResolutionLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogSelectResolutionLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_select_resolution_layout, null, false, obj);
    }

    @NonNull
    public static DialogSelectResolutionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogSelectResolutionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogSelectResolutionLayoutBinding(Object obj, View view, int i, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView) {
        super(obj, view, i);
        this.f11170ill = linearLayout;
        this.f11171 = recyclerView;
        this.f11169L11 = textView;
    }

    public static DialogSelectResolutionLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogSelectResolutionLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_select_resolution_layout, viewGroup, z, obj);
    }

    public static DialogSelectResolutionLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogSelectResolutionLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_select_resolution_layout);
    }

    public static DialogSelectResolutionLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
