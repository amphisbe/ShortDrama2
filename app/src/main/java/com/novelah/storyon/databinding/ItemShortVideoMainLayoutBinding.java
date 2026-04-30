package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.novelah.widget.TagView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemShortVideoMainLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TagView f12229IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12230L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12231LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12232ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12233lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12234;

    @NonNull
    public static ItemShortVideoMainLayoutBinding bind(@NonNull View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.ll_book_item;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_item);
            if (linearLayout != null) {
                i = R$id.tagView;
                TagView tagView = (TagView) ViewBindings.findChildViewById(view, R$id.tagView);
                if (tagView != null) {
                    i = R$id.tv_bookname;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                    if (textView != null) {
                        return new ItemShortVideoMainLayoutBinding(exposureLayout, exposureLayout, roundImageView, linearLayout, tagView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemShortVideoMainLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemShortVideoMainLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_short_video_main_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12232ill;
    }

    public ItemShortVideoMainLayoutBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, LinearLayout linearLayout, TagView tagView, TextView textView) {
        this.f12232ill = exposureLayout;
        this.f12234 = exposureLayout2;
        this.f12230L11 = roundImageView;
        this.f12231LlIl = linearLayout;
        this.f12229IIiI = tagView;
        this.f12233lliiI1 = textView;
    }
}
