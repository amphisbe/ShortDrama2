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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogNovelGetCardBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10999IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11000L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28461LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11001LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11002iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11003ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11004lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11005;

    @NonNull
    public static DialogNovelGetCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogNovelGetCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_novel_get_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11003ill;
    }

    public DialogNovelGetCardBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f11003ill = linearLayout;
        this.f11005 = imageView;
        this.f11000L11 = linearLayout2;
        this.f11001LlIl = relativeLayout;
        this.f10999IIiI = textView;
        this.f11004lliiI1 = textView2;
        this.f28461LLL = textView3;
        this.f11002iI1iI = textView4;
    }

    @NonNull
    public static DialogNovelGetCardBinding bind(@NonNull View view) {
        int i = R$id.iv_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R$id.rl_cover;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_cover);
            if (relativeLayout != null) {
                i = R$id.tv_activity;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_activity);
                if (textView != null) {
                    i = R$id.tv_original_info;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_original_info);
                    if (textView2 != null) {
                        i = R$id.tv_send;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_send);
                        if (textView3 != null) {
                            i = R$id.tv_title;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                            if (textView4 != null) {
                                return new DialogNovelGetCardBinding(linearLayout, imageView, linearLayout, relativeLayout, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
