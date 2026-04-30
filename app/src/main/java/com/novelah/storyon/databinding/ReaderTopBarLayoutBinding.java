package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ReaderTopBarLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final View f12615I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12616IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12617L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28792LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12618LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12619iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12620ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12621lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12622;

    @NonNull
    public static ReaderTopBarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ReaderTopBarLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.reader_top_bar_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12620ill;
    }

    public ReaderTopBarLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, TextView textView, View view) {
        this.f12620ill = relativeLayout;
        this.f12622 = imageView;
        this.f12617L11 = imageView2;
        this.f12618LlIl = imageView3;
        this.f12616IIiI = imageView4;
        this.f12621lliiI1 = imageView5;
        this.f28792LLL = imageView6;
        this.f12619iI1iI = textView;
        this.f12615I1L11L = view;
    }

    @NonNull
    public static ReaderTopBarLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_comment_switch;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_switch);
        if (imageView != null) {
            i = R$id.iv_download;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_download);
            if (imageView2 != null) {
                i = R$id.iv_right_read_title;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_right_read_title);
                if (imageView3 != null) {
                    i = R$id.ivfavorites;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R$id.ivfavorites);
                    if (imageView4 != null) {
                        i = R$id.ivshare;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R$id.ivshare);
                        if (imageView5 != null) {
                            i = R$id.ivshare_new;
                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R$id.ivshare_new);
                            if (imageView6 != null) {
                                i = R$id.tvDiLeft;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tvDiLeft);
                                if (textView != null) {
                                    i = R$id.v_bar_line;
                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_bar_line);
                                    if (viewFindChildViewById != null) {
                                        return new ReaderTopBarLayoutBinding((RelativeLayout) view, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, textView, viewFindChildViewById);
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
