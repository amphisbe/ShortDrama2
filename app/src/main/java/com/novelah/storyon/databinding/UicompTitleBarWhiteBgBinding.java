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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class UicompTitleBarWhiteBgBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12641I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12642IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12643ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12644L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28794LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12645LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28795i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12646iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final LinearLayout f28796iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12647ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12648lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ImageView f12649li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f12650;

    @NonNull
    public static UicompTitleBarWhiteBgBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UicompTitleBarWhiteBgBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.uicomp_title_bar_white_bg, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12647ill;
    }

    public UicompTitleBarWhiteBgBinding(RelativeLayout relativeLayout, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, ImageView imageView5, LinearLayout linearLayout, TextView textView4) {
        this.f12647ill = relativeLayout;
        this.f12650 = view;
        this.f12644L11 = imageView;
        this.f12645LlIl = imageView2;
        this.f12642IIiI = imageView3;
        this.f12648lliiI1 = imageView4;
        this.f28794LLL = relativeLayout2;
        this.f12646iI1iI = textView;
        this.f12641I1L11L = textView2;
        this.f12643ILLIi = textView3;
        this.f12649li11 = imageView5;
        this.f28796iIilII1 = linearLayout;
        this.f28795i1 = textView4;
    }

    @NonNull
    public static UicompTitleBarWhiteBgBinding bind(@NonNull View view) {
        int i = 2131361998;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, 2131361998);
        if (viewFindChildViewById != null) {
            i = R$id.iv_title_left_red_point;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_title_left_red_point);
            if (imageView != null) {
                i = R$id.title_iv_left_image;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_left_image);
                if (imageView2 != null) {
                    i = R$id.title_iv_right_image;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_right_image);
                    if (imageView3 != null) {
                        i = R$id.title_iv_title;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_title);
                        if (imageView4 != null) {
                            RelativeLayout relativeLayout = (RelativeLayout) view;
                            i = R$id.title_tv_left_text;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_left_text);
                            if (textView != null) {
                                i = R$id.title_tv_right_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_right_text);
                                if (textView2 != null) {
                                    i = R$id.title_tv_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.title_tv_title);
                                    if (textView3 != null) {
                                        i = R$id.uiComp_title_bar_white_bg_iv_message;
                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R$id.uiComp_title_bar_white_bg_iv_message);
                                        if (imageView5 != null) {
                                            i = R$id.uiComp_title_bar_white_bg_Relative_Layout;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.uiComp_title_bar_white_bg_Relative_Layout);
                                            if (linearLayout != null) {
                                                i = R$id.uiComp_title_bar_white_bg_tv_review;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.uiComp_title_bar_white_bg_tv_review);
                                                if (textView4 != null) {
                                                    return new UicompTitleBarWhiteBgBinding(relativeLayout, viewFindChildViewById, imageView, imageView2, imageView3, imageView4, relativeLayout, textView, textView2, textView3, imageView5, linearLayout, textView4);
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
}
