package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import com.zhy.view.flowlayout.TagFlowLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ActivitySearchDataBindingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10458I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10459IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final PageRefreshLayout f10460ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f10461I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TagFlowLayout f10462L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10463LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28340LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10464LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10465LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final LinearLayout f28341i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final EditText f28342iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f10466iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28343iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10467ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10468ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10469lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RecyclerView f10470li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f10471;

    public static ActivitySearchDataBindingBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySearchDataBindingBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_search_data_binding, null, false, obj);
    }

    @NonNull
    public static ActivitySearchDataBindingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo8458iILLL1(String str);

    @NonNull
    public static ActivitySearchDataBindingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivitySearchDataBindingBinding(Object obj, View view, int i, FrameLayout frameLayout, RecyclerView recyclerView, TagFlowLayout tagFlowLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, LinearLayout linearLayout2, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView2, RelativeLayout relativeLayout, LinearLayout linearLayout3, TextView textView, TextView textView2, EditText editText, TextView textView3) {
        super(obj, view, i);
        this.f10468ill = frameLayout;
        this.f10471 = recyclerView;
        this.f10462L11 = tagFlowLayout;
        this.f10464LlIl = imageView;
        this.f10459IIiI = imageView2;
        this.f10469lliiI1 = imageView3;
        this.f28340LLL = imageView4;
        this.f10466iI1iI = linearLayout;
        this.f10458I1L11L = linearLayout2;
        this.f10460ILLIi = pageRefreshLayout;
        this.f10470li11 = recyclerView2;
        this.f28343iIilII1 = relativeLayout;
        this.f28341i1 = linearLayout3;
        this.f10467ili11 = textView;
        this.f10463LIl = textView2;
        this.f28342iI = editText;
        this.f10465LlLiLL = textView3;
    }

    public static ActivitySearchDataBindingBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivitySearchDataBindingBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_search_data_binding, viewGroup, z, obj);
    }

    public static ActivitySearchDataBindingBinding IL1Iii(View view, Object obj) {
        return (ActivitySearchDataBindingBinding) ViewDataBinding.bind(obj, view, R$layout.activity_search_data_binding);
    }

    public static ActivitySearchDataBindingBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
