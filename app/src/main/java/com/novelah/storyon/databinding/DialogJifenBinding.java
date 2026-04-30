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
public final class DialogJifenBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10957I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10958IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10959L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28458LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f10960LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10961iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10962ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10963lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10964;

    @NonNull
    public static DialogJifenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogJifenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_jifen, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10962ill;
    }

    public DialogJifenBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f10962ill = relativeLayout;
        this.f10964 = imageView;
        this.f10959L11 = imageView2;
        this.f10960LlIl = relativeLayout2;
        this.f10958IIiI = textView;
        this.f10963lliiI1 = textView2;
        this.f28458LLL = textView3;
        this.f10961iI1iI = textView4;
        this.f10957I1L11L = textView5;
    }

    @NonNull
    public static DialogJifenBinding bind(@NonNull View view) {
        int i = R$id.iv_card;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_card);
        if (imageView != null) {
            i = R$id.iv_close;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
            if (imageView2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R$id.tv_days;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_days);
                if (textView != null) {
                    i = R$id.tv_jifen;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_jifen);
                    if (textView2 != null) {
                        i = R$id.tv_ok;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
                        if (textView3 != null) {
                            i = R$id.tv_tips;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                            if (textView4 != null) {
                                i = R$id.tv_title;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                if (textView5 != null) {
                                    return new DialogJifenBinding(relativeLayout, imageView, imageView2, relativeLayout, textView, textView2, textView3, textView4, textView5);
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
