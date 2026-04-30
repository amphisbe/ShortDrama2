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
public final class DialogGetRewardBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10780I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10781IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10782ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f10783L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28429LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10784LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10785iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10786ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10787lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10788;

    @NonNull
    public static DialogGetRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogGetRewardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_get_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10786ill;
    }

    public DialogGetRewardBinding(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.f10786ill = linearLayout;
        this.f10788 = imageView;
        this.f10783L11 = relativeLayout;
        this.f10784LlIl = relativeLayout2;
        this.f10781IIiI = textView;
        this.f10787lliiI1 = textView2;
        this.f28429LLL = textView3;
        this.f10785iI1iI = textView4;
        this.f10780I1L11L = textView5;
        this.f10782ILLIi = textView6;
    }

    @NonNull
    public static DialogGetRewardBinding bind(@NonNull View view) {
        int i = R$id.iv_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
        if (imageView != null) {
            i = R$id.rl_coupon;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_coupon);
            if (relativeLayout != null) {
                i = R$id.rl_jifen;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_jifen);
                if (relativeLayout2 != null) {
                    i = R$id.tv_date;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_date);
                    if (textView != null) {
                        i = R$id.tv_discount;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_discount);
                        if (textView2 != null) {
                            i = R$id.tv_get;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_get);
                            if (textView3 != null) {
                                i = R$id.tv_jifen;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_jifen);
                                if (textView4 != null) {
                                    i = R$id.tv_jifen_name;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_jifen_name);
                                    if (textView5 != null) {
                                        i = R$id.tv_name;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_name);
                                        if (textView6 != null) {
                                            return new DialogGetRewardBinding((LinearLayout) view, imageView, relativeLayout, relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6);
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
