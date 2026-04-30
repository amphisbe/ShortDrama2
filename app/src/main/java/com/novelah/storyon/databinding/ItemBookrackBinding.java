package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemBookrackBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11672IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11673L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11674LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11675ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11676lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11677;

    @NonNull
    public static ItemBookrackBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBookrackBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_bookrack, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11675ill;
    }

    public ItemBookrackBinding(LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, TextView textView) {
        this.f11675ill = linearLayout;
        this.f11677 = roundImageView;
        this.f11673L11 = imageView;
        this.f11674LlIl = imageView2;
        this.f11672IIiI = linearLayout2;
        this.f11676lliiI1 = textView;
    }

    @NonNull
    public static ItemBookrackBinding bind(@NonNull View view) {
        int i = R$id.bookpic_iv;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.bookpic_iv);
        if (roundImageView != null) {
            i = R$id.iv_download;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_download);
            if (imageView != null) {
                i = R$id.iv_select;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
                if (imageView2 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R$id.tv_bookname;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                    if (textView != null) {
                        return new ItemBookrackBinding(linearLayout, roundImageView, imageView, imageView2, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
