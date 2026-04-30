package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ActivityChapterBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f10209I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10210IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f10211L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28258LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10212LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10213iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final View f10214ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10215lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10216;

    public static ActivityChapterBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityChapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_chapter, null, false, obj);
    }

    @NonNull
    public static ActivityChapterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityChapterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityChapterBinding(Object obj, View view, int i, View view2, LinearLayout linearLayout, RecyclerView recyclerView, RelativeLayout relativeLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.f10214ill = view2;
        this.f10216 = linearLayout;
        this.f10211L11 = recyclerView;
        this.f10212LlIl = relativeLayout;
        this.f10210IIiI = linearLayout2;
        this.f10215lliiI1 = textView;
        this.f28258LLL = textView2;
        this.f10213iI1iI = textView3;
    }

    public static ActivityChapterBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityChapterBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_chapter, viewGroup, z, obj);
    }

    public static ActivityChapterBinding IL1Iii(View view, Object obj) {
        return (ActivityChapterBinding) ViewDataBinding.bind(obj, view, R$layout.activity_chapter);
    }

    public static ActivityChapterBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
