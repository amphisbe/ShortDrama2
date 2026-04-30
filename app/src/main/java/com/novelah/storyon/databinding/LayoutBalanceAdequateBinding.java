package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class LayoutBalanceAdequateBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f12493I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f12494IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f12495ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f12496I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CheckBox f12497L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12498LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28771LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FrameLayout f12499LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f12500LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28772i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28773iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f12501iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28774iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f12502iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12503ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12504ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12505lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f12506li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CheckBox f12507;

    public static LayoutBalanceAdequateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutBalanceAdequateBinding bind(View view) {
        int i = R$id.cb_agree;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, R$id.cb_agree);
        if (checkBox != null) {
            i = R$id.cb_agree_pay;
            CheckBox checkBox2 = (CheckBox) ViewBindings.findChildViewById(view, R$id.cb_agree_pay);
            if (checkBox2 != null) {
                i = R$id.fl_bottom_bg;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.fl_bottom_bg);
                if (frameLayout != null) {
                    i = R$id.iv_right;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_right);
                    if (imageView != null) {
                        i = R$id.ll_agree_auto_pay;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_agree_auto_pay);
                        if (linearLayout != null) {
                            i = R$id.ll_balance_adequate;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_balance_adequate);
                            if (linearLayout2 != null) {
                                i = R$id.ll_balance_adequate_content;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_balance_adequate_content);
                                if (linearLayout3 != null) {
                                    i = 2131362811;
                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, 2131362811);
                                    if (linearLayout4 != null) {
                                        i = R$id.ll_show_task_dialog;
                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_show_task_dialog);
                                        if (linearLayout5 != null) {
                                            i = R$id.ll_subscri;
                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_subscri);
                                            if (linearLayout6 != null) {
                                                i = R$id.tv_invitation;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_invitation);
                                                if (textView != null) {
                                                    i = R$id.tv_my_balance;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_balance);
                                                    if (textView2 != null) {
                                                        i = R$id.tv_point_tip;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_point_tip);
                                                        if (textView3 != null) {
                                                            i = R$id.tv_read;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_read);
                                                            if (textView4 != null) {
                                                                i = R$id.tv_required_points;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_required_points);
                                                                if (textView5 != null) {
                                                                    i = R$id.tv_thank;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_thank);
                                                                    if (textView6 != null) {
                                                                        i = R$id.tvacttime;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tvacttime);
                                                                        if (textView7 != null) {
                                                                            i = R$id.tvnotip;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R$id.tvnotip);
                                                                            if (textView8 != null) {
                                                                                return new LayoutBalanceAdequateBinding((LinearLayout) view, checkBox, checkBox2, frameLayout, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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

    public static LayoutBalanceAdequateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.layout_balance_adequate, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12504ill;
    }

    public LayoutBalanceAdequateBinding(LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.f12504ill = linearLayout;
        this.f12507 = checkBox;
        this.f12497L11 = checkBox2;
        this.f12499LlIl = frameLayout;
        this.f12494IIiI = imageView;
        this.f12505lliiI1 = linearLayout2;
        this.f28771LLL = linearLayout3;
        this.f12501iI1iI = linearLayout4;
        this.f12493I1L11L = linearLayout5;
        this.f12495ILLIi = linearLayout6;
        this.f12506li11 = linearLayout7;
        this.f28774iIilII1 = textView;
        this.f28772i1 = textView2;
        this.f12503ili11 = textView3;
        this.f12498LIl = textView4;
        this.f28773iI = textView5;
        this.f12500LlLiLL = textView6;
        this.f12496I = textView7;
        this.f12502iiIIi11 = textView8;
    }
}
