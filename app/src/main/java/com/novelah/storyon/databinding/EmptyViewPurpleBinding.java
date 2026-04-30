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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class EmptyViewPurpleBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11285IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11286L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11287LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11288ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11289;

    @NonNull
    public static EmptyViewPurpleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EmptyViewPurpleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.empty_view_purple, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11288ill;
    }

    public EmptyViewPurpleBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView) {
        this.f11288ill = relativeLayout;
        this.f11289 = imageView;
        this.f11286L11 = linearLayout;
        this.f11287LlIl = relativeLayout2;
        this.f11285IIiI = textView;
    }

    @NonNull
    public static EmptyViewPurpleBinding bind(@NonNull View view) {
        int i = R$id.iv_null;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_null);
        if (imageView != null) {
            i = R$id.ll_empty_bg;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_empty_bg);
            if (linearLayout != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_null;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_null);
                if (textView != null) {
                    return new EmptyViewPurpleBinding(relativeLayout, imageView, linearLayout, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
