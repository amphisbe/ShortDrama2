package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class FragmentShortVideoLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final PageRefreshLayout f11530IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11531L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RecyclerView f28566LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11532LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f11533iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final GuideTaskView f11534ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11535lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final GuideBookHistoryView f11536;

    public static FragmentShortVideoLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentShortVideoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_short_video_layout, null, false, obj);
    }

    @NonNull
    public static FragmentShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentShortVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentShortVideoLayoutBinding(Object obj, View view, int i, GuideTaskView guideTaskView, GuideBookHistoryView guideBookHistoryView, LinearLayout linearLayout, RelativeLayout relativeLayout, PageRefreshLayout pageRefreshLayout, RelativeLayout relativeLayout2, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11534ill = guideTaskView;
        this.f11536 = guideBookHistoryView;
        this.f11531L11 = linearLayout;
        this.f11532LlIl = relativeLayout;
        this.f11530IIiI = pageRefreshLayout;
        this.f11535lliiI1 = relativeLayout2;
        this.f28566LLL = recyclerView;
    }

    public static FragmentShortVideoLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentShortVideoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_short_video_layout, viewGroup, z, obj);
    }

    public static FragmentShortVideoLayoutBinding IL1Iii(View view, Object obj) {
        return (FragmentShortVideoLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_short_video_layout);
    }

    public static FragmentShortVideoLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
