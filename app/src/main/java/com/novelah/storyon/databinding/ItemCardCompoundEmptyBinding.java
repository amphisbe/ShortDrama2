package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemCardCompoundEmptyBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11686L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11687LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11688ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final FrameLayout f11689;

    @NonNull
    public static ItemCardCompoundEmptyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCardCompoundEmptyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_card_compound_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11688ill;
    }

    public ItemCardCompoundEmptyBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.f11688ill = relativeLayout;
        this.f11689 = frameLayout;
        this.f11686L11 = textView;
        this.f11687LlIl = textView2;
    }

    @NonNull
    public static ItemCardCompoundEmptyBinding bind(@NonNull View view) {
        int i = R$id.overlay;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.overlay);
        if (frameLayout != null) {
            i = R$id.tv_card_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_name);
            if (textView != null) {
                i = R$id.tv_lack_card;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_lack_card);
                if (textView2 != null) {
                    return new ItemCardCompoundEmptyBinding((RelativeLayout) view, frameLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
