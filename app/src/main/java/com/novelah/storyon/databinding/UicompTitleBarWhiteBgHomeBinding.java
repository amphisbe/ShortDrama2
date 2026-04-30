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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class UicompTitleBarWhiteBgHomeBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12651I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12652IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12653ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12654L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28797LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12655LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12656iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28798iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12657ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12658lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f12659li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f12660;

    @NonNull
    public static UicompTitleBarWhiteBgHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UicompTitleBarWhiteBgHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.uicomp_title_bar_white_bg_home, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12657ill;
    }

    public UicompTitleBarWhiteBgHomeBinding(RelativeLayout relativeLayout, View view, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout, TextView textView5) {
        this.f12657ill = relativeLayout;
        this.f12660 = view;
        this.f12654L11 = imageView;
        this.f12655LlIl = imageView2;
        this.f12652IIiI = relativeLayout2;
        this.f12658lliiI1 = relativeLayout3;
        this.f28797LLL = textView;
        this.f12656iI1iI = textView2;
        this.f12651I1L11L = textView3;
        this.f12653ILLIi = textView4;
        this.f12659li11 = linearLayout;
        this.f28798iIilII1 = textView5;
    }

    @NonNull
    public static UicompTitleBarWhiteBgHomeBinding bind(@NonNull View view) {
        int i = 2131361998;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, 2131361998);
        if (viewFindChildViewById != null) {
            i = R$id.title_iv_left_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_left_image);
            if (imageView != null) {
                i = R$id.title_iv_right_image;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_right_image);
                if (imageView2 != null) {
                    i = R$id.title_ll_right_countdown;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.title_ll_right_countdown);
                    if (relativeLayout != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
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
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.titlt_ll_right);
                                        if (linearLayout != null) {
                                            i = R$id.tv_redpoint;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_redpoint);
                                            if (textView5 != null) {
                                                return new UicompTitleBarWhiteBgHomeBinding(relativeLayout2, viewFindChildViewById, imageView, imageView2, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, linearLayout, textView5);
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
