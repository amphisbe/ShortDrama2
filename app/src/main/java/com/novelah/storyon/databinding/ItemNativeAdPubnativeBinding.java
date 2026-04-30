package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ItemNativeAdPubnativeBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12030I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12031IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f12032ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Button f12033L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28676LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FrameLayout f12034LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RatingBar f12035iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12036ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12037lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12038;

    public static ItemNativeAdPubnativeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemNativeAdPubnativeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558743, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12036ill;
    }

    public ItemNativeAdPubnativeBinding(LinearLayout linearLayout, ImageView imageView, Button button, FrameLayout frameLayout, RelativeLayout relativeLayout, TextView textView, ImageView imageView2, RatingBar ratingBar, TextView textView2, LinearLayout linearLayout2) {
        this.f12036ill = linearLayout;
        this.f12038 = imageView;
        this.f12033L11 = button;
        this.f12034LlIl = frameLayout;
        this.f12031IIiI = relativeLayout;
        this.f12037lliiI1 = textView;
        this.f28676LLL = imageView2;
        this.f12035iI1iI = ratingBar;
        this.f12030I1L11L = textView2;
        this.f12032ILLIi = linearLayout2;
    }

    public static ItemNativeAdPubnativeBinding bind(View view) {
        int i = 2131361883;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131361883);
        if (imageView != null) {
            i = 2131361887;
            Button button = (Button) ViewBindings.findChildViewById(view, 2131361887);
            if (button != null) {
                i = 2131361888;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, 2131361888);
                if (frameLayout != null) {
                    i = 2131361889;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, 2131361889);
                    if (relativeLayout != null) {
                        i = 2131361892;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131361892);
                        if (textView != null) {
                            i = 2131361894;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, 2131361894);
                            if (imageView2 != null) {
                                i = 2131361901;
                                RatingBar ratingBar = (RatingBar) ViewBindings.findChildViewById(view, 2131361901);
                                if (ratingBar != null) {
                                    i = 2131361906;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131361906);
                                    if (textView2 != null) {
                                        LinearLayout linearLayout = (LinearLayout) view;
                                        return new ItemNativeAdPubnativeBinding(linearLayout, imageView, button, frameLayout, relativeLayout, textView, imageView2, ratingBar, textView2, linearLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
