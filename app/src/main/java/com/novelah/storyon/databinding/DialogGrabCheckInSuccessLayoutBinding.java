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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class DialogGrabCheckInSuccessLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10815IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10816L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10817LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f10818ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10819lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10820;

    public static DialogGrabCheckInSuccessLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabCheckInSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_check_in_success_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabCheckInSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabCheckInSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabCheckInSuccessLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f10818ill = imageView;
        this.f10820 = imageView2;
        this.f10816L11 = textView;
        this.f10817LlIl = textView2;
        this.f10815IIiI = textView3;
        this.f10819lliiI1 = textView4;
    }

    public static DialogGrabCheckInSuccessLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabCheckInSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_check_in_success_layout, viewGroup, z, obj);
    }

    public static DialogGrabCheckInSuccessLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabCheckInSuccessLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_check_in_success_layout);
    }

    public static DialogGrabCheckInSuccessLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
