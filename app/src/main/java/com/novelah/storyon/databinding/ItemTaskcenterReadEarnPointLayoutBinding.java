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
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ItemTaskcenterReadEarnPointLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12331I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12332IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12333ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12334L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28731LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f12335LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12336iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f12337ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12338lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f12339li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12340;

    public static ItemTaskcenterReadEarnPointLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemTaskcenterReadEarnPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_earn_point_layout, null, false, obj);
    }

    @NonNull
    public static ItemTaskcenterReadEarnPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemTaskcenterReadEarnPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemTaskcenterReadEarnPointLayoutBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.f12337ill = imageView;
        this.f12340 = linearLayout;
        this.f12334L11 = linearLayout2;
        this.f12335LlIl = recyclerView;
        this.f12332IIiI = relativeLayout;
        this.f12338lliiI1 = relativeLayout2;
        this.f28731LLL = textView;
        this.f12336iI1iI = textView2;
        this.f12331I1L11L = textView3;
        this.f12333ILLIi = textView4;
    }

    public static ItemTaskcenterReadEarnPointLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTaskcenterReadEarnPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_earn_point_layout, viewGroup, z, obj);
    }

    public static ItemTaskcenterReadEarnPointLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemTaskcenterReadEarnPointLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_taskcenter_read_earn_point_layout);
    }

    public static ItemTaskcenterReadEarnPointLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
