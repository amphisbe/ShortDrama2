package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ViewFloatAwardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final AppCompatTextView f12790IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12791L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12792LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12793ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12794;

    @NonNull
    public static ViewFloatAwardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewFloatAwardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_float_award_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12793ill;
    }

    public ViewFloatAwardLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, AppCompatTextView appCompatTextView) {
        this.f12793ill = relativeLayout;
        this.f12794 = imageView;
        this.f12791L11 = imageView2;
        this.f12792LlIl = relativeLayout2;
        this.f12790IIiI = appCompatTextView;
    }

    @NonNull
    public static ViewFloatAwardLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_box_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_box_close);
        if (imageView != null) {
            i = R$id.iv_gold_box;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gold_box);
            if (imageView2 != null) {
                i = R$id.rl_gold_box;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_gold_box);
                if (relativeLayout != null) {
                    i = R$id.tv_award;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, R$id.tv_award);
                    if (appCompatTextView != null) {
                        return new ViewFloatAwardLayoutBinding((RelativeLayout) view, imageView, imageView2, relativeLayout, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
