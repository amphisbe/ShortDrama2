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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogMoreOperationBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10971I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10972IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final View f10973ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10974L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28460LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10975LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10976iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10977ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f10978lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10979;

    @NonNull
    public static DialogMoreOperationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogMoreOperationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_more_operation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10977ill;
    }

    public DialogMoreOperationBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f10977ill = linearLayout;
        this.f10979 = imageView;
        this.f10974L11 = imageView2;
        this.f10975LlIl = linearLayout2;
        this.f10972IIiI = linearLayout3;
        this.f10978lliiI1 = linearLayout4;
        this.f28460LLL = textView;
        this.f10976iI1iI = textView2;
        this.f10971I1L11L = textView3;
        this.f10973ILLIi = view;
    }

    @NonNull
    public static DialogMoreOperationBinding bind(@NonNull View view) {
        int i = R$id.iv_report;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_report);
        if (imageView != null) {
            i = R$id.iv_share;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_share);
            if (imageView2 != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.ll_report;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_report);
                if (linearLayout2 != null) {
                    i = R$id.ll_share;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_share);
                    if (linearLayout3 != null) {
                        i = R$id.tv_cancel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_cancel);
                        if (textView != null) {
                            i = R$id.tv_report;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_report);
                            if (textView2 != null) {
                                i = R$id.tv_share;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share);
                                if (textView3 != null) {
                                    i = R$id.view;
                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view);
                                    if (viewFindChildViewById != null) {
                                        return new DialogMoreOperationBinding(linearLayout, imageView, imageView2, linearLayout, linearLayout2, linearLayout3, textView, textView2, textView3, viewFindChildViewById);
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
