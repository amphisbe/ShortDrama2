package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class DialogGrabMissChanceLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10854IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10855L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10856LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f10857ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10858;

    public static DialogGrabMissChanceLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabMissChanceLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_miss_chance_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabMissChanceLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabMissChanceLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabMissChanceLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.f10857ill = imageView;
        this.f10858 = imageView2;
        this.f10855L11 = textView;
        this.f10856LlIl = textView2;
        this.f10854IIiI = textView3;
    }

    public static DialogGrabMissChanceLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabMissChanceLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_miss_chance_layout, viewGroup, z, obj);
    }

    public static DialogGrabMissChanceLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabMissChanceLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_miss_chance_layout);
    }

    public static DialogGrabMissChanceLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
