package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;
import com.novelah.widget.NestedScrollableHost;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ItemTaskcenterReadBookVideoPointLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public String f28723I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f12314I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12315IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f12316ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f12317I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12318L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12319LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ProgressBar f28724LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12320LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f12321LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28725i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28726iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RecyclerView f12322iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28727iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f12323iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f12324iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12325ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f12326ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final NestedScrollableHost f12327lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f12328li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12329;

    public static ItemTaskcenterReadBookVideoPointLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemTaskcenterReadBookVideoPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_video_point_layout, null, false, obj);
    }

    @NonNull
    public static ItemTaskcenterReadBookVideoPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemTaskcenterReadBookVideoPointLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemTaskcenterReadBookVideoPointLayoutBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, NestedScrollableHost nestedScrollableHost, ProgressBar progressBar, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i);
        this.f12326ill = imageView;
        this.f12329 = imageView2;
        this.f12318L11 = imageView3;
        this.f12320LlIl = linearLayout;
        this.f12315IIiI = linearLayout2;
        this.f12327lliiI1 = nestedScrollableHost;
        this.f28724LLL = progressBar;
        this.f12322iI1iI = recyclerView;
        this.f12314I1L11L = relativeLayout;
        this.f12316ILLIi = relativeLayout2;
        this.f12328li11 = relativeLayout3;
        this.f28727iIilII1 = textView;
        this.f28725i1 = textView2;
        this.f12325ili11 = textView3;
        this.f12319LIl = textView4;
        this.f28726iI = textView5;
        this.f12321LlLiLL = textView6;
        this.f12317I = textView7;
        this.f12324iiIIi11 = textView8;
        this.f12323iILilI = textView9;
    }

    public static ItemTaskcenterReadBookVideoPointLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemTaskcenterReadBookVideoPointLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_taskcenter_read_book_video_point_layout, viewGroup, z, obj);
    }

    public static ItemTaskcenterReadBookVideoPointLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemTaskcenterReadBookVideoPointLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_taskcenter_read_book_video_point_layout);
    }

    public static ItemTaskcenterReadBookVideoPointLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
