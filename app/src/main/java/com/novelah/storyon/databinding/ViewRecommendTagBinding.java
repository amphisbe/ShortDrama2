package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RecommendView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewRecommendTagBinding implements ViewBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13026ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecommendView f13027;

    @NonNull
    public static ViewRecommendTagBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewRecommendTagBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_recommend_tag, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13026ill;
    }

    public ViewRecommendTagBinding(RelativeLayout relativeLayout, RecommendView recommendView) {
        this.f13026ill = relativeLayout;
        this.f13027 = recommendView;
    }

    @NonNull
    public static ViewRecommendTagBinding bind(@NonNull View view) {
        RecommendView recommendView = (RecommendView) ViewBindings.findChildViewById(view, R$id.recommendView);
        if (recommendView != null) {
            return new ViewRecommendTagBinding((RelativeLayout) view, recommendView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.recommendView)));
    }
}
