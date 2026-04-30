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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemCollectCardOpenBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11725I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11726IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11727L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28591LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11728LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11729iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11730ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11731lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11732;

    @NonNull
    public static ItemCollectCardOpenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCollectCardOpenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_collect_card_open, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11730ill;
    }

    public ItemCollectCardOpenBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11730ill = relativeLayout;
        this.f11732 = imageView;
        this.f11727L11 = relativeLayout2;
        this.f11728LlIl = relativeLayout3;
        this.f11726IIiI = relativeLayout4;
        this.f11731lliiI1 = textView;
        this.f28591LLL = textView2;
        this.f11729iI1iI = textView3;
        this.f11725I1L11L = textView4;
    }

    @NonNull
    public static ItemCollectCardOpenBinding bind(@NonNull View view) {
        int i = R$id.iv_card_book_img;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_card_book_img);
        if (imageView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R$id.rl_my_card_book_img;
            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_my_card_book_img);
            if (relativeLayout2 != null) {
                i = R$id.rl_present;
                RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_present);
                if (relativeLayout3 != null) {
                    i = R$id.tv_card_num;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_num);
                    if (textView != null) {
                        i = R$id.tv_gift_name;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_gift_name);
                        if (textView2 != null) {
                            i = R$id.tv_open_card_name;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_open_card_name);
                            if (textView3 != null) {
                                i = R$id.tv_present;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_present);
                                if (textView4 != null) {
                                    return new ItemCollectCardOpenBinding(relativeLayout, imageView, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3, textView4);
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
