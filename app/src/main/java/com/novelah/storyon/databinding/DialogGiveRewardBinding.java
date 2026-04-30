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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogGiveRewardBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10797I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10798IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f10799L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28430LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f10800LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10801iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10802ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10803lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10804;

    @NonNull
    public static DialogGiveRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogGiveRewardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_give_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10802ill;
    }

    public DialogGiveRewardBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f10802ill = linearLayout;
        this.f10804 = imageView;
        this.f10799L11 = linearLayout2;
        this.f10800LlIl = recyclerView;
        this.f10798IIiI = textView;
        this.f10803lliiI1 = textView2;
        this.f28430LLL = textView3;
        this.f10801iI1iI = textView4;
        this.f10797I1L11L = textView5;
    }

    @NonNull
    public static DialogGiveRewardBinding bind(@NonNull View view) {
        int i = R$id.iv_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R$id.recycler_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view);
            if (recyclerView != null) {
                i = R$id.tv_author;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_author);
                if (textView != null) {
                    i = R$id.tv_integral;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_integral);
                    if (textView2 != null) {
                        i = R$id.tv_integral_tips;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_integral_tips);
                        if (textView3 != null) {
                            i = R$id.tv_submit;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_submit);
                            if (textView4 != null) {
                                i = R$id.tv_thank_you;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_thank_you);
                                if (textView5 != null) {
                                    return new DialogGiveRewardBinding(linearLayout, imageView, linearLayout, recyclerView, textView, textView2, textView3, textView4, textView5);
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
