package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ItemTaskcenterReadBookPointBoxLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f12292I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final AppCompatTextView f12293IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f12294ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12295L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28717LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12296LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f12297iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f12298ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12299lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ProgressBar f12300;

    public static ItemTaskcenterReadBookPointBoxLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemTaskcenterReadBookPointBoxLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_point_box_layout, null, false, obj);
    }

    @NonNull
    public static ItemTaskcenterReadBookPointBoxLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemTaskcenterReadBookPointBoxLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemTaskcenterReadBookPointBoxLayoutBinding(Object obj, View view, int i, ImageView imageView, ProgressBar progressBar, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, AppCompatTextView appCompatTextView, TextView textView, TextView textView2, View view2, View view3) {
        super(obj, view, i);
        this.f12298ill = imageView;
        this.f12300 = progressBar;
        this.f12295L11 = relativeLayout;
        this.f12296LlIl = relativeLayout2;
        this.f12293IIiI = appCompatTextView;
        this.f12299lliiI1 = textView;
        this.f28717LLL = textView2;
        this.f12297iI1iI = view2;
        this.f12292I1L11L = view3;
    }

    public static ItemTaskcenterReadBookPointBoxLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTaskcenterReadBookPointBoxLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_point_box_layout, viewGroup, z, obj);
    }

    public static ItemTaskcenterReadBookPointBoxLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemTaskcenterReadBookPointBoxLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_taskcenter_read_book_point_box_layout);
    }

    public static ItemTaskcenterReadBookPointBoxLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
