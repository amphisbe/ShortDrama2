package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemVideoRackBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12443I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12444IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f12445L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28765LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12446LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12447iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12448ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12449lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12450;

    @NonNull
    public static ItemVideoRackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemVideoRackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_video_rack, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12448ill;
    }

    public ItemVideoRackBinding(LinearLayout linearLayout, RoundImageView roundImageView, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3) {
        this.f12448ill = linearLayout;
        this.f12450 = roundImageView;
        this.f12445L11 = frameLayout;
        this.f12446LlIl = imageView;
        this.f12444IIiI = linearLayout2;
        this.f12449lliiI1 = linearLayout3;
        this.f28765LLL = textView;
        this.f12447iI1iI = textView2;
        this.f12443I1L11L = textView3;
    }

    @NonNull
    public static ItemVideoRackBinding bind(@NonNull View view) {
        int i = R$id.bookpic_iv;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.bookpic_iv);
        if (roundImageView != null) {
            i = R$id.fl_mask;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.fl_mask);
            if (frameLayout != null) {
                i = R$id.iv_select;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
                if (imageView != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R$id.ll_video_count;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_video_count);
                    if (linearLayout2 != null) {
                        i = R$id.tv_bookname;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                        if (textView != null) {
                            i = R$id.tv_video_count;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_count);
                            if (textView2 != null) {
                                i = R$id.tv_view_count;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_view_count);
                                if (textView3 != null) {
                                    return new ItemVideoRackBinding(linearLayout, roundImageView, frameLayout, imageView, linearLayout, linearLayout2, textView, textView2, textView3);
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
