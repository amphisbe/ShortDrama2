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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DialogVipOfferLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11247I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11248IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11249ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11250L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28494LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11251LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28495i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11252iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28496iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11253ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11254lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11255li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11256;

    @NonNull
    public static DialogVipOfferLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogVipOfferLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            i = R$id.ll_time_vip;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_time_vip);
            if (linearLayout != null) {
                i = R$id.rl_time_price;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.rl_time_price);
                if (linearLayout2 != null) {
                    i = R$id.rl_vip_info;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_vip_info);
                    if (relativeLayout != null) {
                        i = R$id.tv_automatically;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_automatically);
                        if (textView != null) {
                            i = R$id.tv_continue;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_continue);
                            if (textView2 != null) {
                                i = R$id.tv_offer_price;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_price);
                                if (textView3 != null) {
                                    i = R$id.tv_price_month;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_price_month);
                                    if (textView4 != null) {
                                        i = R$id.tv_time;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_time);
                                        if (textView5 != null) {
                                            i = R$id.tv_vip_offer;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_offer);
                                            if (textView6 != null) {
                                                i = R$id.tv_vip_time;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_time);
                                                if (textView7 != null) {
                                                    i = R$id.tv_vip_title;
                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_title);
                                                    if (textView8 != null) {
                                                        return new DialogVipOfferLayoutBinding((FrameLayout) view, imageView, linearLayout, linearLayout2, relativeLayout, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static DialogVipOfferLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_vip_offer_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11253ill;
    }

    public DialogVipOfferLayoutBinding(FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.f11253ill = frameLayout;
        this.f11256 = imageView;
        this.f11250L11 = linearLayout;
        this.f11251LlIl = linearLayout2;
        this.f11248IIiI = relativeLayout;
        this.f11254lliiI1 = textView;
        this.f28494LLL = textView2;
        this.f11252iI1iI = textView3;
        this.f11247I1L11L = textView4;
        this.f11249ILLIi = textView5;
        this.f11255li11 = textView6;
        this.f28496iIilII1 = textView7;
        this.f28495i1 = textView8;
    }
}
