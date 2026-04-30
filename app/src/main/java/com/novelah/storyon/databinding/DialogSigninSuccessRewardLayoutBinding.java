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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogSigninSuccessRewardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11220L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11221LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11222ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11223;

    @NonNull
    public static DialogSigninSuccessRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSigninSuccessRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_signin_success_reward_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11222ill;
    }

    public DialogSigninSuccessRewardLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.f11222ill = relativeLayout;
        this.f11223 = imageView;
        this.f11220L11 = textView;
        this.f11221LlIl = textView2;
    }

    @NonNull
    public static DialogSigninSuccessRewardLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dlg_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dlg_close);
        if (imageView != null) {
            i = R$id.tv_ok;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
            if (textView != null) {
                i = R$id.tv_tips;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                if (textView2 != null) {
                    return new DialogSigninSuccessRewardLayoutBinding((RelativeLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
