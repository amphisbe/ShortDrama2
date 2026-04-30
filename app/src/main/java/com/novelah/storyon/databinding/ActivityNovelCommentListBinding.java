package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ActivityNovelCommentListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28292I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f10347I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10348IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f10349ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f10350I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f10351L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28293L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10352LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RoundImageView f28294LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10353LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10354LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final RelativeLayout f28295i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28296iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final PageRefreshLayout f10355iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final LinearLayout f28297iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10356iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10357iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10358ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RecyclerView f10359ill;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public String f28298lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10360lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f10361li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f10362i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MyRatingBar f10363;

    public static ActivityNovelCommentListBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityNovelCommentListBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_novel_comment_list, null, false, obj);
    }

    @NonNull
    public static ActivityNovelCommentListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityNovelCommentListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityNovelCommentListBinding(Object obj, View view, int i, RecyclerView recyclerView, MyRatingBar myRatingBar, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, RoundImageView roundImageView, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, LinearLayout linearLayout, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i);
        this.f10359ill = recyclerView;
        this.f10363 = myRatingBar;
        this.f10351L11 = frameLayout;
        this.f10353LlIl = imageView;
        this.f10348IIiI = imageView2;
        this.f10360lliiI1 = imageView3;
        this.f28294LLL = roundImageView;
        this.f10355iI1iI = pageRefreshLayout;
        this.f10347I1L11L = relativeLayout;
        this.f10349ILLIi = relativeLayout2;
        this.f10361li11 = relativeLayout3;
        this.f28297iIilII1 = linearLayout;
        this.f28295i1 = relativeLayout4;
        this.f10358ili11 = textView;
        this.f10352LIl = textView2;
        this.f28296iI = textView3;
        this.f10354LlLiLL = textView4;
        this.f10350I = textView5;
        this.f10357iiIIi11 = textView6;
        this.f10356iILilI = textView7;
        this.f28292I1 = textView8;
        this.f10362i11i = textView9;
        this.f28293L1iI1 = textView10;
    }

    public static ActivityNovelCommentListBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityNovelCommentListBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_novel_comment_list, viewGroup, z, obj);
    }

    public static ActivityNovelCommentListBinding IL1Iii(View view, Object obj) {
        return (ActivityNovelCommentListBinding) ViewDataBinding.bind(obj, view, R$layout.activity_novel_comment_list);
    }

    public static ActivityNovelCommentListBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
