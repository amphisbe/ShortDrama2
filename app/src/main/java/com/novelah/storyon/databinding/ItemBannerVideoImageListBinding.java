package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemBannerVideoImageListBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ExposureLayout f11647L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f11648ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11649;

    @NonNull
    public static ItemBannerVideoImageListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBannerVideoImageListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_banner_video_image_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f11648ill;
    }

    public ItemBannerVideoImageListBinding(ExposureLayout exposureLayout, ImageView imageView, ExposureLayout exposureLayout2) {
        this.f11648ill = exposureLayout;
        this.f11649 = imageView;
        this.f11647L11 = exposureLayout2;
    }

    @NonNull
    public static ItemBannerVideoImageListBinding bind(@NonNull View view) {
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.banner_image);
        if (imageView != null) {
            ExposureLayout exposureLayout = (ExposureLayout) view;
            return new ItemBannerVideoImageListBinding(exposureLayout, imageView, exposureLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.banner_image)));
    }
}
