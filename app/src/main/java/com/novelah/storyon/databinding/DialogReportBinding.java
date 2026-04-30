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
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogReportBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11099I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11100IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11101ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11102L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final View f11103LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28474LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11104LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final View f11105LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28475i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28476iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11106iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28477iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f11107ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11108ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11109lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11110li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11111;

    @NonNull
    public static DialogReportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReportBinding bind(@NonNull View view) {
        int i = R$id.iv_img;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_img);
        if (roundImageView != null) {
            i = R$id.iv_report;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_report);
            if (imageView != null) {
                i = R$id.iv_right;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_right);
                if (imageView2 != null) {
                    i = R$id.iv_right2;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_right2);
                    if (imageView3 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i = R$id.rl_read;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_read);
                        if (relativeLayout != null) {
                            i = R$id.rl_report;
                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_report);
                            if (relativeLayout2 != null) {
                                i = R$id.tv_book_name2;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_name2);
                                if (textView != null) {
                                    i = R$id.tv_cancel;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel);
                                    if (textView2 != null) {
                                        i = R$id.tv_comment;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_comment);
                                        if (textView3 != null) {
                                            i = R$id.tv_name2;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name2);
                                            if (textView4 != null) {
                                                i = R$id.tv_report;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_report);
                                                if (textView5 != null) {
                                                    i = R$id.tv_report2;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_report2);
                                                    if (textView6 != null) {
                                                        i = R$id.view;
                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view);
                                                        if (viewFindChildViewById != null) {
                                                            i = R$id.view1;
                                                            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.view1);
                                                            if (viewFindChildViewById2 != null) {
                                                                i = R$id.view2;
                                                                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.view2);
                                                                if (viewFindChildViewById3 != null) {
                                                                    return new DialogReportBinding(linearLayout, roundImageView, imageView, imageView2, imageView3, linearLayout, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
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
    public static DialogReportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_report, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11108ill;
    }

    public DialogReportBinding(LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view, View view2, View view3) {
        this.f11108ill = linearLayout;
        this.f11111 = roundImageView;
        this.f11102L11 = imageView;
        this.f11104LlIl = imageView2;
        this.f11100IIiI = imageView3;
        this.f11109lliiI1 = linearLayout2;
        this.f28474LLL = relativeLayout;
        this.f11106iI1iI = relativeLayout2;
        this.f11099I1L11L = textView;
        this.f11101ILLIi = textView2;
        this.f11110li11 = textView3;
        this.f28477iIilII1 = textView4;
        this.f28475i1 = textView5;
        this.f11107ili11 = textView6;
        this.f11103LIl = view;
        this.f28476iI = view2;
        this.f11105LlLiLL = view3;
    }
}
