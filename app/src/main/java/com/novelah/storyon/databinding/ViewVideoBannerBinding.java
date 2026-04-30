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
import com.youth.banner.Banner;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewVideoBannerBinding implements ViewBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13064ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Banner f13065;

    @NonNull
    public static ViewVideoBannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewVideoBannerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_video_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13064ill;
    }

    public ViewVideoBannerBinding(RelativeLayout relativeLayout, Banner banner) {
        this.f13064ill = relativeLayout;
        this.f13065 = banner;
    }

    @NonNull
    public static ViewVideoBannerBinding bind(@NonNull View view) {
        Banner banner = (Banner) ViewBindings.findChildViewById(view, R$id.banner);
        if (banner != null) {
            return new ViewVideoBannerBinding((RelativeLayout) view, banner);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.banner)));
    }
}
