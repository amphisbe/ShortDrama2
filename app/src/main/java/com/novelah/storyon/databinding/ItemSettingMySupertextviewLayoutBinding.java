package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemSettingMySupertextviewLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12181IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12182L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28708LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f12183LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f12184iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f12185ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12186lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12187;

    @NonNull
    public static ItemSettingMySupertextviewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemSettingMySupertextviewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_setting_my_supertextview_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f12185ill;
    }

    public ItemSettingMySupertextviewLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, RelativeLayout relativeLayout, TextView textView, TextView textView2, View view) {
        this.f12185ill = constraintLayout;
        this.f12187 = imageView;
        this.f12182L11 = imageView2;
        this.f12183LlIl = imageView3;
        this.f12181IIiI = relativeLayout;
        this.f12186lliiI1 = textView;
        this.f28708LLL = textView2;
        this.f12184iI1iI = view;
    }

    @NonNull
    public static ItemSettingMySupertextviewLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_left_menu;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_left_menu);
        if (imageView != null) {
            i = R$id.iv_mune_dot;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_mune_dot);
            if (imageView2 != null) {
                i = R$id.iv_mune_right;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_mune_right);
                if (imageView3 != null) {
                    i = R$id.rl_mune;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_mune);
                    if (relativeLayout != null) {
                        i = R$id.tv_mune_name;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mune_name);
                        if (textView != null) {
                            i = R$id.tv_mune_right;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_mune_right);
                            if (textView2 != null) {
                                i = R$id.view_home_line;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_home_line);
                                if (viewFindChildViewById != null) {
                                    return new ItemSettingMySupertextviewLayoutBinding((ConstraintLayout) view, imageView, imageView2, imageView3, relativeLayout, textView, textView2, viewFindChildViewById);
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
