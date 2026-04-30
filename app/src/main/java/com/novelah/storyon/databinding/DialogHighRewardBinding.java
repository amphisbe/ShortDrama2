package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogHighRewardBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10893IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10894L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10895LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10896ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f10897;

    @NonNull
    public static DialogHighRewardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogHighRewardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_high_reward, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10896ill;
    }

    public DialogHighRewardBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        this.f10896ill = linearLayout;
        this.f10897 = textView;
        this.f10894L11 = imageView;
        this.f10895LlIl = textView2;
        this.f10893IIiI = textView3;
    }

    @NonNull
    public static DialogHighRewardBinding bind(@NonNull View view) {
        int i = R$id.dialog_title_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.dialog_title_tv);
        if (textView != null) {
            i = R$id.iv_close;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close);
            if (imageView != null) {
                i = R$id.tv_continue_reading;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_continue_reading);
                if (textView2 != null) {
                    i = R$id.tv_reading_reward;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_reading_reward);
                    if (textView3 != null) {
                        return new DialogHighRewardBinding((LinearLayout) view, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
