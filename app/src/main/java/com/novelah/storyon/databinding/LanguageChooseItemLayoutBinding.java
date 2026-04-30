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
public final class LanguageChooseItemLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12483L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f12484LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12485ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12486;

    @NonNull
    public static LanguageChooseItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LanguageChooseItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.language_choose_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12485ill;
    }

    public LanguageChooseItemLayoutBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, View view) {
        this.f12485ill = linearLayout;
        this.f12486 = imageView;
        this.f12483L11 = textView;
        this.f12484LlIl = view;
    }

    @NonNull
    public static LanguageChooseItemLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_language_choose_selsct;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_language_choose_selsct);
        if (imageView != null) {
            i = R$id.tv_language_choose_language;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_language_choose_language);
            if (textView != null) {
                i = R$id.view_language_choose_bottom_line;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_language_choose_bottom_line);
                if (viewFindChildViewById != null) {
                    return new LanguageChooseItemLayoutBinding((LinearLayout) view, imageView, textView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
