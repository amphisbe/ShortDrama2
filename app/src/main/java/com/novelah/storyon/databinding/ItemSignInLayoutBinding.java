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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemSignInLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12261IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12262L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12263LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12264ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12265lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12266;

    @NonNull
    public static ItemSignInLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemSignInLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_sign_in_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12264ill;
    }

    public ItemSignInLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2) {
        this.f12264ill = relativeLayout;
        this.f12266 = imageView;
        this.f12262L11 = imageView2;
        this.f12263LlIl = relativeLayout2;
        this.f12261IIiI = textView;
        this.f12265lliiI1 = textView2;
    }

    @NonNull
    public static ItemSignInLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_card_sign;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_card_sign);
        if (imageView != null) {
            i = R$id.iv_item_state;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_item_state);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_item_day;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_item_day);
                if (textView != null) {
                    i = R$id.tv_item_gold;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_item_gold);
                    if (textView2 != null) {
                        return new ItemSignInLayoutBinding(relativeLayout, imageView, imageView2, relativeLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
