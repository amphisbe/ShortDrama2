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
public final class GridItemBookrackBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11595IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ExposureLayout f11596L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11597LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f11598ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11599lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11600;

    @NonNull
    public static GridItemBookrackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GridItemBookrackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.grid_item_bookrack, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f11598ill;
    }

    public GridItemBookrackBinding(ExposureLayout exposureLayout, RoundImageView roundImageView, ExposureLayout exposureLayout2, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        this.f11598ill = exposureLayout;
        this.f11600 = roundImageView;
        this.f11596L11 = exposureLayout2;
        this.f11597LlIl = imageView;
        this.f11595IIiI = linearLayout;
        this.f11599lliiI1 = textView;
    }

    @NonNull
    public static GridItemBookrackBinding bind(@NonNull View view) {
        int i = R$id.bookpic_iv;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.bookpic_iv);
        if (roundImageView != null) {
            ExposureLayout exposureLayout = (ExposureLayout) view;
            i = R$id.iv_download;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_download);
            if (imageView != null) {
                i = R$id.ll_root;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_root);
                if (linearLayout != null) {
                    i = R$id.tv_bookname;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                    if (textView != null) {
                        return new GridItemBookrackBinding(exposureLayout, roundImageView, exposureLayout, imageView, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
