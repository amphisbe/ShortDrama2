package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class FragmentRecommendNovelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final PageRefreshLayout f11521IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final GuideTaskView f11522L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f28565LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11523LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11524ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RecyclerView f11525lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final GuideBookHistoryView f11526;

    public static FragmentRecommendNovelBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentRecommendNovelBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_recommend_novel, null, false, obj);
    }

    @NonNull
    public static FragmentRecommendNovelBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentRecommendNovelBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public FragmentRecommendNovelBinding(Object obj, View view, int i, FrameLayout frameLayout, GuideBookHistoryView guideBookHistoryView, GuideTaskView guideTaskView, LinearLayout linearLayout, PageRefreshLayout pageRefreshLayout, RecyclerView recyclerView) {
        super(obj, view, i);
        this.f11524ill = frameLayout;
        this.f11526 = guideBookHistoryView;
        this.f11522L11 = guideTaskView;
        this.f11523LlIl = linearLayout;
        this.f11521IIiI = pageRefreshLayout;
        this.f11525lliiI1 = recyclerView;
    }

    public static FragmentRecommendNovelBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentRecommendNovelBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_recommend_novel, viewGroup, z, obj);
    }

    public static FragmentRecommendNovelBinding IL1Iii(View view, Object obj) {
        return (FragmentRecommendNovelBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_recommend_novel);
    }

    public static FragmentRecommendNovelBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
