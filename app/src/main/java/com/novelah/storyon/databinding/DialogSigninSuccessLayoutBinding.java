package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class DialogSigninSuccessLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11216L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11217LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11218ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f11219;

    @NonNull
    public static DialogSigninSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSigninSuccessLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_signin_success_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11218ill;
    }

    public DialogSigninSuccessLayoutBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f11218ill = relativeLayout;
        this.f11219 = textView;
        this.f11216L11 = textView2;
        this.f11217LlIl = textView3;
    }

    @NonNull
    public static DialogSigninSuccessLayoutBinding bind(@NonNull View view) {
        int i = R$id.tv_ok;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
        if (textView != null) {
            i = R$id.tv_sign_gold;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_sign_gold);
            if (textView2 != null) {
                i = R$id.tv_tips;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                if (textView3 != null) {
                    return new DialogSigninSuccessLayoutBinding((RelativeLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
