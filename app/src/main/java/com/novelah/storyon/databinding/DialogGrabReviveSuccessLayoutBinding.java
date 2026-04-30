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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class DialogGrabReviveSuccessLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10862IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10863L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10864LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f10865ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10866lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10867;

    public static DialogGrabReviveSuccessLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabReviveSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_revive_success_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabReviveSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabReviveSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabReviveSuccessLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f10865ill = imageView;
        this.f10867 = imageView2;
        this.f10863L11 = textView;
        this.f10864LlIl = textView2;
        this.f10862IIiI = textView3;
        this.f10866lliiI1 = textView4;
    }

    public static DialogGrabReviveSuccessLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabReviveSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_revive_success_layout, viewGroup, z, obj);
    }

    public static DialogGrabReviveSuccessLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabReviveSuccessLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_revive_success_layout);
    }

    public static DialogGrabReviveSuccessLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
