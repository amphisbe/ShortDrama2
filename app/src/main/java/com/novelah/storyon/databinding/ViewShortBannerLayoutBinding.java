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
import com.novelah.widget.BannerVideoView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewShortBannerLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f13039ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BannerVideoView f13040;

    @NonNull
    public static ViewShortBannerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewShortBannerLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_short_banner_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f13039ill;
    }

    public ViewShortBannerLayoutBinding(RelativeLayout relativeLayout, BannerVideoView bannerVideoView) {
        this.f13039ill = relativeLayout;
        this.f13040 = bannerVideoView;
    }

    @NonNull
    public static ViewShortBannerLayoutBinding bind(@NonNull View view) {
        BannerVideoView bannerVideoView = (BannerVideoView) ViewBindings.findChildViewById(view, R$id.bannerView);
        if (bannerVideoView != null) {
            return new ViewShortBannerLayoutBinding((RelativeLayout) view, bannerVideoView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.bannerView)));
    }
}
