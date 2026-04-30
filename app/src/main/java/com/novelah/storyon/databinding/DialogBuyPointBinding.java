package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogBuyPointBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10671I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RecyclerView f10672IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10673L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28424LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10674LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10675iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10676ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10677lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10678;

    @NonNull
    public static DialogBuyPointBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogBuyPointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_buy_point, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10676ill;
    }

    public DialogBuyPointBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f10676ill = linearLayout;
        this.f10678 = imageView;
        this.f10673L11 = imageView2;
        this.f10674LlIl = linearLayout2;
        this.f10672IIiI = recyclerView;
        this.f10677lliiI1 = textView;
        this.f28424LLL = textView2;
        this.f10675iI1iI = textView3;
        this.f10671I1L11L = textView4;
    }

    @NonNull
    public static DialogBuyPointBinding bind(@NonNull View view) {
        int i = 2131362385;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362385);
        if (imageView != null) {
            i = R$id.iv_close;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
            if (imageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.recycler_view;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view);
                if (recyclerView != null) {
                    i = R$id.tv_author;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author);
                    if (textView != null) {
                        i = R$id.tv_my_jifen;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_jifen);
                        if (textView2 != null) {
                            i = R$id.tv_my_jifen2;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_my_jifen2);
                            if (textView3 != null) {
                                i = R$id.tv_submit;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_submit);
                                if (textView4 != null) {
                                    return new DialogBuyPointBinding(linearLayout, imageView, imageView2, linearLayout, recyclerView, textView, textView2, textView3, textView4);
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
