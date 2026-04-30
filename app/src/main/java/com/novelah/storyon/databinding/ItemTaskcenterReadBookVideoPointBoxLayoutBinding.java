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
public abstract class ItemTaskcenterReadBookVideoPointBoxLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f12303I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final AppCompatTextView f12304IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f12305ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12306L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28720LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12307LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f12308iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f12309ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12310lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ProgressBar f12311;

    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemTaskcenterReadBookVideoPointBoxLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_video_point_box_layout, null, false, obj);
    }

    @NonNull
    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemTaskcenterReadBookVideoPointBoxLayoutBinding(Object obj, View view, int i, ImageView imageView, ProgressBar progressBar, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, AppCompatTextView appCompatTextView, TextView textView, TextView textView2, View view2, View view3) {
        super(obj, view, i);
        this.f12309ill = imageView;
        this.f12311 = progressBar;
        this.f12306L11 = relativeLayout;
        this.f12307LlIl = relativeLayout2;
        this.f12304IIiI = appCompatTextView;
        this.f12310lliiI1 = textView;
        this.f28720LLL = textView2;
        this.f12308iI1iI = view2;
        this.f12303I1L11L = view3;
    }

    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTaskcenterReadBookVideoPointBoxLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_video_point_box_layout, viewGroup, z, obj);
    }

    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemTaskcenterReadBookVideoPointBoxLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_taskcenter_read_book_video_point_box_layout);
    }

    public static ItemTaskcenterReadBookVideoPointBoxLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
