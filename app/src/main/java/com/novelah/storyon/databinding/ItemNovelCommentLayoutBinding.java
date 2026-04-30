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
import com.novelah.widget.MyRatingBar;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemNovelCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28687I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f12078I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12079IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f12080ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f12081I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CircleImageView f12082L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12083LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28688LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FloorView f12084LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f12085LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28689i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28690iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12086iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final MyRatingBar f28691iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f12087iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f12088iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12089ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12090ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12091lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f12092li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final View f12093i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CircleImageView f12094;

    @NonNull
    public static ItemNovelCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNovelCommentLayoutBinding bind(@NonNull View view) {
        int i = R$id.civ_author_pic;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R$id.civ_author_pic);
        if (circleImageView != null) {
            i = R$id.civ_comment_pic;
            CircleImageView circleImageView2 = (CircleImageView) ViewBindings.findChildViewById(view, R$id.civ_comment_pic);
            if (circleImageView2 != null) {
                i = R$id.fv_comment;
                FloorView floorView = (FloorView) ViewBindings.findChildViewById(view, R$id.fv_comment);
                if (floorView != null) {
                    i = R$id.iv_comment_praise;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_praise);
                    if (imageView != null) {
                        i = R$id.iv_comment_report_or_delete;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_comment_report_or_delete);
                        if (imageView2 != null) {
                            i = R$id.ll_author_comment_top;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_author_comment_top);
                            if (linearLayout != null) {
                                i = R$id.ll_comment_top;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_comment_top);
                                if (linearLayout2 != null) {
                                    i = R$id.ll_give_a_like;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_give_a_like);
                                    if (linearLayout3 != null) {
                                        i = R$id.rl_author_reply;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_author_reply);
                                        if (relativeLayout != null) {
                                            i = R$id.rl_comment;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_comment);
                                            if (relativeLayout2 != null) {
                                                i = R$id.star_bar;
                                                MyRatingBar myRatingBar = (MyRatingBar) ViewBindings.findChildViewById(view, R$id.star_bar);
                                                if (myRatingBar != null) {
                                                    i = R$id.tv_author_edit_time;
                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author_edit_time);
                                                    if (textView != null) {
                                                        i = R$id.tv_author_penname;
                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author_penname);
                                                        if (textView2 != null) {
                                                            i = R$id.tv_author_reply_content;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author_reply_content);
                                                            if (textView3 != null) {
                                                                i = R$id.tv_author_reply_sign;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author_reply_sign);
                                                                if (textView4 != null) {
                                                                    i = R$id.tv_comment_content;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_content);
                                                                    if (textView5 != null) {
                                                                        i = R$id.tv_comment_nikename;
                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_nikename);
                                                                        if (textView6 != null) {
                                                                            i = R$id.tv_comment_praise_count;
                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment_praise_count);
                                                                            if (textView7 != null) {
                                                                                i = 2131364437;
                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, 2131364437);
                                                                                if (textView8 != null) {
                                                                                    i = R$id.tv_goodCount;
                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_goodCount);
                                                                                    if (textView9 != null) {
                                                                                        i = R$id.v_comment_bottom_line;
                                                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_comment_bottom_line);
                                                                                        if (viewFindChildViewById != null) {
                                                                                            return new ItemNovelCommentLayoutBinding((RelativeLayout) view, circleImageView, circleImageView2, floorView, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, relativeLayout, relativeLayout2, myRatingBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, viewFindChildViewById);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemNovelCommentLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_novel_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12090ill;
    }

    public ItemNovelCommentLayoutBinding(RelativeLayout relativeLayout, CircleImageView circleImageView, CircleImageView circleImageView2, FloorView floorView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, MyRatingBar myRatingBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view) {
        this.f12090ill = relativeLayout;
        this.f12094 = circleImageView;
        this.f12082L11 = circleImageView2;
        this.f12084LlIl = floorView;
        this.f12079IIiI = imageView;
        this.f12091lliiI1 = imageView2;
        this.f28688LLL = linearLayout;
        this.f12086iI1iI = linearLayout2;
        this.f12078I1L11L = linearLayout3;
        this.f12080ILLIi = relativeLayout2;
        this.f12092li11 = relativeLayout3;
        this.f28691iIilII1 = myRatingBar;
        this.f28689i1 = textView;
        this.f12089ili11 = textView2;
        this.f12083LIl = textView3;
        this.f28690iI = textView4;
        this.f12085LlLiLL = textView5;
        this.f12081I = textView6;
        this.f12088iiIIi11 = textView7;
        this.f12087iILilI = textView8;
        this.f28687I1 = textView9;
        this.f12093i11i = view;
    }
}
