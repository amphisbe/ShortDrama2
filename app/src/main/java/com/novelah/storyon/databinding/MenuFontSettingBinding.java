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
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.ColorSelectView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class MenuFontSettingBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final RelativeLayout f28777I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final View f28778I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final ImageView f12540I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ColorSelectView f12541IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ImageView f12542ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final LinearLayout f12543I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ColorSelectView f12544L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28779L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final LinearLayout f12545LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28780LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ColorSelectView f12546LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final AppCompatSeekBar f12547LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ImageView f28781i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final LinearLayout f28782iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ImageView f12548iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ImageView f28783iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final RelativeLayout f12549iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final LinearLayout f12550iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinearLayout f12551ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public final View f28784ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12552ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final View f28785l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final TextView f28786lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f12553lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ImageView f12554li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f12555i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ColorSelectView f12556;

    @NonNull
    public static MenuFontSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MenuFontSettingBinding bind(@NonNull View view) {
        int i = R$id.cv_black;
        ColorSelectView colorSelectView = (ColorSelectView) ViewBindings.findChildViewById(view, R$id.cv_black);
        if (colorSelectView != null) {
            i = R$id.cv_gray;
            ColorSelectView colorSelectView2 = (ColorSelectView) ViewBindings.findChildViewById(view, R$id.cv_gray);
            if (colorSelectView2 != null) {
                i = R$id.cv_green;
                ColorSelectView colorSelectView3 = (ColorSelectView) ViewBindings.findChildViewById(view, R$id.cv_green);
                if (colorSelectView3 != null) {
                    i = R$id.cv_yellow;
                    ColorSelectView colorSelectView4 = (ColorSelectView) ViewBindings.findChildViewById(view, R$id.cv_yellow);
                    if (colorSelectView4 != null) {
                        i = R$id.iv_horizontal;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_horizontal);
                        if (imageView != null) {
                            i = R$id.iv_line_space_minus;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_line_space_minus);
                            if (imageView2 != null) {
                                i = R$id.iv_line_space_plus;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_line_space_plus);
                                if (imageView3 != null) {
                                    i = R$id.iv_size_big;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_size_big);
                                    if (imageView4 != null) {
                                        i = R$id.iv_size_small;
                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_size_small);
                                        if (imageView5 != null) {
                                            i = R$id.iv_text_font_minus;
                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_text_font_minus);
                                            if (imageView6 != null) {
                                                i = R$id.iv_text_font_plus;
                                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_text_font_plus);
                                                if (imageView7 != null) {
                                                    i = R$id.iv_vertical;
                                                    ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_vertical);
                                                    if (imageView8 != null) {
                                                        i = R$id.ll_font_seting;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_font_seting);
                                                        if (linearLayout != null) {
                                                            i = R$id.ll_orientation;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_orientation);
                                                            if (linearLayout2 != null) {
                                                                LinearLayout linearLayout3 = (LinearLayout) view;
                                                                i = R$id.read_setting_sb_brightness;
                                                                AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) ViewBindings.findChildViewById(view, R$id.read_setting_sb_brightness);
                                                                if (appCompatSeekBar != null) {
                                                                    i = R$id.read_setting_tv_font_minus;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.read_setting_tv_font_minus);
                                                                    if (linearLayout4 != null) {
                                                                        i = R$id.read_setting_tv_font_plus;
                                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.read_setting_tv_font_plus);
                                                                        if (linearLayout5 != null) {
                                                                            i = R$id.rl_horizontal;
                                                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_horizontal);
                                                                            if (relativeLayout != null) {
                                                                                i = R$id.rl_vertical;
                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vertical);
                                                                                if (relativeLayout2 != null) {
                                                                                    i = R$id.tv_horizontal;
                                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_horizontal);
                                                                                    if (textView != null) {
                                                                                        i = R$id.tv_size;
                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_size);
                                                                                        if (textView2 != null) {
                                                                                            i = R$id.tv_vertical;
                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vertical);
                                                                                            if (textView3 != null) {
                                                                                                i = R$id.v_font_gap;
                                                                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_font_gap);
                                                                                                if (viewFindChildViewById != null) {
                                                                                                    i = R$id.v_line_space_gap;
                                                                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v_line_space_gap);
                                                                                                    if (viewFindChildViewById2 != null) {
                                                                                                        i = R$id.vwNavigationBar;
                                                                                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.vwNavigationBar);
                                                                                                        if (viewFindChildViewById3 != null) {
                                                                                                            return new MenuFontSettingBinding(linearLayout3, colorSelectView, colorSelectView2, colorSelectView3, colorSelectView4, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, linearLayout, linearLayout2, linearLayout3, appCompatSeekBar, linearLayout4, linearLayout5, relativeLayout, relativeLayout2, textView, textView2, textView3, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static MenuFontSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.menu_font_setting, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12552ill;
    }

    public MenuFontSettingBinding(LinearLayout linearLayout, ColorSelectView colorSelectView, ColorSelectView colorSelectView2, ColorSelectView colorSelectView3, ColorSelectView colorSelectView4, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, AppCompatSeekBar appCompatSeekBar, LinearLayout linearLayout5, LinearLayout linearLayout6, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, View view, View view2, View view3) {
        this.f12552ill = linearLayout;
        this.f12556 = colorSelectView;
        this.f12544L11 = colorSelectView2;
        this.f12546LlIl = colorSelectView3;
        this.f12541IIiI = colorSelectView4;
        this.f12553lliiI1 = imageView;
        this.f28780LLL = imageView2;
        this.f12548iI1iI = imageView3;
        this.f12540I1L11L = imageView4;
        this.f12542ILLIi = imageView5;
        this.f12554li11 = imageView6;
        this.f28783iIilII1 = imageView7;
        this.f28781i1 = imageView8;
        this.f12551ili11 = linearLayout2;
        this.f12545LIl = linearLayout3;
        this.f28782iI = linearLayout4;
        this.f12547LlLiLL = appCompatSeekBar;
        this.f12543I = linearLayout5;
        this.f12550iiIIi11 = linearLayout6;
        this.f12549iILilI = relativeLayout;
        this.f28777I1 = relativeLayout2;
        this.f12555i11i = textView;
        this.f28779L1iI1 = textView2;
        this.f28786lL = textView3;
        this.f28785l1Lll = view;
        this.f28778I1IILIIL = view2;
        this.f28784ill1LI1l = view3;
    }
}
