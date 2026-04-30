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
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class GuideBookHistroyViewLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11601IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11602L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28578LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11603LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f11604iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11605ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11606lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RoundImageView f11607;

    @NonNull
    public static GuideBookHistroyViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GuideBookHistroyViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.guide_book_histroy_view_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11605ill;
    }

    public GuideBookHistroyViewLayoutBinding(RelativeLayout relativeLayout, RoundImageView roundImageView, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f11605ill = relativeLayout;
        this.f11607 = roundImageView;
        this.f11602L11 = imageView;
        this.f11603LlIl = linearLayout;
        this.f11601IIiI = relativeLayout2;
        this.f11606lliiI1 = textView;
        this.f28578LLL = textView2;
        this.f11604iI1iI = textView3;
    }

    @NonNull
    public static GuideBookHistroyViewLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_bookphoto;
        RoundImageView roundImageView = (RoundImageView) ViewBindings.findChildViewById(view, R$id.iv_bookphoto);
        if (roundImageView != null) {
            i = R$id.iv_close_guide;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_guide);
            if (imageView != null) {
                i = R$id.ll_go_task;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_go_task);
                if (linearLayout != null) {
                    i = R$id.ll_guide_task;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_guide_task);
                    if (relativeLayout != null) {
                        i = R$id.tv_book_chapter_no;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_book_chapter_no);
                        if (textView != null) {
                            i = R$id.tv_go_task;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_go_task);
                            if (textView2 != null) {
                                i = R$id.tv_task_title;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_title);
                                if (textView3 != null) {
                                    return new GuideBookHistroyViewLayoutBinding((RelativeLayout) view, roundImageView, imageView, linearLayout, relativeLayout, textView, textView2, textView3);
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
