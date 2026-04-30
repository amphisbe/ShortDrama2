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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class DialogGrabInvestInSuccessLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10834IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10835L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28434LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10836LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10837ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10838lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10839;

    public static DialogGrabInvestInSuccessLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabInvestInSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_invest_in_success_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabInvestInSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabInvestInSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabInvestInSuccessLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f10837ill = constraintLayout;
        this.f10839 = imageView;
        this.f10835L11 = imageView2;
        this.f10836LlIl = textView;
        this.f10834IIiI = textView2;
        this.f10838lliiI1 = textView3;
        this.f28434LLL = textView4;
    }

    public static DialogGrabInvestInSuccessLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabInvestInSuccessLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_invest_in_success_layout, viewGroup, z, obj);
    }

    public static DialogGrabInvestInSuccessLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabInvestInSuccessLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_invest_in_success_layout);
    }

    public static DialogGrabInvestInSuccessLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
