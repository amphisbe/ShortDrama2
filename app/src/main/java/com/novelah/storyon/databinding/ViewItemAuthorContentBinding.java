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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewItemAuthorContentBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12896I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12897IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12898L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28845LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12899LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12900iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12901ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12902lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12903;

    @NonNull
    public static ViewItemAuthorContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemAuthorContentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_author_content, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12901ill;
    }

    public ViewItemAuthorContentBinding(RelativeLayout relativeLayout, RoundImageView roundImageView, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f12901ill = relativeLayout;
        this.f12903 = roundImageView;
        this.f12898L11 = imageView;
        this.f12899LlIl = relativeLayout2;
        this.f12897IIiI = relativeLayout3;
        this.f12902lliiI1 = textView;
        this.f28845LLL = textView2;
        this.f12900iI1iI = textView3;
        this.f12896I1L11L = textView4;
    }

    @NonNull
    public static ViewItemAuthorContentBinding bind(@NonNull View view) {
        int i = R$id.iv_img;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_img);
        if (roundImageView != null) {
            i = R$id.iv_item_top_more;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_item_top_more);
            if (imageView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.rl_bottom;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_bottom);
                if (relativeLayout2 != null) {
                    i = R$id.tv_book_comment;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_comment);
                    if (textView != null) {
                        i = R$id.tv_book_name;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_name);
                        if (textView2 != null) {
                            i = R$id.tv_book_score;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_score);
                            if (textView3 != null) {
                                i = R$id.tv_book_summary;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_summary);
                                if (textView4 != null) {
                                    return new ViewItemAuthorContentBinding(relativeLayout, roundImageView, imageView, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4);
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
