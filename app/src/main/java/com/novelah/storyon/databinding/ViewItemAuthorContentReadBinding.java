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
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ViewItemAuthorContentReadBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12904I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12905IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12906L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28846LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12907LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12908iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12909ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12910lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12911;

    @NonNull
    public static ViewItemAuthorContentReadBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemAuthorContentReadBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_author_content_read, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12909ill;
    }

    public ViewItemAuthorContentReadBinding(RelativeLayout relativeLayout, RoundImageView roundImageView, ImageView imageView, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f12909ill = relativeLayout;
        this.f12911 = roundImageView;
        this.f12906L11 = imageView;
        this.f12907LlIl = relativeLayout2;
        this.f12905IIiI = textView;
        this.f12910lliiI1 = textView2;
        this.f28846LLL = textView3;
        this.f12908iI1iI = textView4;
        this.f12904I1L11L = textView5;
    }

    @NonNull
    public static ViewItemAuthorContentReadBinding bind(@NonNull View view) {
        int i = R$id.iv_img;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_img);
        if (roundImageView != null) {
            i = R$id.iv_item_top_more;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_item_top_more);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_book_comment;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_comment);
                if (textView != null) {
                    i = R$id.tv_book_name;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_name);
                    if (textView2 != null) {
                        i = R$id.tv_book_read;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_read);
                        if (textView3 != null) {
                            i = R$id.tv_book_score;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_score);
                            if (textView4 != null) {
                                i = R$id.tv_book_summary;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_summary);
                                if (textView5 != null) {
                                    return new ViewItemAuthorContentReadBinding(relativeLayout, roundImageView, imageView, relativeLayout, textView, textView2, textView3, textView4, textView5);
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
