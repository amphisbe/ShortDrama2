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
import com.novelah.widget.BannerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ViewHomeBannerBinding implements ViewBinding {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12883ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BannerView f12884;

    @NonNull
    public static ViewHomeBannerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewHomeBannerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_home_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12883ill;
    }

    public ViewHomeBannerBinding(RelativeLayout relativeLayout, BannerView bannerView) {
        this.f12883ill = relativeLayout;
        this.f12884 = bannerView;
    }

    @NonNull
    public static ViewHomeBannerBinding bind(@NonNull View view) {
        BannerView bannerView = (BannerView) ViewBindings.findChildViewById(view, R$id.bannerView);
        if (bannerView != null) {
            return new ViewHomeBannerBinding((RelativeLayout) view, bannerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.bannerView)));
    }
}
