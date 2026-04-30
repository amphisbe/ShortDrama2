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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class DialogAdNotAvailableLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10619L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10620ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10621;

    @NonNull
    public static DialogAdNotAvailableLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogAdNotAvailableLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_ad_not_available_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10620ill;
    }

    public DialogAdNotAvailableLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f10620ill = linearLayout;
        this.f10621 = textView;
        this.f10619L11 = textView2;
    }

    @NonNull
    public static DialogAdNotAvailableLayoutBinding bind(@NonNull View view) {
        int i = R$id.tv_ok;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
        if (textView != null) {
            i = R$id.tv_reward_gold;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reward_gold);
            if (textView2 != null) {
                return new DialogAdNotAvailableLayoutBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
