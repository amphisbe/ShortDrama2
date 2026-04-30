package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.TagRankView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ItemRankTabBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RelativeLayout f12141I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12142IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f12143ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f12144I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f12145L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12146LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28699LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12147LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f12148LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28700i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28701iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12149iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28702iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12150ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ExposureLayout f12151ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12152lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TagRankView f12153li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ExposureLayout f12154;

    public ItemRankTabBinding(ExposureLayout exposureLayout, ExposureLayout exposureLayout2, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TagRankView tagRankView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.f12151ill = exposureLayout;
        this.f12154 = exposureLayout2;
        this.f12145L11 = roundImageView;
        this.f12147LlIl = imageView;
        this.f12142IIiI = imageView2;
        this.f12152lliiI1 = linearLayout;
        this.f28699LLL = linearLayout2;
        this.f12149iI1iI = linearLayout3;
        this.f12141I1L11L = relativeLayout;
        this.f12143ILLIi = relativeLayout2;
        this.f12153li11 = tagRankView;
        this.f28702iIilII1 = textView;
        this.f28700i1 = textView2;
        this.f12150ili11 = textView3;
        this.f12146LIl = textView4;
        this.f28701iI = textView5;
        this.f12148LlLiLL = textView6;
        this.f12144I = textView7;
    }

    public static ItemRankTabBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemRankTabBinding bind(View view) {
        ExposureLayout exposureLayout = (ExposureLayout) view;
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.iv_number;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_number);
            if (imageView != null) {
                i = R$id.iv_number_other;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_number_other);
                if (imageView2 != null) {
                    i = R$id.ll_auther;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_auther);
                    if (linearLayout != null) {
                        i = R$id.ll_book_item;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_item);
                        if (linearLayout2 != null) {
                            i = R$id.ll_tag;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_tag);
                            if (linearLayout3 != null) {
                                i = R$id.rl_rank_other;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_rank_other);
                                if (relativeLayout != null) {
                                    i = R$id.rl_rank_top;
                                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_rank_top);
                                    if (relativeLayout2 != null) {
                                        i = R$id.tagView;
                                        TagRankView tagRankView = (TagRankView) ViewBindings.findChildViewById(view, R$id.tagView);
                                        if (tagRankView != null) {
                                            i = R$id.tv_bookauthor;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookauthor);
                                            if (textView != null) {
                                                i = R$id.tv_bookname;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                                                if (textView2 != null) {
                                                    i = R$id.tv_number;
                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_number);
                                                    if (textView3 != null) {
                                                        i = R$id.tv_number_other;
                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_number_other);
                                                        if (textView4 != null) {
                                                            i = R$id.tv_state_end;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_end);
                                                            if (textView5 != null) {
                                                                i = R$id.tv_state_free;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_free);
                                                                if (textView6 != null) {
                                                                    i = R$id.tv_state_serialization;
                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_state_serialization);
                                                                    if (textView7 != null) {
                                                                        return new ItemRankTabBinding(exposureLayout, exposureLayout, roundImageView, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, relativeLayout, relativeLayout2, tagRankView, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public static ItemRankTabBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_rank_tab, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ExposureLayout getRoot() {
        return this.f12151ill;
    }
}
