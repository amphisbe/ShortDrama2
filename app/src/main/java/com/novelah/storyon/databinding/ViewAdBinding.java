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
import com.novelah.page.read.BookView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.NativeAdView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ViewAdBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12692IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final BookView f12693L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12694LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12695ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final NativeAdView f12696;

    @NonNull
    public static ViewAdBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAdBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_ad, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12695ill;
    }

    public ViewAdBinding(RelativeLayout relativeLayout, NativeAdView nativeAdView, BookView bookView, RelativeLayout relativeLayout2, TextView textView) {
        this.f12695ill = relativeLayout;
        this.f12696 = nativeAdView;
        this.f12693L11 = bookView;
        this.f12694LlIl = relativeLayout2;
        this.f12692IIiI = textView;
    }

    @NonNull
    public static ViewAdBinding bind(@NonNull View view) {
        int i = R$id.adContainer;
        NativeAdView nativeAdView = (NativeAdView) ViewBindings.findChildViewById(view, R$id.adContainer);
        if (nativeAdView != null) {
            i = R$id.bookView;
            BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (bookView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_tips;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                if (textView != null) {
                    return new ViewAdBinding(relativeLayout, nativeAdView, bookView, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
