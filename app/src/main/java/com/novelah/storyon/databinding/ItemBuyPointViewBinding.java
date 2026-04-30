package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ItemBuyPointViewBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11678I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11679IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11680L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28589LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11681LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11682iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11683ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11684lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f11685;

    @NonNull
    public static ItemBuyPointViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBuyPointViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_buy_point_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11683ill;
    }

    public ItemBuyPointViewBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11683ill = relativeLayout;
        this.f11685 = linearLayout;
        this.f11680L11 = linearLayout2;
        this.f11681LlIl = relativeLayout2;
        this.f11679IIiI = textView;
        this.f11684lliiI1 = textView2;
        this.f28589LLL = textView3;
        this.f11682iI1iI = textView4;
        this.f11678I1L11L = textView5;
    }

    @NonNull
    public static ItemBuyPointViewBinding bind(@NonNull View view) {
        int i = R$id.ll_left;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_left);
        if (linearLayout != null) {
            i = R$id.ll_right;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_right);
            if (linearLayout2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_get;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_get);
                if (textView != null) {
                    i = R$id.tv_subscribe;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_subscribe);
                    if (textView2 != null) {
                        i = R$id.tv_tips_1;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips_1);
                        if (textView3 != null) {
                            i = R$id.tv_tips_2;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips_2);
                            if (textView4 != null) {
                                i = R$id.tv_title;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                if (textView5 != null) {
                                    return new ItemBuyPointViewBinding(relativeLayout, linearLayout, linearLayout2, relativeLayout, textView, textView2, textView3, textView4, textView5);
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
