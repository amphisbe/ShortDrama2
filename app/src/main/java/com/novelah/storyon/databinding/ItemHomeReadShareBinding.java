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
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ItemHomeReadShareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11867L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public GetNovelShareUrlResp.Origin f11868LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11869ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11870;

    public static ItemHomeReadShareBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemHomeReadShareBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_read_share, null, false, obj);
    }

    @NonNull
    public static ItemHomeReadShareBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemHomeReadShareBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemHomeReadShareBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i);
        this.f11869ill = imageView;
        this.f11870 = linearLayout;
        this.f11867L11 = textView;
    }

    public static ItemHomeReadShareBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemHomeReadShareBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_home_read_share, viewGroup, z, obj);
    }

    public static ItemHomeReadShareBinding IL1Iii(View view, Object obj) {
        return (ItemHomeReadShareBinding) ViewDataBinding.bind(obj, view, R$layout.item_home_read_share);
    }

    public static ItemHomeReadShareBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
