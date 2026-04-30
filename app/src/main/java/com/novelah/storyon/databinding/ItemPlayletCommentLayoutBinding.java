package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ItemPlayletCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12129I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12130IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12131ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12132L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28696LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12133LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final View f28697i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12134iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28698iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12135ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12136lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12137li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CircleImageView f12138;

    @NonNull
    public static ItemPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemPlayletCommentLayoutBinding bind(@NonNull View view) {
        int i = R$id.civ_comment_pic;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R$id.civ_comment_pic);
        if (circleImageView != null) {
            i = R$id.iv_comment_praise;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_praise);
            if (imageView != null) {
                i = R$id.ll_comment_top;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_comment_top);
                if (linearLayout != null) {
                    i = R$id.ll_give_a_like;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_give_a_like);
                    if (linearLayout2 != null) {
                        i = R$id.rl_comment;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_comment);
                        if (relativeLayout != null) {
                            RelativeLayout relativeLayout2 = (RelativeLayout) view;
                            i = R$id.tv_comment_content;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_content);
                            if (textView != null) {
                                i = R$id.tv_comment_nickname;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_nickname);
                                if (textView2 != null) {
                                    i = 2131364437;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, 2131364437);
                                    if (textView3 != null) {
                                        i = R$id.tv_goodCount;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_goodCount);
                                        if (textView4 != null) {
                                            i = R$id.tv_my;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my);
                                            if (textView5 != null) {
                                                i = R$id.v_comment_bottom_line;
                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_comment_bottom_line);
                                                if (viewFindChildViewById != null) {
                                                    return new ItemPlayletCommentLayoutBinding(relativeLayout2, circleImageView, imageView, linearLayout, linearLayout2, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, viewFindChildViewById);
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

    @NonNull
    public static ItemPlayletCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_playlet_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12135ill;
    }

    public ItemPlayletCommentLayoutBinding(RelativeLayout relativeLayout, CircleImageView circleImageView, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view) {
        this.f12135ill = relativeLayout;
        this.f12138 = circleImageView;
        this.f12132L11 = imageView;
        this.f12133LlIl = linearLayout;
        this.f12130IIiI = linearLayout2;
        this.f12136lliiI1 = relativeLayout2;
        this.f28696LLL = relativeLayout3;
        this.f12134iI1iI = textView;
        this.f12129I1L11L = textView2;
        this.f12131ILLIi = textView3;
        this.f12137li11 = textView4;
        this.f28698iIilII1 = textView5;
        this.f28697i1 = view;
    }
}
