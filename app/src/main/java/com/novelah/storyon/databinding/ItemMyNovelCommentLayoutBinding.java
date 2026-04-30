package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.myComment.entity.MyNovelComment;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ItemMyNovelCommentLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28660I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f11981I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11982IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f11983ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f11984I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f11985L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final View f28661L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11986LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28662LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11987LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f11988LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28663i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28664iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11989iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final MyRatingBar f28665iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f11990iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f11991iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11992ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final CircleImageView f11993ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public MyNovelComment f28666lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11994lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f11995li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f11996i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CircleImageView f11997;

    public static ItemMyNovelCommentLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ItemMyNovelCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_my_novel_comment_layout, null, false, obj);
    }

    public static ItemMyNovelCommentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    public static ItemMyNovelCommentLayoutBinding inflate(LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ItemMyNovelCommentLayoutBinding(Object obj, View view, int i, CircleImageView circleImageView, CircleImageView circleImageView2, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, MyRatingBar myRatingBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view2) {
        super(obj, view, i);
        this.f11993ill = circleImageView;
        this.f11997 = circleImageView2;
        this.f11985L11 = roundImageView;
        this.f11987LlIl = imageView;
        this.f11982IIiI = imageView2;
        this.f11994lliiI1 = linearLayout;
        this.f28662LLL = linearLayout2;
        this.f11989iI1iI = linearLayout3;
        this.f11981I1L11L = linearLayout4;
        this.f11983ILLIi = relativeLayout;
        this.f11995li11 = relativeLayout2;
        this.f28665iIilII1 = myRatingBar;
        this.f28663i1 = textView;
        this.f11992ili11 = textView2;
        this.f11986LIl = textView3;
        this.f28664iI = textView4;
        this.f11988LlLiLL = textView5;
        this.f11984I = textView6;
        this.f11991iiIIi11 = textView7;
        this.f11990iILilI = textView8;
        this.f28660I1 = textView9;
        this.f11996i11i = textView10;
        this.f28661L1iI1 = view2;
    }

    public static ItemMyNovelCommentLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ItemMyNovelCommentLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.item_my_novel_comment_layout, viewGroup, z, obj);
    }

    public static ItemMyNovelCommentLayoutBinding IL1Iii(View view, Object obj) {
        return (ItemMyNovelCommentLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.item_my_novel_comment_layout);
    }

    public static ItemMyNovelCommentLayoutBinding bind(View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
