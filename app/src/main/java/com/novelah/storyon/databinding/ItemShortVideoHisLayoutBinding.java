package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemShortVideoHisLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12216IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12217L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28710LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12218LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12219iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12220ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12221lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12222;

    @NonNull
    public static ItemShortVideoHisLayoutBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.iv_follow;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_follow);
            if (imageView != null) {
                i = R$id.iv_select;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
                if (imageView2 != null) {
                    i = R$id.ll_book_item;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_item);
                    if (linearLayout != null) {
                        i = R$id.tv_bookname;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                        if (textView != null) {
                            i = R$id.tv_video_count;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_video_count);
                            if (textView2 != null) {
                                return new ItemShortVideoHisLayoutBinding(exposureLayout, exposureLayout, roundImageView, imageView, imageView2, linearLayout, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemShortVideoHisLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortVideoHisLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_video_his_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12220ill;
    }

    public ItemShortVideoHisLayoutBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f12220ill = exposureLayout;
        this.f12222 = exposureLayout2;
        this.f12217L11 = roundImageView;
        this.f12218LlIl = imageView;
        this.f12216IIiI = imageView2;
        this.f12221lliiI1 = linearLayout;
        this.f28710LLL = textView;
        this.f12219iI1iI = textView2;
    }
}
