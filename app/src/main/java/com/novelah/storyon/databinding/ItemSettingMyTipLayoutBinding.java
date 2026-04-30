package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MarqueeTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ItemSettingMyTipLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final MarqueeTextView f12188L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12189LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12190ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12191;

    public static ItemSettingMyTipLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSettingMyTipLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_setting_my_tip_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12190ill;
    }

    public ItemSettingMyTipLayoutBinding(LinearLayout linearLayout, ImageView imageView, MarqueeTextView marqueeTextView, TextView textView) {
        this.f12190ill = linearLayout;
        this.f12191 = imageView;
        this.f12188L11 = marqueeTextView;
        this.f12189LlIl = textView;
    }

    public static ItemSettingMyTipLayoutBinding bind(View view) {
        int i = R$id.iv_left_tip;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_left_tip);
        if (imageView != null) {
            i = R$id.tv_item_tip;
            MarqueeTextView marqueeTextView = (MarqueeTextView) ViewBindings.findChildViewById(view, R$id.tv_item_tip);
            if (marqueeTextView != null) {
                i = R$id.tv_open;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_open);
                if (textView != null) {
                    return new ItemSettingMyTipLayoutBinding((LinearLayout) view, imageView, marqueeTextView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
