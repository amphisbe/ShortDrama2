package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class DialogPlayletCommentLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11026L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ViewPager2 f11027LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11028ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11029;

    public static DialogPlayletCommentLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogPlayletCommentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_playlet_comment_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11028ill;
    }

    public DialogPlayletCommentLayoutBinding(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, ViewPager2 viewPager2) {
        this.f11028ill = linearLayout;
        this.f11029 = imageView;
        this.f11026L11 = linearLayout2;
        this.f11027LlIl = viewPager2;
    }

    public static DialogPlayletCommentLayoutBinding bind(View view) {
        int i = R$id.iv_close_dialog;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, R$id.viewpager);
            if (viewPager2 != null) {
                return new DialogPlayletCommentLayoutBinding(linearLayout, imageView, linearLayout, viewPager2);
            }
            i = 2131364973;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
