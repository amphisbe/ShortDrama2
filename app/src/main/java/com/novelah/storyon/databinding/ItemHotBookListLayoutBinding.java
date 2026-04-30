package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.net.response.NovelBean;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ItemHotBookListLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11909I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11910IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public NovelBean f11911ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11912L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28634LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11913LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11914iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f11915ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11916lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11917;

    public static ItemHotBookListLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemHotBookListLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_hot_book_list_layout, null, false, obj);
    }

    @NonNull
    public static ItemHotBookListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemHotBookListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemHotBookListLayoutBinding(Object obj, View view, int i, ExposureLayout exposureLayout, RoundImageView roundImageView, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f11915ill = exposureLayout;
        this.f11917 = roundImageView;
        this.f11912L11 = imageView;
        this.f11913LlIl = linearLayout;
        this.f11910IIiI = relativeLayout;
        this.f11916lliiI1 = textView;
        this.f28634LLL = textView2;
        this.f11914iI1iI = textView3;
        this.f11909I1L11L = textView4;
    }

    public static ItemHotBookListLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemHotBookListLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_hot_book_list_layout, viewGroup, z, obj);
    }

    public static ItemHotBookListLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemHotBookListLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_hot_book_list_layout);
    }

    public static ItemHotBookListLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
