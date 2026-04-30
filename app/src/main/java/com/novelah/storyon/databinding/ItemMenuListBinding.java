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
public final class ItemMenuListBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11951IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11952L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11953LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11954ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11955;

    @NonNull
    public static ItemMenuListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMenuListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_menu_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11954ill;
    }

    public ItemMenuListBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView) {
        this.f11954ill = relativeLayout;
        this.f11955 = imageView;
        this.f11952L11 = imageView2;
        this.f11953LlIl = relativeLayout2;
        this.f11951IIiI = textView;
    }

    @NonNull
    public static ItemMenuListBinding bind(@NonNull View view) {
        int i = R$id.iv_mune;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_mune);
        if (imageView != null) {
            i = R$id.iv_mune_red_point;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_mune_red_point);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_mune;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mune);
                if (textView != null) {
                    return new ItemMenuListBinding(relativeLayout, imageView, imageView2, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
