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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemNewListBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12051IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12052L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28680LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f12053LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12054iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12055ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12056lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f12057;

    @NonNull
    public static ItemNewListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNewListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_new_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12055ill;
    }

    public ItemNewListBinding(LinearLayout linearLayout, RoundImageView roundImageView, ImageView imageView, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f12055ill = linearLayout;
        this.f12057 = roundImageView;
        this.f12052L11 = imageView;
        this.f12053LlIl = linearLayout2;
        this.f12051IIiI = textView;
        this.f12056lliiI1 = textView2;
        this.f28680LLL = textView3;
        this.f12054iI1iI = textView4;
    }

    @NonNull
    public static ItemNewListBinding bind(@NonNull View view) {
        int i = R$id.iv_book;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_book);
        if (roundImageView != null) {
            i = R$id.iv_select;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_select);
            if (imageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.tv_addBookshelf;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_addBookshelf);
                if (textView != null) {
                    i = R$id.tv_bookauthor;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookauthor);
                    if (textView2 != null) {
                        i = R$id.tv_bookdesc;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookdesc);
                        if (textView3 != null) {
                            i = R$id.tv_bookname;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_bookname);
                            if (textView4 != null) {
                                return new ItemNewListBinding(linearLayout, roundImageView, imageView, linearLayout, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
