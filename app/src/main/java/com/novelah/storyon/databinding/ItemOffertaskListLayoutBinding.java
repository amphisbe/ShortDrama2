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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ItemOffertaskListLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12099IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12100L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28692LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12101LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12102iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12103ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12104lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12105;

    @NonNull
    public static ItemOffertaskListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOffertaskListLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_offertask_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12103ill;
    }

    public ItemOffertaskListLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f12103ill = relativeLayout;
        this.f12105 = imageView;
        this.f12100L11 = linearLayout;
        this.f12101LlIl = relativeLayout2;
        this.f12099IIiI = textView;
        this.f12104lliiI1 = textView2;
        this.f28692LLL = textView3;
        this.f12102iI1iI = textView4;
    }

    @NonNull
    public static ItemOffertaskListLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_offertask;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_offertask);
        if (imageView != null) {
            i = R$id.ll_offertask_right;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_offertask_right);
            if (linearLayout != null) {
                i = R$id.rl_offer;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_offer);
                if (relativeLayout != null) {
                    i = R$id.tv_offer_tag;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_tag);
                    if (textView != null) {
                        i = R$id.tv_offertask_gold;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offertask_gold);
                        if (textView2 != null) {
                            i = R$id.tv_offertask_info;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offertask_info);
                            if (textView3 != null) {
                                i = R$id.tv_offertask_state;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offertask_state);
                                if (textView4 != null) {
                                    return new ItemOffertaskListLayoutBinding((RelativeLayout) view, imageView, linearLayout, relativeLayout, textView, textView2, textView3, textView4);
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
