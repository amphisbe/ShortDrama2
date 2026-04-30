package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DialogCommentErrorLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10728IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MagicIndicator f10729L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10730LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10731ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ViewPager f10732lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f10733;

    @NonNull
    public static DialogCommentErrorLayoutBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R$id.magic_indicator;
        MagicIndicator magicIndicator = (MagicIndicator) ViewBindings.findChildViewById(view, R$id.magic_indicator);
        if (magicIndicator != null) {
            i = R$id.title_iv_left_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_left_image);
            if (imageView != null) {
                i = R$id.title_iv_right_image;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.title_iv_right_image);
                if (imageView2 != null) {
                    i = R$id.vp_dialog;
                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, R$id.vp_dialog);
                    if (viewPager != null) {
                        return new DialogCommentErrorLayoutBinding(linearLayout, linearLayout, magicIndicator, imageView, imageView2, viewPager);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogCommentErrorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCommentErrorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_comment_error_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10731ill;
    }

    public DialogCommentErrorLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, MagicIndicator magicIndicator, ImageView imageView, ImageView imageView2, ViewPager viewPager) {
        this.f10731ill = linearLayout;
        this.f10733 = linearLayout2;
        this.f10729L11 = magicIndicator;
        this.f10730LlIl = imageView;
        this.f10728IIiI = imageView2;
        this.f10732lliiI1 = viewPager;
    }
}
