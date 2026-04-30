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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class FragmentAuthorFollowBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11311IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11312L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28501LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f11313LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImageView f11314ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11315lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final PageRefreshLayout f11316;

    public static FragmentAuthorFollowBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentAuthorFollowBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_author_follow, null, false, obj);
    }

    @NonNull
    public static FragmentAuthorFollowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentAuthorFollowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentAuthorFollowBinding(Object obj, View view, int i, ImageView imageView, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.f11314ill = imageView;
        this.f11316 = pageRefreshLayout;
        this.f11312L11 = relativeLayout;
        this.f11313LlIl = recyclerView;
        this.f11311IIiI = textView;
        this.f11315lliiI1 = textView2;
    }

    public static FragmentAuthorFollowBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentAuthorFollowBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_author_follow, viewGroup, z, obj);
    }

    public static FragmentAuthorFollowBinding IL1Iii(View view, Object obj) {
        return (FragmentAuthorFollowBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_author_follow);
    }

    public static FragmentAuthorFollowBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
