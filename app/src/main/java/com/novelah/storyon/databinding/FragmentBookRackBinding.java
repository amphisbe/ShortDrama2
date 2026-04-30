package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentBookRackBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11338IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11339L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28512LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f11340LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11341ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11342lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11343;

    public static FragmentBookRackBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBookRackBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_book_rack, null, false, obj);
    }

    @NonNull
    public static FragmentBookRackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentBookRackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentBookRackBinding(Object obj, View view, int i, ImageView imageView, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f11341ill = imageView;
        this.f11343 = pageRefreshLayout;
        this.f11339L11 = relativeLayout;
        this.f11340LlIl = recyclerView;
        this.f11338IIiI = textView;
        this.f11342lliiI1 = textView2;
    }

    public static FragmentBookRackBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentBookRackBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_book_rack, viewGroup, z, obj);
    }

    public static FragmentBookRackBinding IL1Iii(View view, Object obj) {
        return (FragmentBookRackBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_book_rack);
    }

    public static FragmentBookRackBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
