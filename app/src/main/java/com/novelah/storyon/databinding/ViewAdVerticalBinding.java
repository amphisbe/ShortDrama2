package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.NativeAdView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewAdVerticalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12705L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12706LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12707ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final NativeAdView f12708;

    @NonNull
    public static ViewAdVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12707ill;
    }

    public ViewAdVerticalBinding(RelativeLayout relativeLayout, NativeAdView nativeAdView, RelativeLayout relativeLayout2, TextView textView) {
        this.f12707ill = relativeLayout;
        this.f12708 = nativeAdView;
        this.f12705L11 = relativeLayout2;
        this.f12706LlIl = textView;
    }

    @NonNull
    public static ViewAdVerticalBinding bind(@NonNull View view) {
        int i = R$id.adContainer;
        NativeAdView nativeAdView = (NativeAdView) ViewBindings.findChildViewById(view, R$id.adContainer);
        if (nativeAdView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
            if (textView != null) {
                return new ViewAdVerticalBinding(relativeLayout, nativeAdView, relativeLayout, textView);
            }
            i = 2131364812;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
