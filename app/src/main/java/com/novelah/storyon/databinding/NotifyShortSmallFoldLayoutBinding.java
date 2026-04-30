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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class NotifyShortSmallFoldLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f12575IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12576L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28788LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12577LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12578iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12579ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f12580lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12581;

    @NonNull
    public static NotifyShortSmallFoldLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotifyShortSmallFoldLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.notify_short_small_fold_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12579ill;
    }

    public NotifyShortSmallFoldLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.f12579ill = linearLayout;
        this.f12581 = imageView;
        this.f12576L11 = imageView2;
        this.f12577LlIl = imageView3;
        this.f12575IIiI = linearLayout2;
        this.f12580lliiI1 = linearLayout3;
        this.f28788LLL = textView;
        this.f12578iI1iI = textView2;
    }

    @NonNull
    public static NotifyShortSmallFoldLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_notify_small;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notify_small);
        if (imageView != null) {
            i = R$id.iv_play;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_play);
            if (imageView2 != null) {
                i = R$id.iv_tag;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_tag);
                if (imageView3 != null) {
                    i = R$id.ll_center;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_center);
                    if (linearLayout != null) {
                        LinearLayout linearLayout2 = (LinearLayout) view;
                        i = R$id.tv_notify_content_small;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_content_small);
                        if (textView != null) {
                            i = R$id.tv_notify_title_small;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_title_small);
                            if (textView2 != null) {
                                return new NotifyShortSmallFoldLayoutBinding(linearLayout2, imageView, imageView2, imageView3, linearLayout, linearLayout2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
