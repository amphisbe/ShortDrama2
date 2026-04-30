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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemVipLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12451I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12452IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12453ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12454L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12455LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28766LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12456LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f12457LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28767i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28768iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f12458iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28769iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12459ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12460ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12461lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12462li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12463;

    @NonNull
    public static ItemVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemVipLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_select;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
        if (imageView != null) {
            i = R$id.ll_down;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_down);
            if (linearLayout != null) {
                i = R$id.ll_offer_price;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_offer_price);
                if (linearLayout2 != null) {
                    i = R$id.rl_bg;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_bg);
                    if (relativeLayout != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i = R$id.rl_root;
                        RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_root);
                        if (relativeLayout3 != null) {
                            i = R$id.rl_time_price;
                            RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_time_price);
                            if (relativeLayout4 != null) {
                                i = R$id.tv_automatically;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_automatically);
                                if (textView != null) {
                                    i = R$id.tv_countdown_hour;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_hour);
                                    if (textView2 != null) {
                                        i = R$id.tv_countdown_min;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_min);
                                        if (textView3 != null) {
                                            i = R$id.tv_countdown_sec;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_sec);
                                            if (textView4 != null) {
                                                i = R$id.tv_offer_price;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_price);
                                                if (textView5 != null) {
                                                    i = R$id.tv_price;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_price);
                                                    if (textView6 != null) {
                                                        i = R$id.tv_price_month;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_price_month);
                                                        if (textView7 != null) {
                                                            i = R$id.tv_vip_offer;
                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_offer);
                                                            if (textView8 != null) {
                                                                i = R$id.tv_vip_time;
                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_vip_time);
                                                                if (textView9 != null) {
                                                                    return new ItemVipLayoutBinding(relativeLayout2, imageView, linearLayout, linearLayout2, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
    public static ItemVipLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_vip_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12460ill;
    }

    public ItemVipLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.f12460ill = relativeLayout;
        this.f12463 = imageView;
        this.f12454L11 = linearLayout;
        this.f12456LlIl = linearLayout2;
        this.f12452IIiI = relativeLayout2;
        this.f12461lliiI1 = relativeLayout3;
        this.f28766LLL = relativeLayout4;
        this.f12458iI1iI = relativeLayout5;
        this.f12451I1L11L = textView;
        this.f12453ILLIi = textView2;
        this.f12462li11 = textView3;
        this.f28769iIilII1 = textView4;
        this.f28767i1 = textView5;
        this.f12459ili11 = textView6;
        this.f12455LIl = textView7;
        this.f28768iI = textView8;
        this.f12457LlLiLL = textView9;
    }
}
