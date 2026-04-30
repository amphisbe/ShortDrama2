package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class DialogGrabInvestPointLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10844IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10845L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28435LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f10846LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10847iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f10848ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10849lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10850;

    public static DialogGrabInvestPointLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (DialogGrabInvestPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_invest_point_layout, null, false, obj);
    }

    @NonNull
    public static DialogGrabInvestPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static DialogGrabInvestPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public DialogGrabInvestPointLayoutBinding(Object obj, View view, int i, ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f10848ill = constraintLayout;
        this.f10850 = linearLayout;
        this.f10845L11 = linearLayout2;
        this.f10846LlIl = recyclerView;
        this.f10844IIiI = textView;
        this.f10849lliiI1 = textView2;
        this.f28435LLL = textView3;
        this.f10847iI1iI = textView4;
    }

    public static DialogGrabInvestPointLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (DialogGrabInvestPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.dialog_grab_invest_point_layout, viewGroup, z, obj);
    }

    public static DialogGrabInvestPointLayoutBinding IL1Iii(View view, Object obj) {
        return (DialogGrabInvestPointLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.dialog_grab_invest_point_layout);
    }

    public static DialogGrabInvestPointLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
