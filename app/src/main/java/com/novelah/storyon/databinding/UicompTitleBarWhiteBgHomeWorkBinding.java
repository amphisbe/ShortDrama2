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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class UicompTitleBarWhiteBgHomeWorkBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12661I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12662IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12663ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12664L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28799LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12665LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12666iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28800iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12667ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12668lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f12669li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12670;

    @NonNull
    public static UicompTitleBarWhiteBgHomeWorkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UicompTitleBarWhiteBgHomeWorkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.uicomp_title_bar_white_bg_home_work, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12667ill;
    }

    public UicompTitleBarWhiteBgHomeWorkBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout2, TextView textView5) {
        this.f12667ill = relativeLayout;
        this.f12670 = imageView;
        this.f12664L11 = imageView2;
        this.f12665LlIl = imageView3;
        this.f12662IIiI = linearLayout;
        this.f12668lliiI1 = relativeLayout2;
        this.f28799LLL = textView;
        this.f12666iI1iI = textView2;
        this.f12661I1L11L = textView3;
        this.f12663ILLIi = textView4;
        this.f12669li11 = linearLayout2;
        this.f28800iIilII1 = textView5;
    }

    @NonNull
    public static UicompTitleBarWhiteBgHomeWorkBinding bind(@NonNull View view) {
        int i = R$id.title_iv_left_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_left_image);
        if (imageView != null) {
            i = R$id.title_iv_right_image;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_right_image);
            if (imageView2 != null) {
                i = R$id.title_iv_title;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_title);
                if (imageView3 != null) {
                    i = R$id.title_ll_right_countdown;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.title_ll_right_countdown);
                    if (linearLayout != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i = R$id.title_tv_left_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_left_text);
                        if (textView != null) {
                            i = R$id.title_tv_right_text;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_right_text);
                            if (textView2 != null) {
                                i = R$id.title_tv_right_text_count_down;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_right_text_count_down);
                                if (textView3 != null) {
                                    i = R$id.title_tv_title;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_title);
                                    if (textView4 != null) {
                                        i = R$id.titlt_ll_right;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.titlt_ll_right);
                                        if (linearLayout2 != null) {
                                            i = R$id.tv_redpoint;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_redpoint);
                                            if (textView5 != null) {
                                                return new UicompTitleBarWhiteBgHomeWorkBinding(relativeLayout, imageView, imageView2, imageView3, linearLayout, relativeLayout, textView, textView2, textView3, textView4, linearLayout2, textView5);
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
}
