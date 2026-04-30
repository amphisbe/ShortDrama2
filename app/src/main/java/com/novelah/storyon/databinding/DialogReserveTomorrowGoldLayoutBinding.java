package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CapsuleTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DialogReserveTomorrowGoldLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11129IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CapsuleTextView f11130L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28480LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f11131LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11132iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11133ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f11134lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ConstraintLayout f11135;

    @NonNull
    public static DialogReserveTomorrowGoldLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReserveTomorrowGoldLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_reserve_tomorrow_gold_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11133ill;
    }

    public DialogReserveTomorrowGoldLayoutBinding(FrameLayout frameLayout, ConstraintLayout constraintLayout, CapsuleTextView capsuleTextView, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2) {
        this.f11133ill = frameLayout;
        this.f11135 = constraintLayout;
        this.f11130L11 = capsuleTextView;
        this.f11131LlIl = imageView;
        this.f11129IIiI = imageView2;
        this.f11134lliiI1 = imageView3;
        this.f28480LLL = textView;
        this.f11132iI1iI = textView2;
    }

    @NonNull
    public static DialogReserveTomorrowGoldLayoutBinding bind(@NonNull View view) {
        int i = R$id.cl_gold_count;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, R$id.cl_gold_count);
        if (constraintLayout != null) {
            i = R$id.ctv_tomorrow;
            CapsuleTextView capsuleTextView = (CapsuleTextView) ViewBindings.findChildViewById(view, R$id.ctv_tomorrow);
            if (capsuleTextView != null) {
                i = R$id.iv_bg_gold_light;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_bg_gold_light);
                if (imageView != null) {
                    i = R$id.iv_close_dialog;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
                    if (imageView2 != null) {
                        i = R$id.iv_gold_box;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold_box);
                        if (imageView3 != null) {
                            i = R$id.tv_gold_count;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_gold_count);
                            if (textView != null) {
                                i = R$id.tv_reserve_btn;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reserve_btn);
                                if (textView2 != null) {
                                    return new DialogReserveTomorrowGoldLayoutBinding((FrameLayout) view, constraintLayout, capsuleTextView, imageView, imageView2, imageView3, textView, textView2);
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
