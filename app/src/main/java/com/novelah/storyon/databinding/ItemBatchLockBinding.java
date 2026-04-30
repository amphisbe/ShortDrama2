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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ItemBatchLockBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11650I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f11651IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11652ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11653L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28582LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11654LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28583i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11655iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28584iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11656ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f11657lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11658li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11659;

    @NonNull
    public static ItemBatchLockBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBatchLockBinding bind(@NonNull View view) {
        int i = R$id.iv_dia;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dia);
        if (imageView != null) {
            i = R$id.iv_hot2;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.iv_hot2);
            if (textView != null) {
                i = R$id.iv_hot3;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.iv_hot3);
                if (textView2 != null) {
                    i = R$id.ll_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_container);
                    if (linearLayout != null) {
                        i = R$id.ll_dis;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_dis);
                        if (linearLayout2 != null) {
                            i = R$id.ll_jiesheng;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_jiesheng);
                            if (linearLayout3 != null) {
                                i = R$id.rl_container;
                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_container);
                                if (relativeLayout != null) {
                                    i = R$id.tv_chapter;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_chapter);
                                    if (textView3 != null) {
                                        i = R$id.tv_dia;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_dia);
                                        if (textView4 != null) {
                                            i = R$id.tv_jiesheng;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_jiesheng);
                                            if (textView5 != null) {
                                                i = R$id.tv_p;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_p);
                                                if (textView6 != null) {
                                                    i = R$id.tv_tips2;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips2);
                                                    if (textView7 != null) {
                                                        return new ItemBatchLockBinding((RelativeLayout) view, imageView, textView, textView2, linearLayout, linearLayout2, linearLayout3, relativeLayout, textView3, textView4, textView5, textView6, textView7);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemBatchLockBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_batch_lock, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11656ill;
    }

    public ItemBatchLockBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.f11656ill = relativeLayout;
        this.f11659 = imageView;
        this.f11653L11 = textView;
        this.f11654LlIl = textView2;
        this.f11651IIiI = linearLayout;
        this.f11657lliiI1 = linearLayout2;
        this.f28582LLL = linearLayout3;
        this.f11655iI1iI = relativeLayout2;
        this.f11650I1L11L = textView3;
        this.f11652ILLIi = textView4;
        this.f11658li11 = textView5;
        this.f28584iIilII1 = textView6;
        this.f28583i1 = textView7;
    }
}
