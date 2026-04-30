package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ActivityOfferLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f10364IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10365L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10366LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10367ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final StateLayout f10368;

    public static ActivityOfferLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityOfferLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_offer_layout, null, false, obj);
    }

    @NonNull
    public static ActivityOfferLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityOfferLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityOfferLayoutBinding(Object obj, View view, int i, LinearLayout linearLayout, StateLayout stateLayout, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.f10367ill = linearLayout;
        this.f10368 = stateLayout;
        this.f10365L11 = imageView;
        this.f10366LlIl = textView;
    }

    public static ActivityOfferLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityOfferLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_offer_layout, viewGroup, z, obj);
    }

    public static ActivityOfferLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityOfferLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_offer_layout);
    }

    public static ActivityOfferLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
