package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class DialogShieldConfirmLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11193L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11194LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11195ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f11196;

    @NonNull
    public static DialogShieldConfirmLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogShieldConfirmLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_shield_confirm_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11195ill;
    }

    public DialogShieldConfirmLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f11195ill = linearLayout;
        this.f11196 = textView;
        this.f11193L11 = textView2;
        this.f11194LlIl = textView3;
    }

    @NonNull
    public static DialogShieldConfirmLayoutBinding bind(@NonNull View view) {
        int i = R$id.cancel_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.cancel_tv);
        if (textView != null) {
            i = R$id.dialog_title_tv;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.dialog_title_tv);
            if (textView2 != null) {
                i = R$id.ok_tv;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.ok_tv);
                if (textView3 != null) {
                    return new DialogShieldConfirmLayoutBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
