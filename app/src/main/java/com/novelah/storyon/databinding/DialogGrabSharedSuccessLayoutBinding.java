package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class DialogGrabSharedSuccessLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10871IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10872L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28438LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10873LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10874iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10875ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10876lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10877;

    public static DialogGrabSharedSuccessLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabSharedSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_shared_success_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabSharedSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabSharedSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabSharedSuccessLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.f10875ill = constraintLayout;
        this.f10877 = imageView;
        this.f10872L11 = imageView2;
        this.f10873LlIl = textView;
        this.f10871IIiI = textView2;
        this.f10876lliiI1 = textView3;
        this.f28438LLL = textView4;
        this.f10874iI1iI = textView5;
    }

    public static DialogGrabSharedSuccessLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabSharedSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_shared_success_layout, viewGroup, z, obj);
    }

    public static DialogGrabSharedSuccessLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabSharedSuccessLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_shared_success_layout);
    }

    public static DialogGrabSharedSuccessLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
