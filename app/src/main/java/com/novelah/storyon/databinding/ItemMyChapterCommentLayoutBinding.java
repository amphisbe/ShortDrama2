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
import com.novelah.widget.FloorView;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ItemMyChapterCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f11966I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11967IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f11968ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f11969I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FloorView f11970L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f11971LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28656LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RoundImageView f11972LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f11973LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28657i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28658iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11974iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28659iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final View f11975iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11976ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11977ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f11978lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f11979li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CircleImageView f11980;

    @NonNull
    public static ItemMyChapterCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMyChapterCommentLayoutBinding bind(@NonNull View view) {
        int i = R$id.civ_comment_pic;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R$id.civ_comment_pic);
        if (circleImageView != null) {
            i = R$id.fv_comment;
            FloorView floorView = (FloorView) ViewBindings.findChildViewById(view, R$id.fv_comment);
            if (floorView != null) {
                i = R$id.iv_book;
                RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
                if (roundImageView != null) {
                    i = R$id.iv_comment_praise;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_praise);
                    if (imageView != null) {
                        i = R$id.iv_comment_report_or_delete;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_report_or_delete);
                        if (imageView2 != null) {
                            i = R$id.ll_book_info;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_book_info);
                            if (linearLayout != null) {
                                i = R$id.ll_chapter;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_chapter);
                                if (linearLayout2 != null) {
                                    i = R$id.ll_comment_top;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_comment_top);
                                    if (linearLayout3 != null) {
                                        i = R$id.ll_give_a_like;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_give_a_like);
                                        if (linearLayout4 != null) {
                                            i = R$id.rl_comment;
                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_comment);
                                            if (relativeLayout != null) {
                                                i = R$id.tv_chapter_content;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_chapter_content);
                                                if (textView != null) {
                                                    i = R$id.tv_comment_content;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_content);
                                                    if (textView2 != null) {
                                                        i = R$id.tv_comment_nikename;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_nikename);
                                                        if (textView3 != null) {
                                                            i = R$id.tv_comment_praise_count;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_praise_count);
                                                            if (textView4 != null) {
                                                                i = 2131364437;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, 2131364437);
                                                                if (textView5 != null) {
                                                                    i = R$id.tv_goodCount;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_goodCount);
                                                                    if (textView6 != null) {
                                                                        i = R$id.tv_novelName;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_novelName);
                                                                        if (textView7 != null) {
                                                                            i = R$id.v_comment_bottom_line;
                                                                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_comment_bottom_line);
                                                                            if (viewFindChildViewById != null) {
                                                                                return new ItemMyChapterCommentLayoutBinding((RelativeLayout) view, circleImageView, floorView, roundImageView, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, linearLayout4, relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindChildViewById);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemMyChapterCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_my_chapter_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11977ill;
    }

    public ItemMyChapterCommentLayoutBinding(RelativeLayout relativeLayout, CircleImageView circleImageView, FloorView floorView, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view) {
        this.f11977ill = relativeLayout;
        this.f11980 = circleImageView;
        this.f11970L11 = floorView;
        this.f11972LlIl = roundImageView;
        this.f11967IIiI = imageView;
        this.f11978lliiI1 = imageView2;
        this.f28656LLL = linearLayout;
        this.f11974iI1iI = linearLayout2;
        this.f11966I1L11L = linearLayout3;
        this.f11968ILLIi = linearLayout4;
        this.f11979li11 = relativeLayout2;
        this.f28659iIilII1 = textView;
        this.f28657i1 = textView2;
        this.f11976ili11 = textView3;
        this.f11971LIl = textView4;
        this.f28658iI = textView5;
        this.f11973LlLiLL = textView6;
        this.f11969I = textView7;
        this.f11975iiIIi11 = view;
    }
}
