package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
public final class DialogBaseRewardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28417I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10644I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10645IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f10646ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f10647I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10648L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28418L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10649LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28419LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10650LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10651LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28420i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28421iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f10652iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28422iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10653iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10654iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10655ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10656ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f10657lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f10658li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f10659i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10660;

    @NonNull
    public static DialogBaseRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBaseRewardLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_awarded;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_awarded);
        if (imageView != null) {
            i = R$id.iv_close;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
            if (imageView2 != null) {
                i = R$id.ll_ad_bg_view;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_ad_bg_view);
                if (linearLayout != null) {
                    i = R$id.ll_ad_view;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_ad_view);
                    if (linearLayout2 != null) {
                        i = R$id.ll_confirm;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_confirm);
                        if (linearLayout3 != null) {
                            i = R$id.ll_dialog;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_dialog);
                            if (linearLayout4 != null) {
                                i = R$id.ll_points;
                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_points);
                                if (linearLayout5 != null) {
                                    i = R$id.ll_win_double;
                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_win_double);
                                    if (linearLayout6 != null) {
                                        i = R$id.red_packet_dialog_liner_layout;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.red_packet_dialog_liner_layout);
                                        if (relativeLayout != null) {
                                            i = R$id.rl_top_reward;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_top_reward);
                                            if (relativeLayout2 != null) {
                                                i = R$id.tv_add;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_add);
                                                if (textView != null) {
                                                    i = R$id.tv_button;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_button);
                                                    if (textView2 != null) {
                                                        i = R$id.tv_cash_value;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cash_value);
                                                        if (textView3 != null) {
                                                            i = R$id.tv_count_down;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_count_down);
                                                            if (textView4 != null) {
                                                                i = R$id.tv_double;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_double);
                                                                if (textView5 != null) {
                                                                    i = R$id.tv_exit;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_exit);
                                                                    if (textView6 != null) {
                                                                        i = R$id.tv_my_balance;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_balance);
                                                                        if (textView7 != null) {
                                                                            i = R$id.tv_point;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_point);
                                                                            if (textView8 != null) {
                                                                                i = R$id.tv_point1;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_point1);
                                                                                if (textView9 != null) {
                                                                                    i = R$id.tv_title;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                                                                    if (textView10 != null) {
                                                                                        i = R$id.tv_top_tip;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_top_tip);
                                                                                        if (textView11 != null) {
                                                                                            i = R$id.tv_x2;
                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_x2);
                                                                                            if (textView12 != null) {
                                                                                                return new DialogBaseRewardLayoutBinding((FrameLayout) view, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12);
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
    public static DialogBaseRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_base_reward_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f10656ill;
    }

    public DialogBaseRewardLayoutBinding(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        this.f10656ill = frameLayout;
        this.f10660 = imageView;
        this.f10648L11 = imageView2;
        this.f10650LlIl = linearLayout;
        this.f10645IIiI = linearLayout2;
        this.f10657lliiI1 = linearLayout3;
        this.f28419LLL = linearLayout4;
        this.f10652iI1iI = linearLayout5;
        this.f10644I1L11L = linearLayout6;
        this.f10646ILLIi = relativeLayout;
        this.f10658li11 = relativeLayout2;
        this.f28422iIilII1 = textView;
        this.f28420i1 = textView2;
        this.f10655ili11 = textView3;
        this.f10649LIl = textView4;
        this.f28421iI = textView5;
        this.f10651LlLiLL = textView6;
        this.f10647I = textView7;
        this.f10654iiIIi11 = textView8;
        this.f10653iILilI = textView9;
        this.f28417I1 = textView10;
        this.f10659i11i = textView11;
        this.f28418L1iI1 = textView12;
    }
}
