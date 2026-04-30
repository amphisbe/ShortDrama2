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
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.discretescrollview.DiscreteScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ActivityWordCollectTaskLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28406I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final TextView f28407I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RecyclerView f10598I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10599IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f10600ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f10601I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10602L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28408L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final RelativeLayout f10603LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final NestedScrollView f28409LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10604LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10605LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final RelativeLayout f28410i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final LinearLayout f28411iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final PageRefreshLayout f10606iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28412iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10607iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10608iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinearLayout f10609ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public String f28413ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final DiscreteScrollView f10610ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final TextView f28414l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final TextView f28415lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10611lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f10612li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f10613i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10614;

    public ActivityWordCollectTaskLayoutBinding(Object obj, View view, int i, DiscreteScrollView discreteScrollView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView, NestedScrollView nestedScrollView, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, LinearLayout linearLayout, RelativeLayout relativeLayout5, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11) {
        super(obj, view, i);
        this.f10610ill = discreteScrollView;
        this.f10614 = imageView;
        this.f10602L11 = imageView2;
        this.f10604LlIl = imageView3;
        this.f10599IIiI = imageView4;
        this.f10611lliiI1 = textView;
        this.f28409LLL = nestedScrollView;
        this.f10606iI1iI = pageRefreshLayout;
        this.f10598I1L11L = recyclerView;
        this.f10600ILLIi = relativeLayout;
        this.f10612li11 = relativeLayout2;
        this.f28412iIilII1 = relativeLayout3;
        this.f28410i1 = relativeLayout4;
        this.f10609ili11 = linearLayout;
        this.f10603LIl = relativeLayout5;
        this.f28411iI = linearLayout2;
        this.f10605LlLiLL = textView2;
        this.f10601I = textView3;
        this.f10608iiIIi11 = textView4;
        this.f10607iILilI = textView5;
        this.f28406I1 = textView6;
        this.f10613i11i = textView7;
        this.f28408L1iI1 = textView8;
        this.f28415lL = textView9;
        this.f28414l1Lll = textView10;
        this.f28407I1IILIIL = textView11;
    }

    public static ActivityWordCollectTaskLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityWordCollectTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_word_collect_task_layout, null, false, obj);
    }

    @NonNull
    public static ActivityWordCollectTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityWordCollectTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static ActivityWordCollectTaskLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityWordCollectTaskLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_word_collect_task_layout, viewGroup, z, obj);
    }

    public static ActivityWordCollectTaskLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityWordCollectTaskLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_word_collect_task_layout);
    }

    public static ActivityWordCollectTaskLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
