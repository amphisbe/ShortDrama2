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
import com.novelah.widget.MaxHeightScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogOffertaskLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11006I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11007IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11008L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28462LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final MaxHeightScrollView f11009LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11010iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11011ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11012lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11013;

    @NonNull
    public static DialogOffertaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogOffertaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_offertask_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11011ill;
    }

    public DialogOffertaskLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, MaxHeightScrollView maxHeightScrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11011ill = relativeLayout;
        this.f11013 = imageView;
        this.f11008L11 = imageView2;
        this.f11009LlIl = maxHeightScrollView;
        this.f11007IIiI = textView;
        this.f11012lliiI1 = textView2;
        this.f28462LLL = textView3;
        this.f11010iI1iI = textView4;
        this.f11006I1L11L = textView5;
    }

    @NonNull
    public static DialogOffertaskLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_offer_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_offer_close);
        if (imageView != null) {
            i = R$id.iv_offertask_icon;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_offertask_icon);
            if (imageView2 != null) {
                i = R$id.msl_offer_info;
                MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) ViewBindings.findChildViewById(view, R$id.msl_offer_info);
                if (maxHeightScrollView != null) {
                    i = R$id.tv_download;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_download);
                    if (textView != null) {
                        i = R$id.tv_offer_coin;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_coin);
                        if (textView2 != null) {
                            i = R$id.tv_offer_info;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_info);
                            if (textView3 != null) {
                                i = R$id.tv_offer_tip;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_offer_tip);
                                if (textView4 != null) {
                                    i = R$id.tv_open;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                                    if (textView5 != null) {
                                        return new DialogOffertaskLayoutBinding((RelativeLayout) view, imageView, imageView2, maxHeightScrollView, textView, textView2, textView3, textView4, textView5);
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
}
