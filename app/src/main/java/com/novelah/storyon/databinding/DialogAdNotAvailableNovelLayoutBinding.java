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
public final class DialogAdNotAvailableNovelLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10622L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10623ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10624;

    @NonNull
    public static DialogAdNotAvailableNovelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogAdNotAvailableNovelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_ad_not_available_novel_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10623ill;
    }

    public DialogAdNotAvailableNovelLayoutBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f10623ill = linearLayout;
        this.f10624 = textView;
        this.f10622L11 = textView2;
    }

    @NonNull
    public static DialogAdNotAvailableNovelLayoutBinding bind(@NonNull View view) {
        int i = R$id.tv_ok;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_ok);
        if (textView != null) {
            i = R$id.tv_reward_gold;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reward_gold);
            if (textView2 != null) {
                return new DialogAdNotAvailableNovelLayoutBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
