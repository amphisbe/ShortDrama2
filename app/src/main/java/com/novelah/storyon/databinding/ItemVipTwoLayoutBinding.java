package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ItemVipTwoLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12468I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12469IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12470ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12471L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28770LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12472LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12473iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12474ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12475lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12476li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12477;

    public static ItemVipTwoLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemVipTwoLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_vip_two_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12474ill;
    }

    public ItemVipTwoLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f12474ill = relativeLayout;
        this.f12477 = imageView;
        this.f12471L11 = linearLayout;
        this.f12472LlIl = relativeLayout2;
        this.f12469IIiI = relativeLayout3;
        this.f12475lliiI1 = relativeLayout4;
        this.f28770LLL = textView;
        this.f12473iI1iI = textView2;
        this.f12468I1L11L = textView3;
        this.f12470ILLIi = textView4;
        this.f12476li11 = textView5;
    }

    public static ItemVipTwoLayoutBinding bind(View view) {
        int i = R$id.iv_select;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
        if (imageView != null) {
            i = R$id.ll_offer_price;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_offer_price);
            if (linearLayout != null) {
                i = R$id.rl_bg;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_bg);
                if (relativeLayout != null) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) view;
                    i = R$id.rl_root;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_root);
                    if (relativeLayout3 != null) {
                        i = R$id.tv_offer_price;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_price);
                        if (textView != null) {
                            i = R$id.tv_price;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_price);
                            if (textView2 != null) {
                                i = R$id.tv_price_month;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_price_month);
                                if (textView3 != null) {
                                    i = R$id.tv_vip_offer;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_offer);
                                    if (textView4 != null) {
                                        i = R$id.tv_vip_time;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_time);
                                        if (textView5 != null) {
                                            return new ItemVipTwoLayoutBinding(relativeLayout2, imageView, linearLayout, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3, textView4, textView5);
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
