package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ItemBannerReserveUserLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11637L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f11638ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CircleImageView f11639;

    @NonNull
    public static ItemBannerReserveUserLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemBannerReserveUserLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_banner_reserve_user_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f11638ill;
    }

    public ItemBannerReserveUserLayoutBinding(ConstraintLayout constraintLayout, CircleImageView circleImageView, TextView textView) {
        this.f11638ill = constraintLayout;
        this.f11639 = circleImageView;
        this.f11637L11 = textView;
    }

    @NonNull
    public static ItemBannerReserveUserLayoutBinding bind(@NonNull View view) {
        int i = R$id.civ_user_photo;
        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, R$id.civ_user_photo);
        if (circleImageView != null) {
            i = R$id.tv_des;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_des);
            if (textView != null) {
                return new ItemBannerReserveUserLayoutBinding((ConstraintLayout) view, circleImageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
