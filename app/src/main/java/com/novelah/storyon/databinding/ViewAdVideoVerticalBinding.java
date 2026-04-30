package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.view.AdVideoView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ViewAdVideoVerticalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12729L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12730ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AdVideoView f12731;

    @NonNull
    public static ViewAdVideoVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdVideoVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_video_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12730ill;
    }

    public ViewAdVideoVerticalBinding(LinearLayout linearLayout, AdVideoView adVideoView, LinearLayout linearLayout2) {
        this.f12730ill = linearLayout;
        this.f12731 = adVideoView;
        this.f12729L11 = linearLayout2;
    }

    @NonNull
    public static ViewAdVideoVerticalBinding bind(@NonNull View view) {
        AdVideoView adVideoView = (AdVideoView) ViewBindings.findChildViewById(view, R$id.adVideoView);
        if (adVideoView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new ViewAdVideoVerticalBinding(linearLayout, adVideoView, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.adVideoView)));
    }
}
