package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemCardTypeLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11690I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11691IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11692ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11693L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28590LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11694LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11695iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11696ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f11697lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11698;

    @NonNull
    public static ItemCardTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCardTypeLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_card_type_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11696ill;
    }

    public ItemCardTypeLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11696ill = relativeLayout;
        this.f11698 = imageView;
        this.f11693L11 = relativeLayout2;
        this.f11694LlIl = relativeLayout3;
        this.f11691IIiI = relativeLayout4;
        this.f11697lliiI1 = relativeLayout5;
        this.f28590LLL = textView;
        this.f11695iI1iI = textView2;
        this.f11690I1L11L = textView3;
        this.f11692ILLIi = textView4;
    }

    @NonNull
    public static ItemCardTypeLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_package_img;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_package_img);
        if (imageView != null) {
            i = R$id.rl_mask;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_mask);
            if (relativeLayout != null) {
                i = R$id.rl_mask_abc;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_mask_abc);
                if (relativeLayout2 != null) {
                    i = R$id.rl_my_card;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_my_card);
                    if (relativeLayout3 != null) {
                        i = R$id.rl_my_card_book_img;
                        RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_my_card_book_img);
                        if (relativeLayout4 != null) {
                            i = R$id.tv_abc_pack;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_abc_pack);
                            if (textView != null) {
                                i = R$id.tv_card_type;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_type);
                                if (textView2 != null) {
                                    i = R$id.tv_click_open;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_click_open);
                                    if (textView3 != null) {
                                        i = R$id.tv_package_count;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_package_count);
                                        if (textView4 != null) {
                                            return new ItemCardTypeLayoutBinding((RelativeLayout) view, imageView, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, textView, textView2, textView3, textView4);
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
